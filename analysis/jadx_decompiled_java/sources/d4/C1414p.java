package d4;

import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1414p implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15173a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15174b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15175c;

    public C1414p(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        this.f15173a = aVar;
        this.f15174b = aVar2;
        this.f15175c = aVar3;
    }

    public static C1414p a(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return new C1414p(aVar, aVar2, aVar3);
    }

    public static k4.k c(int i6, Z.a aVar, Z.a aVar2) {
        return (k4.k) Y.e.d(InterfaceC1399a.c.o(i6, aVar, aVar2));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k4.k get() {
        return c(((Integer) this.f15173a.get()).intValue(), this.f15174b, this.f15175c);
    }
}
