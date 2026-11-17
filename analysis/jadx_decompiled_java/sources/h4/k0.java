package h4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k0 implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15678a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15679b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15680c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f15681d;

    public k0(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        this.f15678a = aVar;
        this.f15679b = aVar2;
        this.f15680c = aVar3;
        this.f15681d = aVar4;
    }

    public static k0 a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        return new k0(aVar, aVar2, aVar3, aVar4);
    }

    public static j0 c(u4.r rVar, C1543a c1543a, Object obj, Object obj2) {
        return new j0(rVar, c1543a, (C1567y) obj, (C1539Q) obj2);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j0 get() {
        return c((u4.r) this.f15678a.get(), (C1543a) this.f15679b.get(), this.f15680c.get(), this.f15681d.get());
    }
}
