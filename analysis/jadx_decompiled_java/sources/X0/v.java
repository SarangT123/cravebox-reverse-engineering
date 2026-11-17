package X0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class v {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements z {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f5404a;

        a(t tVar) {
            this.f5404a = tVar;
        }

        @Override // X0.z
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(k0.d dVar) {
            this.f5404a.a(dVar);
        }

        @Override // X0.z
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(k0.d dVar) {
            this.f5404a.f(dVar);
        }

        @Override // X0.z
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(k0.d dVar) {
            this.f5404a.m(dVar);
        }
    }

    public static u a(x xVar, t tVar) {
        tVar.c(xVar);
        return new u(xVar, new a(tVar));
    }
}
