package com.polidea.rxandroidble2.exceptions;

import android.bluetooth.BluetoothGattCharacteristic;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class BleCannotSetCharacteristicNotificationException extends BleException {

    /* renamed from: m, reason: collision with root package name */
    private final BluetoothGattCharacteristic f14192m;

    /* renamed from: n, reason: collision with root package name */
    private final int f14193n;

    public BleCannotSetCharacteristicNotificationException(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6, Throwable th) {
        super(a(bluetoothGattCharacteristic, i6), th);
        this.f14192m = bluetoothGattCharacteristic;
        this.f14193n = i6;
    }

    private static String a(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
        return c(i6) + " (code " + i6 + ") with characteristic UUID " + bluetoothGattCharacteristic.getUuid();
    }

    private static String c(int i6) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? "Unknown error" : "Cannot write client characteristic config descriptor" : "Cannot find client characteristic config descriptor" : "Cannot set local notification";
    }

    public BluetoothGattCharacteristic b() {
        return this.f14192m;
    }
}
