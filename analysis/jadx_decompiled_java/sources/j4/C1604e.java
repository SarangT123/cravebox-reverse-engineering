package j4;

import android.bluetooth.BluetoothGatt;
import e4.C1452a;
import h4.j0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1604e extends f4.r {

    /* renamed from: q, reason: collision with root package name */
    private final int f15908q;

    /* renamed from: r, reason: collision with root package name */
    private final y f15909r;

    C1604e(j0 j0Var, BluetoothGatt bluetoothGatt, y yVar, int i6, y yVar2) {
        super(bluetoothGatt, j0Var, C1452a.f15346m, yVar);
        this.f15908q = i6;
        this.f15909r = yVar2;
    }

    private static String p(int i6) {
        return i6 != 0 ? i6 != 2 ? "CONNECTION_PRIORITY_HIGH" : "CONNECTION_PRIORITY_LOW_POWER" : "CONNECTION_PRIORITY_BALANCED";
    }

    @Override // f4.r
    protected u4.s m(j0 j0Var) {
        y yVar = this.f15909r;
        return u4.s.F(yVar.f15976a, yVar.f15977b, yVar.f15978c);
    }

    @Override // f4.r
    protected boolean n(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.requestConnectionPriority(this.f15908q);
    }

    @Override // f4.r
    public String toString() {
        return "ConnectionPriorityChangeOperation{" + super.toString() + ", connectionPriority=" + p(this.f15908q) + ", successTimeout=" + this.f15909r + '}';
    }
}
