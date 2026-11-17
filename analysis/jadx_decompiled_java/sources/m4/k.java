package m4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16459a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16460b;

    public k(Z.a aVar, Z.a aVar2) {
        this.f16459a = aVar;
        this.f16460b = aVar2;
    }

    public static k a(Z.a aVar, Z.a aVar2) {
        return new k(aVar, aVar2);
    }

    public static C1707j c(n nVar, String[][] strArr) {
        return new C1707j(nVar, strArr);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1707j get() {
        return c((n) this.f16459a.get(), (String[][]) this.f16460b.get());
    }
}
