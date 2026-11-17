package G4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u4.r;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0324h extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final long f1655n;

    /* renamed from: o, reason: collision with root package name */
    final TimeUnit f1656o;

    /* renamed from: p, reason: collision with root package name */
    final u4.r f1657p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.h$a */
    static final class a extends AtomicReference implements Runnable, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final Object f1658m;

        /* renamed from: n, reason: collision with root package name */
        final long f1659n;

        /* renamed from: o, reason: collision with root package name */
        final b f1660o;

        /* renamed from: p, reason: collision with root package name */
        final AtomicBoolean f1661p = new AtomicBoolean();

        a(Object obj, long j6, b bVar) {
            this.f1658m = obj;
            this.f1659n = j6;
            this.f1660o = bVar;
        }

        public void a(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.m(this, interfaceC2005c);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get() == EnumC2134c.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1661p.compareAndSet(false, true)) {
                this.f1660o.a(this.f1659n, this.f1658m, this);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.h$b */
    static final class b implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1662m;

        /* renamed from: n, reason: collision with root package name */
        final long f1663n;

        /* renamed from: o, reason: collision with root package name */
        final TimeUnit f1664o;

        /* renamed from: p, reason: collision with root package name */
        final r.c f1665p;

        /* renamed from: q, reason: collision with root package name */
        InterfaceC2005c f1666q;

        /* renamed from: r, reason: collision with root package name */
        InterfaceC2005c f1667r;

        /* renamed from: s, reason: collision with root package name */
        volatile long f1668s;

        /* renamed from: t, reason: collision with root package name */
        boolean f1669t;

        b(u4.q qVar, long j6, TimeUnit timeUnit, r.c cVar) {
            this.f1662m = qVar;
            this.f1663n = j6;
            this.f1664o = timeUnit;
            this.f1665p = cVar;
        }

        void a(long j6, Object obj, a aVar) {
            if (j6 == this.f1668s) {
                this.f1662m.d(obj);
                aVar.dispose();
            }
        }

        @Override // u4.q
        public void b() {
            if (this.f1669t) {
                return;
            }
            this.f1669t = true;
            InterfaceC2005c interfaceC2005c = this.f1667r;
            if (interfaceC2005c != null) {
                interfaceC2005c.dispose();
            }
            a aVar = (a) interfaceC2005c;
            if (aVar != null) {
                aVar.run();
            }
            this.f1662m.b();
            this.f1665p.dispose();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1666q, interfaceC2005c)) {
                this.f1666q = interfaceC2005c;
                this.f1662m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1669t) {
                return;
            }
            long j6 = this.f1668s + 1;
            this.f1668s = j6;
            InterfaceC2005c interfaceC2005c = this.f1667r;
            if (interfaceC2005c != null) {
                interfaceC2005c.dispose();
            }
            a aVar = new a(obj, j6, this);
            this.f1667r = aVar;
            aVar.a(this.f1665p.c(aVar, this.f1663n, this.f1664o));
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1666q.dispose();
            this.f1665p.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1665p.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1669t) {
                P4.a.q(th);
                return;
            }
            InterfaceC2005c interfaceC2005c = this.f1667r;
            if (interfaceC2005c != null) {
                interfaceC2005c.dispose();
            }
            this.f1669t = true;
            this.f1662m.onError(th);
            this.f1665p.dispose();
        }
    }

    public C0324h(u4.o oVar, long j6, TimeUnit timeUnit, u4.r rVar) {
        super(oVar);
        this.f1655n = j6;
        this.f1656o = timeUnit;
        this.f1657p = rVar;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new b(new O4.c(qVar), this.f1655n, this.f1656o, this.f1657p.a()));
    }
}
