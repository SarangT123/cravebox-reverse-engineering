package R4;

import A4.h;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u4.q;
import v4.InterfaceC2005c;
import y4.EnumC2135d;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e extends d {

    /* renamed from: m, reason: collision with root package name */
    final I4.c f4301m;

    /* renamed from: o, reason: collision with root package name */
    final AtomicReference f4303o;

    /* renamed from: p, reason: collision with root package name */
    final boolean f4304p;

    /* renamed from: q, reason: collision with root package name */
    volatile boolean f4305q;

    /* renamed from: r, reason: collision with root package name */
    volatile boolean f4306r;

    /* renamed from: s, reason: collision with root package name */
    Throwable f4307s;

    /* renamed from: v, reason: collision with root package name */
    boolean f4310v;

    /* renamed from: n, reason: collision with root package name */
    final AtomicReference f4302n = new AtomicReference();

    /* renamed from: t, reason: collision with root package name */
    final AtomicBoolean f4308t = new AtomicBoolean();

    /* renamed from: u, reason: collision with root package name */
    final B4.b f4309u = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    final class a extends B4.b {
        a() {
        }

        @Override // A4.h
        public void clear() {
            e.this.f4301m.clear();
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (e.this.f4305q) {
                return;
            }
            e.this.f4305q = true;
            e.this.I0();
            e.this.f4302n.lazySet(null);
            if (e.this.f4309u.getAndIncrement() == 0) {
                e.this.f4302n.lazySet(null);
                e eVar = e.this;
                if (eVar.f4310v) {
                    return;
                }
                eVar.f4301m.clear();
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return e.this.f4305q;
        }

        @Override // A4.h
        public boolean isEmpty() {
            return e.this.f4301m.isEmpty();
        }

        @Override // A4.d
        public int j(int i6) {
            if ((i6 & 2) == 0) {
                return 0;
            }
            e.this.f4310v = true;
            return 2;
        }

        @Override // A4.h
        public Object poll() {
            return e.this.f4301m.poll();
        }
    }

    e(int i6, Runnable runnable, boolean z6) {
        this.f4301m = new I4.c(AbstractC2161b.f(i6, "capacityHint"));
        this.f4303o = new AtomicReference(AbstractC2161b.e(runnable, "onTerminate"));
        this.f4304p = z6;
    }

    public static e H0(int i6, Runnable runnable) {
        return new e(i6, runnable, true);
    }

    void I0() {
        Runnable runnable = (Runnable) this.f4303o.get();
        if (runnable == null || !com.facebook.jni.a.a(this.f4303o, runnable, null)) {
            return;
        }
        runnable.run();
    }

    void J0() {
        if (this.f4309u.getAndIncrement() != 0) {
            return;
        }
        q qVar = (q) this.f4302n.get();
        int iAddAndGet = 1;
        while (qVar == null) {
            iAddAndGet = this.f4309u.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                qVar = (q) this.f4302n.get();
            }
        }
        if (this.f4310v) {
            K0(qVar);
        } else {
            L0(qVar);
        }
    }

    void K0(q qVar) {
        I4.c cVar = this.f4301m;
        boolean z6 = this.f4304p;
        int iAddAndGet = 1;
        while (!this.f4305q) {
            boolean z7 = this.f4306r;
            if (!z6 && z7 && N0(cVar, qVar)) {
                return;
            }
            qVar.d(null);
            if (z7) {
                M0(qVar);
                return;
            } else {
                iAddAndGet = this.f4309u.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        this.f4302n.lazySet(null);
    }

    void L0(q qVar) {
        I4.c cVar = this.f4301m;
        boolean z6 = this.f4304p;
        boolean z7 = true;
        int iAddAndGet = 1;
        while (!this.f4305q) {
            boolean z8 = this.f4306r;
            Object objPoll = this.f4301m.poll();
            boolean z9 = objPoll == null;
            if (z8) {
                if (!z6 && z7) {
                    if (N0(cVar, qVar)) {
                        return;
                    } else {
                        z7 = false;
                    }
                }
                if (z9) {
                    M0(qVar);
                    return;
                }
            }
            if (z9) {
                iAddAndGet = this.f4309u.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                qVar.d(objPoll);
            }
        }
        this.f4302n.lazySet(null);
        cVar.clear();
    }

    void M0(q qVar) {
        this.f4302n.lazySet(null);
        Throwable th = this.f4307s;
        if (th != null) {
            qVar.onError(th);
        } else {
            qVar.b();
        }
    }

    boolean N0(h hVar, q qVar) {
        Throwable th = this.f4307s;
        if (th == null) {
            return false;
        }
        this.f4302n.lazySet(null);
        hVar.clear();
        qVar.onError(th);
        return true;
    }

    @Override // u4.q
    public void b() {
        if (this.f4306r || this.f4305q) {
            return;
        }
        this.f4306r = true;
        I0();
        J0();
    }

    @Override // u4.q
    public void c(InterfaceC2005c interfaceC2005c) {
        if (this.f4306r || this.f4305q) {
            interfaceC2005c.dispose();
        }
    }

    @Override // u4.q
    public void d(Object obj) {
        AbstractC2161b.e(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f4306r || this.f4305q) {
            return;
        }
        this.f4301m.offer(obj);
        J0();
    }

    @Override // u4.l
    protected void n0(q qVar) {
        if (this.f4308t.get() || !this.f4308t.compareAndSet(false, true)) {
            EnumC2135d.n(new IllegalStateException("Only a single observer allowed."), qVar);
            return;
        }
        qVar.c(this.f4309u);
        this.f4302n.lazySet(qVar);
        if (this.f4305q) {
            this.f4302n.lazySet(null);
        } else {
            J0();
        }
    }

    @Override // u4.q
    public void onError(Throwable th) {
        AbstractC2161b.e(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f4306r || this.f4305q) {
            P4.a.q(th);
            return;
        }
        this.f4307s = th;
        this.f4306r = true;
        I0();
        J0();
    }
}
