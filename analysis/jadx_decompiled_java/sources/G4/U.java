package G4;

import v4.InterfaceC2005c;
import y4.EnumC2134c;
import y4.EnumC2135d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class U extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final long f1541n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1542m;

        /* renamed from: n, reason: collision with root package name */
        boolean f1543n;

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f1544o;

        /* renamed from: p, reason: collision with root package name */
        long f1545p;

        a(u4.q qVar, long j6) {
            this.f1542m = qVar;
            this.f1545p = j6;
        }

        @Override // u4.q
        public void b() {
            if (this.f1543n) {
                return;
            }
            this.f1543n = true;
            this.f1544o.dispose();
            this.f1542m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1544o, interfaceC2005c)) {
                this.f1544o = interfaceC2005c;
                if (this.f1545p != 0) {
                    this.f1542m.c(this);
                    return;
                }
                this.f1543n = true;
                interfaceC2005c.dispose();
                EnumC2135d.i(this.f1542m);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1543n) {
                return;
            }
            long j6 = this.f1545p;
            long j7 = j6 - 1;
            this.f1545p = j7;
            if (j6 > 0) {
                boolean z6 = j7 == 0;
                this.f1542m.d(obj);
                if (z6) {
                    b();
                }
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1544o.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1544o.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1543n) {
                P4.a.q(th);
                return;
            }
            this.f1543n = true;
            this.f1544o.dispose();
            this.f1542m.onError(th);
        }
    }

    public U(u4.o oVar, long j6) {
        super(oVar);
        this.f1541n = j6;
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1541n));
    }
}
