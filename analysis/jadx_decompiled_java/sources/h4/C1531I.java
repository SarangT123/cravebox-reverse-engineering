package h4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1531I implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15554a;

    public C1531I(Z.a aVar) {
        this.f15554a = aVar;
    }

    public static C1531I a(Z.a aVar) {
        return new C1531I(aVar);
    }

    public static C1530H c(C1527E c1527e) {
        return new C1530H(c1527e);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1530H get() {
        return c((C1527E) this.f15554a.get());
    }
}
