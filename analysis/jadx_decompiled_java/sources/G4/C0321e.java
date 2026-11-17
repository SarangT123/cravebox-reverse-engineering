package G4;

import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0321e extends AbstractC0317a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.e$a */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1646m;

        /* renamed from: n, reason: collision with root package name */
        InterfaceC2005c f1647n;

        /* renamed from: o, reason: collision with root package name */
        long f1648o;

        a(u4.q qVar) {
            this.f1646m = qVar;
        }

        @Override // u4.q
        public void b() {
            this.f1646m.d(Long.valueOf(this.f1648o));
            this.f1646m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1647n, interfaceC2005c)) {
                this.f1647n = interfaceC2005c;
                this.f1646m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1648o++;
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1647n.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1647n.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1646m.onError(th);
        }
    }

    public C0321e(u4.o oVar) {
        super(oVar);
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar));
    }
}
