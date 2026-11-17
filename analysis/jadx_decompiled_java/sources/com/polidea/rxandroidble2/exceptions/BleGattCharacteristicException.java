package com.polidea.rxandroidble2.exceptions;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import e4.C1452a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class BleGattCharacteristicException extends BleGattException {

    /* renamed from: p, reason: collision with root package name */
    public final BluetoothGattCharacteristic f14199p;

    public BleGattCharacteristicException(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6, C1452a c1452a) {
        super(bluetoothGatt, i6, c1452a);
        this.f14199p = bluetoothGattCharacteristic;
    }
}
