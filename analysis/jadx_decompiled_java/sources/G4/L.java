package G4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import x4.InterfaceC2052d;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class L extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final N4.a f1454m;

    /* renamed from: n, reason: collision with root package name */
    final int f1455n;

    /* renamed from: o, reason: collision with root package name */
    final long f1456o;

    /* renamed from: p, reason: collision with root package name */
    final TimeUnit f1457p;

    /* renamed from: q, reason: collision with root package name */
    final u4.r f1458q;

    /* renamed from: r, reason: collision with root package name */
    a f1459r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements Runnable, InterfaceC2052d {

        /* renamed from: m, reason: collision with root package name */
        final L f1460m;

        /* renamed from: n, reason: collision with root package name */
        InterfaceC2005c f1461n;

        /* renamed from: o, reason: collision with root package name */
        long f1462o;

        /* renamed from: p, reason: collision with root package name */
        boolean f1463p;

        /* renamed from: q, reason: collision with root package name */
        boolean f1464q;

        a(L l6) {
            this.f1460m = l6;
        }

        @Override // x4.InterfaceC2052d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.m(this, interfaceC2005c);
            synchronized (this.f1460m) {
                try {
                    if (this.f1464q) {
                        ((y4.f) this.f1460m.f1454m).f(interfaceC2005c);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1460m.K0(this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends AtomicBoolean implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1465m;

        /* renamed from: n, reason: collision with root package name */
        final L f1466n;

        /* renamed from: o, reason: collision with root package name */
        final a f1467o;

        /* renamed from: p, reason: collision with root package name */
        InterfaceC2005c f1468p;

        b(u4.q qVar, L l6, a aVar) {
            this.f1465m = qVar;
            this.f1466n = l6;
            this.f1467o = aVar;
        }

        @Override // u4.q
        public void b() {
            if (compareAndSet(false, true)) {
                this.f1466n.J0(this.f1467o);
                this.f1465m.b();
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1468p, interfaceC2005c)) {
                this.f1468p = interfaceC2005c;
                this.f1465m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1465m.d(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1468p.dispose();
            if (compareAndSet(false, true)) {
                this.f1466n.G0(this.f1467o);
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1468p.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (!compareAndSet(false, true)) {
                P4.a.q(th);
            } else {
                this.f1466n.J0(this.f1467o);
                this.f1465m.onError(th);
            }
        }
    }

    public L(N4.a aVar) {
        this(aVar, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    void G0(a aVar) {
        synchronized (this) {
            try {
                a aVar2 = this.f1459r;
                if (aVar2 != null && aVar2 == aVar) {
                    long j6 = aVar.f1462o - 1;
                    aVar.f1462o = j6;
                    if (j6 == 0 && aVar.f1463p) {
                        if (this.f1456o == 0) {
                            K0(aVar);
                            return;
                        }
                        y4.g gVar = new y4.g();
                        aVar.f1461n = gVar;
                        gVar.a(this.f1458q.d(aVar, this.f1456o, this.f1457p));
                    }
                }
            } finally {
            }
        }
    }

    void H0(a aVar) {
        InterfaceC2005c interfaceC2005c = aVar.f1461n;
        if (interfaceC2005c != null) {
            interfaceC2005c.dispose();
            aVar.f1461n = null;
        }
    }

    void I0(a aVar) {
        u4.o oVar = this.f1454m;
        if (oVar instanceof InterfaceC2005c) {
            ((InterfaceC2005c) oVar).dispose();
        } else if (oVar instanceof y4.f) {
            ((y4.f) oVar).f((InterfaceC2005c) aVar.get());
        }
    }

    void J0(a aVar) {
        synchronized (this) {
            try {
                if (this.f1454m instanceof J) {
                    a aVar2 = this.f1459r;
                    if (aVar2 != null && aVar2 == aVar) {
                        this.f1459r = null;
                        H0(aVar);
                    }
                    long j6 = aVar.f1462o - 1;
                    aVar.f1462o = j6;
                    if (j6 == 0) {
                        I0(aVar);
                    }
                } else {
                    a aVar3 = this.f1459r;
                    if (aVar3 != null && aVar3 == aVar) {
                        H0(aVar);
                        long j7 = aVar.f1462o - 1;
                        aVar.f1462o = j7;
                        if (j7 == 0) {
                            this.f1459r = null;
                            I0(aVar);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void K0(a aVar) {
        synchronized (this) {
            try {
                if (aVar.f1462o == 0 && aVar == this.f1459r) {
                    this.f1459r = null;
                    InterfaceC2005c interfaceC2005c = (InterfaceC2005c) aVar.get();
                    EnumC2134c.i(aVar);
                    u4.o oVar = this.f1454m;
                    if (oVar instanceof InterfaceC2005c) {
                        ((InterfaceC2005c) oVar).dispose();
                    } else if (oVar instanceof y4.f) {
                        if (interfaceC2005c == null) {
                            aVar.f1464q = true;
                        } else {
                            ((y4.f) oVar).f(interfaceC2005c);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        a aVar;
        boolean z6;
        InterfaceC2005c interfaceC2005c;
        synchronized (this) {
            try {
                aVar = this.f1459r;
                if (aVar == null) {
                    aVar = new a(this);
                    this.f1459r = aVar;
                }
                long j6 = aVar.f1462o;
                if (j6 == 0 && (interfaceC2005c = aVar.f1461n) != null) {
                    interfaceC2005c.dispose();
                }
                long j7 = j6 + 1;
                aVar.f1462o = j7;
                if (aVar.f1463p || j7 != this.f1455n) {
                    z6 = false;
                } else {
                    z6 = true;
                    aVar.f1463p = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1454m.a(new b(qVar, this, aVar));
        if (z6) {
            this.f1454m.I0(aVar);
        }
    }

    public L(N4.a aVar, int i6, long j6, TimeUnit timeUnit, u4.r rVar) {
        this.f1454m = aVar;
        this.f1455n = i6;
        this.f1456o = j6;
        this.f1457p = timeUnit;
        this.f1458q = rVar;
    }
}
