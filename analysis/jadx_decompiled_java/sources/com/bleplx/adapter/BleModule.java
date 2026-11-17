package com.bleplx.adapter;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.ParcelUuid;
import android.util.SparseArray;
import com.bleplx.adapter.BleModule;
import com.bleplx.adapter.exceptions.CannotMonitorCharacteristicException;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.text.TextAttributeProps;
import d0.InterfaceC1350b;
import d0.b0;
import d0.c0;
import d0.d0;
import d0.e0;
import d0.f0;
import d0.g0;
import d0.h0;
import d0.i0;
import d0.k0;
import d4.AbstractC1388G;
import d4.C1386E;
import d4.C1398Q;
import d4.EnumC1385D;
import d4.InterfaceC1395N;
import d4.InterfaceC1397P;
import e0.C1425a;
import e0.c;
import e0.d;
import f0.AbstractC1457a;
import f0.AbstractC1461e;
import f0.AbstractC1463g;
import f0.C1460d;
import f0.InterfaceC1459c;
import f0.j;
import f0.k;
import f0.l;
import f4.p;
import g0.C1475a;
import g0.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import n4.d;
import n4.f;
import n4.g;
import u4.EnumC1982a;
import u4.o;
import v4.InterfaceC2005c;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import x4.InterfaceC2053e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class BleModule extends ReactContextBaseJavaModule implements InterfaceC1350b {
    public static final String NAME = "Ble";
    private InterfaceC2005c adapterStateChangesSubscription;
    private final BluetoothAdapter bluetoothAdapter;
    private final BluetoothManager bluetoothManager;
    private final Context context;
    private AbstractC1388G rxBleClient;
    private InterfaceC2005c scanSubscription;
    private final d errorConverter = new d();
    private final HashMap<String, e0> discoveredDevices = new HashMap<>();
    private final HashMap<String, e0> connectedDevices = new HashMap<>();
    private final HashMap<String, InterfaceC1395N> activeConnections = new HashMap<>();
    private final SparseArray<k0> discoveredServices = new SparseArray<>();
    private final SparseArray<a> discoveredCharacteristics = new SparseArray<>();
    private final SparseArray<d0> discoveredDescriptors = new SparseArray<>();
    private final C1460d pendingTransactions = new C1460d();
    private final C1460d connectingDevices = new C1460d();
    private final C1475a rxBleDeviceToDeviceMapper = new C1475a();
    private final b rxScanResultToScanResultMapper = new b();
    private final k serviceFactory = new k();
    private int currentLogLevel = ViewDefaults.NUMBER_OF_LINES;

    public BleModule(Context context) {
        this.context = context;
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
        this.bluetoothManager = bluetoothManager;
        this.bluetoothAdapter = bluetoothManager.getAdapter();
    }

    public static /* synthetic */ void M(a aVar, g0 g0Var, byte[] bArr) {
        aVar.p("Notification from", bArr);
        aVar.q(bArr);
        g0Var.a(new a(aVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d1  */
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void changeAdapterState(final d4.C1386E.b r8, final java.lang.String r9, d0.h0 r10, d0.f0 r11) {
        /*
            r7 = this;
            android.bluetooth.BluetoothManager r0 = r7.bluetoothManager
            r1 = 0
            if (r0 != 0) goto L12
            e0.a r8 = new e0.a
            e0.b r9 = e0.b.BluetoothStateChangeFailed
            java.lang.String r10 = "BluetoothManager is null"
            r8.<init>(r9, r10, r1)
            r11.a(r8)
            return
        L12:
            f0.j r0 = new f0.j
            r0.<init>(r10, r11)
            d4.E r10 = new d4.E
            android.content.Context r2 = r7.context
            r10.<init>(r2)
            d0.w r2 = new d0.w
            r2.<init>()
            u4.l r10 = r10.v0(r2)
            u4.s r10 = r10.I()
            d0.x r2 = new d0.x
            r2.<init>()
            u4.s r10 = r10.k(r2)
            d0.y r2 = new d0.y
            r2.<init>()
            d0.z r3 = new d0.z
            r3.<init>()
            v4.c r10 = r10.A(r2, r3)
            r0 = 31
            r2 = 0
            d4.E$b r3 = d4.C1386E.b.f15095c     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            r4 = 1
            if (r8 != r3) goto L6d
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            if (r3 < r0) goto L64
            android.content.Context r3 = r7.context     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            boolean r5 = r3 instanceof android.app.Activity     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            if (r5 == 0) goto Lb3
            android.app.Activity r3 = (android.app.Activity) r3     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            android.content.Intent r5 = new android.content.Intent     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            java.lang.String r6 = "android.bluetooth.adapter.action.REQUEST_ENABLE"
            r5.<init>(r6)     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            r3.startActivityForResult(r5, r4)     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            r2 = r4
            goto Lb3
        L62:
            r0 = move-exception
            goto L74
        L64:
            android.bluetooth.BluetoothAdapter r3 = r7.bluetoothAdapter     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            boolean r0 = r3.enable()     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
        L6a:
            r2 = r0 ^ 1
            goto Lb3
        L6d:
            android.bluetooth.BluetoothAdapter r3 = r7.bluetoothAdapter     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            boolean r0 = r3.disable()     // Catch: java.lang.Exception -> L62 java.lang.SecurityException -> L96
            goto L6a
        L74:
            e0.a r3 = new e0.a
            e0.b r4 = e0.b.BluetoothStateChangeFailed
            java.lang.String r5 = r0.getMessage()
            if (r5 == 0) goto L83
            java.lang.String r0 = r0.getMessage()
            goto L85
        L83:
            java.lang.String r0 = "unknown error"
        L85:
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r5 = "Couldn't set bluetooth adapter state because of: %s"
            java.lang.String r0 = java.lang.String.format(r5, r0)
            r3.<init>(r4, r0, r1)
            r11.a(r3)
            goto Lb3
        L96:
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r0) goto La7
            e0.a r0 = new e0.a
            e0.b r3 = e0.b.BluetoothUnauthorized
            java.lang.String r4 = "Method requires BLUETOOTH_CONNECT permission"
            r0.<init>(r3, r4, r1)
            r11.a(r0)
            goto Lb3
        La7:
            e0.a r0 = new e0.a
            e0.b r3 = e0.b.BluetoothUnauthorized
            java.lang.String r4 = "Method requires BLUETOOTH_ADMIN permission"
            r0.<init>(r3, r4, r1)
            r11.a(r0)
        Lb3:
            if (r2 == 0) goto Ld1
            r10.dispose()
            e0.a r9 = new e0.a
            e0.b r10 = e0.b.BluetoothStateChangeFailed
            java.lang.String r8 = r8.toString()
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r0 = "Couldn't set bluetooth adapter state to %s"
            java.lang.String r8 = java.lang.String.format(r0, r8)
            r9.<init>(r10, r8, r1)
            r11.a(r9)
            goto Ld6
        Ld1:
            f0.d r8 = r7.pendingTransactions
            r8.c(r9, r10)
        Ld6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bleplx.adapter.BleModule.changeAdapterState(d4.E$b, java.lang.String, d0.h0, d0.f0):void");
    }

    private void cleanServicesAndCharacteristicsForDevice(e0 e0Var) {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        for (int i7 = 0; i7 < this.discoveredServices.size(); i7++) {
            int iKeyAt = this.discoveredServices.keyAt(i7);
            k0 k0Var = this.discoveredServices.get(iKeyAt);
            if (k0Var == null || k0Var.c().equals(e0Var.a())) {
                arrayList.add(Integer.valueOf(iKeyAt));
            }
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            int iIntValue = ((Integer) obj).intValue();
            if (this.discoveredServices.indexOfKey(iIntValue) >= 0) {
                this.discoveredServices.remove(iIntValue);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i9 = 0; i9 < this.discoveredCharacteristics.size(); i9++) {
            int iKeyAt2 = this.discoveredCharacteristics.keyAt(i9);
            a aVar = this.discoveredCharacteristics.get(iKeyAt2);
            if (aVar == null || aVar.c().equals(e0Var.a())) {
                arrayList2.add(Integer.valueOf(iKeyAt2));
            }
        }
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            int iIntValue2 = ((Integer) obj2).intValue();
            if (this.discoveredCharacteristics.indexOfKey(iIntValue2) >= 0) {
                this.discoveredCharacteristics.remove(iIntValue2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i11 = 0; i11 < this.discoveredDescriptors.size(); i11++) {
            int iKeyAt3 = this.discoveredDescriptors.keyAt(i11);
            d0 d0Var = this.discoveredDescriptors.get(iKeyAt3);
            if (d0Var == null || d0Var.c().equals(e0Var.a())) {
                arrayList3.add(Integer.valueOf(iKeyAt3));
            }
        }
        int size3 = arrayList3.size();
        while (i6 < size3) {
            Object obj3 = arrayList3.get(i6);
            i6++;
            int iIntValue3 = ((Integer) obj3).intValue();
            if (this.discoveredDescriptors.indexOfKey(iIntValue3) >= 0) {
                this.discoveredDescriptors.remove(iIntValue3);
            }
        }
    }

    private void clearActiveConnections() {
        this.pendingTransactions.a();
        this.connectingDevices.a();
        this.connectedDevices.clear();
        this.activeConnections.clear();
        this.discoveredDevices.clear();
    }

    public static /* synthetic */ boolean f(C1386E.b bVar, C1386E.b bVar2) {
        return bVar == bVar2;
    }

    private a getCharacteristicOrEmitError(String str, String str2, String str3, f0 f0Var) {
        UUID[] uuidArrB = l.b(str2, str3);
        if (uuidArrB == null) {
            f0Var.a(c.i(str2, str3));
            return null;
        }
        e0 e0Var = this.connectedDevices.get(str);
        if (e0Var == null) {
            f0Var.a(c.f(str));
            return null;
        }
        k0 k0VarE = e0Var.e(uuidArrB[0]);
        if (k0VarE == null) {
            f0Var.a(c.l(str2));
            return null;
        }
        a aVarA = k0VarE.a(uuidArrB[1]);
        if (aVarA != null) {
            return aVarA;
        }
        f0Var.a(c.c(str3));
        return null;
    }

    private InterfaceC1395N getConnectionOrEmitError(String str, f0 f0Var) {
        InterfaceC1395N interfaceC1395N = this.activeConnections.get(str);
        if (interfaceC1395N != null) {
            return interfaceC1395N;
        }
        f0Var.a(c.f(str));
        return null;
    }

    private d0 getDescriptor(String str, String str2, String str3, String str4) throws C1425a {
        UUID[] uuidArrB = l.b(str2, str3, str4);
        if (uuidArrB == null) {
            throw c.i(str2, str3, str4);
        }
        e0 e0Var = this.connectedDevices.get(str);
        if (e0Var == null) {
            throw c.f(str);
        }
        k0 k0VarE = e0Var.e(uuidArrB[0]);
        if (k0VarE == null) {
            throw c.l(str2);
        }
        a aVarA = k0VarE.a(uuidArrB[1]);
        if (aVarA == null) {
            throw c.c(str3);
        }
        d0 d0VarA = aVarA.a(uuidArrB[2]);
        if (d0VarA != null) {
            return d0VarA;
        }
        throw c.d(str4);
    }

    private e0 getDeviceById(String str) throws C1425a {
        e0 e0Var = this.connectedDevices.get(str);
        if (e0Var != null) {
            return e0Var;
        }
        throw c.f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$changeAdapterState$16(j jVar, String str) {
        jVar.a(c.a());
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$changeAdapterState$17(j jVar, String str, C1386E.b bVar) {
        jVar.b(null);
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$changeAdapterState$18(j jVar, String str, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readRSSIForDevice$3(j jVar, String str) {
        jVar.a(c.a());
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readRSSIForDevice$4(e0 e0Var, j jVar, String str, Integer num) {
        e0Var.i(num);
        jVar.b(e0Var);
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readRSSIForDevice$5(j jVar, String str, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestConnectionPriorityForDevice$0(j jVar, String str) {
        jVar.a(c.a());
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestConnectionPriorityForDevice$1(j jVar, e0 e0Var, String str) {
        jVar.b(e0Var);
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestConnectionPriorityForDevice$2(j jVar, String str, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestMTUForDevice$6(j jVar, String str) {
        jVar.a(c.a());
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestMTUForDevice$7(e0 e0Var, j jVar, String str, Integer num) {
        e0Var.h(num);
        jVar.b(e0Var);
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestMTUForDevice$8(j jVar, String str, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeConnectToDevice$22(j jVar, InterfaceC1397P interfaceC1397P, g0 g0Var) {
        jVar.a(c.a());
        onDeviceDisconnected(interfaceC1397P);
        g0Var.a(c0.DISCONNECTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeConnectToDevice$29(InterfaceC1397P interfaceC1397P, g0 g0Var, j jVar, InterfaceC1395N interfaceC1395N) {
        e0 e0VarA = this.rxBleDeviceToDeviceMapper.a(interfaceC1397P, interfaceC1395N);
        g0Var.a(c0.CONNECTED);
        cleanServicesAndCharacteristicsForDevice(e0VarA);
        this.connectedDevices.put(interfaceC1397P.c(), e0VarA);
        this.activeConnections.put(interfaceC1397P.c(), interfaceC1395N);
        jVar.b(e0VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeConnectToDevice$30(j jVar, InterfaceC1397P interfaceC1397P, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        onDeviceDisconnected(interfaceC1397P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeDiscoverAllServicesAndCharacteristicsForDevice$31(j jVar, String str) {
        jVar.a(c.a());
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeDiscoverAllServicesAndCharacteristicsForDevice$32(e0 e0Var, j jVar, String str, C1398Q c1398q) {
        ArrayList arrayList = new ArrayList();
        for (BluetoothGattService bluetoothGattService : c1398q.a()) {
            k0 k0VarA = this.serviceFactory.a(e0Var.a(), bluetoothGattService);
            this.discoveredServices.put(k0VarA.d(), k0VarA);
            arrayList.add(k0VarA);
            for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                a aVar = new a(k0VarA, bluetoothGattCharacteristic);
                this.discoveredCharacteristics.put(aVar.e(), aVar);
                Iterator<BluetoothGattDescriptor> it = bluetoothGattCharacteristic.getDescriptors().iterator();
                while (it.hasNext()) {
                    d0 d0Var = new d0(aVar, it.next());
                    this.discoveredDescriptors.put(d0Var.d(), d0Var);
                }
            }
        }
        e0Var.j(arrayList);
        jVar.b(e0Var);
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeDiscoverAllServicesAndCharacteristicsForDevice$33(j jVar, String str, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeMonitorCharacteristicForDevice$42(j jVar, String str) {
        jVar.a(c.a());
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeMonitorCharacteristicForDevice$43(String str) {
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeMonitorCharacteristicForDevice$45(j jVar, String str, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeReadCharacteristicForDevice$34(j jVar, String str) {
        jVar.a(c.a());
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeReadCharacteristicForDevice$35(a aVar, j jVar, String str, byte[] bArr) {
        aVar.p("Read from", bArr);
        aVar.q(bArr);
        jVar.b(new a(aVar));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeReadCharacteristicForDevice$36(j jVar, String str, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeReadDescriptorForDevice$10(d0 d0Var, j jVar, String str, byte[] bArr) {
        d0Var.j("Read from", bArr);
        d0Var.k(bArr);
        jVar.b(new d0(d0Var));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeReadDescriptorForDevice$11(j jVar, String str, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeReadDescriptorForDevice$9(j jVar, String str) {
        jVar.a(c.a());
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeStartDeviceScan$19(g0 g0Var, f fVar) {
        String strC = fVar.a().c();
        if (!this.discoveredDevices.containsKey(strC)) {
            this.discoveredDevices.put(strC, this.rxBleDeviceToDeviceMapper.a(fVar.a(), null));
        }
        g0Var.a(this.rxScanResultToScanResultMapper.a(fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeStartDeviceScan$20(f0 f0Var, Throwable th) {
        f0Var.a(this.errorConverter.c(th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeWriteCharacteristicForDevice$37(j jVar, String str) {
        jVar.a(c.a());
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeWriteCharacteristicForDevice$38(a aVar, j jVar, String str, byte[] bArr) {
        aVar.p("Write to", bArr);
        aVar.q(bArr);
        jVar.b(new a(aVar));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeWriteCharacteristicForDevice$39(j jVar, String str, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeWriteDescriptorForDevice$12(j jVar, String str) {
        jVar.a(c.a());
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeWriteDescriptorForDevice$13(d0 d0Var, byte[] bArr, j jVar, String str) {
        d0Var.j("Write to", bArr);
        d0Var.k(bArr);
        jVar.b(new d0(d0Var));
        this.pendingTransactions.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeWriteDescriptorForDevice$14(j jVar, String str, Throwable th) {
        jVar.a(this.errorConverter.c(th));
        this.pendingTransactions.b(str);
    }

    private String mapNativeAdapterStateToLocalBluetoothState(int i6) {
        switch (i6) {
            case 10:
                return "PoweredOff";
            case 11:
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                return "Resetting";
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                return "PoweredOn";
            default:
                return "Unknown";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String mapRxBleAdapterStateToLocalBluetoothState(C1386E.b bVar) {
        return bVar == C1386E.b.f15095c ? "PoweredOn" : bVar == C1386E.b.f15096d ? "PoweredOff" : "Resetting";
    }

    private InterfaceC2005c monitorAdapterStateChanges(Context context, final g0 g0Var) {
        if (!supportsBluetoothLowEnergy()) {
            return null;
        }
        u4.l lVarU = new C1386E(context).U(new InterfaceC2053e() { // from class: d0.i
            @Override // x4.InterfaceC2053e
            public final Object apply(Object obj) {
                return this.f14883m.mapRxBleAdapterStateToLocalBluetoothState((C1386E.b) obj);
            }
        });
        Objects.requireNonNull(g0Var);
        return lVarU.k0(new InterfaceC2052d() { // from class: d0.j
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                g0Var.a((String) obj);
            }
        });
    }

    private void onDeviceDisconnected(InterfaceC1397P interfaceC1397P) {
        this.activeConnections.remove(interfaceC1397P.c());
        e0 e0VarRemove = this.connectedDevices.remove(interfaceC1397P.c());
        if (e0VarRemove == null) {
            return;
        }
        cleanServicesAndCharacteristicsForDevice(e0VarRemove);
        this.connectingDevices.b(e0VarRemove.a());
    }

    private void safeConnectToDevice(final InterfaceC1397P interfaceC1397P, boolean z6, final int i6, i0 i0Var, Long l6, final int i7, h0 h0Var, final g0 g0Var, f0 f0Var) {
        final j jVar = new j(h0Var, f0Var);
        u4.l lVarV = interfaceC1397P.a(z6).z(new InterfaceC2052d() { // from class: d0.C
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                g0Var.a(c0.CONNECTING);
            }
        }).v(new InterfaceC2049a() { // from class: d0.D
            @Override // x4.InterfaceC2049a
            public final void run() {
                this.f14780a.lambda$safeConnectToDevice$22(jVar, interfaceC1397P, g0Var);
            }
        });
        if (i0Var == i0.ON_CONNECTED) {
            lVarV = lVarV.J(new InterfaceC2053e() { // from class: d0.E
                @Override // x4.InterfaceC2053e
                public final Object apply(Object obj) {
                    InterfaceC1395N interfaceC1395N = (InterfaceC1395N) obj;
                    return interfaceC1395N.c(new f0.i()).U(new InterfaceC2053e() { // from class: d0.B
                        @Override // x4.InterfaceC2053e
                        public final Object apply(Object obj2) {
                            return BleModule.D(interfaceC1395N, (Boolean) obj2);
                        }
                    });
                }
            });
        }
        if (i7 > 0) {
            lVarV = lVarV.J(new InterfaceC2053e() { // from class: d0.F
                @Override // x4.InterfaceC2053e
                public final Object apply(Object obj) {
                    InterfaceC1395N interfaceC1395N = (InterfaceC1395N) obj;
                    return interfaceC1395N.f(i7, 1L, TimeUnit.MILLISECONDS).d(u4.l.T(interfaceC1395N));
                }
            });
        }
        if (i6 > 0) {
            lVarV = lVarV.J(new InterfaceC2053e() { // from class: d0.G
                @Override // x4.InterfaceC2053e
                public final Object apply(Object obj) {
                    InterfaceC1395N interfaceC1395N = (InterfaceC1395N) obj;
                    return interfaceC1395N.g(i6).v(new InterfaceC2053e() { // from class: d0.X
                        @Override // x4.InterfaceC2053e
                        public final Object apply(Object obj2) {
                            return BleModule.G(interfaceC1395N, (Integer) obj2);
                        }
                    }).G();
                }
            });
        }
        if (l6 != null) {
            lVarV = lVarV.x0(u4.l.z0(l6.longValue(), TimeUnit.MILLISECONDS), new InterfaceC2053e() { // from class: d0.H
                @Override // x4.InterfaceC2053e
                public final Object apply(Object obj) {
                    return u4.l.Z();
                }
            });
        }
        this.connectingDevices.c(interfaceC1397P.c(), lVarV.l0(new InterfaceC2052d() { // from class: d0.I
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14786m.lambda$safeConnectToDevice$29(interfaceC1397P, g0Var, jVar, (InterfaceC1395N) obj);
            }
        }, new InterfaceC2052d() { // from class: d0.J
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14790m.lambda$safeConnectToDevice$30(jVar, interfaceC1397P, (Throwable) obj);
            }
        }));
    }

    private void safeDiscoverAllServicesAndCharacteristicsForDevice(final e0 e0Var, final String str, h0 h0Var, f0 f0Var) {
        InterfaceC1395N connectionOrEmitError = getConnectionOrEmitError(e0Var.a(), f0Var);
        if (connectionOrEmitError == null) {
            return;
        }
        final j jVar = new j(h0Var, f0Var);
        this.pendingTransactions.c(str, connectionOrEmitError.b().k(new InterfaceC2049a() { // from class: d0.L
            @Override // x4.InterfaceC2049a
            public final void run() {
                this.f14796a.lambda$safeDiscoverAllServicesAndCharacteristicsForDevice$31(jVar, str);
            }
        }).A(new InterfaceC2052d() { // from class: d0.V
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14826m.lambda$safeDiscoverAllServicesAndCharacteristicsForDevice$32(e0Var, jVar, str, (C1398Q) obj);
            }
        }, new InterfaceC2052d() { // from class: d0.W
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14830m.lambda$safeDiscoverAllServicesAndCharacteristicsForDevice$33(jVar, str, (Throwable) obj);
            }
        }));
    }

    private void safeMonitorCharacteristicForDevice(final a aVar, final String str, final String str2, final g0 g0Var, f0 f0Var) {
        final InterfaceC1395N connectionOrEmitError = getConnectionOrEmitError(aVar.c(), f0Var);
        if (connectionOrEmitError == null) {
            return;
        }
        final j jVar = new j(null, f0Var);
        this.pendingTransactions.c(str, u4.l.p(new Callable() { // from class: d0.Y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return BleModule.w(aVar, str2, connectionOrEmitError);
            }
        }).J(new InterfaceC2053e() { // from class: d0.Z
            @Override // x4.InterfaceC2053e
            public final Object apply(Object obj) {
                return BleModule.R((u4.l) obj);
            }
        }).B0(EnumC1982a.BUFFER).l(Q4.a.a()).c(new InterfaceC2049a() { // from class: d0.a0
            @Override // x4.InterfaceC2049a
            public final void run() {
                this.f14844a.lambda$safeMonitorCharacteristicForDevice$42(jVar, str);
            }
        }).d(new InterfaceC2049a() { // from class: d0.f
            @Override // x4.InterfaceC2049a
            public final void run() {
                this.f14876a.lambda$safeMonitorCharacteristicForDevice$43(str);
            }
        }).r(new InterfaceC2052d() { // from class: d0.g
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                BleModule.M(aVar, g0Var, (byte[]) obj);
            }
        }, new InterfaceC2052d() { // from class: d0.h
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14880m.lambda$safeMonitorCharacteristicForDevice$45(jVar, str, (Throwable) obj);
            }
        }));
    }

    private void safeReadCharacteristicForDevice(final a aVar, final String str, h0 h0Var, f0 f0Var) {
        InterfaceC1395N connectionOrEmitError = getConnectionOrEmitError(aVar.c(), f0Var);
        if (connectionOrEmitError == null) {
            return;
        }
        final j jVar = new j(h0Var, f0Var);
        this.pendingTransactions.c(str, connectionOrEmitError.d(aVar.f9868f).k(new InterfaceC2049a() { // from class: d0.n
            @Override // x4.InterfaceC2049a
            public final void run() {
                this.f14908a.lambda$safeReadCharacteristicForDevice$34(jVar, str);
            }
        }).A(new InterfaceC2052d() { // from class: d0.o
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14911m.lambda$safeReadCharacteristicForDevice$35(aVar, jVar, str, (byte[]) obj);
            }
        }, new InterfaceC2052d() { // from class: d0.q
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14920m.lambda$safeReadCharacteristicForDevice$36(jVar, str, (Throwable) obj);
            }
        }));
    }

    private void safeReadDescriptorForDevice(final d0 d0Var, final String str, h0 h0Var, f0 f0Var) {
        InterfaceC1395N connectionOrEmitError = getConnectionOrEmitError(d0Var.c(), f0Var);
        if (connectionOrEmitError == null) {
            return;
        }
        final j jVar = new j(h0Var, f0Var);
        this.pendingTransactions.c(str, connectionOrEmitError.l(d0Var.e()).k(new InterfaceC2049a() { // from class: d0.t
            @Override // x4.InterfaceC2049a
            public final void run() {
                this.f14927a.lambda$safeReadDescriptorForDevice$9(jVar, str);
            }
        }).A(new InterfaceC2052d() { // from class: d0.u
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14930m.lambda$safeReadDescriptorForDevice$10(d0Var, jVar, str, (byte[]) obj);
            }
        }, new InterfaceC2052d() { // from class: d0.v
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14934m.lambda$safeReadDescriptorForDevice$11(jVar, str, (Throwable) obj);
            }
        }));
    }

    private void safeStartDeviceScan(UUID[] uuidArr, int i6, int i7, boolean z6, final g0 g0Var, final f0 f0Var) {
        if (this.rxBleClient == null) {
            f0Var.a(new C1425a(e0.b.BluetoothManagerDestroyed, "BleManager not created when tried to start device scan", null));
            return;
        }
        g gVarA = new g.b().e(i6).c(i7).d(z6).a();
        int length = uuidArr == null ? 0 : uuidArr.length;
        n4.d[] dVarArr = new n4.d[length];
        for (int i8 = 0; i8 < length; i8++) {
            dVarArr[i8] = new d.b().j(ParcelUuid.fromString(uuidArr[i8].toString())).a();
        }
        this.scanSubscription = this.rxBleClient.c(gVarA, dVarArr).l0(new InterfaceC2052d() { // from class: d0.r
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14923m.lambda$safeStartDeviceScan$19(g0Var, (n4.f) obj);
            }
        }, new InterfaceC2052d() { // from class: d0.s
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14925m.lambda$safeStartDeviceScan$20(f0Var, (Throwable) obj);
            }
        });
    }

    private void safeWriteCharacteristicForDevice(final a aVar, byte[] bArr, final String str, h0 h0Var, f0 f0Var) {
        InterfaceC1395N connectionOrEmitError = getConnectionOrEmitError(aVar.c(), f0Var);
        if (connectionOrEmitError == null) {
            return;
        }
        final j jVar = new j(h0Var, f0Var);
        this.pendingTransactions.c(str, connectionOrEmitError.h(aVar.f9868f, bArr).k(new InterfaceC2049a() { // from class: d0.k
            @Override // x4.InterfaceC2049a
            public final void run() {
                this.f14895a.lambda$safeWriteCharacteristicForDevice$37(jVar, str);
            }
        }).A(new InterfaceC2052d() { // from class: d0.l
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14901m.lambda$safeWriteCharacteristicForDevice$38(aVar, jVar, str, (byte[]) obj);
            }
        }, new InterfaceC2052d() { // from class: d0.m
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                this.f14905m.lambda$safeWriteCharacteristicForDevice$39(jVar, str, (Throwable) obj);
            }
        }));
    }

    private void safeWriteDescriptorForDevice(final d0 d0Var, String str, final String str2, h0 h0Var, f0 f0Var) {
        BluetoothGattDescriptor bluetoothGattDescriptorE = d0Var.e();
        if (bluetoothGattDescriptorE.getUuid().equals(InterfaceC1459c.f15350a)) {
            f0Var.a(c.e(l.c(bluetoothGattDescriptorE.getUuid())));
            return;
        }
        InterfaceC1395N connectionOrEmitError = getConnectionOrEmitError(d0Var.c(), f0Var);
        if (connectionOrEmitError == null) {
            return;
        }
        try {
            final byte[] bArrA = AbstractC1457a.a(str);
            final j jVar = new j(h0Var, f0Var);
            this.pendingTransactions.c(str2, connectionOrEmitError.k(bluetoothGattDescriptorE, bArrA).f(new InterfaceC2049a() { // from class: d0.e
                @Override // x4.InterfaceC2049a
                public final void run() {
                    this.f14868a.lambda$safeWriteDescriptorForDevice$12(jVar, str2);
                }
            }).m(new InterfaceC2049a() { // from class: d0.p
                @Override // x4.InterfaceC2049a
                public final void run() {
                    this.f14915a.lambda$safeWriteDescriptorForDevice$13(d0Var, bArrA, jVar, str2);
                }
            }, new InterfaceC2052d() { // from class: d0.A
                @Override // x4.InterfaceC2052d
                public final void accept(Object obj) {
                    this.f14775m.lambda$safeWriteDescriptorForDevice$14(jVar, str2, (Throwable) obj);
                }
            }));
        } catch (Throwable unused) {
            f0Var.a(c.k(str, l.c(bluetoothGattDescriptorE.getUuid())));
        }
    }

    private boolean supportsBluetoothLowEnergy() {
        return this.context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public static /* synthetic */ o w(a aVar, String str, InterfaceC1395N interfaceC1395N) {
        EnumC1385D enumC1385D = aVar.d(InterfaceC1459c.f15350a) != null ? EnumC1385D.QUICK_SETUP : EnumC1385D.COMPAT;
        return ("notification".equals(str) && aVar.k()) ? interfaceC1395N.e(aVar.f9868f, enumC1385D) : ("indication".equals(str) && aVar.j()) ? interfaceC1395N.i(aVar.f9868f, enumC1385D) : aVar.k() ? interfaceC1395N.e(aVar.f9868f, enumC1385D) : aVar.j() ? interfaceC1395N.i(aVar.f9868f, enumC1385D) : u4.l.E(new CannotMonitorCharacteristicException(aVar));
    }

    private void writeCharacteristicWithValue(a aVar, String str, Boolean bool, String str2, h0 h0Var, f0 f0Var) {
        try {
            byte[] bArrA = AbstractC1457a.a(str);
            aVar.r(bool.booleanValue() ? 2 : 1);
            safeWriteCharacteristicForDevice(aVar, bArrA, str2, h0Var, f0Var);
        } catch (Throwable unused) {
            f0Var.a(c.j(str, l.c(aVar.h())));
        }
    }

    @Override // d0.InterfaceC1350b
    public void cancelDeviceConnection(String str, h0 h0Var, f0 f0Var) {
        AbstractC1388G abstractC1388G = this.rxBleClient;
        if (abstractC1388G == null) {
            f0Var.a(new C1425a(e0.b.BluetoothManagerDestroyed, "BleManager not created when tried to cancel device connection", null));
            return;
        }
        InterfaceC1397P interfaceC1397PB = abstractC1388G.b(str);
        if (this.connectingDevices.b(str) && interfaceC1397PB != null) {
            h0Var.a(this.rxBleDeviceToDeviceMapper.a(interfaceC1397PB, null));
        } else if (interfaceC1397PB == null) {
            f0Var.a(c.g(str));
        } else {
            f0Var.a(c.f(str));
        }
    }

    @Override // d0.InterfaceC1350b
    public void cancelTransaction(String str) {
        this.pendingTransactions.b(str);
    }

    @Override // d0.InterfaceC1350b
    public void connectToDevice(String str, b0 b0Var, h0 h0Var, g0 g0Var, f0 f0Var) {
        AbstractC1388G abstractC1388G = this.rxBleClient;
        if (abstractC1388G == null) {
            f0Var.a(new C1425a(e0.b.BluetoothManagerDestroyed, "BleManager not created when tried to connect to device", null));
            return;
        }
        InterfaceC1397P interfaceC1397PB = abstractC1388G.b(str);
        if (interfaceC1397PB == null) {
            f0Var.a(c.g(str));
        } else {
            safeConnectToDevice(interfaceC1397PB, b0Var.a().booleanValue(), b0Var.d(), b0Var.c(), b0Var.e(), b0Var.b(), h0Var, g0Var, f0Var);
        }
    }

    @Override // d0.InterfaceC1350b
    public void createClient(String str, g0 g0Var, g0 g0Var2) {
        this.rxBleClient = AbstractC1388G.a(this.context);
        this.adapterStateChangesSubscription = monitorAdapterStateChanges(this.context, g0Var);
        if (str != null) {
            g0Var2.a(null);
        }
    }

    @Override // d0.InterfaceC1350b
    public List<d0> descriptorsForCharacteristic(int i6) throws C1425a {
        a aVar = this.discoveredCharacteristics.get(i6);
        if (aVar != null) {
            return aVar.b();
        }
        throw c.c(Integer.toString(i6));
    }

    @Override // d0.InterfaceC1350b
    public List<d0> descriptorsForDevice(String str, String str2, String str3) throws C1425a {
        UUID[] uuidArrB = l.b(str2, str3);
        if (uuidArrB == null) {
            throw c.i(str2, str3);
        }
        k0 k0VarE = getDeviceById(str).e(uuidArrB[0]);
        if (k0VarE == null) {
            throw c.l(str2);
        }
        a aVarA = k0VarE.a(uuidArrB[1]);
        if (aVarA != null) {
            return aVarA.b();
        }
        throw c.c(str3);
    }

    @Override // d0.InterfaceC1350b
    public List<d0> descriptorsForService(int i6, String str) throws C1425a {
        UUID uuidA = l.a(str);
        if (uuidA == null) {
            throw c.i(str);
        }
        k0 k0Var = this.discoveredServices.get(i6);
        if (k0Var == null) {
            throw c.l(Integer.toString(i6));
        }
        a aVarA = k0Var.a(uuidA);
        if (aVarA != null) {
            return aVarA.b();
        }
        throw c.c(str);
    }

    @Override // d0.InterfaceC1350b
    public void destroyClient() {
        InterfaceC2005c interfaceC2005c = this.adapterStateChangesSubscription;
        if (interfaceC2005c != null) {
            interfaceC2005c.dispose();
            this.adapterStateChangesSubscription = null;
        }
        InterfaceC2005c interfaceC2005c2 = this.scanSubscription;
        if (interfaceC2005c2 != null && !interfaceC2005c2.e()) {
            this.scanSubscription.dispose();
            this.scanSubscription = null;
        }
        clearActiveConnections();
        this.discoveredServices.clear();
        this.discoveredCharacteristics.clear();
        this.discoveredDescriptors.clear();
        this.rxBleClient = null;
        AbstractC1461e.a();
    }

    @Override // d0.InterfaceC1350b
    public void disable(String str, h0 h0Var, f0 f0Var) {
        changeAdapterState(C1386E.b.f15096d, str, h0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void discoverAllServicesAndCharacteristicsForDevice(String str, String str2, h0 h0Var, f0 f0Var) {
        try {
            safeDiscoverAllServicesAndCharacteristicsForDevice(getDeviceById(str), str2, h0Var, f0Var);
        } catch (C1425a e6) {
            f0Var.a(e6);
        }
    }

    @Override // d0.InterfaceC1350b
    public void enable(String str, h0 h0Var, f0 f0Var) {
        changeAdapterState(C1386E.b.f15095c, str, h0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public List<a> getCharacteristicsForDevice(String str, String str2) throws C1425a {
        UUID uuidA = l.a(str2);
        if (uuidA == null) {
            throw c.i(str2);
        }
        k0 k0VarE = getDeviceById(str).e(uuidA);
        if (k0VarE != null) {
            return k0VarE.b();
        }
        throw c.l(str2);
    }

    @Override // d0.InterfaceC1350b
    public List<a> getCharacteristicsForService(int i6) throws C1425a {
        k0 k0Var = this.discoveredServices.get(i6);
        if (k0Var != null) {
            return k0Var.b();
        }
        throw c.l(Integer.toString(i6));
    }

    @Override // d0.InterfaceC1350b
    public void getConnectedDevices(String[] strArr, h0 h0Var, f0 f0Var) {
        if (this.rxBleClient == null) {
            f0Var.a(new C1425a(e0.b.BluetoothManagerDestroyed, "BleManager not created when tried to get connected devices", null));
            return;
        }
        if (strArr.length == 0) {
            h0Var.a(new e0[0]);
            return;
        }
        int length = strArr.length;
        UUID[] uuidArr = new UUID[length];
        for (int i6 = 0; i6 < strArr.length; i6++) {
            UUID uuidA = l.a(strArr[i6]);
            if (uuidA == null) {
                f0Var.a(c.i(strArr));
                return;
            }
            uuidArr[i6] = uuidA;
        }
        ArrayList arrayList = new ArrayList();
        for (e0 e0Var : this.connectedDevices.values()) {
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                if (e0Var.e(uuidArr[i7]) != null) {
                    arrayList.add(e0Var);
                    break;
                }
                i7++;
            }
        }
        h0Var.a((e0[]) arrayList.toArray(new e0[arrayList.size()]));
    }

    @Override // d0.InterfaceC1350b
    public String getCurrentState() {
        return !supportsBluetoothLowEnergy() ? "Unsupported" : this.bluetoothManager == null ? "PoweredOff" : mapNativeAdapterStateToLocalBluetoothState(this.bluetoothAdapter.getState());
    }

    @Override // d0.InterfaceC1350b
    public void getKnownDevices(String[] strArr, h0 h0Var, f0 f0Var) {
        if (this.rxBleClient == null) {
            f0Var.a(new C1425a(e0.b.BluetoothManagerDestroyed, "BleManager not created when tried to get known devices", null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (str == null) {
                f0Var.a(c.i(strArr));
                return;
            }
            e0 e0Var = this.discoveredDevices.get(str);
            if (e0Var != null) {
                arrayList.add(e0Var);
            }
        }
        h0Var.a((e0[]) arrayList.toArray(new e0[arrayList.size()]));
    }

    @Override // d0.InterfaceC1350b
    public String getLogLevel() {
        return AbstractC1463g.a(this.currentLogLevel);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // d0.InterfaceC1350b
    public List<k0> getServicesForDevice(String str) throws C1425a {
        e0 deviceById = getDeviceById(str);
        List<k0> listF = deviceById.f();
        if (listF != null) {
            return listF;
        }
        throw c.h(deviceById.a());
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        clearActiveConnections();
    }

    @Override // d0.InterfaceC1350b
    public void isDeviceConnected(String str, h0 h0Var, f0 f0Var) {
        AbstractC1388G abstractC1388G = this.rxBleClient;
        if (abstractC1388G == null) {
            f0Var.a(new C1425a(e0.b.BluetoothManagerDestroyed, "BleManager not created when tried to check if device is connected", null));
            return;
        }
        try {
            InterfaceC1397P interfaceC1397PB = abstractC1388G.b(str);
            if (interfaceC1397PB == null) {
                f0Var.a(c.g(str));
            } else {
                h0Var.a(Boolean.valueOf(interfaceC1397PB.b().equals(InterfaceC1395N.a.CONNECTED)));
            }
        } catch (Exception e6) {
            p.e(e6, "Error while checking if device is connected", new Object[0]);
            f0Var.a(this.errorConverter.c(e6));
        }
    }

    @Override // d0.InterfaceC1350b
    public void monitorCharacteristic(int i6, String str, String str2, g0 g0Var, f0 f0Var) {
        a characteristicOrEmitError = getCharacteristicOrEmitError(i6, f0Var);
        if (characteristicOrEmitError == null) {
            return;
        }
        safeMonitorCharacteristicForDevice(characteristicOrEmitError, str, str2, g0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void monitorCharacteristicForDevice(String str, String str2, String str3, String str4, String str5, g0 g0Var, f0 f0Var) {
        a characteristicOrEmitError = getCharacteristicOrEmitError(str, str2, str3, f0Var);
        if (characteristicOrEmitError == null) {
            return;
        }
        safeMonitorCharacteristicForDevice(characteristicOrEmitError, str4, str5, g0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void monitorCharacteristicForService(int i6, String str, String str2, String str3, g0 g0Var, f0 f0Var) {
        a characteristicOrEmitError = getCharacteristicOrEmitError(i6, str, f0Var);
        if (characteristicOrEmitError == null) {
            return;
        }
        safeMonitorCharacteristicForDevice(characteristicOrEmitError, str2, str3, g0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void readCharacteristic(int i6, String str, h0 h0Var, f0 f0Var) {
        a characteristicOrEmitError = getCharacteristicOrEmitError(i6, f0Var);
        if (characteristicOrEmitError == null) {
            return;
        }
        safeReadCharacteristicForDevice(characteristicOrEmitError, str, h0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void readCharacteristicForDevice(String str, String str2, String str3, String str4, h0 h0Var, f0 f0Var) {
        a characteristicOrEmitError = getCharacteristicOrEmitError(str, str2, str3, f0Var);
        if (characteristicOrEmitError == null) {
            return;
        }
        safeReadCharacteristicForDevice(characteristicOrEmitError, str4, h0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void readCharacteristicForService(int i6, String str, String str2, h0 h0Var, f0 f0Var) {
        a characteristicOrEmitError = getCharacteristicOrEmitError(i6, str, f0Var);
        if (characteristicOrEmitError == null) {
            return;
        }
        safeReadCharacteristicForDevice(characteristicOrEmitError, str2, h0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void readDescriptor(int i6, String str, h0 h0Var, f0 f0Var) {
        try {
            safeReadDescriptorForDevice(getDescriptor(i6), str, h0Var, f0Var);
        } catch (C1425a e6) {
            f0Var.a(e6);
        }
    }

    @Override // d0.InterfaceC1350b
    public void readDescriptorForCharacteristic(int i6, String str, String str2, h0 h0Var, f0 f0Var) {
        try {
            safeReadDescriptorForDevice(getDescriptor(i6, str), str2, h0Var, f0Var);
        } catch (C1425a e6) {
            f0Var.a(e6);
        }
    }

    @Override // d0.InterfaceC1350b
    public void readDescriptorForDevice(String str, String str2, String str3, String str4, String str5, h0 h0Var, f0 f0Var) {
        try {
            safeReadDescriptorForDevice(getDescriptor(str, str2, str3, str4), str5, h0Var, f0Var);
        } catch (C1425a e6) {
            f0Var.a(e6);
        }
    }

    @Override // d0.InterfaceC1350b
    public void readDescriptorForService(int i6, String str, String str2, String str3, h0 h0Var, f0 f0Var) {
        try {
            safeReadDescriptorForDevice(getDescriptor(i6, str, str2), str3, h0Var, f0Var);
        } catch (C1425a e6) {
            f0Var.a(e6);
        }
    }

    @Override // d0.InterfaceC1350b
    public void readRSSIForDevice(String str, final String str2, h0 h0Var, f0 f0Var) {
        try {
            final e0 deviceById = getDeviceById(str);
            InterfaceC1395N connectionOrEmitError = getConnectionOrEmitError(deviceById.a(), f0Var);
            if (connectionOrEmitError == null) {
                return;
            }
            final j jVar = new j(h0Var, f0Var);
            this.pendingTransactions.c(str2, connectionOrEmitError.j().k(new InterfaceC2049a() { // from class: d0.S
                @Override // x4.InterfaceC2049a
                public final void run() {
                    this.f14816a.lambda$readRSSIForDevice$3(jVar, str2);
                }
            }).A(new InterfaceC2052d() { // from class: d0.T
                @Override // x4.InterfaceC2052d
                public final void accept(Object obj) {
                    this.f14819m.lambda$readRSSIForDevice$4(deviceById, jVar, str2, (Integer) obj);
                }
            }, new InterfaceC2052d() { // from class: d0.U
                @Override // x4.InterfaceC2052d
                public final void accept(Object obj) {
                    this.f14823m.lambda$readRSSIForDevice$5(jVar, str2, (Throwable) obj);
                }
            }));
        } catch (C1425a e6) {
            f0Var.a(e6);
        }
    }

    @Override // d0.InterfaceC1350b
    public void requestConnectionPriorityForDevice(String str, int i6, final String str2, h0 h0Var, f0 f0Var) {
        try {
            final e0 deviceById = getDeviceById(str);
            InterfaceC1395N connectionOrEmitError = getConnectionOrEmitError(deviceById.a(), f0Var);
            if (connectionOrEmitError == null) {
                return;
            }
            final j jVar = new j(h0Var, f0Var);
            this.pendingTransactions.c(str2, connectionOrEmitError.f(i6, 1L, TimeUnit.MILLISECONDS).f(new InterfaceC2049a() { // from class: d0.K
                @Override // x4.InterfaceC2049a
                public final void run() {
                    this.f14793a.lambda$requestConnectionPriorityForDevice$0(jVar, str2);
                }
            }).m(new InterfaceC2049a() { // from class: d0.M
                @Override // x4.InterfaceC2049a
                public final void run() {
                    this.f14799a.lambda$requestConnectionPriorityForDevice$1(jVar, deviceById, str2);
                }
            }, new InterfaceC2052d() { // from class: d0.N
                @Override // x4.InterfaceC2052d
                public final void accept(Object obj) {
                    this.f14803m.lambda$requestConnectionPriorityForDevice$2(jVar, str2, (Throwable) obj);
                }
            }));
        } catch (C1425a e6) {
            f0Var.a(e6);
        }
    }

    @Override // d0.InterfaceC1350b
    public void requestMTUForDevice(String str, int i6, final String str2, h0 h0Var, f0 f0Var) {
        try {
            final e0 deviceById = getDeviceById(str);
            InterfaceC1395N connectionOrEmitError = getConnectionOrEmitError(deviceById.a(), f0Var);
            if (connectionOrEmitError == null) {
                return;
            }
            final j jVar = new j(h0Var, f0Var);
            this.pendingTransactions.c(str2, connectionOrEmitError.g(i6).k(new InterfaceC2049a() { // from class: d0.O
                @Override // x4.InterfaceC2049a
                public final void run() {
                    this.f14806a.lambda$requestMTUForDevice$6(jVar, str2);
                }
            }).A(new InterfaceC2052d() { // from class: d0.P
                @Override // x4.InterfaceC2052d
                public final void accept(Object obj) {
                    this.f14809m.lambda$requestMTUForDevice$7(deviceById, jVar, str2, (Integer) obj);
                }
            }, new InterfaceC2052d() { // from class: d0.Q
                @Override // x4.InterfaceC2052d
                public final void accept(Object obj) {
                    this.f14813m.lambda$requestMTUForDevice$8(jVar, str2, (Throwable) obj);
                }
            }));
        } catch (C1425a e6) {
            f0Var.a(e6);
        }
    }

    @Override // d0.InterfaceC1350b
    public void setLogLevel(String str) {
        int iB = AbstractC1463g.b(str);
        this.currentLogLevel = iB;
        p.n(iB);
    }

    @Override // d0.InterfaceC1350b
    public void startDeviceScan(String[] strArr, int i6, int i7, boolean z6, g0 g0Var, f0 f0Var) {
        UUID[] uuidArrB;
        if (strArr != null) {
            uuidArrB = l.b(strArr);
            if (uuidArrB == null) {
                f0Var.a(c.i(strArr));
                return;
            }
        } else {
            uuidArrB = null;
        }
        safeStartDeviceScan(uuidArrB, i6, i7, z6, g0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void stopDeviceScan() {
        InterfaceC2005c interfaceC2005c = this.scanSubscription;
        if (interfaceC2005c != null) {
            interfaceC2005c.dispose();
            this.scanSubscription = null;
        }
    }

    @Override // d0.InterfaceC1350b
    public void writeCharacteristic(int i6, String str, boolean z6, String str2, h0 h0Var, f0 f0Var) {
        a characteristicOrEmitError = getCharacteristicOrEmitError(i6, f0Var);
        if (characteristicOrEmitError == null) {
            return;
        }
        writeCharacteristicWithValue(characteristicOrEmitError, str, Boolean.valueOf(z6), str2, h0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void writeCharacteristicForDevice(String str, String str2, String str3, String str4, boolean z6, String str5, h0 h0Var, f0 f0Var) {
        a characteristicOrEmitError = getCharacteristicOrEmitError(str, str2, str3, f0Var);
        if (characteristicOrEmitError == null) {
            return;
        }
        writeCharacteristicWithValue(characteristicOrEmitError, str4, Boolean.valueOf(z6), str5, h0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void writeCharacteristicForService(int i6, String str, String str2, boolean z6, String str3, h0 h0Var, f0 f0Var) {
        a characteristicOrEmitError = getCharacteristicOrEmitError(i6, str, f0Var);
        if (characteristicOrEmitError == null) {
            return;
        }
        writeCharacteristicWithValue(characteristicOrEmitError, str2, Boolean.valueOf(z6), str3, h0Var, f0Var);
    }

    @Override // d0.InterfaceC1350b
    public void writeDescriptor(int i6, String str, String str2, h0 h0Var, f0 f0Var) {
        f0 f0Var2;
        try {
            f0Var2 = f0Var;
        } catch (C1425a e6) {
            e = e6;
            f0Var2 = f0Var;
        }
        try {
            safeWriteDescriptorForDevice(getDescriptor(i6), str, str2, h0Var, f0Var2);
        } catch (C1425a e7) {
            e = e7;
            f0Var2.a(e);
        }
    }

    @Override // d0.InterfaceC1350b
    public void writeDescriptorForCharacteristic(int i6, String str, String str2, String str3, h0 h0Var, f0 f0Var) {
        try {
            safeWriteDescriptorForDevice(getDescriptor(i6, str), str2, str3, h0Var, f0Var);
        } catch (C1425a e6) {
            f0Var.a(e6);
        }
    }

    @Override // d0.InterfaceC1350b
    public void writeDescriptorForDevice(String str, String str2, String str3, String str4, String str5, String str6, h0 h0Var, f0 f0Var) {
        f0 f0Var2;
        try {
            f0Var2 = f0Var;
        } catch (C1425a e6) {
            e = e6;
            f0Var2 = f0Var;
        }
        try {
            safeWriteDescriptorForDevice(getDescriptor(str, str2, str3, str4), str5, str6, h0Var, f0Var2);
        } catch (C1425a e7) {
            e = e7;
            f0Var2.a(e);
        }
    }

    @Override // d0.InterfaceC1350b
    public void writeDescriptorForService(int i6, String str, String str2, String str3, String str4, h0 h0Var, f0 f0Var) {
        f0 f0Var2;
        try {
            f0Var2 = f0Var;
        } catch (C1425a e6) {
            e = e6;
            f0Var2 = f0Var;
        }
        try {
            safeWriteDescriptorForDevice(getDescriptor(i6, str, str2), str3, str4, h0Var, f0Var2);
        } catch (C1425a e7) {
            e = e7;
            f0Var2.a(e);
        }
    }

    private a getCharacteristicOrEmitError(int i6, String str, f0 f0Var) {
        UUID uuidA = l.a(str);
        if (uuidA == null) {
            f0Var.a(c.i(str));
            return null;
        }
        k0 k0Var = this.discoveredServices.get(i6);
        if (k0Var == null) {
            f0Var.a(c.l(Integer.toString(i6)));
            return null;
        }
        a aVarA = k0Var.a(uuidA);
        if (aVarA != null) {
            return aVarA;
        }
        f0Var.a(c.c(str));
        return null;
    }

    private d0 getDescriptor(int i6, String str, String str2) throws C1425a {
        UUID[] uuidArrB = l.b(str, str2);
        if (uuidArrB != null) {
            k0 k0Var = this.discoveredServices.get(i6);
            if (k0Var != null) {
                a aVarA = k0Var.a(uuidArrB[0]);
                if (aVarA != null) {
                    d0 d0VarA = aVarA.a(uuidArrB[1]);
                    if (d0VarA != null) {
                        return d0VarA;
                    }
                    throw c.d(str2);
                }
                throw c.c(str);
            }
            throw c.l(Integer.toString(i6));
        }
        throw c.i(str, str2);
    }

    private a getCharacteristicOrEmitError(int i6, f0 f0Var) {
        a aVar = this.discoveredCharacteristics.get(i6);
        if (aVar != null) {
            return aVar;
        }
        f0Var.a(c.c(Integer.toString(i6)));
        return null;
    }

    private d0 getDescriptor(int i6, String str) throws C1425a {
        UUID uuidA = l.a(str);
        if (uuidA != null) {
            a aVar = this.discoveredCharacteristics.get(i6);
            if (aVar != null) {
                d0 d0VarA = aVar.a(uuidA);
                if (d0VarA != null) {
                    return d0VarA;
                }
                throw c.d(str);
            }
            throw c.c(Integer.toString(i6));
        }
        throw c.i(str);
    }

    public static /* synthetic */ o R(u4.l lVar) {
        return lVar;
    }

    private d0 getDescriptor(int i6) throws C1425a {
        d0 d0Var = this.discoveredDescriptors.get(i6);
        if (d0Var != null) {
            return d0Var;
        }
        throw c.d(Integer.toString(i6));
    }

    public static /* synthetic */ InterfaceC1395N D(InterfaceC1395N interfaceC1395N, Boolean bool) {
        return interfaceC1395N;
    }

    public static /* synthetic */ InterfaceC1395N G(InterfaceC1395N interfaceC1395N, Integer num) {
        return interfaceC1395N;
    }
}
