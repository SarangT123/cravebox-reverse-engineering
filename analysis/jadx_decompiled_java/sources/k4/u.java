package k4;

import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class u implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16121a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16122b;

    public u(Z.a aVar, Z.a aVar2) {
        this.f16121a = aVar;
        this.f16122b = aVar2;
    }

    public static u a(Z.a aVar, Z.a aVar2) {
        return new u(aVar, aVar2);
    }

    public static t c(C1694F c1694f, m4.w wVar) {
        return new t(c1694f, wVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((C1694F) this.f16121a.get(), (m4.w) this.f16122b.get());
    }
}
