package m4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class t {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends O4.b {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ u4.t f16486n;

        a(u4.t tVar) {
            this.f16486n = tVar;
        }

        @Override // u4.u
        public void a(Object obj) {
            this.f16486n.a(obj);
        }

        @Override // u4.u
        public void onError(Throwable th) {
            this.f16486n.c(th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends O4.b {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ u4.m f16487n;

        b(u4.m mVar) {
            this.f16487n = mVar;
        }

        @Override // u4.u
        public void a(Object obj) {
            this.f16487n.d(obj);
            this.f16487n.b();
        }

        @Override // u4.u
        public void onError(Throwable th) {
            this.f16487n.c(th);
        }
    }

    public static O4.b a(u4.m mVar) {
        return new b(mVar);
    }

    public static O4.b b(u4.t tVar) {
        return new a(tVar);
    }
}
