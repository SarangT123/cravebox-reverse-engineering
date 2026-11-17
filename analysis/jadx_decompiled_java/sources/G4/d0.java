package G4;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d0 extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final u4.o f1631n;

    /* renamed from: o, reason: collision with root package name */
    final int f1632o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends O4.a {

        /* renamed from: n, reason: collision with root package name */
        final b f1633n;

        /* renamed from: o, reason: collision with root package name */
        boolean f1634o;

        a(b bVar) {
            this.f1633n = bVar;
        }

        @Override // u4.q
        public void b() {
            if (this.f1634o) {
                return;
            }
            this.f1634o = true;
            this.f1633n.f();
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1634o) {
                return;
            }
            this.f1633n.h();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1634o) {
                P4.a.q(th);
            } else {
                this.f1634o = true;
                this.f1633n.g(th);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends AtomicInteger implements u4.q, InterfaceC2005c, Runnable {

        /* renamed from: w, reason: collision with root package name */
        static final Object f1635w = new Object();

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1636m;

        /* renamed from: n, reason: collision with root package name */
        final int f1637n;

        /* renamed from: o, reason: collision with root package name */
        final a f1638o = new a(this);

        /* renamed from: p, reason: collision with root package name */
        final AtomicReference f1639p = new AtomicReference();

        /* renamed from: q, reason: collision with root package name */
        final AtomicInteger f1640q = new AtomicInteger(1);

        /* renamed from: r, reason: collision with root package name */
        final I4.a f1641r = new I4.a();

        /* renamed from: s, reason: collision with root package name */
        final M4.b f1642s = new M4.b();

        /* renamed from: t, reason: collision with root package name */
        final AtomicBoolean f1643t = new AtomicBoolean();

        /* renamed from: u, reason: collision with root package name */
        volatile boolean f1644u;

        /* renamed from: v, reason: collision with root package name */
        R4.e f1645v;

        b(u4.q qVar, int i6) {
            this.f1636m = qVar;
            this.f1637n = i6;
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            u4.q qVar = this.f1636m;
            I4.a aVar = this.f1641r;
            M4.b bVar = this.f1642s;
            int iAddAndGet = 1;
            while (this.f1640q.get() != 0) {
                R4.e eVar = this.f1645v;
                boolean z6 = this.f1644u;
                if (z6 && bVar.get() != null) {
                    aVar.clear();
                    Throwable thB = bVar.b();
                    if (eVar != null) {
                        this.f1645v = null;
                        eVar.onError(thB);
                    }
                    qVar.onError(thB);
                    return;
                }
                Object objPoll = aVar.poll();
                boolean z7 = objPoll == null;
                if (z6 && z7) {
                    Throwable thB2 = bVar.b();
                    if (thB2 == null) {
                        if (eVar != null) {
                            this.f1645v = null;
                            eVar.b();
                        }
                        qVar.b();
                        return;
                    }
                    if (eVar != null) {
                        this.f1645v = null;
                        eVar.onError(thB2);
                    }
                    qVar.onError(thB2);
                    return;
                }
                if (z7) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != f1635w) {
                    eVar.d(objPoll);
                } else {
                    if (eVar != null) {
                        this.f1645v = null;
                        eVar.b();
                    }
                    if (!this.f1643t.get()) {
                        R4.e eVarH0 = R4.e.H0(this.f1637n, this);
                        this.f1645v = eVarH0;
                        this.f1640q.getAndIncrement();
                        qVar.d(eVarH0);
                    }
                }
            }
            aVar.clear();
            this.f1645v = null;
        }

        @Override // u4.q
        public void b() {
            this.f1638o.dispose();
            this.f1644u = true;
            a();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.p(this.f1639p, interfaceC2005c)) {
                h();
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1641r.offer(obj);
            a();
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f1643t.compareAndSet(false, true)) {
                this.f1638o.dispose();
                if (this.f1640q.decrementAndGet() == 0) {
                    EnumC2134c.i(this.f1639p);
                }
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1643t.get();
        }

        void f() {
            EnumC2134c.i(this.f1639p);
            this.f1644u = true;
            a();
        }

        void g(Throwable th) {
            EnumC2134c.i(this.f1639p);
            if (!this.f1642s.a(th)) {
                P4.a.q(th);
            } else {
                this.f1644u = true;
                a();
            }
        }

        void h() {
            this.f1641r.offer(f1635w);
            a();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1638o.dispose();
            if (!this.f1642s.a(th)) {
                P4.a.q(th);
            } else {
                this.f1644u = true;
                a();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1640q.decrementAndGet() == 0) {
                EnumC2134c.i(this.f1639p);
            }
        }
    }

    public d0(u4.o oVar, u4.o oVar2, int i6) {
        super(oVar);
        this.f1631n = oVar2;
        this.f1632o = i6;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        b bVar = new b(qVar, this.f1632o);
        qVar.c(bVar);
        this.f1631n.a(bVar.f1638o);
        this.f1579m.a(bVar);
    }
}
