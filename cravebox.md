# Cravebox / Vendekin — API Notes

## Current conclusion

The working inventory flow is now confirmed from an authenticated Chrome session:

1. Open `https://vendek.in/`.
2. Enter the six-digit V-Pin, for example `124020`.
3. The web app opens a Firestore realtime `Listen` channel.
4. The machine document is listened to first.
5. The product/coil data is then loaded and product images are fetched from Firebase Storage.
6. Machine `124020` returned **25 products** in the captured session.

The exact live request cannot be reproduced with only the public Firebase config because it depends
on the authenticated browser session. A standalone client receives `403 PERMISSION_DENIED`.

The captured inventory snapshot is available at:

```text
analysis/captured_inventory_124020.json
individual_prototypes/inventory-124020.json
```

The local frontend uses that snapshot as a fallback when the live request is denied.

Reverse-engineered from `vendekin-base.apk` (`com.vendekin`, versionName `5.0.58`, versionCode `209`).

> **TL;DR** — The Android APK is only a native shell. All vending-machine API logic lives in the
> web app served from `https://vendek.in/`, which is loaded inside a WebView. There is **no custom
> REST API**: machine data is read directly from **Cloud Firestore**.

---

## 1. Architecture

```
┌──────────────────────────────────────────────┐
│  APK  (com.vendekin) — React Native          │
│  ├─ MainApplication / MainActivity           │
│  │    └─ RN component "Vendekin"             │
│  │         └─ WebView  ←───────────────┐     │
│  ├─ VendekinConfig.getWebAppUrl()       │     │
│  │    └─ string resource web_app_url    │     │
│  │       = "https://vendek.in/"         │     │
│  ├─ CodePush OTA (api.revopush.org)     │     │
│  └─ BLE bridge (postMessage)  ──────────┼─────┤
│       hybridScanForMachine              │     │
│       hybridConnectToMachine            │     │
│       hybridReadFromBleStack            │     │
│       hybridWriteToMachine              │     │
│       hybridNotifyData / hybridGetRssi  │     │
└──────────────────────────────────────────────┘
                                          ▼
┌──────────────────────────────────────────────┐
│  Web app  https://vendek.in/   (Vite build)  │
│  ├─ /assets/index-C2aEjLt1.js     (app)     │
│  ├─ /assets/vendor-sdk-*.js       (vendekin │
│  │    SDK — all machine/product logic)      │
│  ├─ /assets/vendor-firebase-*.js  (Firebase)│
│  ├─ /assets/vendor-payments-*.js            │
│  └─ /assets/vendor-ui-*.js                  │
└──────────────────────────────────────────────┘
          │
          ▼
   Cloud Firestore  (project: vendekinproduction)
   Cloud Functions  (payments)
```

Injected globals the web app reads to detect the native shell:

```js
window.__VENDEKIN_HYBRID_APP__           = true
window.__VENDEKIN_HYBRID_APP_PLATFORM__  = 'react-native'
window.__VENDEKIN_HYBRID_OS__            = 'android' | 'ios'
```

---

## 2. Configuration

### APK resources

| Resource | Value |
|---|---|
| `web_app_url` | `https://vendek.in/` |
| `CodePushDeploymentKey` | `GhuA2rli4T3XAccMPd7fkRoeVCcgEJXOir1NQe` |
| `CODE_PUSH_APK_BUILD_TIME` | `1775073973347` |
| package | `com.vendekin` (variants: `com.vendekin.preProd`, `com.vendekin.staging`) |

### Firebase / web build config (`VITE_*`)

| Key | Value |
|---|---|
| `VITE_API_KEY` | `AIzaSyBWIWqX7awHz04K28K91e9mp2jTN3IDzzU` |
| `VITE_AUTH_DOMAIN` | `vendekinproduction.firebaseapp.com` |
| `VITE_DATABASE_URL` | `https://vendekinproduction.firebaseio.com` |
| `VITE_PROJECT_ID` | `vendekinproduction` |
| `VITE_STORAGE_BUCKET` | `vendekinproduction.appspot.com` |
| `VITE_MESSAGING_SENDER_ID` | `263802963567` |
| `VITE_ID` | `1:263802963567:web:8bcda656b6a3510e49af9a` |
| `VITE_MEASUREMENT_ID` | `G-RBC1PM8Y15` |
| `VITE_REGION` | `asia-northeast1` |
| `VITE_DOMAIN_NAME` | `vendek.in` |
| `VITE_STAGE_LEVEL` | `1` |
| `VITE_PAY_AES_KEY` | `u3hJmQ)7G#eV2sBu^46SBe` |
| `VITE_RECAPTCHA_PUBLIC_KEY` | `6Ld9KZ4sAAAAAA6IA0mRXpo1HfmtwyJI899kl8-w` |
| `VITE_SUPPORTED_COUNTRY_CODES` | `+91` |

---

## 3. Pulling a machine by code

The "code" is a **6-digit QR code** (also referred to as the V-Pin).

### 3.1 Parsing the code

```js
getQrcodeFromUrl = (url, save = false) => {
  let status = VENDEKIN_NO_ERROR;
  if (url.includes("qrcode"))
    url = (url.split("=").pop() ?? "").slice(0, 6) || "";

  if (url.length !== 6 || isNaN(parseInt(url)))
    status = VENDEKIN_APP_STATUS_ERR_API_INVALID_QRCODE.status;

  if (save) this.qrCode = url;
  return { status, qrcode: url };
};
```

Accepts either the raw 6-digit string or a URL containing `qrcode=<6 digits>`.

### 3.2 Fetching the machine document

```
Firestore path : qrcodes/{code}
```

```js
// 1. live listener (keeps machine state up to date)
setupDocumentSnapshotListener("qrcodes/" + code, cb)

// 2. forced server read fallback (no cache), 30 s timeout, 3 retries
getDoc("qrcodes/" + code, "server")
```

Flow inside `getMachineData(qrcode, retries = 3, checkMachineIsLive = true)`:

1. If `qrcode === cached.qrcode`, return the cached snapshot (`ACTIVE` / `NOT_FOUND` / `INACTIVE`).
2. Otherwise clear the machine snapshot and attach a document snapshot listener.
3. If the snapshot is from cache and either **does not exist** or `machine_status !== "live"`,
   re-fetch from the server with `getDoc(..., "server")`.
4. On success → `dataStatus = ACTIVE`; on missing doc → `VENDEKIN_ERR_INVALID_QRCODE`;
   on failure → `VENDEKIN_ERR_MACHINE_DETAIL_API`.

**Gate condition:** `machine_status === "live"`, else the machine is rejected.

### 3.3 Fields on `qrcodes/{code}`

| Field | Meaning |
|---|---|
| `machine_status` | must be `"live"` |
| `category_id` | → `VENDEKIN_MACHINE_CATEGORY` index (tea/coffee, sanitary, …) |
| `machine_type` | machine type |
| `inventory_check` | `"no"` disables inventory filtering |
| `time_zone` | machine time zone |
| `free_vend_status` | `"yes"` ⇒ `isFreeVend` |
| `customer_id` | operator/customer owning the machine |
| `dispensation_type` | manual vs automatic dispense ⇒ `isMerchantMediaMachine` |
| `mac_address` | BLE MAC; `00:00:00:00:00:00` ⇒ BLE disabled |
| `timeout` | machine timeout in seconds (default `60`) |
| `max_vend` / `maxVend` | max items per vend |
| `isBleEnabled`, `isFreeVend`, `isGSTEnabled`, `extendedMachineType` | feature flags |
| `warehouse_id`, `supervisor_id` | warehouse / supervisor refs |

Response object produced by `getLatestMachineData()`:

```jsonc
{
  "statusCode": 200,
  "data": {
    "machineCategory": 0,
    "maxVend": 1,
    "isFreeVend": false,
    "inventoryCheck": true,
    "isBleEnabled": true,
    "categoryId": "…",
    "categoryName": "…",
    "macAddress": "…",
    "machineTimeout": 60,
    "isMerchantMediaMachine": false,
    "cashlessStatus": "…",
    "customerId": "…",
    "customerName": "…",
    "isMachineLive": true,
    "isParLevelEnable": false,
    "supervisorId": "…",
    "warehouseId": "…"
  }
}
```

### 3.4 After the machine is resolved

If `mac_address !== "00:00:00:00:00:00"`, the app connects over BLE through the RN bridge
(`hybridConnectToMachine` → `connectToMachine`) and enters the dispense state machine
(`connectedMachineReady`, `connectedMachineReadyWaitForCreditConfirmation`, `dispenseProductFrom`, …).

---

## 4. Loading the machine's contents (inventory)

```
fetchProductsAndCompartments(qrcode, refill = false)
  ├─ fetchMachineData(qrcode)            // ensures qrcodes/{code} is loaded
  └─ getProductsCompartments(qrcode, refill)
       └─ getCoils(qrcode, retries = 3)
            ├─ getCoilsForRefilling(qrcode, 3)   // operator/touch app only
            └─ getCoils(qrcode, 3)               // normal consumer path
```

### 4.1 The contents query

```
Firestore path : qrcodes/{qrcode}/coils
```

```js
const query = { where: [["status", "==", 0]], source: "server" };

const isTnC = isMachineTnc(machineCategory);

if (machineCategory !== SANITARY && inventoryCheck && !isTnC) {
  query.where.push(["remaining_capacity", ">=", isOperator ? 0 : 1]);
  query.orderBy = [["remaining_capacity", "desc"]];
}

// one-shot read:
getDocs("qrcodes/" + qrcode + "/coils", query)
// or live:
setupSnapshotListener("qrcodes/" + qrcode + "/coils", cb, query, timeout)
```

- `status == 0` → active/available coil
- `remaining_capacity` → stock; consumers only see coils with capacity ≥ 1
- 30 s `raceWithTimeout`, 3 retries; falls back to cache, then `VENDEKIN_ERR_COMPARTMENT_DETAIL_API`

### 4.1.1 Captured website request

Using the authenticated Chrome session on `https://vendek.in/` with machine `124020`, the live
website sent a Firestore **Listen** request rather than a REST `GET`:

```http
POST https://firestore.googleapis.com/google.firestore.v1.Firestore/Listen/channel
  ?VER=8
  &database=projects%2Fvendekinproduction%2Fdatabases%2Fmumbai
  &gsessionid=<session-specific>
  &SID=<session-specific>
  &RID=<request-specific>
  &AID=<request-specific>
```

Stable request body (URL-encoded in `req0___data__`):

```json
{
  "database": "projects/vendekinproduction/databases/mumbai",
  "addTarget": {
    "documents": {
      "documents": [
        "projects/vendekinproduction/databases/mumbai/documents/qrcodes/124020"
      ]
    },
    "targetId": 1008,
    "resumeToken": "<session-specific>",
    "expectedCount": 1
  }
}
```

Captured header names included `Referer`, `User-Agent`, `content-type`, `sec-ch-ua`,
`sec-ch-ua-mobile`, and `sec-ch-ua-platform`. Session IDs and resume tokens are intentionally
omitted because they expire and are tied to the logged-in browser session.

The website's immediate response was a Firestore streaming acknowledgement (`[1,<AID>,7]`),
not a normal JSON document response. The app then interprets subsequent Listen frames.

For `124020`, the authenticated website subsequently rendered these 25 items:

```text
Snickers Berry Whip 75 — 11
The Drill Bite - Coffee Cocoa (60) — 9
Mogu Mogu Pink Guava 75 — 7
Geks Tender Coconut Water 60 — 6
NBO Roasted Cashew Hot&Spicy 60 — 6
Geks Anaar Juice 50 — 5
Wholy Fudgy Cake Mocha Chocolate 35 — 5
Geks Mosambi Juice 50 — 4
STORIA POMEGRANATE JUICE (40) — 4
Storia Coconut water — 4
NBO Roasted Cashew Green Chilli 60 — 4
Mogu Mogu Apple 75 — 3
Moi Soi Popping Boba Passion Fruit 150 — 3
Geks Mixedfruit Juice 50 — 3
Creambell Pista Milkshake 30 — 3
Geks mosambi — 3
Mom Daily Health Mix 35 — 3
Creambell Kesar Badam Milkshake 30 — 2
Geks Litchi Juice 50 — 2
Geks Mixedfruit Juice 30 — 2
Cream Bell Vanilla Milkshake 30 — 2
Alpha 8 Orange 30 — 2
Cadbury Diary Milk Silk Hazelnut 100 — 2
Mogu Mogu Grape 75 — 1
CreamBell Butterscotch Maxxum — 1
```

The website also requested product thumbnails from:

```text
https://firebasestorage.googleapis.com/v0/b/vendekinproduction.appspot.com/o/products%2Fthumbs%2F...
```

The captured browser showed a BLE-unsupported warning for dispensing, but the product list was
still rendered after the authenticated session completed its Firestore listeners. BLE is required
for machine interaction/dispensing, not for displaying this captured inventory list.

### 4.2 Result shape

```js
{
  products:     [ ... ],   // via mi(coils, isTnC, appType)
  compartments: [ ... ],   // raw coil/compartment docs
  qrCode:       qrcode,
  machineCategory,
  inventory,
  maxVend,
  isFreeVend,
  extendedMachineType
}
```

Errors thrown: `VENDEKIN_ERR_PRODUCTS_NOT_FOUND`,
`VENDEKIN_ERR_API_CONFIGURATION_NOT_FOUND` (TnC machines with no coils).

### 4.3 Caching

| Layer | Details |
|---|---|
| Firestore offline persistence | enabled (`isPersistanceOn() === true`), snapshot `metadata.fromCache` checks |
| Local DB (`vendekinLocalDB`) | tables `COIL_DATA`, `TRAY` (`VENDEKIN_TRAY_TABLE`), `TOUCHVEND_INVENTORY_TABLE` |
| In-memory | `getMachineDataMem()`, `getProductFromLocalStorage(qrcode)` |

---

## 5. Other Firestore paths

| Path | Purpose |
|---|---|
| `qrcodes/{code}` | machine document (§3) |
| `qrcodes/{code}/coils` | machine contents/inventory (§4) |
| `appTrans/{orderId}/products` | order line items, `orderBy: product_sequence`; `product_state === -1` ⇒ dispense failed |
| `consumers/{uid}/usedPromos/promotions` | consumer's applicable promos (snapshot listener) |
| `customers/{customerId}/promos` | promos for a customer, `where: qrcodes array-contains-any [code, "ALL"]` |
| `promos`, `promoConsumers`, `promoProducts`, `promoRFID` | promotion catalogue |
| `usedPromos/promotions` | used-promo records |
| `deliveryUsers/{id}` | delivery users |
| `refilling_data/{id}` | refill records; `machine_image` field updated via `update()` |
| `/cashstring`, `/payDtls/`, `/compartments`, `/products`, `/coils/` | machine state snapshots |

---

## 6. Cloud Functions (HTTP)

Base: `https://asia-northeast1-vendekinproduction.cloudfunctions.net/`

| Function | Notes |
|---|---|
| `qrPayments/{op}` | production payments (`h1.vendekinproduction = { name: "qrPaymentsV2", region: "asia-south1" }` — V2 is served from `https://asia-south1-….cloudfunctions.net/qrPaymentsV2/…`) |
| `qrPaymentsV2/{op}` | newer payments endpoint, region `asia-south1` |

Pre-prod / emulator bases seen in the bundle:

```
https://asia-northeast1-vendekinproductpreproduction.cloudfunctions.net/
http://127.0.0.1:5001/vrpreprod/asia-south1/
```

Generic callable wrapper (60 s default timeout, backoff on timeout):

```js
f1 = (name = "") => "https://asia-northeast1-vendekinproduction.cloudfunctions.net/" + name
```

Other hosts referenced by the app: `https://api.revopush.org/` (CodePush),
`https://vendekinproduction.firebaseio.com` (RTDB), `https://www.vendekin.com/*` (policy pages).

---

## 7. Native BLE bridge (RN ↔ WebView)

Messages sent from the web app to the native shell via `ReactNativeWebView.postMessage`,
answered on `hybridCallback`:

| Message | Purpose |
|---|---|
| `hybridGetPlatform` / `hybridPlatform` | platform handshake |
| `hybridInitiate` | init BLE module |
| `hybridScanForMachine` | scan for a machine by BLE name |
| `hybridConnectToMachine` | connect by MAC from `qrcodes/{code}.mac_address` |
| `hybridDisconnectMachine` / `hybridDisconnected` | teardown |
| `hybridReadFromBleStack` | GATT read |
| `hybridWriteToMachine` | GATT write (dispense commands) |
| `hybridStartNotificationChannel` / `hybridStopNotificationChannel` | GATT notify |
| `hybridNotifyData` | inbound machine data |
| `hybridGetCharAndServices` | service/characteristic discovery |
| `hybridGetRssi` | signal strength |

Native scan signature (`hybridScanForMachine`):

```js
hybridScanForMachine({
  bluetoothName,   // machine BLE name to match
  timeout = 15,    // seconds (multiplied by 1000)
  callbackID       // required; returns via hybridCallback
})
```

Logs are prefixed `[hybridScan] …`; on timeout the callback receives
`{ errorMessage: "Scan timeout", seenDevices: [...] }`.

---

## 8. Reproducing the two core calls

```bash
# 1) machine by6-digit code
curl -s "https://firestore.googleapis.com/v1/projects/vendekinproduction/databases/(default)/documents/qrcodes/123456" \
  -H "x-goog-api-key: AIzaSyBWIWqX7awHz04K28K91e9mp2jTN3IDzzU"

# 2) machine contents
curl -s "https://firestore.googleapis.com/v1/projects/vendekinproduction/databases/(default)/documents/qrcodes/123456/coils" \
  -H "x-goog-api-key: AIzaSyBWIWqX7awHz04K28K91e9mp2jTN3IDzzU"
```

> These work only if the Firestore **security rules** allow public read. The client ships with the
> public Firebase config, so the rules — not a secret — are the real boundary. Verify before relying
> on this.

---

## 9. Error codes seen

| Constant | Meaning |
|---|---|
| `VENDEKIN_NO_ERROR` | success |
| `VENDEKIN_ERR_INVALID_QRCODE` / `VENDEKIN_APP_STATUS_ERR_API_INVALID_QRCODE` | code not 6 digits or doc missing |
| `VENDEKIN_ERR_MACHINE_NOT_ACTIVE` / `…_MACHINE_NOT_ACTIVE` | `machine_status !== "live"` |
| `VENDEKIN_ERR_MACHINE_DETAIL_API` | machine doc fetch failed/timeout |
| `VENDEKIN_ERR_PRODUCTS_NOT_FOUND` | no coils/products returned |
| `VENDEKIN_ERR_COMPARTMENT_DETAIL_API` | coils fetch failed/timeout |
| `VENDEKIN_ERR_API_CONFIGURATION_NOT_FOUND` | TnC machine with no configuration |
| `VENDEKIN_APP_STATUS_DISPENSATION_ERROR` | dispense failed |

---

## 10. Source locations

All paths relative to `~/coding/reverse_engineer/fuck_recverse/`:

| What | Where |
|---|---|
| APK | `downloads/vendekin-base.apk` |
| Decompiled Java | `analysis/jadx_decompiled_java/sources` (jadx 1.5.3 at `~/tools/jadx`) |
| Extracted APK contents | `analysis/apk_extracted/` (`assets/index.android.bundle`, HBC v96) |
| Decompiled bundle JS | `analysis/hermes_decompiled.js` (via `hbc-decompiler`) |
| Web app bundles | `analysis/webapp/` (`index.html`, `app.js`, `vendor-*.js`, `ComponentsLoader.js`) |
| Machine + inventory logic | `analysis/webapp/vendor-sdk-CKndoktM.js` — `fetchMachineData`, `getMachineData`, `getCoils`, `getProductsCompartments`, `getQrcodeFromUrl`, `connectMachineWithQrCode` |
