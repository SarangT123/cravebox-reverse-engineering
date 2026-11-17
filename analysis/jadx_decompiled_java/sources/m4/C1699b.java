package m4;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1699b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f16441a;

    public C1699b(Context context) {
        this.f16441a = context;
    }

    private BluetoothGatt b(BluetoothGattCallback bluetoothGattCallback, BluetoothDevice bluetoothDevice, boolean z6) {
        f4.p.q("Connecting without reflection", new Object[0]);
        return bluetoothDevice.connectGatt(this.f16441a, z6, bluetoothGattCallback, 2);
    }

    public BluetoothGatt a(BluetoothDevice bluetoothDevice, boolean z6, BluetoothGattCallback bluetoothGattCallback) {
        if (bluetoothDevice == null) {
            return null;
        }
        return b(bluetoothGattCallback, bluetoothDevice, z6);
    }
}
