package j4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import e4.C1452a;
import h4.j0;
import i4.AbstractC1587b;
import m4.AbstractC1703f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1600a extends f4.r {

    /* renamed from: q, reason: collision with root package name */
    private final BluetoothGattCharacteristic f15891q;

    C1600a(j0 j0Var, BluetoothGatt bluetoothGatt, y yVar, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super(bluetoothGatt, j0Var, C1452a.f15337d, yVar);
        this.f15891q = bluetoothGattCharacteristic;
    }

    @Override // f4.r
    protected u4.s m(j0 j0Var) {
        return j0Var.c().G(AbstractC1703f.a(this.f15891q.getUuid())).I().v(AbstractC1703f.c());
    }

    @Override // f4.r
    protected boolean n(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.readCharacteristic(this.f15891q);
    }

    @Override // f4.r
    public String toString() {
        return "CharacteristicReadOperation{" + super.toString() + ", characteristic=" + AbstractC1587b.t(this.f15891q, false) + '}';
    }
}
