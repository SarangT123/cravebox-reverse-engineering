package G1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class s implements E1.i {

    /* renamed from: a, reason: collision with root package name */
    private final p f1364a;

    /* renamed from: b, reason: collision with root package name */
    private final String f1365b;

    /* renamed from: c, reason: collision with root package name */
    private final E1.c f1366c;

    /* renamed from: d, reason: collision with root package name */
    private final E1.h f1367d;

    /* renamed from: e, reason: collision with root package name */
    private final t f1368e;

    s(p pVar, String str, E1.c cVar, E1.h hVar, t tVar) {
        this.f1364a = pVar;
        this.f1365b = str;
        this.f1366c = cVar;
        this.f1367d = hVar;
        this.f1368e = tVar;
    }

    @Override // E1.i
    public void a(E1.d dVar, E1.k kVar) {
        this.f1368e.a(o.a().e(this.f1364a).c(dVar).f(this.f1365b).d(this.f1367d).b(this.f1366c).a(), kVar);
    }

    @Override // E1.i
    public void b(E1.d dVar) {
        a(dVar, new E1.k() { // from class: G1.r
            @Override // E1.k
            public final void a(Exception exc) {
                s.c(exc);
            }
        });
    }

    p d() {
        return this.f1364a;
    }

    public static /* synthetic */ void c(Exception exc) {
    }
}
