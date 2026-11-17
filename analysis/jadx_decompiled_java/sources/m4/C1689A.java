package m4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1689A implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16417a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16418b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f16419c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f16420d;

    /* renamed from: e, reason: collision with root package name */
    private final Z.a f16421e;

    public C1689A(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5) {
        this.f16417a = aVar;
        this.f16418b = aVar2;
        this.f16419c = aVar3;
        this.f16420d = aVar4;
        this.f16421e = aVar5;
    }

    public static C1689A a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5) {
        return new C1689A(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static z c(l lVar, p pVar, int i6, int i7, boolean z6) {
        return new z(lVar, pVar, i6, i7, z6);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z get() {
        return c((l) this.f16417a.get(), (p) this.f16418b.get(), ((Integer) this.f16419c.get()).intValue(), ((Integer) this.f16420d.get()).intValue(), ((Boolean) this.f16421e.get()).booleanValue());
    }
}
