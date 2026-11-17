package com.polidea.rxandroidble2.exceptions;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattDescriptor;
import e4.C1452a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class BleGattDescriptorException extends BleGattException {

    /* renamed from: p, reason: collision with root package name */
    public final BluetoothGattDescriptor f14200p;

    public BleGattDescriptorException(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i6, C1452a c1452a) {
        super(bluetoothGatt, i6, c1452a);
        this.f14200p = bluetoothGattDescriptor;
    }
}
