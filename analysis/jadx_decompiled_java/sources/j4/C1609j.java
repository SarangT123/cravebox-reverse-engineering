package j4;

import android.bluetooth.BluetoothGatt;
import e4.C1452a;
import h4.j0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1609j extends f4.r {

    /* renamed from: q, reason: collision with root package name */
    private final int f15937q;

    C1609j(j0 j0Var, BluetoothGatt bluetoothGatt, y yVar, int i6) {
        super(bluetoothGatt, j0Var, C1452a.f15345l, yVar);
        this.f15937q = i6;
    }

    @Override // f4.r
    protected u4.s m(j0 j0Var) {
        return j0Var.h().I();
    }

    @Override // f4.r
    protected boolean n(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.requestMtu(this.f15937q);
    }

    @Override // f4.r
    public String toString() {
        return "MtuRequestOperation{" + super.toString() + ", mtu=" + this.f15937q + '}';
    }
}
