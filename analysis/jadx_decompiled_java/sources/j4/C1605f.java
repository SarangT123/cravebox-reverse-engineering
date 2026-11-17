package j4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattDescriptor;
import e4.C1452a;
import h4.j0;
import i4.AbstractC1587b;
import m4.AbstractC1703f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1605f extends f4.r {

    /* renamed from: q, reason: collision with root package name */
    private final BluetoothGattDescriptor f15910q;

    C1605f(j0 j0Var, BluetoothGatt bluetoothGatt, y yVar, BluetoothGattDescriptor bluetoothGattDescriptor) {
        super(bluetoothGatt, j0Var, C1452a.f15341h, yVar);
        this.f15910q = bluetoothGattDescriptor;
    }

    @Override // f4.r
    protected u4.s m(j0 j0Var) {
        return j0Var.f().G(AbstractC1703f.b(this.f15910q)).I();
    }

    @Override // f4.r
    protected boolean n(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.readDescriptor(this.f15910q);
    }

    @Override // f4.r
    public String toString() {
        return "DescriptorReadOperation{" + super.toString() + ", descriptor=" + AbstractC1587b.u(this.f15910q, false) + '}';
    }
}
