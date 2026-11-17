package k4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k4.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1628B implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16065a;

    public C1628B(Z.a aVar) {
        this.f16065a = aVar;
    }

    public static C1628B a(Z.a aVar) {
        return new C1628B(aVar);
    }

    public static C1627A c(u4.r rVar) {
        return new C1627A(rVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1627A get() {
        return c((u4.r) this.f16065a.get());
    }
}
