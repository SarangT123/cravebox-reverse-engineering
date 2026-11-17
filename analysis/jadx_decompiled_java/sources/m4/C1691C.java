package m4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1691C implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16426a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16427b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f16428c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f16429d;

    public C1691C(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        this.f16426a = aVar;
        this.f16427b = aVar2;
        this.f16428c = aVar3;
        this.f16429d = aVar4;
    }

    public static C1691C a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        return new C1691C(aVar, aVar2, aVar3, aVar4);
    }

    public static C1690B c(l lVar, p pVar, boolean z6, boolean z7) {
        return new C1690B(lVar, pVar, z6, z7);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1690B get() {
        return c((l) this.f16426a.get(), (p) this.f16427b.get(), ((Boolean) this.f16428c.get()).booleanValue(), ((Boolean) this.f16429d.get()).booleanValue());
    }
}
