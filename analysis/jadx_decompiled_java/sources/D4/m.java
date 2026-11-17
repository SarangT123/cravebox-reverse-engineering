package D4;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;
import u4.AbstractC1988g;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m extends D4.a {

    /* renamed from: o, reason: collision with root package name */
    final int f483o;

    /* renamed from: p, reason: collision with root package name */
    final boolean f484p;

    /* renamed from: q, reason: collision with root package name */
    final boolean f485q;

    /* renamed from: r, reason: collision with root package name */
    final InterfaceC2049a f486r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends L4.a implements u4.h {

        /* renamed from: m, reason: collision with root package name */
        final Z5.b f487m;

        /* renamed from: n, reason: collision with root package name */
        final A4.g f488n;

        /* renamed from: o, reason: collision with root package name */
        final boolean f489o;

        /* renamed from: p, reason: collision with root package name */
        final InterfaceC2049a f490p;

        /* renamed from: q, reason: collision with root package name */
        Z5.c f491q;

        /* renamed from: r, reason: collision with root package name */
        volatile boolean f492r;

        /* renamed from: s, reason: collision with root package name */
        volatile boolean f493s;

        /* renamed from: t, reason: collision with root package name */
        Throwable f494t;

        /* renamed from: u, reason: collision with root package name */
        final AtomicLong f495u = new AtomicLong();

        /* renamed from: v, reason: collision with root package name */
        boolean f496v;

        a(Z5.b bVar, int i6, boolean z6, boolean z7, InterfaceC2049a interfaceC2049a) {
            this.f487m = bVar;
            this.f490p = interfaceC2049a;
            this.f489o = z7;
            this.f488n = z6 ? new I4.c(i6) : new I4.b(i6);
        }

        @Override // Z5.b
        public void b() {
            this.f493s = true;
            if (this.f496v) {
                this.f487m.b();
            } else {
                h();
            }
        }

        @Override // Z5.c
        public void cancel() {
            if (this.f492r) {
                return;
            }
            this.f492r = true;
            this.f491q.cancel();
            if (this.f496v || getAndIncrement() != 0) {
                return;
            }
            this.f488n.clear();
        }

        @Override // A4.h
        public void clear() {
            this.f488n.clear();
        }

        @Override // Z5.b
        public void d(Object obj) {
            if (this.f488n.offer(obj)) {
                if (this.f496v) {
                    this.f487m.d(null);
                    return;
                } else {
                    h();
                    return;
                }
            }
            this.f491q.cancel();
            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
            try {
                this.f490p.run();
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                missingBackpressureException.initCause(th);
            }
            onError(missingBackpressureException);
        }

        boolean e(boolean z6, boolean z7, Z5.b bVar) {
            if (this.f492r) {
                this.f488n.clear();
                return true;
            }
            if (!z6) {
                return false;
            }
            if (this.f489o) {
                if (!z7) {
                    return false;
                }
                Throwable th = this.f494t;
                if (th != null) {
                    bVar.onError(th);
                } else {
                    bVar.b();
                }
                return true;
            }
            Throwable th2 = this.f494t;
            if (th2 != null) {
                this.f488n.clear();
                bVar.onError(th2);
                return true;
            }
            if (!z7) {
                return false;
            }
            bVar.b();
            return true;
        }

        @Override // u4.h, Z5.b
        public void f(Z5.c cVar) {
            if (L4.f.q(this.f491q, cVar)) {
                this.f491q = cVar;
                this.f487m.f(this);
                cVar.i(Long.MAX_VALUE);
            }
        }

        void h() {
            if (getAndIncrement() == 0) {
                A4.g gVar = this.f488n;
                Z5.b bVar = this.f487m;
                int iAddAndGet = 1;
                while (!e(this.f493s, gVar.isEmpty(), bVar)) {
                    long j6 = this.f495u.get();
                    long j7 = 0;
                    while (j7 != j6) {
                        boolean z6 = this.f493s;
                        Object objPoll = gVar.poll();
                        boolean z7 = objPoll == null;
                        if (e(z6, z7, bVar)) {
                            return;
                        }
                        if (z7) {
                            break;
                        }
                        bVar.d(objPoll);
                        j7++;
                    }
                    if (j7 == j6 && e(this.f493s, gVar.isEmpty(), bVar)) {
                        return;
                    }
                    if (j7 != 0 && j6 != Long.MAX_VALUE) {
                        this.f495u.addAndGet(-j7);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // Z5.c
        public void i(long j6) {
            if (this.f496v || !L4.f.p(j6)) {
                return;
            }
            M4.c.a(this.f495u, j6);
            h();
        }

        @Override // A4.h
        public boolean isEmpty() {
            return this.f488n.isEmpty();
        }

        @Override // A4.d
        public int j(int i6) {
            if ((i6 & 2) == 0) {
                return 0;
            }
            this.f496v = true;
            return 2;
        }

        @Override // Z5.b
        public void onError(Throwable th) {
            this.f494t = th;
            this.f493s = true;
            if (this.f496v) {
                this.f487m.onError(th);
            } else {
                h();
            }
        }

        @Override // A4.h
        public Object poll() {
            return this.f488n.poll();
        }
    }

    public m(AbstractC1988g abstractC1988g, int i6, boolean z6, boolean z7, InterfaceC2049a interfaceC2049a) {
        super(abstractC1988g);
        this.f483o = i6;
        this.f484p = z6;
        this.f485q = z7;
        this.f486r = interfaceC2049a;
    }

    @Override // u4.AbstractC1988g
    protected void u(Z5.b bVar) {
        this.f389n.t(new a(bVar, this.f483o, this.f484p, this.f485q, this.f486r));
    }
}
