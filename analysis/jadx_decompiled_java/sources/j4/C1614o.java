package j4;

import android.bluetooth.BluetoothGatt;
import e4.C1452a;
import h4.j0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1614o extends f4.r {
    C1614o(j0 j0Var, BluetoothGatt bluetoothGatt, y yVar) {
        super(bluetoothGatt, j0Var, C1452a.f15344k, yVar);
    }

    @Override // f4.r
    protected u4.s m(j0 j0Var) {
        return j0Var.i().I();
    }

    @Override // f4.r
    protected boolean n(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.readRemoteRssi();
    }

    @Override // f4.r
    public String toString() {
        return "ReadRssiOperation{" + super.toString() + '}';
    }
}
