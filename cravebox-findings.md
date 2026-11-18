# Cravebox / Vendekin — Complete Findings

## Scope

This document records the APK, web-app, Firestore, BLE, browser-session, and prototype findings
from the Vendekin app used by Cravebox.

The analyzed package is:

```text
com.vendekin
versionName: 5.0.58
versionCode: 209
```

The APK was supplied as `vendekin-base.apk` and the complete split package as
`vendekin-5.0.58.xapk`.

---

## 1. Application architecture

The APK is a React Native shell. Its main business UI is a WebView loading:

```text
https://vendek.in/
```

The APK contains:

- React Native native modules
- BLE support
- Firebase native dependencies
- CodePush support
- The Hermes JavaScript bundle

The web app contains:

- Product and machine UI
- Firebase initialization
- Firestore reads/listeners
- Authentication
- App Check/reCAPTCHA integration
- Payment and order logic
- Web Bluetooth support for browser-based machine communication

The APK exposes a bridge for native machine functions, including:

```text
hybridScanForMachine
hybridConnectToMachine
hybridDisconnectMachine
hybridReadFromBleStack
hybridWriteToMachine
hybridStartNotificationChannel
hybridStopNotificationChannel
hybridNotifyData
hybridGetCharAndServices
hybridGetRssi
```

The web app detects the native shell through globals such as:

```js
window.__VENDEKIN_HYBRID_APP__
window.__VENDEKIN_HYBRID_APP_PLATFORM__
window.__VENDEKIN_HYBRID_OS__
```

---

## 2. Important files

```text
downloads/vendekin-base.apk
downloads/vendekin-5.0.58.xapk

analysis/apk_extracted/
analysis/jadx_decompiled_java/
analysis/hermes_decompiled.js
analysis/webapp/app.js
analysis/webapp/vendor-sdk-CKndoktM.js
analysis/webapp/vendor-firebase-B3ujo8GD.js
analysis/webapp/vendor-payments-CRzNNW4U.js
analysis/webapp/vendor-ui-SiP8nvhR.js
analysis/webapp/website-bundle.js

individual_prototypes/index.html
individual_prototypes/app.js
individual_prototypes/styles.css
individual_prototypes/inventory-124020.json
individual_prototypes/live_backend.py
```

Important SDK methods found in `vendor-sdk-CKndoktM.js`:

```text
getQrcodeFromUrl
fetchMachineData
getMachineData
fetchProductsAndCompartments
getProductsCompartments
getCoils
connectMachineWithQrCode
fetchProductAndCompartmentData
```

---

## 3. Firebase configuration

The web Firebase configuration is public client configuration:

```js
const firebaseConfig = {
  apiKey: "AIzaSyBWIWqX7awHz04K28K91e9mp2jTN3IDzzU",
  authDomain: "vendekinproduction.firebaseapp.com",
  databaseURL: "https://vendekinproduction.firebaseio.com",
  projectId: "vendekinproduction",
  storageBucket: "vendekinproduction.appspot.com",
  messagingSenderId: "263802963567",
  appId: "1:263802963567:web:8bcda656b6a3510e49af9a",
  measurementId: "G-RBC1PM8Y15"
};
```

Additional public web-build values included:

```text
VITE_REGION=asia-northeast1
VITE_DOMAIN_NAME=vendek.in
VITE_STAGE_LEVEL=1
VITE_RECAPTCHA_PUBLIC_KEY=6Ld9KZ4sAAAAAA6IA0mRXpo1HfmtwyJI899kl8-w
VITE_SUPPORTED_COUNTRY_CODES=+91
```

The public API key identifies the Firebase project. It is not an authorization credential.

---

## 4. Machine number parsing

The machine number is a six-digit V-Pin/QR code.

Accepted forms:

```text
124020
```

or a URL containing:

```text
qrcode=124020
```

The web SDK extracts six digits and rejects invalid values.

---

## 5. Machine document

The machine document path used by the app is:

```text
qrcodes/{machineNumber}
```

The normal machine read uses a Firestore realtime document listener and a server fallback.

Important fields include:

| Field | Meaning |
|---|---|
| `machine_status` | Must normally be `live` |
| `category_id` | Machine category |
| `machine_type` | Machine type |
| `inventory_check` | Controls inventory filtering |
| `free_vend_status` | Free-vend flag |
| `customer_id` | Customer/operator ID |
| `dispensation_type` | Dispensing mode |
| `mac_address` | BLE machine address |
| `timeout` | Machine timeout |
| `max_vend` | Maximum items per vend |
| `warehouse_id` | Warehouse reference |
| `supervisor_id` | Supervisor reference |

The app rejects a machine that is not live or cannot be read.

---

## 6. Inventory path and filtering

The inventory is stored under:

```text
qrcodes/{machineNumber}/coils
```

The SDK’s normal query is conceptually:

```js
where("status", "==", 0)
where("remaining_capacity", ">=", 1)
orderBy("remaining_capacity", "desc")
```

The capacity filter depends on machine category and inventory settings.

Useful coil fields include:

```text
status
remaining_capacity
total_capacity
product_id
product_name
image_url
price
compartment_name
vm_sequence
```

The app converts coils into product and compartment objects. Product stock is derived from the
sum of the relevant compartment capacities.

---

## 7. Website runtime request discovered in Chrome

The authenticated website does not use a simple REST `GET` for its primary read. It uses the
Firestore WebChannel/Listen protocol.

For machine `124020`, the website sent requests similar to:

```http
POST https://firestore.googleapis.com/google.firestore.v1.Firestore/Listen/channel
```

The website runtime used this Firestore database:

```text
projects/vendekinproduction/databases/mumbai
```

The stable target body was:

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
    "expectedCount": 1
  }
}
```

The actual request also contains temporary session values:

```text
gsessionid
SID
RID
AID
resumeToken
```

The response is a streaming acknowledgement such as:

```text
[1,41,7]
```

It is not a normal JSON document response. Subsequent Listen frames contain the Firestore data.

Captured header names included:

```text
Referer
User-Agent
content-type
sec-ch-ua
sec-ch-ua-mobile
sec-ch-ua-platform
```

---

## 8. Live inventory successfully captured

Using an authenticated Chrome session on `https://vendek.in/`, machine `124020` returned 25
products. The live website also requested product thumbnails from Firebase Storage:

```text
https://firebasestorage.googleapis.com/v0/b/vendekinproduction.appspot.com/o/products%2Fthumbs%2F...
```

The captured snapshot is stored in:

```text
analysis/captured_inventory_124020.json
individual_prototypes/inventory-124020.json
```

The saved items include product names, prices, stock counts, and image URLs.

The local frontend displays this snapshot when live access is unavailable.

---

## 9. Why direct frontend access returns 403

This request fails without authentication:

```http
GET https://firestore.googleapis.com/v1/projects/vendekinproduction/databases/(default)/documents/qrcodes/124020
```

The public Firebase API key alone is insufficient. The official web app has an authenticated
session and may use Firebase App Check/reCAPTCHA. Firebase also checks the authorized web origin.

Therefore:

```text
public config != public Firestore access
```

Changing only the User-Agent, Referer, or Chrome headers does not create authorization.

---

## 10. BLE behavior

The website supports Web Bluetooth through:

```js
navigator.bluetooth.requestDevice(...)
device.gatt.connect()
getPrimaryServices()
getCharacteristic()
```

The APK uses its native BLE bridge instead.

BLE is needed for machine interaction and dispensing. The browser displayed a BLE-unsupported
message on a normal desktop environment, although the authenticated session was still able to
render the captured product list.

Faking BLE requires more than a User-Agent. A complete fake would need GATT services,
characteristics, notifications, and machine protocol responses. A fake browser header cannot
replace that protocol.

---

## 11. Local prototype

The current frontend is intentionally static and requires no backend:

```bash
cd individual_prototypes
python3 -m http.server 4173
```

Open:

```text
http://127.0.0.1:4173
```

Enter `124020`. The page loads the local snapshot JSON and displays product images from Firebase
Storage.

The frontend does not currently fetch live Firestore data because a standalone localhost page
does not possess the authenticated Vendekin session.

---

## 12. Live Chrome bridge

`individual_prototypes/live_backend.py` is an optional local bridge. It connects to a Chrome
instance launched with remote debugging and asks the authenticated website tab to perform the
machine lookup.

Start Chrome with:

```bash
google-chrome-beta \
  --remote-debugging-port=9222 \
  --remote-allow-origins=http://127.0.0.1:9222 \
  --user-data-dir=/tmp/cravebox-chrome-debug
```

Then log in to Vendekin and run:

```bash
cd individual_prototypes
python3 live_backend.py
```

The live bridge endpoint is:

```text
http://127.0.0.1:8000/api/live/124020
```

This is a development bridge, not a production deployment. It does not spoof Firebase. It uses
the real authenticated Chrome session. A production server would require authorized Firebase/API
credentials or a legitimate user-authentication flow.

---

## 13. Other discovered paths

```text
appTrans/{orderId}/products
consumers/{uid}/usedPromos/promotions
customers/{customerId}/promos
promos
promoConsumers
promoProducts
promoRFID
usedPromos/promotions
deliveryUsers/{id}
refilling_data/{id}
```

Payment Cloud Functions were also referenced under:

```text
https://asia-northeast1-vendekinproduction.cloudfunctions.net/
https://asia-south1-vendekinproduction.cloudfunctions.net/
```

Relevant names included `qrPayments` and `qrPaymentsV2`.

---

## 14. Repository

The complete project is stored in the private repository:

```text
https://github.com/SarangT123/cravebox-reverse-engineering
```
