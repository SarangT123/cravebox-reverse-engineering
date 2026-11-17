package G4;

import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0333q extends u4.i implements A4.b {

    /* renamed from: m, reason: collision with root package name */
    final u4.o f1728m;

    /* renamed from: n, reason: collision with root package name */
    final long f1729n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.q$a */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.j f1730m;

        /* renamed from: n, reason: collision with root package name */
        final long f1731n;

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f1732o;

        /* renamed from: p, reason: collision with root package name */
        long f1733p;

        /* renamed from: q, reason: collision with root package name */
        boolean f1734q;

        a(u4.j jVar, long j6) {
            this.f1730m = jVar;
            this.f1731n = j6;
        }

        @Override // u4.q
        public void b() {
            if (this.f1734q) {
                return;
            }
            this.f1734q = true;
            this.f1730m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1732o, interfaceC2005c)) {
                this.f1732o = interfaceC2005c;
                this.f1730m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1734q) {
                return;
            }
            long j6 = this.f1733p;
            if (j6 != this.f1731n) {
                this.f1733p = j6 + 1;
                return;
            }
            this.f1734q = true;
            this.f1732o.dispose();
            this.f1730m.a(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1732o.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1732o.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1734q) {
                P4.a.q(th);
            } else {
                this.f1734q = true;
                this.f1730m.onError(th);
            }
        }
    }

    public C0333q(u4.o oVar, long j6) {
        this.f1728m = oVar;
        this.f1729n = j6;
    }

    @Override // A4.b
    public u4.l b() {
        return P4.a.n(new C0332p(this.f1728m, this.f1729n, null, false));
    }

    @Override // u4.i
    public void f(u4.j jVar) {
        this.f1728m.a(new a(jVar, this.f1729n));
    }
}
