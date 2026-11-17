package f4;

import g4.C1487b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class o implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15403a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15404b;

    public o(Z.a aVar, Z.a aVar2) {
        this.f15403a = aVar;
        this.f15404b = aVar2;
    }

    public static o a(Z.a aVar, Z.a aVar2) {
        return new o(aVar, aVar2);
    }

    public static n c(C1487b c1487b, Z.a aVar) {
        return new n(c1487b, aVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((C1487b) this.f15403a.get(), this.f15404b);
    }
}
