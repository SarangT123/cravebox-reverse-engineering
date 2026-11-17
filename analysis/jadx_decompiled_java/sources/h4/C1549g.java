package h4;

import android.bluetooth.BluetoothGatt;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1549g implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15621a;

    public C1549g(Z.a aVar) {
        this.f15621a = aVar;
    }

    public static C1549g a(Z.a aVar) {
        return new C1549g(aVar);
    }

    public static BluetoothGatt c(C1543a c1543a) {
        return (BluetoothGatt) Y.e.d(AbstractC1546d.c(c1543a));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BluetoothGatt get() {
        return c((C1543a) this.f15621a.get());
    }
}
