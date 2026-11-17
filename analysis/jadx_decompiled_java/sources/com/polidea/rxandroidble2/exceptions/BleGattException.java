package com.polidea.rxandroidble2.exceptions;

import android.bluetooth.BluetoothGatt;
import e4.C1452a;
import i4.AbstractC1587b;
import o4.AbstractC1747a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class BleGattException extends BleException {

    /* renamed from: m, reason: collision with root package name */
    private final BluetoothGatt f14201m;

    /* renamed from: n, reason: collision with root package name */
    private final int f14202n;

    /* renamed from: o, reason: collision with root package name */
    private final C1452a f14203o;

    public BleGattException(BluetoothGatt bluetoothGatt, int i6, C1452a c1452a) {
        super(a(bluetoothGatt, i6, c1452a));
        this.f14201m = bluetoothGatt;
        this.f14202n = i6;
        this.f14203o = c1452a;
    }

    private static String a(BluetoothGatt bluetoothGatt, int i6, C1452a c1452a) {
        if (i6 == -1) {
            return String.format("GATT exception from MAC address %s, with type %s", d(bluetoothGatt), c1452a);
        }
        return String.format("GATT exception from %s, status %d (%s), type %s. (Look up status 0x%02x here %s)", AbstractC1587b.c(bluetoothGatt), Integer.valueOf(i6), AbstractC1747a.a(i6), c1452a, Integer.valueOf(i6), "https://cs.android.com/android/platform/superproject/+/master:packages/modules/Bluetooth/system/stack/include/gatt_api.h");
    }

    private static String d(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
            return null;
        }
        return bluetoothGatt.getDevice().getAddress();
    }

    public C1452a b() {
        return this.f14203o;
    }

    public String c() {
        return d(this.f14201m);
    }

    public int e() {
        return this.f14202n;
    }

    public BleGattException(BluetoothGatt bluetoothGatt, C1452a c1452a) {
        this(bluetoothGatt, -1, c1452a);
    }
}
