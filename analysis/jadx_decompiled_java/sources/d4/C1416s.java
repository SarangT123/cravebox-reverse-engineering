package d4;

import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1416s implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15178a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15179b;

    public C1416s(Z.a aVar, Z.a aVar2) {
        this.f15178a = aVar;
        this.f15179b = aVar2;
    }

    public static C1416s a(Z.a aVar, Z.a aVar2) {
        return new C1416s(aVar, aVar2);
    }

    public static u4.l c(int i6, m4.u uVar) {
        return (u4.l) Y.e.d(InterfaceC1399a.c.r(i6, uVar));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u4.l get() {
        return c(((Integer) this.f15178a.get()).intValue(), (m4.u) this.f15179b.get());
    }
}
