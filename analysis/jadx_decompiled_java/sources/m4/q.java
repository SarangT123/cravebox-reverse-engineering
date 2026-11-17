package m4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class q implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16470a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16471b;

    public q(Z.a aVar, Z.a aVar2) {
        this.f16470a = aVar;
        this.f16471b = aVar2;
    }

    public static q a(Z.a aVar, Z.a aVar2) {
        return new q(aVar, aVar2);
    }

    public static p c(n nVar, String[][] strArr) {
        return new p(nVar, strArr);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((n) this.f16470a.get(), (String[][]) this.f16471b.get());
    }
}
