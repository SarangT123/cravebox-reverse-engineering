package o5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1760e0 extends AbstractC1762f0 implements U {

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f16789r = AtomicReferenceFieldUpdater.newUpdater(AbstractC1760e0.class, Object.class, "_queue$volatile");

    /* renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f16790s = AtomicReferenceFieldUpdater.newUpdater(AbstractC1760e0.class, Object.class, "_delayed$volatile");

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f16791t = AtomicIntegerFieldUpdater.newUpdater(AbstractC1760e0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: o5.e0$a */
    private final class a extends b {

        /* renamed from: o, reason: collision with root package name */
        private final InterfaceC1773l f16792o;

        public a(long j6, InterfaceC1773l interfaceC1773l) {
            super(j6);
            this.f16792o = interfaceC1773l;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16792o.o(AbstractC1760e0.this, S4.v.f4429a);
        }

        @Override // o5.AbstractC1760e0.b
        public String toString() {
            return super.toString() + this.f16792o;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: o5.e0$b */
    public static abstract class b implements Runnable, Comparable, InterfaceC1752a0, t5.M {
        private volatile Object _heap;

        /* renamed from: m, reason: collision with root package name */
        public long f16794m;

        /* renamed from: n, reason: collision with root package name */
        private int f16795n = -1;

        public b(long j6) {
            this.f16794m = j6;
        }

        @Override // o5.InterfaceC1752a0
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == AbstractC1766h0.f16798a) {
                        return;
                    }
                    c cVar = obj instanceof c ? (c) obj : null;
                    if (cVar != null) {
                        cVar.h(this);
                    }
                    this._heap = AbstractC1766h0.f16798a;
                    S4.v vVar = S4.v.f4429a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // t5.M
        public int getIndex() {
            return this.f16795n;
        }

        @Override // t5.M
        public t5.L i() {
            Object obj = this._heap;
            if (obj instanceof t5.L) {
                return (t5.L) obj;
            }
            return null;
        }

        @Override // t5.M
        public void j(t5.L l6) {
            if (this._heap == AbstractC1766h0.f16798a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = l6;
        }

        @Override // java.lang.Comparable
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            long j6 = this.f16794m - bVar.f16794m;
            if (j6 > 0) {
                return 1;
            }
            return j6 < 0 ? -1 : 0;
        }

        public final int n(long j6, c cVar, AbstractC1760e0 abstractC1760e0) {
            synchronized (this) {
                if (this._heap == AbstractC1766h0.f16798a) {
                    return 2;
                }
                synchronized (cVar) {
                    try {
                        b bVar = (b) cVar.b();
                        if (abstractC1760e0.isCompleted()) {
                            return 1;
                        }
                        if (bVar == null) {
                            cVar.f16796c = j6;
                        } else {
                            long j7 = bVar.f16794m;
                            if (j7 - j6 < 0) {
                                j6 = j7;
                            }
                            if (j6 - cVar.f16796c > 0) {
                                cVar.f16796c = j6;
                            }
                        }
                        long j8 = this.f16794m;
                        long j9 = cVar.f16796c;
                        if (j8 - j9 < 0) {
                            this.f16794m = j9;
                        }
                        cVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean o(long j6) {
            return j6 - this.f16794m >= 0;
        }

        @Override // t5.M
        public void setIndex(int i6) {
            this.f16795n = i6;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f16794m + ']';
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: o5.e0$c */
    public static final class c extends t5.L {

        /* renamed from: c, reason: collision with root package name */
        public long f16796c;

        public c(long j6) {
            this.f16796c = j6;
        }
    }

    private final void Q0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16789r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f16789r, this, null, AbstractC1766h0.f16799b)) {
                    return;
                }
            } else if (obj instanceof t5.p) {
                ((t5.p) obj).d();
                return;
            } else {
                if (obj == AbstractC1766h0.f16799b) {
                    return;
                }
                t5.p pVar = new t5.p(8, true);
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                pVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f16789r, this, obj, pVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable R0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16789r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof t5.p) {
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                t5.p pVar = (t5.p) obj;
                Object objM = pVar.m();
                if (objM != t5.p.f17414h) {
                    return (Runnable) objM;
                }
                androidx.concurrent.futures.b.a(f16789r, this, obj, pVar.l());
            } else {
                if (obj == AbstractC1766h0.f16799b) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f16789r, this, obj, null)) {
                    kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void T0() {
        t5.M mI;
        c cVar = (c) f16790s.get(this);
        if (cVar == null || cVar.e()) {
            return;
        }
        AbstractC1755c.a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (cVar) {
                try {
                    t5.M mB = cVar.b();
                    if (mB != null) {
                        b bVar = (b) mB;
                        mI = bVar.o(jNanoTime) ? U0(bVar) : false ? cVar.i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((b) mI) != null);
    }

    private final boolean U0(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16789r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (isCompleted()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f16789r, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof t5.p) {
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                t5.p pVar = (t5.p) obj;
                int iA = pVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.b.a(f16789r, this, obj, pVar.l());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == AbstractC1766h0.f16799b) {
                    return false;
                }
                t5.p pVar2 = new t5.p(8, true);
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                pVar2.a((Runnable) obj);
                pVar2.a(runnable);
                if (androidx.concurrent.futures.b.a(f16789r, this, obj, pVar2)) {
                    return true;
                }
            }
        }
    }

    private final void Z0() {
        b bVar;
        AbstractC1755c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            c cVar = (c) f16790s.get(this);
            if (cVar == null || (bVar = (b) cVar.j()) == null) {
                return;
            } else {
                N0(jNanoTime, bVar);
            }
        }
    }

    private final int c1(long j6, b bVar) {
        if (isCompleted()) {
            return 1;
        }
        c cVar = (c) f16790s.get(this);
        if (cVar == null) {
            androidx.concurrent.futures.b.a(f16790s, this, null, new c(j6));
            Object obj = f16790s.get(this);
            kotlin.jvm.internal.m.c(obj);
            cVar = (c) obj;
        }
        return bVar.n(j6, cVar, this);
    }

    private final void d1(boolean z6) {
        f16791t.set(this, z6 ? 1 : 0);
    }

    private final boolean e1(b bVar) {
        c cVar = (c) f16790s.get(this);
        return (cVar != null ? (b) cVar.f() : null) == bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCompleted() {
        return f16791t.get(this) != 0;
    }

    @Override // o5.AbstractC1758d0
    protected long E0() {
        b bVar;
        if (super.E0() == 0) {
            return 0L;
        }
        Object obj = f16789r.get(this);
        if (obj != null) {
            if (!(obj instanceof t5.p)) {
                return obj == AbstractC1766h0.f16799b ? Long.MAX_VALUE : 0L;
            }
            if (!((t5.p) obj).j()) {
                return 0L;
            }
        }
        c cVar = (c) f16790s.get(this);
        if (cVar == null || (bVar = (b) cVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j6 = bVar.f16794m;
        AbstractC1755c.a();
        return j5.d.d(j6 - System.nanoTime(), 0L);
    }

    @Override // o5.AbstractC1758d0
    public long J0() {
        if (K0()) {
            return 0L;
        }
        T0();
        Runnable runnableR0 = R0();
        if (runnableR0 == null) {
            return E0();
        }
        runnableR0.run();
        return 0L;
    }

    public void S0(Runnable runnable) {
        T0();
        if (U0(runnable)) {
            O0();
        } else {
            P.f16768u.S0(runnable);
        }
    }

    protected boolean Y0() {
        if (!I0()) {
            return false;
        }
        c cVar = (c) f16790s.get(this);
        if (cVar != null && !cVar.e()) {
            return false;
        }
        Object obj = f16789r.get(this);
        if (obj == null) {
            return true;
        }
        return obj instanceof t5.p ? ((t5.p) obj).j() : obj == AbstractC1766h0.f16799b;
    }

    protected final void a1() {
        f16789r.set(this, null);
        f16790s.set(this, null);
    }

    public final void b1(long j6, b bVar) {
        int iC1 = c1(j6, bVar);
        if (iC1 == 0) {
            if (e1(bVar)) {
                O0();
            }
        } else if (iC1 == 1) {
            N0(j6, bVar);
        } else if (iC1 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    @Override // o5.U
    public void n0(long j6, InterfaceC1773l interfaceC1773l) {
        long jC = AbstractC1766h0.c(j6);
        if (jC < 4611686018427387903L) {
            AbstractC1755c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, interfaceC1773l);
            b1(jNanoTime, aVar);
            AbstractC1781p.a(interfaceC1773l, aVar);
        }
    }

    @Override // o5.AbstractC1758d0
    public void shutdown() {
        N0.f16765a.c();
        d1(true);
        Q0();
        while (J0() <= 0) {
        }
        Z0();
    }

    @Override // o5.H
    public final void w0(X4.i iVar, Runnable runnable) {
        S0(runnable);
    }
}
