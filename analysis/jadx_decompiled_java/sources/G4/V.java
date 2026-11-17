package G4;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class V extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final u4.o f1546n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicInteger implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1547m;

        /* renamed from: n, reason: collision with root package name */
        final AtomicReference f1548n = new AtomicReference();

        /* renamed from: o, reason: collision with root package name */
        final C0033a f1549o = new C0033a();

        /* renamed from: p, reason: collision with root package name */
        final M4.b f1550p = new M4.b();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: G4.V$a$a, reason: collision with other inner class name */
        final class C0033a extends AtomicReference implements u4.q {
            C0033a() {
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
                EnumC2134c.i(this);
                a.this.a();
            }

            @Override // u4.q
            public void onError(Throwable th) {
                a.this.f(th);
            }
        }

        a(u4.q qVar) {
            this.f1547m = qVar;
        }

        void a() {
            EnumC2134c.i(this.f1548n);
            M4.g.b(this.f1547m, this, this.f1550p);
        }

        @Override // u4.q
        public void b() {
            EnumC2134c.i(this.f1549o);
            M4.g.b(this.f1547m, this, this.f1550p);
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this.f1548n, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            M4.g.f(this.f1547m, obj, this, this.f1550p);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this.f1548n);
            EnumC2134c.i(this.f1549o);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) this.f1548n.get());
        }

        void f(Throwable th) {
            EnumC2134c.i(this.f1548n);
            M4.g.d(this.f1547m, th, this, this.f1550p);
        }

        @Override // u4.q
        public void onError(Throwable th) {
            EnumC2134c.i(this.f1549o);
            M4.g.d(this.f1547m, th, this, this.f1550p);
        }
    }

    public V(u4.o oVar, u4.o oVar2) {
        super(oVar);
        this.f1546n = oVar2;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        a aVar = new a(qVar);
        qVar.c(aVar);
        this.f1546n.a(aVar.f1549o);
        this.f1579m.a(aVar);
    }
}
