package G4;

import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Q extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final long f1513n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1514m;

        /* renamed from: n, reason: collision with root package name */
        long f1515n;

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f1516o;

        a(u4.q qVar, long j6) {
            this.f1514m = qVar;
            this.f1515n = j6;
        }

        @Override // u4.q
        public void b() {
            this.f1514m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1516o, interfaceC2005c)) {
                this.f1516o = interfaceC2005c;
                this.f1514m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            long j6 = this.f1515n;
            if (j6 != 0) {
                this.f1515n = j6 - 1;
            } else {
                this.f1514m.d(obj);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1516o.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1516o.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1514m.onError(th);
        }
    }

    public Q(u4.o oVar, long j6) {
        super(oVar);
        this.f1513n = j6;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1513n));
    }
}
