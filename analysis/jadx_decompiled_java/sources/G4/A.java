package G4;

import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class A extends AbstractC0317a {
    public A(u4.o oVar) {
        super(oVar);
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar));
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1406m;

        /* renamed from: n, reason: collision with root package name */
        InterfaceC2005c f1407n;

        a(u4.q qVar) {
            this.f1406m = qVar;
        }

        @Override // u4.q
        public void b() {
            this.f1406m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            this.f1407n = interfaceC2005c;
            this.f1406m.c(this);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1407n.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1407n.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1406m.onError(th);
        }

        @Override // u4.q
        public void d(Object obj) {
        }
    }
}
