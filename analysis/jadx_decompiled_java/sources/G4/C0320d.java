package G4;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0320d extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1602n;

    /* renamed from: o, reason: collision with root package name */
    final int f1603o;

    /* renamed from: p, reason: collision with root package name */
    final M4.e f1604p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.d$a */
    static final class a extends AtomicInteger implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1605m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1606n;

        /* renamed from: o, reason: collision with root package name */
        final int f1607o;

        /* renamed from: p, reason: collision with root package name */
        final M4.b f1608p = new M4.b();

        /* renamed from: q, reason: collision with root package name */
        final C0036a f1609q;

        /* renamed from: r, reason: collision with root package name */
        final boolean f1610r;

        /* renamed from: s, reason: collision with root package name */
        A4.h f1611s;

        /* renamed from: t, reason: collision with root package name */
        InterfaceC2005c f1612t;

        /* renamed from: u, reason: collision with root package name */
        volatile boolean f1613u;

        /* renamed from: v, reason: collision with root package name */
        volatile boolean f1614v;

        /* renamed from: w, reason: collision with root package name */
        volatile boolean f1615w;

        /* renamed from: x, reason: collision with root package name */
        int f1616x;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: G4.d$a$a, reason: collision with other inner class name */
        static final class C0036a extends AtomicReference implements u4.q {

            /* renamed from: m, reason: collision with root package name */
            final u4.q f1617m;

            /* renamed from: n, reason: collision with root package name */
            final a f1618n;

            C0036a(u4.q qVar, a aVar) {
                this.f1617m = qVar;
                this.f1618n = aVar;
            }

            void a() {
                EnumC2134c.i(this);
            }

            @Override // u4.q
            public void b() {
                a aVar = this.f1618n;
                aVar.f1613u = false;
                aVar.a();
            }

            @Override // u4.q
            public void c(InterfaceC2005c interfaceC2005c) {
                EnumC2134c.m(this, interfaceC2005c);
            }

            @Override // u4.q
            public void d(Object obj) {
                this.f1617m.d(obj);
            }

            @Override // u4.q
            public void onError(Throwable th) {
                a aVar = this.f1618n;
                if (!aVar.f1608p.a(th)) {
                    P4.a.q(th);
                    return;
                }
                if (!aVar.f1610r) {
                    aVar.f1612t.dispose();
                }
                aVar.f1613u = false;
                aVar.a();
            }
        }

        a(u4.q qVar, InterfaceC2053e interfaceC2053e, int i6, boolean z6) {
            this.f1605m = qVar;
            this.f1606n = interfaceC2053e;
            this.f1607o = i6;
            this.f1610r = z6;
            this.f1609q = new C0036a(qVar, this);
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            u4.q qVar = this.f1605m;
            A4.h hVar = this.f1611s;
            M4.b bVar = this.f1608p;
            while (true) {
                if (!this.f1613u) {
                    if (this.f1615w) {
                        hVar.clear();
                        return;
                    }
                    if (!this.f1610r && ((Throwable) bVar.get()) != null) {
                        hVar.clear();
                        this.f1615w = true;
                        qVar.onError(bVar.b());
                        return;
                    }
                    boolean z6 = this.f1614v;
                    try {
                        Object objPoll = hVar.poll();
                        boolean z7 = objPoll == null;
                        if (z6 && z7) {
                            this.f1615w = true;
                            Throwable thB = bVar.b();
                            if (thB != null) {
                                qVar.onError(thB);
                                return;
                            } else {
                                qVar.b();
                                return;
                            }
                        }
                        if (!z7) {
                            try {
                                u4.o oVar = (u4.o) AbstractC2161b.e(this.f1606n.apply(objPoll), "The mapper returned a null ObservableSource");
                                if (oVar instanceof Callable) {
                                    try {
                                        Object objCall = ((Callable) oVar).call();
                                        if (objCall != null && !this.f1615w) {
                                            qVar.d(objCall);
                                        }
                                    } catch (Throwable th) {
                                        AbstractC2033a.a(th);
                                        bVar.a(th);
                                    }
                                } else {
                                    this.f1613u = true;
                                    oVar.a(this.f1609q);
                                }
                            } catch (Throwable th2) {
                                AbstractC2033a.a(th2);
                                this.f1615w = true;
                                this.f1612t.dispose();
                                hVar.clear();
                                bVar.a(th2);
                                qVar.onError(bVar.b());
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        AbstractC2033a.a(th3);
                        this.f1615w = true;
                        this.f1612t.dispose();
                        bVar.a(th3);
                        qVar.onError(bVar.b());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // u4.q
        public void b() {
            this.f1614v = true;
            a();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1612t, interfaceC2005c)) {
                this.f1612t = interfaceC2005c;
                if (interfaceC2005c instanceof A4.c) {
                    A4.c cVar = (A4.c) interfaceC2005c;
                    int iJ = cVar.j(3);
                    if (iJ == 1) {
                        this.f1616x = iJ;
                        this.f1611s = cVar;
                        this.f1614v = true;
                        this.f1605m.c(this);
                        a();
                        return;
                    }
                    if (iJ == 2) {
                        this.f1616x = iJ;
                        this.f1611s = cVar;
                        this.f1605m.c(this);
                        return;
                    }
                }
                this.f1611s = new I4.c(this.f1607o);
                this.f1605m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1616x == 0) {
                this.f1611s.offer(obj);
            }
            a();
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1615w = true;
            this.f1612t.dispose();
            this.f1609q.a();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1615w;
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (!this.f1608p.a(th)) {
                P4.a.q(th);
            } else {
                this.f1614v = true;
                a();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.d$b */
    static final class b extends AtomicInteger implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1619m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1620n;

        /* renamed from: o, reason: collision with root package name */
        final a f1621o;

        /* renamed from: p, reason: collision with root package name */
        final int f1622p;

        /* renamed from: q, reason: collision with root package name */
        A4.h f1623q;

        /* renamed from: r, reason: collision with root package name */
        InterfaceC2005c f1624r;

        /* renamed from: s, reason: collision with root package name */
        volatile boolean f1625s;

        /* renamed from: t, reason: collision with root package name */
        volatile boolean f1626t;

        /* renamed from: u, reason: collision with root package name */
        volatile boolean f1627u;

        /* renamed from: v, reason: collision with root package name */
        int f1628v;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: G4.d$b$a */
        static final class a extends AtomicReference implements u4.q {

            /* renamed from: m, reason: collision with root package name */
            final u4.q f1629m;

            /* renamed from: n, reason: collision with root package name */
            final b f1630n;

            a(u4.q qVar, b bVar) {
                this.f1629m = qVar;
                this.f1630n = bVar;
            }

            void a() {
                EnumC2134c.i(this);
            }

            @Override // u4.q
            public void b() {
                this.f1630n.f();
            }

            @Override // u4.q
            public void c(InterfaceC2005c interfaceC2005c) {
                EnumC2134c.m(this, interfaceC2005c);
            }

            @Override // u4.q
            public void d(Object obj) {
                this.f1629m.d(obj);
            }

            @Override // u4.q
            public void onError(Throwable th) {
                this.f1630n.dispose();
                this.f1629m.onError(th);
            }
        }

        b(u4.q qVar, InterfaceC2053e interfaceC2053e, int i6) {
            this.f1619m = qVar;
            this.f1620n = interfaceC2053e;
            this.f1622p = i6;
            this.f1621o = new a(qVar, this);
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.f1626t) {
                if (!this.f1625s) {
                    boolean z6 = this.f1627u;
                    try {
                        Object objPoll = this.f1623q.poll();
                        boolean z7 = objPoll == null;
                        if (z6 && z7) {
                            this.f1626t = true;
                            this.f1619m.b();
                            return;
                        } else if (!z7) {
                            try {
                                u4.o oVar = (u4.o) AbstractC2161b.e(this.f1620n.apply(objPoll), "The mapper returned a null ObservableSource");
                                this.f1625s = true;
                                oVar.a(this.f1621o);
                            } catch (Throwable th) {
                                AbstractC2033a.a(th);
                                dispose();
                                this.f1623q.clear();
                                this.f1619m.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        AbstractC2033a.a(th2);
                        dispose();
                        this.f1623q.clear();
                        this.f1619m.onError(th2);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f1623q.clear();
        }

        @Override // u4.q
        public void b() {
            if (this.f1627u) {
                return;
            }
            this.f1627u = true;
            a();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1624r, interfaceC2005c)) {
                this.f1624r = interfaceC2005c;
                if (interfaceC2005c instanceof A4.c) {
                    A4.c cVar = (A4.c) interfaceC2005c;
                    int iJ = cVar.j(3);
                    if (iJ == 1) {
                        this.f1628v = iJ;
                        this.f1623q = cVar;
                        this.f1627u = true;
                        this.f1619m.c(this);
                        a();
                        return;
                    }
                    if (iJ == 2) {
                        this.f1628v = iJ;
                        this.f1623q = cVar;
                        this.f1619m.c(this);
                        return;
                    }
                }
                this.f1623q = new I4.c(this.f1622p);
                this.f1619m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1627u) {
                return;
            }
            if (this.f1628v == 0) {
                this.f1623q.offer(obj);
            }
            a();
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1626t = true;
            this.f1621o.a();
            this.f1624r.dispose();
            if (getAndIncrement() == 0) {
                this.f1623q.clear();
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1626t;
        }

        void f() {
            this.f1625s = false;
            a();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1627u) {
                P4.a.q(th);
                return;
            }
            this.f1627u = true;
            dispose();
            this.f1619m.onError(th);
        }
    }

    public C0320d(u4.o oVar, InterfaceC2053e interfaceC2053e, int i6, M4.e eVar) {
        super(oVar);
        this.f1602n = interfaceC2053e;
        this.f1604p = eVar;
        this.f1603o = Math.max(8, i6);
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        if (P.b(this.f1579m, qVar, this.f1602n)) {
            return;
        }
        if (this.f1604p == M4.e.IMMEDIATE) {
            this.f1579m.a(new b(new O4.c(qVar), this.f1602n, this.f1603o));
        } else {
            this.f1579m.a(new a(qVar, this.f1602n, this.f1603o, this.f1604p == M4.e.END));
        }
    }
}
