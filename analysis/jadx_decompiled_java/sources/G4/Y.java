package G4;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Y extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final u4.o f1562n;

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2053e f1563o;

    /* renamed from: p, reason: collision with root package name */
    final u4.o f1564p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final d f1565m;

        /* renamed from: n, reason: collision with root package name */
        final long f1566n;

        a(long j6, d dVar) {
            this.f1566n = j6;
            this.f1565m = dVar;
        }

        @Override // u4.q
        public void b() {
            Object obj = get();
            EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
            if (obj != enumC2134c) {
                lazySet(enumC2134c);
                this.f1565m.a(this.f1566n);
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            InterfaceC2005c interfaceC2005c = (InterfaceC2005c) get();
            EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
            if (interfaceC2005c != enumC2134c) {
                interfaceC2005c.dispose();
                lazySet(enumC2134c);
                this.f1565m.a(this.f1566n);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.q
        public void onError(Throwable th) {
            Object obj = get();
            EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
            if (obj == enumC2134c) {
                P4.a.q(th);
            } else {
                lazySet(enumC2134c);
                this.f1565m.f(this.f1566n, th);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends AtomicReference implements u4.q, InterfaceC2005c, d {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1567m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1568n;

        /* renamed from: o, reason: collision with root package name */
        final y4.g f1569o = new y4.g();

        /* renamed from: p, reason: collision with root package name */
        final AtomicLong f1570p = new AtomicLong();

        /* renamed from: q, reason: collision with root package name */
        final AtomicReference f1571q = new AtomicReference();

        /* renamed from: r, reason: collision with root package name */
        u4.o f1572r;

        b(u4.q qVar, InterfaceC2053e interfaceC2053e, u4.o oVar) {
            this.f1567m = qVar;
            this.f1568n = interfaceC2053e;
            this.f1572r = oVar;
        }

        @Override // G4.a0
        public void a(long j6) {
            if (this.f1570p.compareAndSet(j6, Long.MAX_VALUE)) {
                EnumC2134c.i(this.f1571q);
                u4.o oVar = this.f1572r;
                this.f1572r = null;
                oVar.a(new Z(this.f1567m, this));
            }
        }

        @Override // u4.q
        public void b() {
            if (this.f1570p.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f1569o.dispose();
                this.f1567m.b();
                this.f1569o.dispose();
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this.f1571q, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            long j6 = this.f1570p.get();
            if (j6 != Long.MAX_VALUE) {
                long j7 = 1 + j6;
                if (this.f1570p.compareAndSet(j6, j7)) {
                    InterfaceC2005c interfaceC2005c = (InterfaceC2005c) this.f1569o.get();
                    if (interfaceC2005c != null) {
                        interfaceC2005c.dispose();
                    }
                    this.f1567m.d(obj);
                    try {
                        u4.o oVar = (u4.o) AbstractC2161b.e(this.f1568n.apply(obj), "The itemTimeoutIndicator returned a null ObservableSource.");
                        a aVar = new a(j7, this);
                        if (this.f1569o.a(aVar)) {
                            oVar.a(aVar);
                        }
                    } catch (Throwable th) {
                        AbstractC2033a.a(th);
                        ((InterfaceC2005c) this.f1571q.get()).dispose();
                        this.f1570p.getAndSet(Long.MAX_VALUE);
                        this.f1567m.onError(th);
                    }
                }
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this.f1571q);
            EnumC2134c.i(this);
            this.f1569o.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // G4.Y.d
        public void f(long j6, Throwable th) {
            if (!this.f1570p.compareAndSet(j6, Long.MAX_VALUE)) {
                P4.a.q(th);
            } else {
                EnumC2134c.i(this);
                this.f1567m.onError(th);
            }
        }

        void g(u4.o oVar) {
            if (oVar != null) {
                a aVar = new a(0L, this);
                if (this.f1569o.a(aVar)) {
                    oVar.a(aVar);
                }
            }
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1570p.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                P4.a.q(th);
                return;
            }
            this.f1569o.dispose();
            this.f1567m.onError(th);
            this.f1569o.dispose();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends AtomicLong implements u4.q, InterfaceC2005c, d {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1573m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1574n;

        /* renamed from: o, reason: collision with root package name */
        final y4.g f1575o = new y4.g();

        /* renamed from: p, reason: collision with root package name */
        final AtomicReference f1576p = new AtomicReference();

        c(u4.q qVar, InterfaceC2053e interfaceC2053e) {
            this.f1573m = qVar;
            this.f1574n = interfaceC2053e;
        }

        @Override // G4.a0
        public void a(long j6) {
            if (compareAndSet(j6, Long.MAX_VALUE)) {
                EnumC2134c.i(this.f1576p);
                this.f1573m.onError(new TimeoutException());
            }
        }

        @Override // u4.q
        public void b() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f1575o.dispose();
                this.f1573m.b();
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this.f1576p, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            long j6 = get();
            if (j6 != Long.MAX_VALUE) {
                long j7 = 1 + j6;
                if (compareAndSet(j6, j7)) {
                    InterfaceC2005c interfaceC2005c = (InterfaceC2005c) this.f1575o.get();
                    if (interfaceC2005c != null) {
                        interfaceC2005c.dispose();
                    }
                    this.f1573m.d(obj);
                    try {
                        u4.o oVar = (u4.o) AbstractC2161b.e(this.f1574n.apply(obj), "The itemTimeoutIndicator returned a null ObservableSource.");
                        a aVar = new a(j7, this);
                        if (this.f1575o.a(aVar)) {
                            oVar.a(aVar);
                        }
                    } catch (Throwable th) {
                        AbstractC2033a.a(th);
                        ((InterfaceC2005c) this.f1576p.get()).dispose();
                        getAndSet(Long.MAX_VALUE);
                        this.f1573m.onError(th);
                    }
                }
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this.f1576p);
            this.f1575o.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) this.f1576p.get());
        }

        @Override // G4.Y.d
        public void f(long j6, Throwable th) {
            if (!compareAndSet(j6, Long.MAX_VALUE)) {
                P4.a.q(th);
            } else {
                EnumC2134c.i(this.f1576p);
                this.f1573m.onError(th);
            }
        }

        void g(u4.o oVar) {
            if (oVar != null) {
                a aVar = new a(0L, this);
                if (this.f1575o.a(aVar)) {
                    oVar.a(aVar);
                }
            }
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                P4.a.q(th);
            } else {
                this.f1575o.dispose();
                this.f1573m.onError(th);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface d extends a0 {
        void f(long j6, Throwable th);
    }

    public Y(u4.l lVar, u4.o oVar, InterfaceC2053e interfaceC2053e, u4.o oVar2) {
        super(lVar);
        this.f1562n = oVar;
        this.f1563o = interfaceC2053e;
        this.f1564p = oVar2;
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        if (this.f1564p == null) {
            c cVar = new c(qVar, this.f1563o);
            qVar.c(cVar);
            cVar.g(this.f1562n);
            this.f1579m.a(cVar);
            return;
        }
        b bVar = new b(qVar, this.f1563o, this.f1564p);
        qVar.c(bVar);
        bVar.g(this.f1562n);
        this.f1579m.a(bVar);
    }
}
