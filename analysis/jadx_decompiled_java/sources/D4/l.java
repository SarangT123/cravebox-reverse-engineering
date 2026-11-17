package D4;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;
import u4.AbstractC1988g;
import u4.r;
import w4.AbstractC2033a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l extends D4.a {

    /* renamed from: o, reason: collision with root package name */
    final r f464o;

    /* renamed from: p, reason: collision with root package name */
    final boolean f465p;

    /* renamed from: q, reason: collision with root package name */
    final int f466q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static abstract class a extends L4.a implements u4.h, Runnable {

        /* renamed from: m, reason: collision with root package name */
        final r.c f467m;

        /* renamed from: n, reason: collision with root package name */
        final boolean f468n;

        /* renamed from: o, reason: collision with root package name */
        final int f469o;

        /* renamed from: p, reason: collision with root package name */
        final int f470p;

        /* renamed from: q, reason: collision with root package name */
        final AtomicLong f471q = new AtomicLong();

        /* renamed from: r, reason: collision with root package name */
        Z5.c f472r;

        /* renamed from: s, reason: collision with root package name */
        A4.h f473s;

        /* renamed from: t, reason: collision with root package name */
        volatile boolean f474t;

        /* renamed from: u, reason: collision with root package name */
        volatile boolean f475u;

        /* renamed from: v, reason: collision with root package name */
        Throwable f476v;

        /* renamed from: w, reason: collision with root package name */
        int f477w;

        /* renamed from: x, reason: collision with root package name */
        long f478x;

        /* renamed from: y, reason: collision with root package name */
        boolean f479y;

        a(r.c cVar, boolean z6, int i6) {
            this.f467m = cVar;
            this.f468n = z6;
            this.f469o = i6;
            this.f470p = i6 - (i6 >> 2);
        }

        @Override // Z5.b
        public final void b() {
            if (this.f475u) {
                return;
            }
            this.f475u = true;
            m();
        }

        @Override // Z5.c
        public final void cancel() {
            if (this.f474t) {
                return;
            }
            this.f474t = true;
            this.f472r.cancel();
            this.f467m.dispose();
            if (this.f479y || getAndIncrement() != 0) {
                return;
            }
            this.f473s.clear();
        }

        @Override // A4.h
        public final void clear() {
            this.f473s.clear();
        }

        @Override // Z5.b
        public final void d(Object obj) {
            if (this.f475u) {
                return;
            }
            if (this.f477w == 2) {
                m();
                return;
            }
            if (!this.f473s.offer(obj)) {
                this.f472r.cancel();
                this.f476v = new MissingBackpressureException("Queue is full?!");
                this.f475u = true;
            }
            m();
        }

        final boolean e(boolean z6, boolean z7, Z5.b bVar) {
            if (this.f474t) {
                clear();
                return true;
            }
            if (!z6) {
                return false;
            }
            if (this.f468n) {
                if (!z7) {
                    return false;
                }
                this.f474t = true;
                Throwable th = this.f476v;
                if (th != null) {
                    bVar.onError(th);
                } else {
                    bVar.b();
                }
                this.f467m.dispose();
                return true;
            }
            Throwable th2 = this.f476v;
            if (th2 != null) {
                this.f474t = true;
                clear();
                bVar.onError(th2);
                this.f467m.dispose();
                return true;
            }
            if (!z7) {
                return false;
            }
            this.f474t = true;
            bVar.b();
            this.f467m.dispose();
            return true;
        }

        abstract void h();

        @Override // Z5.c
        public final void i(long j6) {
            if (L4.f.p(j6)) {
                M4.c.a(this.f471q, j6);
                m();
            }
        }

        @Override // A4.h
        public final boolean isEmpty() {
            return this.f473s.isEmpty();
        }

        @Override // A4.d
        public final int j(int i6) {
            if ((i6 & 2) == 0) {
                return 0;
            }
            this.f479y = true;
            return 2;
        }

        abstract void k();

        abstract void l();

        final void m() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.f467m.b(this);
        }

        @Override // Z5.b
        public final void onError(Throwable th) {
            if (this.f475u) {
                P4.a.q(th);
                return;
            }
            this.f476v = th;
            this.f475u = true;
            m();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f479y) {
                k();
            } else if (this.f477w == 1) {
                l();
            } else {
                h();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends a {

        /* renamed from: A, reason: collision with root package name */
        long f480A;

        /* renamed from: z, reason: collision with root package name */
        final A4.a f481z;

        b(A4.a aVar, r.c cVar, boolean z6, int i6) {
            super(cVar, z6, i6);
            this.f481z = aVar;
        }

        @Override // u4.h, Z5.b
        public void f(Z5.c cVar) {
            if (L4.f.q(this.f472r, cVar)) {
                this.f472r = cVar;
                if (cVar instanceof A4.e) {
                    A4.e eVar = (A4.e) cVar;
                    int iJ = eVar.j(7);
                    if (iJ == 1) {
                        this.f477w = 1;
                        this.f473s = eVar;
                        this.f475u = true;
                        this.f481z.f(this);
                        return;
                    }
                    if (iJ == 2) {
                        this.f477w = 2;
                        this.f473s = eVar;
                        this.f481z.f(this);
                        cVar.i(this.f469o);
                        return;
                    }
                }
                this.f473s = new I4.b(this.f469o);
                this.f481z.f(this);
                cVar.i(this.f469o);
            }
        }

        @Override // D4.l.a
        void h() {
            A4.a aVar = this.f481z;
            A4.h hVar = this.f473s;
            long j6 = this.f478x;
            long j7 = this.f480A;
            int iAddAndGet = 1;
            while (true) {
                long j8 = this.f471q.get();
                while (j6 != j8) {
                    boolean z6 = this.f475u;
                    try {
                        Object objPoll = hVar.poll();
                        boolean z7 = objPoll == null;
                        if (e(z6, z7, aVar)) {
                            return;
                        }
                        if (z7) {
                            break;
                        }
                        if (aVar.g(objPoll)) {
                            j6++;
                        }
                        j7++;
                        if (j7 == this.f470p) {
                            this.f472r.i(j7);
                            j7 = 0;
                        }
                    } catch (Throwable th) {
                        AbstractC2033a.a(th);
                        this.f474t = true;
                        this.f472r.cancel();
                        hVar.clear();
                        aVar.onError(th);
                        this.f467m.dispose();
                        return;
                    }
                }
                if (j6 == j8 && e(this.f475u, hVar.isEmpty(), aVar)) {
                    return;
                }
                int i6 = get();
                if (iAddAndGet == i6) {
                    this.f478x = j6;
                    this.f480A = j7;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i6;
                }
            }
        }

        @Override // D4.l.a
        void k() {
            int iAddAndGet = 1;
            while (!this.f474t) {
                boolean z6 = this.f475u;
                this.f481z.d(null);
                if (z6) {
                    this.f474t = true;
                    Throwable th = this.f476v;
                    if (th != null) {
                        this.f481z.onError(th);
                    } else {
                        this.f481z.b();
                    }
                    this.f467m.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // D4.l.a
        void l() {
            A4.a aVar = this.f481z;
            A4.h hVar = this.f473s;
            long j6 = this.f478x;
            int iAddAndGet = 1;
            while (true) {
                long j7 = this.f471q.get();
                while (j6 != j7) {
                    try {
                        Object objPoll = hVar.poll();
                        if (this.f474t) {
                            return;
                        }
                        if (objPoll == null) {
                            this.f474t = true;
                            aVar.b();
                            this.f467m.dispose();
                            return;
                        } else if (aVar.g(objPoll)) {
                            j6++;
                        }
                    } catch (Throwable th) {
                        AbstractC2033a.a(th);
                        this.f474t = true;
                        this.f472r.cancel();
                        aVar.onError(th);
                        this.f467m.dispose();
                        return;
                    }
                }
                if (this.f474t) {
                    return;
                }
                if (hVar.isEmpty()) {
                    this.f474t = true;
                    aVar.b();
                    this.f467m.dispose();
                    return;
                } else {
                    int i6 = get();
                    if (iAddAndGet == i6) {
                        this.f478x = j6;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i6;
                    }
                }
            }
        }

        @Override // A4.h
        public Object poll() {
            Object objPoll = this.f473s.poll();
            if (objPoll != null && this.f477w != 1) {
                long j6 = this.f480A + 1;
                if (j6 == this.f470p) {
                    this.f480A = 0L;
                    this.f472r.i(j6);
                    return objPoll;
                }
                this.f480A = j6;
            }
            return objPoll;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends a implements u4.h {

        /* renamed from: z, reason: collision with root package name */
        final Z5.b f482z;

        c(Z5.b bVar, r.c cVar, boolean z6, int i6) {
            super(cVar, z6, i6);
            this.f482z = bVar;
        }

        @Override // u4.h, Z5.b
        public void f(Z5.c cVar) {
            if (L4.f.q(this.f472r, cVar)) {
                this.f472r = cVar;
                if (cVar instanceof A4.e) {
                    A4.e eVar = (A4.e) cVar;
                    int iJ = eVar.j(7);
                    if (iJ == 1) {
                        this.f477w = 1;
                        this.f473s = eVar;
                        this.f475u = true;
                        this.f482z.f(this);
                        return;
                    }
                    if (iJ == 2) {
                        this.f477w = 2;
                        this.f473s = eVar;
                        this.f482z.f(this);
                        cVar.i(this.f469o);
                        return;
                    }
                }
                this.f473s = new I4.b(this.f469o);
                this.f482z.f(this);
                cVar.i(this.f469o);
            }
        }

        @Override // D4.l.a
        void h() {
            Z5.b bVar = this.f482z;
            A4.h hVar = this.f473s;
            long j6 = this.f478x;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.f471q.get();
                while (j6 != jAddAndGet) {
                    boolean z6 = this.f475u;
                    try {
                        Object objPoll = hVar.poll();
                        boolean z7 = objPoll == null;
                        if (e(z6, z7, bVar)) {
                            return;
                        }
                        if (z7) {
                            break;
                        }
                        bVar.d(objPoll);
                        j6++;
                        if (j6 == this.f470p) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = this.f471q.addAndGet(-j6);
                            }
                            this.f472r.i(j6);
                            j6 = 0;
                        }
                    } catch (Throwable th) {
                        AbstractC2033a.a(th);
                        this.f474t = true;
                        this.f472r.cancel();
                        hVar.clear();
                        bVar.onError(th);
                        this.f467m.dispose();
                        return;
                    }
                }
                if (j6 == jAddAndGet && e(this.f475u, hVar.isEmpty(), bVar)) {
                    return;
                }
                int i6 = get();
                if (iAddAndGet == i6) {
                    this.f478x = j6;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i6;
                }
            }
        }

        @Override // D4.l.a
        void k() {
            int iAddAndGet = 1;
            while (!this.f474t) {
                boolean z6 = this.f475u;
                this.f482z.d(null);
                if (z6) {
                    this.f474t = true;
                    Throwable th = this.f476v;
                    if (th != null) {
                        this.f482z.onError(th);
                    } else {
                        this.f482z.b();
                    }
                    this.f467m.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // D4.l.a
        void l() {
            Z5.b bVar = this.f482z;
            A4.h hVar = this.f473s;
            long j6 = this.f478x;
            int iAddAndGet = 1;
            while (true) {
                long j7 = this.f471q.get();
                while (j6 != j7) {
                    try {
                        Object objPoll = hVar.poll();
                        if (this.f474t) {
                            return;
                        }
                        if (objPoll == null) {
                            this.f474t = true;
                            bVar.b();
                            this.f467m.dispose();
                            return;
                        }
                        bVar.d(objPoll);
                        j6++;
                    } catch (Throwable th) {
                        AbstractC2033a.a(th);
                        this.f474t = true;
                        this.f472r.cancel();
                        bVar.onError(th);
                        this.f467m.dispose();
                        return;
                    }
                }
                if (this.f474t) {
                    return;
                }
                if (hVar.isEmpty()) {
                    this.f474t = true;
                    bVar.b();
                    this.f467m.dispose();
                    return;
                } else {
                    int i6 = get();
                    if (iAddAndGet == i6) {
                        this.f478x = j6;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i6;
                    }
                }
            }
        }

        @Override // A4.h
        public Object poll() {
            Object objPoll = this.f473s.poll();
            if (objPoll != null && this.f477w != 1) {
                long j6 = this.f478x + 1;
                if (j6 == this.f470p) {
                    this.f478x = 0L;
                    this.f472r.i(j6);
                    return objPoll;
                }
                this.f478x = j6;
            }
            return objPoll;
        }
    }

    public l(AbstractC1988g abstractC1988g, r rVar, boolean z6, int i6) {
        super(abstractC1988g);
        this.f464o = rVar;
        this.f465p = z6;
        this.f466q = i6;
    }

    @Override // u4.AbstractC1988g
    public void u(Z5.b bVar) {
        r.c cVarA = this.f464o.a();
        if (bVar instanceof A4.a) {
            this.f389n.t(new b((A4.a) bVar, cVarA, this.f465p, this.f466q));
        } else {
            this.f389n.t(new c(bVar, cVarA, this.f465p, this.f466q));
        }
    }
}
