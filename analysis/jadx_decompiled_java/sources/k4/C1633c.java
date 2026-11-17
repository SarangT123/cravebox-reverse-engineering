package k4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1633c implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16094a;

    public C1633c(Z.a aVar) {
        this.f16094a = aVar;
    }

    public static C1633c a(Z.a aVar) {
        return new C1633c(aVar);
    }

    public static C1632b c(int i6) {
        return new C1632b(i6);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1632b get() {
        return c(((Integer) this.f16094a.get()).intValue());
    }
}
