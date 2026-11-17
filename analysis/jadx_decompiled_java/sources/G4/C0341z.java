package G4;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import y4.EnumC2135d;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0341z extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1783n;

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2053e f1784o;

    /* renamed from: p, reason: collision with root package name */
    final int f1785p;

    /* renamed from: q, reason: collision with root package name */
    final boolean f1786q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.z$a */
    public static final class a extends AtomicInteger implements u4.q, InterfaceC2005c {

        /* renamed from: u, reason: collision with root package name */
        static final Object f1787u = new Object();

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1788m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1789n;

        /* renamed from: o, reason: collision with root package name */
        final InterfaceC2053e f1790o;

        /* renamed from: p, reason: collision with root package name */
        final int f1791p;

        /* renamed from: q, reason: collision with root package name */
        final boolean f1792q;

        /* renamed from: s, reason: collision with root package name */
        InterfaceC2005c f1794s;

        /* renamed from: t, reason: collision with root package name */
        final AtomicBoolean f1795t = new AtomicBoolean();

        /* renamed from: r, reason: collision with root package name */
        final Map f1793r = new ConcurrentHashMap();

        public a(u4.q qVar, InterfaceC2053e interfaceC2053e, InterfaceC2053e interfaceC2053e2, int i6, boolean z6) {
            this.f1788m = qVar;
            this.f1789n = interfaceC2053e;
            this.f1790o = interfaceC2053e2;
            this.f1791p = i6;
            this.f1792q = z6;
            lazySet(1);
        }

        public void a(Object obj) {
            if (obj == null) {
                obj = f1787u;
            }
            this.f1793r.remove(obj);
            if (decrementAndGet() == 0) {
                this.f1794s.dispose();
            }
        }

        @Override // u4.q
        public void b() {
            ArrayList arrayList = new ArrayList(this.f1793r.values());
            this.f1793r.clear();
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ((b) obj).b();
            }
            this.f1788m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1794s, interfaceC2005c)) {
                this.f1794s = interfaceC2005c;
                this.f1788m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            try {
                Object objApply = this.f1789n.apply(obj);
                Object obj2 = objApply != null ? objApply : f1787u;
                b bVarG0 = (b) this.f1793r.get(obj2);
                if (bVarG0 == null) {
                    if (this.f1795t.get()) {
                        return;
                    }
                    bVarG0 = b.G0(objApply, this.f1791p, this, this.f1792q);
                    this.f1793r.put(obj2, bVarG0);
                    getAndIncrement();
                    this.f1788m.d(bVarG0);
                }
                try {
                    bVarG0.d(AbstractC2161b.e(this.f1790o.apply(obj), "The value supplied is null"));
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    this.f1794s.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                this.f1794s.dispose();
                onError(th2);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f1795t.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.f1794s.dispose();
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1795t.get();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            ArrayList arrayList = new ArrayList(this.f1793r.values());
            this.f1793r.clear();
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ((b) obj).onError(th);
            }
            this.f1788m.onError(th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.z$b */
    static final class b extends N4.b {

        /* renamed from: n, reason: collision with root package name */
        final c f1796n;

        protected b(Object obj, c cVar) {
            super(obj);
            this.f1796n = cVar;
        }

        public static b G0(Object obj, int i6, a aVar, boolean z6) {
            return new b(obj, new c(i6, aVar, obj, z6));
        }

        public void b() {
            this.f1796n.d();
        }

        public void d(Object obj) {
            this.f1796n.g(obj);
        }

        @Override // u4.l
        protected void n0(u4.q qVar) {
            this.f1796n.a(qVar);
        }

        public void onError(Throwable th) {
            this.f1796n.f(th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.z$c */
    static final class c extends AtomicInteger implements InterfaceC2005c, u4.o {

        /* renamed from: m, reason: collision with root package name */
        final Object f1797m;

        /* renamed from: n, reason: collision with root package name */
        final I4.c f1798n;

        /* renamed from: o, reason: collision with root package name */
        final a f1799o;

        /* renamed from: p, reason: collision with root package name */
        final boolean f1800p;

        /* renamed from: q, reason: collision with root package name */
        volatile boolean f1801q;

        /* renamed from: r, reason: collision with root package name */
        Throwable f1802r;

        /* renamed from: s, reason: collision with root package name */
        final AtomicBoolean f1803s = new AtomicBoolean();

        /* renamed from: t, reason: collision with root package name */
        final AtomicBoolean f1804t = new AtomicBoolean();

        /* renamed from: u, reason: collision with root package name */
        final AtomicReference f1805u = new AtomicReference();

        c(int i6, a aVar, Object obj, boolean z6) {
            this.f1798n = new I4.c(i6);
            this.f1799o = aVar;
            this.f1797m = obj;
            this.f1800p = z6;
        }

        @Override // u4.o
        public void a(u4.q qVar) {
            if (!this.f1804t.compareAndSet(false, true)) {
                EnumC2135d.n(new IllegalStateException("Only one Observer allowed!"), qVar);
                return;
            }
            qVar.c(this);
            this.f1805u.lazySet(qVar);
            if (this.f1803s.get()) {
                this.f1805u.lazySet(null);
            } else {
                c();
            }
        }

        boolean b(boolean z6, boolean z7, u4.q qVar, boolean z8) {
            if (this.f1803s.get()) {
                this.f1798n.clear();
                this.f1799o.a(this.f1797m);
                this.f1805u.lazySet(null);
                return true;
            }
            if (!z6) {
                return false;
            }
            if (z8) {
                if (!z7) {
                    return false;
                }
                Throwable th = this.f1802r;
                this.f1805u.lazySet(null);
                if (th != null) {
                    qVar.onError(th);
                } else {
                    qVar.b();
                }
                return true;
            }
            Throwable th2 = this.f1802r;
            if (th2 != null) {
                this.f1798n.clear();
                this.f1805u.lazySet(null);
                qVar.onError(th2);
                return true;
            }
            if (!z7) {
                return false;
            }
            this.f1805u.lazySet(null);
            qVar.b();
            return true;
        }

        void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            I4.c cVar = this.f1798n;
            boolean z6 = this.f1800p;
            u4.q qVar = (u4.q) this.f1805u.get();
            int iAddAndGet = 1;
            while (true) {
                if (qVar != null) {
                    while (true) {
                        boolean z7 = this.f1801q;
                        Object objPoll = cVar.poll();
                        boolean z8 = objPoll == null;
                        if (b(z7, z8, qVar, z6)) {
                            return;
                        }
                        if (z8) {
                            break;
                        } else {
                            qVar.d(objPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (qVar == null) {
                    qVar = (u4.q) this.f1805u.get();
                }
            }
        }

        public void d() {
            this.f1801q = true;
            c();
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f1803s.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.f1805u.lazySet(null);
                this.f1799o.a(this.f1797m);
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1803s.get();
        }

        public void f(Throwable th) {
            this.f1802r = th;
            this.f1801q = true;
            c();
        }

        public void g(Object obj) {
            this.f1798n.offer(obj);
            c();
        }
    }

    public C0341z(u4.o oVar, InterfaceC2053e interfaceC2053e, InterfaceC2053e interfaceC2053e2, int i6, boolean z6) {
        super(oVar);
        this.f1783n = interfaceC2053e;
        this.f1784o = interfaceC2053e2;
        this.f1785p = i6;
        this.f1786q = z6;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1783n, this.f1784o, this.f1785p, this.f1786q));
    }
}
