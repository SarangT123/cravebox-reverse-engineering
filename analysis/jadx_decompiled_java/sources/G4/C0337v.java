package G4;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0337v extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1748n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f1749o;

    /* renamed from: p, reason: collision with root package name */
    final int f1750p;

    /* renamed from: q, reason: collision with root package name */
    final int f1751q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.v$a */
    static final class a extends AtomicReference implements u4.q {

        /* renamed from: m, reason: collision with root package name */
        final long f1752m;

        /* renamed from: n, reason: collision with root package name */
        final b f1753n;

        /* renamed from: o, reason: collision with root package name */
        volatile boolean f1754o;

        /* renamed from: p, reason: collision with root package name */
        volatile A4.h f1755p;

        /* renamed from: q, reason: collision with root package name */
        int f1756q;

        a(b bVar, long j6) {
            this.f1752m = j6;
            this.f1753n = bVar;
        }

        public void a() {
            EnumC2134c.i(this);
        }

        @Override // u4.q
        public void b() {
            this.f1754o = true;
            this.f1753n.h();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.p(this, interfaceC2005c) && (interfaceC2005c instanceof A4.c)) {
                A4.c cVar = (A4.c) interfaceC2005c;
                int iJ = cVar.j(7);
                if (iJ == 1) {
                    this.f1756q = iJ;
                    this.f1755p = cVar;
                    this.f1754o = true;
                    this.f1753n.h();
                    return;
                }
                if (iJ == 2) {
                    this.f1756q = iJ;
                    this.f1755p = cVar;
                }
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1756q == 0) {
                this.f1753n.l(obj, this);
            } else {
                this.f1753n.h();
            }
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (!this.f1753n.f1768t.a(th)) {
                P4.a.q(th);
                return;
            }
            b bVar = this.f1753n;
            if (!bVar.f1763o) {
                bVar.g();
            }
            this.f1754o = true;
            this.f1753n.h();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.v$b */
    static final class b extends AtomicInteger implements InterfaceC2005c, u4.q {

        /* renamed from: C, reason: collision with root package name */
        static final a[] f1757C = new a[0];

        /* renamed from: D, reason: collision with root package name */
        static final a[] f1758D = new a[0];

        /* renamed from: A, reason: collision with root package name */
        Queue f1759A;

        /* renamed from: B, reason: collision with root package name */
        int f1760B;

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1761m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1762n;

        /* renamed from: o, reason: collision with root package name */
        final boolean f1763o;

        /* renamed from: p, reason: collision with root package name */
        final int f1764p;

        /* renamed from: q, reason: collision with root package name */
        final int f1765q;

        /* renamed from: r, reason: collision with root package name */
        volatile A4.g f1766r;

        /* renamed from: s, reason: collision with root package name */
        volatile boolean f1767s;

        /* renamed from: t, reason: collision with root package name */
        final M4.b f1768t = new M4.b();

        /* renamed from: u, reason: collision with root package name */
        volatile boolean f1769u;

        /* renamed from: v, reason: collision with root package name */
        final AtomicReference f1770v;

        /* renamed from: w, reason: collision with root package name */
        InterfaceC2005c f1771w;

        /* renamed from: x, reason: collision with root package name */
        long f1772x;

        /* renamed from: y, reason: collision with root package name */
        long f1773y;

        /* renamed from: z, reason: collision with root package name */
        int f1774z;

        b(u4.q qVar, InterfaceC2053e interfaceC2053e, boolean z6, int i6, int i7) {
            this.f1761m = qVar;
            this.f1762n = interfaceC2053e;
            this.f1763o = z6;
            this.f1764p = i6;
            this.f1765q = i7;
            if (i6 != Integer.MAX_VALUE) {
                this.f1759A = new ArrayDeque(i6);
            }
            this.f1770v = new AtomicReference(f1757C);
        }

        boolean a(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) this.f1770v.get();
                if (aVarArr == f1758D) {
                    aVar.a();
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!com.facebook.jni.a.a(this.f1770v, aVarArr, aVarArr2));
            return true;
        }

        @Override // u4.q
        public void b() {
            if (this.f1767s) {
                return;
            }
            this.f1767s = true;
            h();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1771w, interfaceC2005c)) {
                this.f1771w = interfaceC2005c;
                this.f1761m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1767s) {
                return;
            }
            try {
                u4.o oVar = (u4.o) AbstractC2161b.e(this.f1762n.apply(obj), "The mapper returned a null ObservableSource");
                if (this.f1764p != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i6 = this.f1760B;
                            if (i6 == this.f1764p) {
                                this.f1759A.offer(oVar);
                                return;
                            }
                            this.f1760B = i6 + 1;
                        } finally {
                        }
                    }
                }
                k(oVar);
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f1771w.dispose();
                onError(th);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            Throwable thB;
            if (this.f1769u) {
                return;
            }
            this.f1769u = true;
            if (!g() || (thB = this.f1768t.b()) == null || thB == M4.f.f3235a) {
                return;
            }
            P4.a.q(thB);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1769u;
        }

        boolean f() {
            if (this.f1769u) {
                return true;
            }
            Throwable th = (Throwable) this.f1768t.get();
            if (this.f1763o || th == null) {
                return false;
            }
            g();
            Throwable thB = this.f1768t.b();
            if (thB != M4.f.f3235a) {
                this.f1761m.onError(thB);
            }
            return true;
        }

        boolean g() {
            a[] aVarArr;
            this.f1771w.dispose();
            a[] aVarArr2 = (a[]) this.f1770v.get();
            a[] aVarArr3 = f1758D;
            if (aVarArr2 == aVarArr3 || (aVarArr = (a[]) this.f1770v.getAndSet(aVarArr3)) == aVarArr3) {
                return false;
            }
            for (a aVar : aVarArr) {
                aVar.a();
            }
            return true;
        }

        void h() {
            if (getAndIncrement() == 0) {
                i();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:128:0x0004, code lost:
        
            continue;
         */
        /* JADX WARN: Removed duplicated region for block: B:120:0x0132 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:133:0x00f9 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:81:0x00f2  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x00f8 A[PHI: r4
          0x00f8: PHI (r4v10 int) = (r4v8 int), (r4v11 int) binds: [B:71:0x00d7, B:83:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void i() {
            /*
                Method dump skipped, instructions count: 307
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: G4.C0337v.b.i():void");
        }

        void j(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) this.f1770v.get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        i6 = -1;
                        break;
                    } else if (aVarArr[i6] == aVar) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = f1757C;
                } else {
                    a[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i6);
                    System.arraycopy(aVarArr, i6 + 1, aVarArr3, i6, (length - i6) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!com.facebook.jni.a.a(this.f1770v, aVarArr, aVarArr2));
        }

        void k(u4.o oVar) {
            boolean z6;
            while (oVar instanceof Callable) {
                if (!m((Callable) oVar) || this.f1764p == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        oVar = (u4.o) this.f1759A.poll();
                        if (oVar == null) {
                            z6 = true;
                            this.f1760B--;
                        } else {
                            z6 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z6) {
                    h();
                    return;
                }
            }
            long j6 = this.f1772x;
            this.f1772x = 1 + j6;
            a aVar = new a(this, j6);
            if (a(aVar)) {
                oVar.a(aVar);
            }
        }

        void l(Object obj, a aVar) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f1761m.d(obj);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                A4.h cVar = aVar.f1755p;
                if (cVar == null) {
                    cVar = new I4.c(this.f1765q);
                    aVar.f1755p = cVar;
                }
                cVar.offer(obj);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            i();
        }

        boolean m(Callable callable) {
            try {
                Object objCall = callable.call();
                if (objCall == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.f1761m.d(objCall);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    A4.g cVar = this.f1766r;
                    if (cVar == null) {
                        cVar = this.f1764p == Integer.MAX_VALUE ? new I4.c(this.f1765q) : new I4.b(this.f1764p);
                        this.f1766r = cVar;
                    }
                    if (!cVar.offer(objCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    }
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                i();
                return true;
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f1768t.a(th);
                h();
                return true;
            }
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1767s) {
                P4.a.q(th);
            } else if (!this.f1768t.a(th)) {
                P4.a.q(th);
            } else {
                this.f1767s = true;
                h();
            }
        }
    }

    public C0337v(u4.o oVar, InterfaceC2053e interfaceC2053e, boolean z6, int i6, int i7) {
        super(oVar);
        this.f1748n = interfaceC2053e;
        this.f1749o = z6;
        this.f1750p = i6;
        this.f1751q = i7;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        if (P.b(this.f1579m, qVar, this.f1748n)) {
            return;
        }
        this.f1579m.a(new b(qVar, this.f1748n, this.f1749o, this.f1750p, this.f1751q));
    }
}
