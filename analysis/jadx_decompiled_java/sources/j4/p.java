package j4;

import android.bluetooth.BluetoothGatt;
import h4.j0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15952a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15953b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15954c;

    public p(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        this.f15952a = aVar;
        this.f15953b = aVar2;
        this.f15954c = aVar3;
    }

    public static p a(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return new p(aVar, aVar2, aVar3);
    }

    public static C1614o c(j0 j0Var, BluetoothGatt bluetoothGatt, y yVar) {
        return new C1614o(j0Var, bluetoothGatt, yVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1614o get() {
        return c((j0) this.f15952a.get(), (BluetoothGatt) this.f15953b.get(), (y) this.f15954c.get());
    }
}
