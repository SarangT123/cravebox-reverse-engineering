package f4;

import j4.y;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15382a;

    public g(Z.a aVar) {
        this.f15382a = aVar;
    }

    public static g a(Z.a aVar) {
        return new g(aVar);
    }

    public static y c(u4.r rVar) {
        return (y) Y.e.d(AbstractC1471b.e(rVar));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y get() {
        return c((u4.r) this.f15382a.get());
    }
}
