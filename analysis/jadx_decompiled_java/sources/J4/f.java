package J4;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u4.r;
import v4.C2004b;
import v4.InterfaceC2005c;
import y4.EnumC2135d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends r {

    /* renamed from: d, reason: collision with root package name */
    static final i f2713d;

    /* renamed from: e, reason: collision with root package name */
    static final i f2714e;

    /* renamed from: h, reason: collision with root package name */
    static final c f2717h;

    /* renamed from: i, reason: collision with root package name */
    static final a f2718i;

    /* renamed from: b, reason: collision with root package name */
    final ThreadFactory f2719b;

    /* renamed from: c, reason: collision with root package name */
    final AtomicReference f2720c;

    /* renamed from: g, reason: collision with root package name */
    private static final TimeUnit f2716g = TimeUnit.SECONDS;

    /* renamed from: f, reason: collision with root package name */
    private static final long f2715f = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private final long f2721m;

        /* renamed from: n, reason: collision with root package name */
        private final ConcurrentLinkedQueue f2722n;

        /* renamed from: o, reason: collision with root package name */
        final C2004b f2723o;

        /* renamed from: p, reason: collision with root package name */
        private final ScheduledExecutorService f2724p;

        /* renamed from: q, reason: collision with root package name */
        private final Future f2725q;

        /* renamed from: r, reason: collision with root package name */
        private final ThreadFactory f2726r;

        a(long j6, TimeUnit timeUnit, ThreadFactory threadFactory) {
            a aVar;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j6) : 0L;
            this.f2721m = nanos;
            this.f2722n = new ConcurrentLinkedQueue();
            this.f2723o = new C2004b();
            this.f2726r = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, f.f2714e);
                aVar = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(aVar, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                aVar = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            aVar.f2724p = scheduledExecutorServiceNewScheduledThreadPool;
            aVar.f2725q = scheduledFutureScheduleWithFixedDelay;
        }

        void a() {
            if (this.f2722n.isEmpty()) {
                return;
            }
            long jC = c();
            Iterator it = this.f2722n.iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if (cVar.j() > jC) {
                    return;
                }
                if (this.f2722n.remove(cVar)) {
                    this.f2723o.c(cVar);
                }
            }
        }

        c b() {
            if (this.f2723o.e()) {
                return f.f2717h;
            }
            while (!this.f2722n.isEmpty()) {
                c cVar = (c) this.f2722n.poll();
                if (cVar != null) {
                    return cVar;
                }
            }
            c cVar2 = new c(this.f2726r);
            this.f2723o.b(cVar2);
            return cVar2;
        }

        long c() {
            return System.nanoTime();
        }

        void d(c cVar) {
            cVar.k(c() + this.f2721m);
            this.f2722n.offer(cVar);
        }

        void e() {
            this.f2723o.dispose();
            Future future = this.f2725q;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f2724p;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends r.c {

        /* renamed from: n, reason: collision with root package name */
        private final a f2728n;

        /* renamed from: o, reason: collision with root package name */
        private final c f2729o;

        /* renamed from: p, reason: collision with root package name */
        final AtomicBoolean f2730p = new AtomicBoolean();

        /* renamed from: m, reason: collision with root package name */
        private final C2004b f2727m = new C2004b();

        b(a aVar) {
            this.f2728n = aVar;
            this.f2729o = aVar.b();
        }

        @Override // u4.r.c
        public InterfaceC2005c c(Runnable runnable, long j6, TimeUnit timeUnit) {
            return this.f2727m.e() ? EnumC2135d.INSTANCE : this.f2729o.f(runnable, j6, timeUnit, this.f2727m);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f2730p.compareAndSet(false, true)) {
                this.f2727m.dispose();
                this.f2728n.d(this.f2729o);
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f2730p.get();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends h {

        /* renamed from: o, reason: collision with root package name */
        private long f2731o;

        c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f2731o = 0L;
        }

        public long j() {
            return this.f2731o;
        }

        public void k(long j6) {
            this.f2731o = j6;
        }
    }

    static {
        c cVar = new c(new i("RxCachedThreadSchedulerShutdown"));
        f2717h = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        i iVar = new i("RxCachedThreadScheduler", iMax);
        f2713d = iVar;
        f2714e = new i("RxCachedWorkerPoolEvictor", iMax);
        a aVar = new a(0L, null, iVar);
        f2718i = aVar;
        aVar.e();
    }

    public f() {
        this(f2713d);
    }

    @Override // u4.r
    public r.c a() {
        return new b((a) this.f2720c.get());
    }

    @Override // u4.r
    public void f() {
        a aVar;
        a aVar2;
        do {
            aVar = (a) this.f2720c.get();
            aVar2 = f2718i;
            if (aVar == aVar2) {
                return;
            }
        } while (!com.facebook.jni.a.a(this.f2720c, aVar, aVar2));
        aVar.e();
    }

    public void g() {
        a aVar = new a(f2715f, f2716g, this.f2719b);
        if (com.facebook.jni.a.a(this.f2720c, f2718i, aVar)) {
            return;
        }
        aVar.e();
    }

    public f(ThreadFactory threadFactory) {
        this.f2719b = threadFactory;
        this.f2720c = new AtomicReference(f2718i);
        g();
    }
}
