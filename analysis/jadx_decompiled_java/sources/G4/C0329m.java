package G4;

import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0329m extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2049a f1699n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.m$a */
    static final class a extends B4.b implements u4.q {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1700m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2049a f1701n;

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f1702o;

        /* renamed from: p, reason: collision with root package name */
        A4.c f1703p;

        /* renamed from: q, reason: collision with root package name */
        boolean f1704q;

        a(u4.q qVar, InterfaceC2049a interfaceC2049a) {
            this.f1700m = qVar;
            this.f1701n = interfaceC2049a;
        }

        @Override // u4.q
        public void b() {
            this.f1700m.b();
            f();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1702o, interfaceC2005c)) {
                this.f1702o = interfaceC2005c;
                if (interfaceC2005c instanceof A4.c) {
                    this.f1703p = (A4.c) interfaceC2005c;
                }
                this.f1700m.c(this);
            }
        }

        @Override // A4.h
        public void clear() {
            this.f1703p.clear();
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1700m.d(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1702o.dispose();
            f();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1702o.e();
        }

        void f() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f1701n.run();
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    P4.a.q(th);
                }
            }
        }

        @Override // A4.h
        public boolean isEmpty() {
            return this.f1703p.isEmpty();
        }

        @Override // A4.d
        public int j(int i6) {
            A4.c cVar = this.f1703p;
            if (cVar == null || (i6 & 4) != 0) {
                return 0;
            }
            int iJ = cVar.j(i6);
            if (iJ != 0) {
                this.f1704q = iJ == 1;
            }
            return iJ;
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1700m.onError(th);
            f();
        }

        @Override // A4.h
        public Object poll() {
            Object objPoll = this.f1703p.poll();
            if (objPoll == null && this.f1704q) {
                f();
            }
            return objPoll;
        }
    }

    public C0329m(u4.o oVar, InterfaceC2049a interfaceC2049a) {
        super(oVar);
        this.f1699n = interfaceC2049a;
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1699n));
    }
}
