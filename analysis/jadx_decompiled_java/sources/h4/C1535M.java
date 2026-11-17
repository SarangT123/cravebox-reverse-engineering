package h4;

import d4.InterfaceC1395N;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1535M implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15567a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15568b;

    public C1535M(Z.a aVar, Z.a aVar2) {
        this.f15567a = aVar;
        this.f15568b = aVar2;
    }

    public static C1535M a(Z.a aVar, Z.a aVar2) {
        return new C1535M(aVar, aVar2);
    }

    public static C1534L c(InterfaceC1395N interfaceC1395N, int i6) {
        return new C1534L(interfaceC1395N, i6);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1534L get() {
        return c((InterfaceC1395N) this.f15567a.get(), ((Integer) this.f15568b.get()).intValue());
    }
}
