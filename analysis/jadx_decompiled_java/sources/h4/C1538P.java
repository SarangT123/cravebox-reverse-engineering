package h4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1538P implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15573a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15574b;

    public C1538P(Z.a aVar, Z.a aVar2) {
        this.f15573a = aVar;
        this.f15574b = aVar2;
    }

    public static C1538P a(Z.a aVar, Z.a aVar2) {
        return new C1538P(aVar, aVar2);
    }

    public static C1537O c(j0 j0Var, int i6) {
        return new C1537O(j0Var, i6);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1537O get() {
        return c((j0) this.f15573a.get(), ((Integer) this.f15574b.get()).intValue());
    }
}
