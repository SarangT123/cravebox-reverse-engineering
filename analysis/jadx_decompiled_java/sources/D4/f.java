package D4;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class f extends D4.a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements u4.h, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final long f420m;

        /* renamed from: n, reason: collision with root package name */
        final b f421n;

        /* renamed from: o, reason: collision with root package name */
        final int f422o;

        /* renamed from: p, reason: collision with root package name */
        final int f423p;

        /* renamed from: q, reason: collision with root package name */
        volatile boolean f424q;

        /* renamed from: r, reason: collision with root package name */
        volatile A4.h f425r;

        /* renamed from: s, reason: collision with root package name */
        long f426s;

        /* renamed from: t, reason: collision with root package name */
        int f427t;

        a(b bVar, long j6) {
            this.f420m = j6;
            this.f421n = bVar;
            int i6 = bVar.f437q;
            this.f423p = i6;
            this.f422o = i6 >> 2;
        }

        void a(long j6) {
            if (this.f427t != 1) {
                long j7 = this.f426s + j6;
                if (j7 < this.f422o) {
                    this.f426s = j7;
                } else {
                    this.f426s = 0L;
                    ((Z5.c) get()).i(j7);
                }
            }
        }

        @Override // Z5.b
        public void b() {
            this.f424q = true;
            this.f421n.j();
        }

        @Override // Z5.b
        public void d(Object obj) {
            if (this.f427t != 2) {
                this.f421n.p(obj, this);
            } else {
                this.f421n.j();
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            L4.f.e(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get() == L4.f.CANCELLED;
        }

        @Override // u4.h, Z5.b
        public void f(Z5.c cVar) {
            if (L4.f.o(this, cVar)) {
                if (cVar instanceof A4.e) {
                    A4.e eVar = (A4.e) cVar;
                    int iJ = eVar.j(7);
                    if (iJ == 1) {
                        this.f427t = iJ;
                        this.f425r = eVar;
                        this.f424q = true;
                        this.f421n.j();
                        return;
                    }
                    if (iJ == 2) {
                        this.f427t = iJ;
                        this.f425r = eVar;
                    }
                }
                cVar.i(this.f423p);
            }
        }

        @Override // Z5.b
        public void onError(Throwable th) {
            lazySet(L4.f.CANCELLED);
            this.f421n.n(this, th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends AtomicInteger implements u4.h, Z5.c {

        /* renamed from: D, reason: collision with root package name */
        static final a[] f428D = new a[0];

        /* renamed from: E, reason: collision with root package name */
        static final a[] f429E = new a[0];

        /* renamed from: A, reason: collision with root package name */
        int f430A;

        /* renamed from: B, reason: collision with root package name */
        int f431B;

        /* renamed from: C, reason: collision with root package name */
        final int f432C;

        /* renamed from: m, reason: collision with root package name */
        final Z5.b f433m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f434n;

        /* renamed from: o, reason: collision with root package name */
        final boolean f435o;

        /* renamed from: p, reason: collision with root package name */
        final int f436p;

        /* renamed from: q, reason: collision with root package name */
        final int f437q;

        /* renamed from: r, reason: collision with root package name */
        volatile A4.g f438r;

        /* renamed from: s, reason: collision with root package name */
        volatile boolean f439s;

        /* renamed from: t, reason: collision with root package name */
        final M4.b f440t = new M4.b();

        /* renamed from: u, reason: collision with root package name */
        volatile boolean f441u;

        /* renamed from: v, reason: collision with root package name */
        final AtomicReference f442v;

        /* renamed from: w, reason: collision with root package name */
        final AtomicLong f443w;

        /* renamed from: x, reason: collision with root package name */
        Z5.c f444x;

        /* renamed from: y, reason: collision with root package name */
        long f445y;

        /* renamed from: z, reason: collision with root package name */
        long f446z;

        b(Z5.b bVar, InterfaceC2053e interfaceC2053e, boolean z6, int i6, int i7) {
            AtomicReference atomicReference = new AtomicReference();
            this.f442v = atomicReference;
            this.f443w = new AtomicLong();
            this.f433m = bVar;
            this.f434n = interfaceC2053e;
            this.f435o = z6;
            this.f436p = i6;
            this.f437q = i7;
            this.f432C = Math.max(1, i6 >> 1);
            atomicReference.lazySet(f428D);
        }

        boolean a(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) this.f442v.get();
                if (aVarArr == f429E) {
                    aVar.dispose();
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!com.facebook.jni.a.a(this.f442v, aVarArr, aVarArr2));
            return true;
        }

        @Override // Z5.b
        public void b() {
            if (this.f439s) {
                return;
            }
            this.f439s = true;
            j();
        }

        boolean c() {
            if (this.f441u) {
                e();
                return true;
            }
            if (this.f435o || this.f440t.get() == null) {
                return false;
            }
            e();
            Throwable thB = this.f440t.b();
            if (thB != M4.f.f3235a) {
                this.f433m.onError(thB);
            }
            return true;
        }

        @Override // Z5.c
        public void cancel() {
            A4.g gVar;
            if (this.f441u) {
                return;
            }
            this.f441u = true;
            this.f444x.cancel();
            h();
            if (getAndIncrement() != 0 || (gVar = this.f438r) == null) {
                return;
            }
            gVar.clear();
        }

        @Override // Z5.b
        public void d(Object obj) {
            if (this.f439s) {
                return;
            }
            try {
                Z5.a aVar = (Z5.a) AbstractC2161b.e(this.f434n.apply(obj), "The mapper returned a null Publisher");
                if (!(aVar instanceof Callable)) {
                    long j6 = this.f445y;
                    this.f445y = 1 + j6;
                    a aVar2 = new a(this, j6);
                    if (a(aVar2)) {
                        aVar.a(aVar2);
                        return;
                    }
                    return;
                }
                try {
                    Object objCall = ((Callable) aVar).call();
                    if (objCall != null) {
                        q(objCall);
                        return;
                    }
                    if (this.f436p == Integer.MAX_VALUE || this.f441u) {
                        return;
                    }
                    int i6 = this.f431B + 1;
                    this.f431B = i6;
                    int i7 = this.f432C;
                    if (i6 == i7) {
                        this.f431B = 0;
                        this.f444x.i(i7);
                    }
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    this.f440t.a(th);
                    j();
                }
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                this.f444x.cancel();
                onError(th2);
            }
        }

        void e() {
            A4.g gVar = this.f438r;
            if (gVar != null) {
                gVar.clear();
            }
        }

        @Override // u4.h, Z5.b
        public void f(Z5.c cVar) {
            if (L4.f.q(this.f444x, cVar)) {
                this.f444x = cVar;
                this.f433m.f(this);
                if (this.f441u) {
                    return;
                }
                int i6 = this.f436p;
                if (i6 == Integer.MAX_VALUE) {
                    cVar.i(Long.MAX_VALUE);
                } else {
                    cVar.i(i6);
                }
            }
        }

        void h() {
            a[] aVarArr;
            a[] aVarArr2 = (a[]) this.f442v.get();
            a[] aVarArr3 = f429E;
            if (aVarArr2 == aVarArr3 || (aVarArr = (a[]) this.f442v.getAndSet(aVarArr3)) == aVarArr3) {
                return;
            }
            for (a aVar : aVarArr) {
                aVar.dispose();
            }
            Throwable thB = this.f440t.b();
            if (thB == null || thB == M4.f.f3235a) {
                return;
            }
            P4.a.q(thB);
        }

        @Override // Z5.c
        public void i(long j6) {
            if (L4.f.p(j6)) {
                M4.c.a(this.f443w, j6);
                j();
            }
        }

        void j() {
            if (getAndIncrement() == 0) {
                k();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:155:0x018d A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00db  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void k() {
            /*
                Method dump skipped, instructions count: 441
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: D4.f.b.k():void");
        }

        A4.h l(a aVar) {
            A4.h hVar = aVar.f425r;
            if (hVar != null) {
                return hVar;
            }
            I4.b bVar = new I4.b(this.f437q);
            aVar.f425r = bVar;
            return bVar;
        }

        A4.h m() {
            A4.g cVar = this.f438r;
            if (cVar == null) {
                cVar = this.f436p == Integer.MAX_VALUE ? new I4.c(this.f437q) : new I4.b(this.f436p);
                this.f438r = cVar;
            }
            return cVar;
        }

        void n(a aVar, Throwable th) {
            if (!this.f440t.a(th)) {
                P4.a.q(th);
                return;
            }
            aVar.f424q = true;
            if (!this.f435o) {
                this.f444x.cancel();
                for (a aVar2 : (a[]) this.f442v.getAndSet(f429E)) {
                    aVar2.dispose();
                }
            }
            j();
        }

        void o(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) this.f442v.get();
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
                    aVarArr2 = f428D;
                } else {
                    a[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i6);
                    System.arraycopy(aVarArr, i6 + 1, aVarArr3, i6, (length - i6) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!com.facebook.jni.a.a(this.f442v, aVarArr, aVarArr2));
        }

        @Override // Z5.b
        public void onError(Throwable th) {
            if (this.f439s) {
                P4.a.q(th);
                return;
            }
            if (!this.f440t.a(th)) {
                P4.a.q(th);
                return;
            }
            this.f439s = true;
            if (!this.f435o) {
                for (a aVar : (a[]) this.f442v.getAndSet(f429E)) {
                    aVar.dispose();
                }
            }
            j();
        }

        void p(Object obj, a aVar) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j6 = this.f443w.get();
                A4.h hVarL = aVar.f425r;
                if (j6 == 0 || !(hVarL == null || hVarL.isEmpty())) {
                    if (hVarL == null) {
                        hVarL = l(aVar);
                    }
                    if (!hVarL.offer(obj)) {
                        onError(new MissingBackpressureException("Inner queue full?!"));
                        return;
                    }
                } else {
                    this.f433m.d(obj);
                    if (j6 != Long.MAX_VALUE) {
                        this.f443w.decrementAndGet();
                    }
                    aVar.a(1L);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                A4.h bVar = aVar.f425r;
                if (bVar == null) {
                    bVar = new I4.b(this.f437q);
                    aVar.f425r = bVar;
                }
                if (!bVar.offer(obj)) {
                    onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
            }
            k();
        }

        void q(Object obj) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j6 = this.f443w.get();
                A4.h hVarM = this.f438r;
                if (j6 == 0 || !(hVarM == null || hVarM.isEmpty())) {
                    if (hVarM == null) {
                        hVarM = m();
                    }
                    if (!hVarM.offer(obj)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return;
                    }
                } else {
                    this.f433m.d(obj);
                    if (j6 != Long.MAX_VALUE) {
                        this.f443w.decrementAndGet();
                    }
                    if (this.f436p != Integer.MAX_VALUE && !this.f441u) {
                        int i6 = this.f431B + 1;
                        this.f431B = i6;
                        int i7 = this.f432C;
                        if (i6 == i7) {
                            this.f431B = 0;
                            this.f444x.i(i7);
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!m().offer(obj)) {
                onError(new IllegalStateException("Scalar queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            k();
        }
    }

    public static u4.h v(Z5.b bVar, InterfaceC2053e interfaceC2053e, boolean z6, int i6, int i7) {
        return new b(bVar, interfaceC2053e, z6, i6, i7);
    }
}
