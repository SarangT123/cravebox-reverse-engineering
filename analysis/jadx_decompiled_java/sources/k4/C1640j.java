package k4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1640j implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16110a;

    public C1640j(Z.a aVar) {
        this.f16110a = aVar;
    }

    public static C1640j a(Z.a aVar) {
        return new C1640j(aVar);
    }

    public static C1639i c(f4.n nVar) {
        return new C1639i(nVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1639i get() {
        return c((f4.n) this.f16110a.get());
    }
}
