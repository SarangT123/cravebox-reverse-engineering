package J4;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import u4.r;
import v4.C2004b;
import v4.InterfaceC2005c;
import y4.EnumC2135d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n extends r {

    /* renamed from: d, reason: collision with root package name */
    static final i f2748d;

    /* renamed from: e, reason: collision with root package name */
    static final ScheduledExecutorService f2749e;

    /* renamed from: b, reason: collision with root package name */
    final ThreadFactory f2750b;

    /* renamed from: c, reason: collision with root package name */
    final AtomicReference f2751c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends r.c {

        /* renamed from: m, reason: collision with root package name */
        final ScheduledExecutorService f2752m;

        /* renamed from: n, reason: collision with root package name */
        final C2004b f2753n = new C2004b();

        /* renamed from: o, reason: collision with root package name */
        volatile boolean f2754o;

        a(ScheduledExecutorService scheduledExecutorService) {
            this.f2752m = scheduledExecutorService;
        }

        @Override // u4.r.c
        public InterfaceC2005c c(Runnable runnable, long j6, TimeUnit timeUnit) {
            if (this.f2754o) {
                return EnumC2135d.INSTANCE;
            }
            l lVar = new l(P4.a.r(runnable), this.f2753n);
            this.f2753n.b(lVar);
            try {
                lVar.a(j6 <= 0 ? this.f2752m.submit((Callable) lVar) : this.f2752m.schedule((Callable) lVar, j6, timeUnit));
                return lVar;
            } catch (RejectedExecutionException e6) {
                dispose();
                P4.a.q(e6);
                return EnumC2135d.INSTANCE;
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f2754o) {
                return;
            }
            this.f2754o = true;
            this.f2753n.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f2754o;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f2749e = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f2748d = new i("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public n() {
        this(f2748d);
    }

    static ScheduledExecutorService g(ThreadFactory threadFactory) {
        return m.a(threadFactory);
    }

    @Override // u4.r
    public r.c a() {
        return new a((ScheduledExecutorService) this.f2751c.get());
    }

    @Override // u4.r
    public InterfaceC2005c d(Runnable runnable, long j6, TimeUnit timeUnit) {
        k kVar = new k(P4.a.r(runnable));
        try {
            kVar.a(j6 <= 0 ? ((ScheduledExecutorService) this.f2751c.get()).submit(kVar) : ((ScheduledExecutorService) this.f2751c.get()).schedule(kVar, j6, timeUnit));
            return kVar;
        } catch (RejectedExecutionException e6) {
            P4.a.q(e6);
            return EnumC2135d.INSTANCE;
        }
    }

    @Override // u4.r
    public InterfaceC2005c e(Runnable runnable, long j6, long j7, TimeUnit timeUnit) {
        Runnable runnableR = P4.a.r(runnable);
        if (j7 > 0) {
            j jVar = new j(runnableR);
            try {
                jVar.a(((ScheduledExecutorService) this.f2751c.get()).scheduleAtFixedRate(jVar, j6, j7, timeUnit));
                return jVar;
            } catch (RejectedExecutionException e6) {
                P4.a.q(e6);
                return EnumC2135d.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f2751c.get();
        e eVar = new e(runnableR, scheduledExecutorService);
        try {
            eVar.b(j6 <= 0 ? scheduledExecutorService.submit(eVar) : scheduledExecutorService.schedule(eVar, j6, timeUnit));
            return eVar;
        } catch (RejectedExecutionException e7) {
            P4.a.q(e7);
            return EnumC2135d.INSTANCE;
        }
    }

    @Override // u4.r
    public void f() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) this.f2751c.get();
        ScheduledExecutorService scheduledExecutorService3 = f2749e;
        if (scheduledExecutorService2 == scheduledExecutorService3 || (scheduledExecutorService = (ScheduledExecutorService) this.f2751c.getAndSet(scheduledExecutorService3)) == scheduledExecutorService3) {
            return;
        }
        scheduledExecutorService.shutdownNow();
    }

    public n(ThreadFactory threadFactory) {
        AtomicReference atomicReference = new AtomicReference();
        this.f2751c = atomicReference;
        this.f2750b = threadFactory;
        atomicReference.lazySet(g(threadFactory));
    }
}
