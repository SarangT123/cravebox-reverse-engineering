package h4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import d4.InterfaceC1383B;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1539Q {

    /* renamed from: a, reason: collision with root package name */
    private BluetoothGattCallback f15575a;

    C1539Q() {
    }

    void a(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        BluetoothGattCallback bluetoothGattCallback = this.f15575a;
        if (bluetoothGattCallback != null) {
            bluetoothGattCallback.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
        }
    }

    void b(BluetoothGatt bluetoothGatt, int i6, int i7) {
        BluetoothGattCallback bluetoothGattCallback = this.f15575a;
        if (bluetoothGattCallback != null) {
            bluetoothGattCallback.onConnectionStateChange(bluetoothGatt, i6, i7);
        }
    }

    void c(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i6) {
        BluetoothGattCallback bluetoothGattCallback = this.f15575a;
        if (bluetoothGattCallback != null) {
            bluetoothGattCallback.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i6);
        }
    }

    void d(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i6) {
        BluetoothGattCallback bluetoothGattCallback = this.f15575a;
        if (bluetoothGattCallback != null) {
            bluetoothGattCallback.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i6);
        }
    }

    void e(BluetoothGatt bluetoothGatt, int i6, int i7) {
        BluetoothGattCallback bluetoothGattCallback = this.f15575a;
        if (bluetoothGattCallback != null) {
            bluetoothGattCallback.onMtuChanged(bluetoothGatt, i6, i7);
        }
    }

    void g(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
        BluetoothGattCallback bluetoothGattCallback = this.f15575a;
        if (bluetoothGattCallback != null) {
            bluetoothGattCallback.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i6);
        }
    }

    void h(BluetoothGatt bluetoothGatt, int i6, int i7) {
        BluetoothGattCallback bluetoothGattCallback = this.f15575a;
        if (bluetoothGattCallback != null) {
            bluetoothGattCallback.onReadRemoteRssi(bluetoothGatt, i6, i7);
        }
    }

    void i(BluetoothGatt bluetoothGatt, int i6) {
        BluetoothGattCallback bluetoothGattCallback = this.f15575a;
        if (bluetoothGattCallback != null) {
            bluetoothGattCallback.onReliableWriteCompleted(bluetoothGatt, i6);
        }
    }

    void j(BluetoothGatt bluetoothGatt, int i6) {
        BluetoothGattCallback bluetoothGattCallback = this.f15575a;
        if (bluetoothGattCallback != null) {
            bluetoothGattCallback.onServicesDiscovered(bluetoothGatt, i6);
        }
    }

    void k(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
        BluetoothGattCallback bluetoothGattCallback = this.f15575a;
        if (bluetoothGattCallback != null) {
            bluetoothGattCallback.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i6);
        }
    }

    void l(BluetoothGattCallback bluetoothGattCallback) {
        this.f15575a = bluetoothGattCallback;
    }

    void m(InterfaceC1383B interfaceC1383B) {
    }

    void f(BluetoothGatt bluetoothGatt, int i6, int i7, int i8, int i9) {
    }
}
