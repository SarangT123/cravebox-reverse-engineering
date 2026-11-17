package G4;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import u4.InterfaceC1984c;
import u4.InterfaceC1985d;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class F extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC1985d f1420n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicInteger implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1421m;

        /* renamed from: n, reason: collision with root package name */
        final AtomicReference f1422n = new AtomicReference();

        /* renamed from: o, reason: collision with root package name */
        final C0031a f1423o = new C0031a(this);

        /* renamed from: p, reason: collision with root package name */
        final M4.b f1424p = new M4.b();

        /* renamed from: q, reason: collision with root package name */
        volatile boolean f1425q;

        /* renamed from: r, reason: collision with root package name */
        volatile boolean f1426r;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: G4.F$a$a, reason: collision with other inner class name */
        static final class C0031a extends AtomicReference implements InterfaceC1984c {

            /* renamed from: m, reason: collision with root package name */
            final a f1427m;

            C0031a(a aVar) {
                this.f1427m = aVar;
            }

            @Override // u4.InterfaceC1984c
            public void b() {
                this.f1427m.a();
            }

            @Override // u4.InterfaceC1984c
            public void c(InterfaceC2005c interfaceC2005c) {
                EnumC2134c.p(this, interfaceC2005c);
            }

            @Override // u4.InterfaceC1984c
            public void onError(Throwable th) {
                this.f1427m.f(th);
            }
        }

        a(u4.q qVar) {
            this.f1421m = qVar;
        }

        void a() {
            this.f1426r = true;
            if (this.f1425q) {
                M4.g.b(this.f1421m, this, this.f1424p);
            }
        }

        @Override // u4.q
        public void b() {
            this.f1425q = true;
            if (this.f1426r) {
                M4.g.b(this.f1421m, this, this.f1424p);
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this.f1422n, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            M4.g.f(this.f1421m, obj, this, this.f1424p);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this.f1422n);
            EnumC2134c.i(this.f1423o);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) this.f1422n.get());
        }

        void f(Throwable th) {
            EnumC2134c.i(this.f1422n);
            M4.g.d(this.f1421m, th, this, this.f1424p);
        }

        @Override // u4.q
        public void onError(Throwable th) {
            EnumC2134c.i(this.f1423o);
            M4.g.d(this.f1421m, th, this, this.f1424p);
        }
    }

    public F(u4.l lVar, InterfaceC1985d interfaceC1985d) {
        super(lVar);
        this.f1420n = interfaceC1985d;
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        a aVar = new a(qVar);
        qVar.c(aVar);
        this.f1579m.a(aVar);
        this.f1420n.a(aVar.f1423o);
    }
}
