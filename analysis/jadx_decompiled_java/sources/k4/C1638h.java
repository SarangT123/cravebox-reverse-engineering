package k4;

import m4.C1696H;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1638h implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16107a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16108b;

    public C1638h(Z.a aVar, Z.a aVar2) {
        this.f16107a = aVar;
        this.f16108b = aVar2;
    }

    public static C1638h a(Z.a aVar, Z.a aVar2) {
        return new C1638h(aVar, aVar2);
    }

    public static C1637g c(C1696H c1696h, k kVar) {
        return new C1637g(c1696h, kVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1637g get() {
        return c((C1696H) this.f16107a.get(), (k) this.f16108b.get());
    }
}
