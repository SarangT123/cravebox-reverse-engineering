package G4;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import y4.EnumC2135d;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class M extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1469n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicInteger implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1470m;

        /* renamed from: p, reason: collision with root package name */
        final R4.d f1473p;

        /* renamed from: s, reason: collision with root package name */
        final u4.o f1476s;

        /* renamed from: t, reason: collision with root package name */
        volatile boolean f1477t;

        /* renamed from: n, reason: collision with root package name */
        final AtomicInteger f1471n = new AtomicInteger();

        /* renamed from: o, reason: collision with root package name */
        final M4.b f1472o = new M4.b();

        /* renamed from: q, reason: collision with root package name */
        final C0032a f1474q = new C0032a();

        /* renamed from: r, reason: collision with root package name */
        final AtomicReference f1475r = new AtomicReference();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: G4.M$a$a, reason: collision with other inner class name */
        final class C0032a extends AtomicReference implements u4.q {
            C0032a() {
            }

            @Override // u4.q
            public void b() {
                a.this.a();
            }

            @Override // u4.q
            public void c(InterfaceC2005c interfaceC2005c) {
                EnumC2134c.p(this, interfaceC2005c);
            }

            @Override // u4.q
            public void d(Object obj) {
                a.this.g();
            }

            @Override // u4.q
            public void onError(Throwable th) {
                a.this.f(th);
            }
        }

        a(u4.q qVar, R4.d dVar, u4.o oVar) {
            this.f1470m = qVar;
            this.f1473p = dVar;
            this.f1476s = oVar;
        }

        void a() {
            EnumC2134c.i(this.f1475r);
            M4.g.b(this.f1470m, this, this.f1472o);
        }

        @Override // u4.q
        public void b() {
            EnumC2134c.m(this.f1475r, null);
            this.f1477t = false;
            this.f1473p.d(0);
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this.f1475r, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            M4.g.f(this.f1470m, obj, this, this.f1472o);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this.f1475r);
            EnumC2134c.i(this.f1474q);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) this.f1475r.get());
        }

        void f(Throwable th) {
            EnumC2134c.i(this.f1475r);
            M4.g.d(this.f1470m, th, this, this.f1472o);
        }

        void g() {
            h();
        }

        void h() {
            if (this.f1471n.getAndIncrement() == 0) {
                while (!e()) {
                    if (!this.f1477t) {
                        this.f1477t = true;
                        this.f1476s.a(this);
                    }
                    if (this.f1471n.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // u4.q
        public void onError(Throwable th) {
            EnumC2134c.i(this.f1474q);
            M4.g.d(this.f1470m, th, this, this.f1472o);
        }
    }

    public M(u4.o oVar, InterfaceC2053e interfaceC2053e) {
        super(oVar);
        this.f1469n = interfaceC2053e;
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        R4.d dVarG0 = R4.b.I0().G0();
        try {
            u4.o oVar = (u4.o) AbstractC2161b.e(this.f1469n.apply(dVarG0), "The handler returned a null ObservableSource");
            a aVar = new a(qVar, dVarG0, this.f1579m);
            qVar.c(aVar);
            oVar.a(aVar.f1474q);
            aVar.h();
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            EnumC2135d.n(th, qVar);
        }
    }
}
