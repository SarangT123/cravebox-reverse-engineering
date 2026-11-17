package h4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1552j implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15653a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15654b;

    public C1552j(Z.a aVar, Z.a aVar2) {
        this.f15653a = aVar;
        this.f15654b = aVar2;
    }

    public static C1552j a(Z.a aVar, Z.a aVar2) {
        return new C1552j(aVar, aVar2);
    }

    public static j4.y c(u4.r rVar, d4.S s6) {
        return (j4.y) Y.e.d(AbstractC1546d.f(rVar, s6));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j4.y get() {
        return c((u4.r) this.f15653a.get(), (d4.S) this.f15654b.get());
    }
}
