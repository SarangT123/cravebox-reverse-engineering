package v5;

import S4.v;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import o5.AbstractC1755c;
import o5.O;
import t5.C;
import t5.x;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: v5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC2006a implements Executor, Closeable {

    /* renamed from: t, reason: collision with root package name */
    public static final C0264a f17583t = new C0264a(null);

    /* renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17584u = AtomicLongFieldUpdater.newUpdater(ExecutorC2006a.class, "parkedWorkersStack$volatile");

    /* renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17585v = AtomicLongFieldUpdater.newUpdater(ExecutorC2006a.class, "controlState$volatile");

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f17586w = AtomicIntegerFieldUpdater.newUpdater(ExecutorC2006a.class, "_isTerminated$volatile");

    /* renamed from: x, reason: collision with root package name */
    public static final C f17587x = new C("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: m, reason: collision with root package name */
    public final int f17588m;

    /* renamed from: n, reason: collision with root package name */
    public final int f17589n;

    /* renamed from: o, reason: collision with root package name */
    public final long f17590o;

    /* renamed from: p, reason: collision with root package name */
    public final String f17591p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* renamed from: q, reason: collision with root package name */
    public final C2009d f17592q;

    /* renamed from: r, reason: collision with root package name */
    public final C2009d f17593r;

    /* renamed from: s, reason: collision with root package name */
    public final x f17594s;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: v5.a$a, reason: collision with other inner class name */
    public static final class C0264a {
        public /* synthetic */ C0264a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0264a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: v5.a$b */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17595a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.f17607o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.f17606n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.f17605m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.f17608p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.f17609q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f17595a = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: v5.a$d */
    public static final class d {

        /* renamed from: m, reason: collision with root package name */
        public static final d f17605m = new d("CPU_ACQUIRED", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final d f17606n = new d("BLOCKING", 1);

        /* renamed from: o, reason: collision with root package name */
        public static final d f17607o = new d("PARKING", 2);

        /* renamed from: p, reason: collision with root package name */
        public static final d f17608p = new d("DORMANT", 3);

        /* renamed from: q, reason: collision with root package name */
        public static final d f17609q = new d("TERMINATED", 4);

        /* renamed from: r, reason: collision with root package name */
        private static final /* synthetic */ d[] f17610r;

        /* renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f17611s;

        static {
            d[] dVarArrE = e();
            f17610r = dVarArrE;
            f17611s = Z4.a.a(dVarArrE);
        }

        private d(String str, int i6) {
        }

        private static final /* synthetic */ d[] e() {
            return new d[]{f17605m, f17606n, f17607o, f17608p, f17609q};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f17610r.clone();
        }
    }

    public ExecutorC2006a(int i6, int i7, long j6, String str) {
        this.f17588m = i6;
        this.f17589n = i7;
        this.f17590o = j6;
        this.f17591p = str;
        if (i6 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i6 + " should be at least 1").toString());
        }
        if (i7 < i6) {
            throw new IllegalArgumentException(("Max pool size " + i7 + " should be greater than or equals to core pool size " + i6).toString());
        }
        if (i7 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i7 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j6 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j6 + " must be positive").toString());
        }
        this.f17592q = new C2009d();
        this.f17593r = new C2009d();
        this.f17594s = new x((i6 + 1) * 2);
        this.controlState$volatile = i6 << 42;
        this._isTerminated$volatile = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater D() {
        return f17585v;
    }

    private final int R(c cVar) {
        Object objG = cVar.g();
        while (objG != f17587x) {
            if (objG == null) {
                return 0;
            }
            c cVar2 = (c) objG;
            int iF = cVar2.f();
            if (iF != 0) {
                return iF;
            }
            objG = cVar2.g();
        }
        return -1;
    }

    private final c V() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17584u;
        while (true) {
            long j6 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.f17594s.b((int) (2097151 & j6));
            if (cVar == null) {
                return null;
            }
            long j7 = (2097152 + j6) & (-2097152);
            int iR = R(cVar);
            if (iR >= 0 && f17584u.compareAndSet(this, j6, iR | j7)) {
                cVar.o(f17587x);
                return cVar;
            }
        }
    }

    private final void g0(long j6, boolean z6) {
        if (z6 || p0() || j0(j6)) {
            return;
        }
        p0();
    }

    private final boolean h(AbstractRunnableC2013h abstractRunnableC2013h) {
        return abstractRunnableC2013h.f17622n ? this.f17593r.a(abstractRunnableC2013h) : this.f17592q.a(abstractRunnableC2013h);
    }

    private final int i() {
        synchronized (this.f17594s) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j6 = f17585v.get(this);
                int i6 = (int) (j6 & 2097151);
                int iC = j5.d.c(i6 - ((int) ((j6 & 4398044413952L) >> 21)), 0);
                if (iC >= this.f17588m) {
                    return 0;
                }
                if (i6 >= this.f17589n) {
                    return 0;
                }
                int i7 = ((int) (D().get(this) & 2097151)) + 1;
                if (i7 <= 0 || this.f17594s.b(i7) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i7);
                this.f17594s.c(i7, cVar);
                if (i7 != ((int) (2097151 & f17585v.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i8 = iC + 1;
                cVar.start();
                return i8;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final AbstractRunnableC2013h i0(c cVar, AbstractRunnableC2013h abstractRunnableC2013h, boolean z6) {
        d dVar;
        if (cVar == null || (dVar = cVar.f17599o) == d.f17609q) {
            return abstractRunnableC2013h;
        }
        if (!abstractRunnableC2013h.f17622n && dVar == d.f17606n) {
            return abstractRunnableC2013h;
        }
        cVar.f17603s = true;
        return cVar.f17597m.a(abstractRunnableC2013h, z6);
    }

    private final boolean j0(long j6) {
        if (j5.d.c(((int) (2097151 & j6)) - ((int) ((j6 & 4398044413952L) >> 21)), 0) < this.f17588m) {
            int i6 = i();
            if (i6 == 1 && this.f17588m > 1) {
                i();
            }
            if (i6 > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean n0(ExecutorC2006a executorC2006a, long j6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            j6 = f17585v.get(executorC2006a);
        }
        return executorC2006a.j0(j6);
    }

    private final boolean p0() {
        c cVarV;
        do {
            cVarV = V();
            if (cVarV == null) {
                return false;
            }
        } while (!c.f17596u.compareAndSet(cVarV, -1, 0));
        LockSupport.unpark(cVarV);
        return true;
    }

    private final c t() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !m.b(ExecutorC2006a.this, this)) {
            return null;
        }
        return cVar;
    }

    public static /* synthetic */ void y(ExecutorC2006a executorC2006a, Runnable runnable, boolean z6, boolean z7, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        if ((i6 & 4) != 0) {
            z7 = false;
        }
        executorC2006a.x(runnable, z6, z7);
    }

    public final boolean W(c cVar) {
        long j6;
        int iF;
        if (cVar.g() != f17587x) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17584u;
        do {
            j6 = atomicLongFieldUpdater.get(this);
            iF = cVar.f();
            cVar.o(this.f17594s.b((int) (2097151 & j6)));
        } while (!f17584u.compareAndSet(this, j6, ((2097152 + j6) & (-2097152)) | iF));
        return true;
    }

    public final void Y(c cVar, int i6, int i7) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17584u;
        while (true) {
            long j6 = atomicLongFieldUpdater.get(this);
            int iR = (int) (2097151 & j6);
            long j7 = (2097152 + j6) & (-2097152);
            if (iR == i6) {
                iR = i7 == 0 ? R(cVar) : i7;
            }
            if (iR >= 0) {
                if (f17584u.compareAndSet(this, j6, j7 | iR)) {
                    return;
                }
            }
        }
    }

    public final void Z(AbstractRunnableC2013h abstractRunnableC2013h) {
        try {
            abstractRunnableC2013h.run();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                AbstractC1755c.a();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        e0(10000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e0(long r8) throws java.lang.InterruptedException {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = M()
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r7, r1, r2)
            if (r0 != 0) goto Ld
            return
        Ld:
            v5.a$c r0 = r7.t()
            t5.x r1 = r7.f17594s
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = f()     // Catch: java.lang.Throwable -> L8f
            long r3 = r3.get(r7)     // Catch: java.lang.Throwable -> L8f
            r5 = 2097151(0x1fffff, double:1.0361303E-317)
            long r3 = r3 & r5
            int r3 = (int) r3
            monitor-exit(r1)
            if (r2 > r3) goto L4d
            r1 = r2
        L25:
            t5.x r4 = r7.f17594s
            java.lang.Object r4 = r4.b(r1)
            kotlin.jvm.internal.m.c(r4)
            v5.a$c r4 = (v5.ExecutorC2006a.c) r4
            if (r4 == r0) goto L48
        L32:
            java.lang.Thread$State r5 = r4.getState()
            java.lang.Thread$State r6 = java.lang.Thread.State.TERMINATED
            if (r5 == r6) goto L41
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r4.join(r8)
            goto L32
        L41:
            v5.l r4 = r4.f17597m
            v5.d r5 = r7.f17593r
            r4.j(r5)
        L48:
            if (r1 == r3) goto L4d
            int r1 = r1 + 1
            goto L25
        L4d:
            v5.d r8 = r7.f17593r
            r8.b()
            v5.d r8 = r7.f17592q
            r8.b()
        L57:
            if (r0 == 0) goto L5f
            v5.h r8 = r0.e(r2)
            if (r8 != 0) goto L8b
        L5f:
            v5.d r8 = r7.f17592q
            java.lang.Object r8 = r8.e()
            v5.h r8 = (v5.AbstractRunnableC2013h) r8
            if (r8 != 0) goto L8b
            v5.d r8 = r7.f17593r
            java.lang.Object r8 = r8.e()
            v5.h r8 = (v5.AbstractRunnableC2013h) r8
            if (r8 != 0) goto L8b
            if (r0 == 0) goto L7a
            v5.a$d r8 = v5.ExecutorC2006a.d.f17609q
            r0.r(r8)
        L7a:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = F()
            r0 = 0
            r8.set(r7, r0)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = D()
            r8.set(r7, r0)
            return
        L8b:
            r7.Z(r8)
            goto L57
        L8f:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v5.ExecutorC2006a.e0(long):void");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        y(this, runnable, false, false, 6, null);
    }

    public final void h0() {
        if (p0() || n0(this, 0L, 1, null)) {
            return;
        }
        p0();
    }

    public final boolean isTerminated() {
        return f17586w.get(this) != 0;
    }

    public final AbstractRunnableC2013h k(Runnable runnable, boolean z6) {
        long jA = j.f17629f.a();
        if (!(runnable instanceof AbstractRunnableC2013h)) {
            return j.b(runnable, jA, z6);
        }
        AbstractRunnableC2013h abstractRunnableC2013h = (AbstractRunnableC2013h) runnable;
        abstractRunnableC2013h.f17621m = jA;
        abstractRunnableC2013h.f17622n = z6;
        return abstractRunnableC2013h;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f17594s.a();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 1; i11 < iA; i11++) {
            c cVar = (c) this.f17594s.b(i11);
            if (cVar != null) {
                int i12 = cVar.f17597m.i();
                int i13 = b.f17595a[cVar.f17599o.ordinal()];
                if (i13 == 1) {
                    i8++;
                } else if (i13 == 2) {
                    i7++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i12);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i13 == 3) {
                    i6++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i12);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i13 == 4) {
                    i9++;
                    if (i12 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i12);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i13 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i10++;
                }
            }
        }
        long j6 = f17585v.get(this);
        return this.f17591p + '@' + O.b(this) + "[Pool Size {core = " + this.f17588m + ", max = " + this.f17589n + "}, Worker States {CPU = " + i6 + ", blocking = " + i7 + ", parked = " + i8 + ", dormant = " + i9 + ", terminated = " + i10 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f17592q.c() + ", global blocking queue size = " + this.f17593r.c() + ", Control State {created workers= " + ((int) (2097151 & j6)) + ", blocking tasks = " + ((int) ((4398044413952L & j6) >> 21)) + ", CPUs acquired = " + (this.f17588m - ((int) ((9223367638808264704L & j6) >> 42))) + "}]";
    }

    public final void x(Runnable runnable, boolean z6, boolean z7) {
        AbstractC1755c.a();
        AbstractRunnableC2013h abstractRunnableC2013hK = k(runnable, z6);
        boolean z8 = abstractRunnableC2013hK.f17622n;
        long jAddAndGet = z8 ? f17585v.addAndGet(this, 2097152L) : 0L;
        c cVarT = t();
        AbstractRunnableC2013h abstractRunnableC2013hI0 = i0(cVarT, abstractRunnableC2013hK, z7);
        if (abstractRunnableC2013hI0 != null && !h(abstractRunnableC2013hI0)) {
            throw new RejectedExecutionException(this.f17591p + " was terminated");
        }
        boolean z9 = z7 && cVarT != null;
        if (z8) {
            g0(jAddAndGet, z9);
        } else {
            if (z9) {
                return;
            }
            h0();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: v5.a$c */
    public final class c extends Thread {

        /* renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f17596u = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");
        private volatile int indexInArray;

        /* renamed from: m, reason: collision with root package name */
        public final l f17597m;

        /* renamed from: n, reason: collision with root package name */
        private final A f17598n;
        private volatile Object nextParkedWorker;

        /* renamed from: o, reason: collision with root package name */
        public d f17599o;

        /* renamed from: p, reason: collision with root package name */
        private long f17600p;

        /* renamed from: q, reason: collision with root package name */
        private long f17601q;

        /* renamed from: r, reason: collision with root package name */
        private int f17602r;

        /* renamed from: s, reason: collision with root package name */
        public boolean f17603s;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(ExecutorC2006a.this.getClass().getClassLoader());
            this.f17597m = new l();
            this.f17598n = new A();
            this.f17599o = d.f17608p;
            this.nextParkedWorker = ExecutorC2006a.f17587x;
            int iNanoTime = (int) System.nanoTime();
            this.f17602r = iNanoTime == 0 ? 42 : iNanoTime;
        }

        private final void b(AbstractRunnableC2013h abstractRunnableC2013h) {
            this.f17600p = 0L;
            if (this.f17599o == d.f17607o) {
                this.f17599o = d.f17606n;
            }
            if (!abstractRunnableC2013h.f17622n) {
                ExecutorC2006a.this.Z(abstractRunnableC2013h);
                return;
            }
            if (r(d.f17606n)) {
                ExecutorC2006a.this.h0();
            }
            ExecutorC2006a.this.Z(abstractRunnableC2013h);
            ExecutorC2006a.D().addAndGet(ExecutorC2006a.this, -2097152L);
            if (this.f17599o != d.f17609q) {
                this.f17599o = d.f17608p;
            }
        }

        private final AbstractRunnableC2013h c(boolean z6) {
            AbstractRunnableC2013h abstractRunnableC2013hL;
            AbstractRunnableC2013h abstractRunnableC2013hL2;
            if (z6) {
                boolean z7 = j(ExecutorC2006a.this.f17588m * 2) == 0;
                if (z7 && (abstractRunnableC2013hL2 = l()) != null) {
                    return abstractRunnableC2013hL2;
                }
                AbstractRunnableC2013h abstractRunnableC2013hK = this.f17597m.k();
                if (abstractRunnableC2013hK != null) {
                    return abstractRunnableC2013hK;
                }
                if (!z7 && (abstractRunnableC2013hL = l()) != null) {
                    return abstractRunnableC2013hL;
                }
            } else {
                AbstractRunnableC2013h abstractRunnableC2013hL3 = l();
                if (abstractRunnableC2013hL3 != null) {
                    return abstractRunnableC2013hL3;
                }
            }
            return s(3);
        }

        private final AbstractRunnableC2013h d() {
            AbstractRunnableC2013h abstractRunnableC2013hL = this.f17597m.l();
            if (abstractRunnableC2013hL != null) {
                return abstractRunnableC2013hL;
            }
            AbstractRunnableC2013h abstractRunnableC2013h = (AbstractRunnableC2013h) ExecutorC2006a.this.f17593r.e();
            return abstractRunnableC2013h == null ? s(1) : abstractRunnableC2013h;
        }

        private final boolean i() {
            return this.nextParkedWorker != ExecutorC2006a.f17587x;
        }

        private final void k() {
            if (this.f17600p == 0) {
                this.f17600p = System.nanoTime() + ExecutorC2006a.this.f17590o;
            }
            LockSupport.parkNanos(ExecutorC2006a.this.f17590o);
            if (System.nanoTime() - this.f17600p >= 0) {
                this.f17600p = 0L;
                t();
            }
        }

        private final AbstractRunnableC2013h l() {
            if (j(2) == 0) {
                AbstractRunnableC2013h abstractRunnableC2013h = (AbstractRunnableC2013h) ExecutorC2006a.this.f17592q.e();
                return abstractRunnableC2013h != null ? abstractRunnableC2013h : (AbstractRunnableC2013h) ExecutorC2006a.this.f17593r.e();
            }
            AbstractRunnableC2013h abstractRunnableC2013h2 = (AbstractRunnableC2013h) ExecutorC2006a.this.f17593r.e();
            return abstractRunnableC2013h2 != null ? abstractRunnableC2013h2 : (AbstractRunnableC2013h) ExecutorC2006a.this.f17592q.e();
        }

        private final void m() {
            loop0: while (true) {
                boolean z6 = false;
                while (!ExecutorC2006a.this.isTerminated() && this.f17599o != d.f17609q) {
                    AbstractRunnableC2013h abstractRunnableC2013hE = e(this.f17603s);
                    if (abstractRunnableC2013hE != null) {
                        this.f17601q = 0L;
                        b(abstractRunnableC2013hE);
                    } else {
                        this.f17603s = false;
                        if (this.f17601q == 0) {
                            q();
                        } else if (z6) {
                            r(d.f17607o);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f17601q);
                            this.f17601q = 0L;
                        } else {
                            z6 = true;
                        }
                    }
                }
                break loop0;
            }
            r(d.f17609q);
        }

        private final boolean p() {
            long j6;
            if (this.f17599o == d.f17605m) {
                return true;
            }
            ExecutorC2006a executorC2006a = ExecutorC2006a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterD = ExecutorC2006a.D();
            do {
                j6 = atomicLongFieldUpdaterD.get(executorC2006a);
                if (((int) ((9223367638808264704L & j6) >> 42)) == 0) {
                    return false;
                }
            } while (!ExecutorC2006a.D().compareAndSet(executorC2006a, j6, j6 - 4398046511104L));
            this.f17599o = d.f17605m;
            return true;
        }

        private final void q() {
            if (!i()) {
                ExecutorC2006a.this.W(this);
                return;
            }
            f17596u.set(this, -1);
            while (i() && f17596u.get(this) == -1 && !ExecutorC2006a.this.isTerminated() && this.f17599o != d.f17609q) {
                r(d.f17607o);
                Thread.interrupted();
                k();
            }
        }

        private final AbstractRunnableC2013h s(int i6) {
            int i7 = (int) (ExecutorC2006a.D().get(ExecutorC2006a.this) & 2097151);
            if (i7 < 2) {
                return null;
            }
            int iJ = j(i7);
            ExecutorC2006a executorC2006a = ExecutorC2006a.this;
            long jMin = Long.MAX_VALUE;
            for (int i8 = 0; i8 < i7; i8++) {
                iJ++;
                if (iJ > i7) {
                    iJ = 1;
                }
                c cVar = (c) executorC2006a.f17594s.b(iJ);
                if (cVar != null && cVar != this) {
                    long jR = cVar.f17597m.r(i6, this.f17598n);
                    if (jR == -1) {
                        A a6 = this.f17598n;
                        AbstractRunnableC2013h abstractRunnableC2013h = (AbstractRunnableC2013h) a6.f16152m;
                        a6.f16152m = null;
                        return abstractRunnableC2013h;
                    }
                    if (jR > 0) {
                        jMin = Math.min(jMin, jR);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f17601q = jMin;
            return null;
        }

        private final void t() {
            ExecutorC2006a executorC2006a = ExecutorC2006a.this;
            synchronized (executorC2006a.f17594s) {
                try {
                    if (executorC2006a.isTerminated()) {
                        return;
                    }
                    if (((int) (ExecutorC2006a.D().get(executorC2006a) & 2097151)) <= executorC2006a.f17588m) {
                        return;
                    }
                    if (f17596u.compareAndSet(this, -1, 1)) {
                        int i6 = this.indexInArray;
                        n(0);
                        executorC2006a.Y(this, i6, 0);
                        int andDecrement = (int) (ExecutorC2006a.D().getAndDecrement(executorC2006a) & 2097151);
                        if (andDecrement != i6) {
                            Object objB = executorC2006a.f17594s.b(andDecrement);
                            m.c(objB);
                            c cVar = (c) objB;
                            executorC2006a.f17594s.c(i6, cVar);
                            cVar.n(i6);
                            executorC2006a.Y(cVar, andDecrement, i6);
                        }
                        executorC2006a.f17594s.c(andDecrement, null);
                        v vVar = v.f4429a;
                        this.f17599o = d.f17609q;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final AbstractRunnableC2013h e(boolean z6) {
            return p() ? c(z6) : d();
        }

        public final int f() {
            return this.indexInArray;
        }

        public final Object g() {
            return this.nextParkedWorker;
        }

        public final int j(int i6) {
            int i7 = this.f17602r;
            int i8 = i7 ^ (i7 << 13);
            int i9 = i8 ^ (i8 >> 17);
            int i10 = i9 ^ (i9 << 5);
            this.f17602r = i10;
            int i11 = i6 - 1;
            return (i11 & i6) == 0 ? i10 & i11 : (i10 & ViewDefaults.NUMBER_OF_LINES) % i6;
        }

        public final void n(int i6) {
            StringBuilder sb = new StringBuilder();
            sb.append(ExecutorC2006a.this.f17591p);
            sb.append("-worker-");
            sb.append(i6 == 0 ? "TERMINATED" : String.valueOf(i6));
            setName(sb.toString());
            this.indexInArray = i6;
        }

        public final void o(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean r(d dVar) {
            d dVar2 = this.f17599o;
            boolean z6 = dVar2 == d.f17605m;
            if (z6) {
                ExecutorC2006a.D().addAndGet(ExecutorC2006a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f17599o = dVar;
            }
            return z6;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m();
        }

        public c(ExecutorC2006a executorC2006a, int i6) {
            this();
            n(i6);
        }
    }
}
