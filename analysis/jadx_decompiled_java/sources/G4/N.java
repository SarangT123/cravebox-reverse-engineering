package G4;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2052d;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class N extends N4.a implements y4.f {

    /* renamed from: q, reason: collision with root package name */
    static final b f1479q = new j();

    /* renamed from: m, reason: collision with root package name */
    final u4.o f1480m;

    /* renamed from: n, reason: collision with root package name */
    final AtomicReference f1481n;

    /* renamed from: o, reason: collision with root package name */
    final b f1482o;

    /* renamed from: p, reason: collision with root package name */
    final u4.o f1483p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface b {
        e call();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends AtomicInteger implements InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final g f1486m;

        /* renamed from: n, reason: collision with root package name */
        final u4.q f1487n;

        /* renamed from: o, reason: collision with root package name */
        Object f1488o;

        /* renamed from: p, reason: collision with root package name */
        volatile boolean f1489p;

        c(g gVar, u4.q qVar) {
            this.f1486m = gVar;
            this.f1487n = qVar;
        }

        Object a() {
            return this.f1488o;
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f1489p) {
                return;
            }
            this.f1489p = true;
            this.f1486m.f(this);
            this.f1488o = null;
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1489p;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class d extends AtomicReference {

        /* renamed from: m, reason: collision with root package name */
        final Object f1490m;

        d(Object obj) {
            this.f1490m = obj;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface e {
        void c();

        void d(c cVar);

        void e(Object obj);

        void l(Throwable th);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class f implements b {

        /* renamed from: a, reason: collision with root package name */
        private final int f1491a;

        f(int i6) {
            this.f1491a = i6;
        }

        @Override // G4.N.b
        public e call() {
            return new i(this.f1491a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class g extends AtomicReference implements u4.q, InterfaceC2005c {

        /* renamed from: q, reason: collision with root package name */
        static final c[] f1492q = new c[0];

        /* renamed from: r, reason: collision with root package name */
        static final c[] f1493r = new c[0];

        /* renamed from: m, reason: collision with root package name */
        final e f1494m;

        /* renamed from: n, reason: collision with root package name */
        boolean f1495n;

        /* renamed from: o, reason: collision with root package name */
        final AtomicReference f1496o = new AtomicReference(f1492q);

        /* renamed from: p, reason: collision with root package name */
        final AtomicBoolean f1497p = new AtomicBoolean();

        g(e eVar) {
            this.f1494m = eVar;
        }

        boolean a(c cVar) {
            c[] cVarArr;
            c[] cVarArr2;
            do {
                cVarArr = (c[]) this.f1496o.get();
                if (cVarArr == f1493r) {
                    return false;
                }
                int length = cVarArr.length;
                cVarArr2 = new c[length + 1];
                System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
                cVarArr2[length] = cVar;
            } while (!com.facebook.jni.a.a(this.f1496o, cVarArr, cVarArr2));
            return true;
        }

        @Override // u4.q
        public void b() {
            if (this.f1495n) {
                return;
            }
            this.f1495n = true;
            this.f1494m.c();
            h();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.p(this, interfaceC2005c)) {
                g();
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1495n) {
                return;
            }
            this.f1494m.e(obj);
            g();
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1496o.set(f1493r);
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1496o.get() == f1493r;
        }

        void f(c cVar) {
            c[] cVarArr;
            c[] cVarArr2;
            do {
                cVarArr = (c[]) this.f1496o.get();
                int length = cVarArr.length;
                if (length == 0) {
                    return;
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        i6 = -1;
                        break;
                    } else if (cVarArr[i6].equals(cVar)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 < 0) {
                    return;
                }
                if (length == 1) {
                    cVarArr2 = f1492q;
                } else {
                    c[] cVarArr3 = new c[length - 1];
                    System.arraycopy(cVarArr, 0, cVarArr3, 0, i6);
                    System.arraycopy(cVarArr, i6 + 1, cVarArr3, i6, (length - i6) - 1);
                    cVarArr2 = cVarArr3;
                }
            } while (!com.facebook.jni.a.a(this.f1496o, cVarArr, cVarArr2));
        }

        void g() {
            for (c cVar : (c[]) this.f1496o.get()) {
                this.f1494m.d(cVar);
            }
        }

        void h() {
            for (c cVar : (c[]) this.f1496o.getAndSet(f1493r)) {
                this.f1494m.d(cVar);
            }
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1495n) {
                P4.a.q(th);
                return;
            }
            this.f1495n = true;
            this.f1494m.l(th);
            h();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class h implements u4.o {

        /* renamed from: m, reason: collision with root package name */
        private final AtomicReference f1498m;

        /* renamed from: n, reason: collision with root package name */
        private final b f1499n;

        h(AtomicReference atomicReference, b bVar) {
            this.f1498m = atomicReference;
            this.f1499n = bVar;
        }

        @Override // u4.o
        public void a(u4.q qVar) {
            g gVar;
            while (true) {
                gVar = (g) this.f1498m.get();
                if (gVar != null) {
                    break;
                }
                g gVar2 = new g(this.f1499n.call());
                if (com.facebook.jni.a.a(this.f1498m, null, gVar2)) {
                    gVar = gVar2;
                    break;
                }
            }
            c cVar = new c(gVar, qVar);
            qVar.c(cVar);
            gVar.a(cVar);
            if (cVar.e()) {
                gVar.f(cVar);
            } else {
                gVar.f1494m.d(cVar);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class i extends a {

        /* renamed from: o, reason: collision with root package name */
        final int f1500o;

        i(int i6) {
            this.f1500o = i6;
        }

        @Override // G4.N.a
        void k() {
            if (this.f1485n > this.f1500o) {
                h();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class j implements b {
        j() {
        }

        @Override // G4.N.b
        public e call() {
            return new k(16);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class k extends ArrayList implements e {

        /* renamed from: m, reason: collision with root package name */
        volatile int f1501m;

        k(int i6) {
            super(i6);
        }

        @Override // G4.N.e
        public void c() {
            add(M4.h.j());
            this.f1501m++;
        }

        @Override // G4.N.e
        public void d(c cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            u4.q qVar = cVar.f1487n;
            int iAddAndGet = 1;
            while (!cVar.e()) {
                int i6 = this.f1501m;
                Integer num = (Integer) cVar.a();
                int iIntValue = num != null ? num.intValue() : 0;
                while (iIntValue < i6) {
                    if (M4.h.e(get(iIntValue), qVar) || cVar.e()) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
                cVar.f1488o = Integer.valueOf(iIntValue);
                iAddAndGet = cVar.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // G4.N.e
        public void e(Object obj) {
            add(M4.h.o(obj));
            this.f1501m++;
        }

        @Override // G4.N.e
        public void l(Throwable th) {
            add(M4.h.n(th));
            this.f1501m++;
        }
    }

    private N(u4.o oVar, u4.o oVar2, AtomicReference atomicReference, b bVar) {
        this.f1483p = oVar;
        this.f1480m = oVar2;
        this.f1481n = atomicReference;
        this.f1482o = bVar;
    }

    public static N4.a L0(u4.o oVar, int i6) {
        return i6 == Integer.MAX_VALUE ? N0(oVar) : M0(oVar, new f(i6));
    }

    static N4.a M0(u4.o oVar, b bVar) {
        AtomicReference atomicReference = new AtomicReference();
        return P4.a.j(new N(new h(atomicReference, bVar), oVar, atomicReference, bVar));
    }

    public static N4.a N0(u4.o oVar) {
        return M0(oVar, f1479q);
    }

    @Override // N4.a
    public void I0(InterfaceC2052d interfaceC2052d) {
        g gVar;
        while (true) {
            gVar = (g) this.f1481n.get();
            if (gVar != null && !gVar.e()) {
                break;
            }
            g gVar2 = new g(this.f1482o.call());
            if (com.facebook.jni.a.a(this.f1481n, gVar, gVar2)) {
                gVar = gVar2;
                break;
            }
        }
        boolean z6 = !gVar.f1497p.get() && gVar.f1497p.compareAndSet(false, true);
        try {
            interfaceC2052d.accept(gVar);
            if (z6) {
                this.f1480m.a(gVar);
            }
        } catch (Throwable th) {
            if (z6) {
                gVar.f1497p.compareAndSet(true, false);
            }
            AbstractC2033a.a(th);
            throw M4.f.e(th);
        }
    }

    @Override // y4.f
    public void f(InterfaceC2005c interfaceC2005c) {
        com.facebook.jni.a.a(this.f1481n, (g) interfaceC2005c, null);
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        this.f1483p.a(qVar);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static abstract class a extends AtomicReference implements e {

        /* renamed from: m, reason: collision with root package name */
        d f1484m;

        /* renamed from: n, reason: collision with root package name */
        int f1485n;

        a() {
            d dVar = new d(null);
            this.f1484m = dVar;
            set(dVar);
        }

        final void a(d dVar) {
            this.f1484m.set(dVar);
            this.f1484m = dVar;
            this.f1485n++;
        }

        @Override // G4.N.e
        public final void c() {
            a(new d(b(M4.h.j())));
            m();
        }

        @Override // G4.N.e
        public final void d(c cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                d dVarF = (d) cVar.a();
                if (dVarF == null) {
                    dVarF = f();
                    cVar.f1488o = dVarF;
                }
                while (!cVar.e()) {
                    d dVar = (d) dVarF.get();
                    if (dVar == null) {
                        cVar.f1488o = dVarF;
                        iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    } else {
                        if (M4.h.e(g(dVar.f1490m), cVar.f1487n)) {
                            cVar.f1488o = null;
                            return;
                        }
                        dVarF = dVar;
                    }
                }
                cVar.f1488o = null;
                return;
            } while (iAddAndGet != 0);
        }

        @Override // G4.N.e
        public final void e(Object obj) {
            a(new d(b(M4.h.o(obj))));
            k();
        }

        d f() {
            return (d) get();
        }

        final void h() {
            this.f1485n--;
            i((d) ((d) get()).get());
        }

        final void i(d dVar) {
            set(dVar);
        }

        final void j() {
            d dVar = (d) get();
            if (dVar.f1490m != null) {
                d dVar2 = new d(null);
                dVar2.lazySet(dVar.get());
                set(dVar2);
            }
        }

        abstract void k();

        @Override // G4.N.e
        public final void l(Throwable th) {
            a(new d(b(M4.h.n(th))));
            m();
        }

        void m() {
            j();
        }

        Object b(Object obj) {
            return obj;
        }

        Object g(Object obj) {
            return obj;
        }
    }
}
