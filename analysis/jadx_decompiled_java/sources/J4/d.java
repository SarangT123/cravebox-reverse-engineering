package J4;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import u4.r;
import v4.C2004b;
import v4.InterfaceC2005c;
import y4.EnumC2134c;
import y4.EnumC2135d;
import y4.InterfaceC2133b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d extends r {

    /* renamed from: d, reason: collision with root package name */
    static final r f2687d = Q4.a.c();

    /* renamed from: b, reason: collision with root package name */
    final boolean f2688b;

    /* renamed from: c, reason: collision with root package name */
    final Executor f2689c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    final class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private final b f2690m;

        a(b bVar) {
            this.f2690m = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.f2690m;
            bVar.f2693n.a(d.this.c(bVar));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends AtomicReference implements Runnable, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final y4.g f2692m;

        /* renamed from: n, reason: collision with root package name */
        final y4.g f2693n;

        b(Runnable runnable) {
            super(runnable);
            this.f2692m = new y4.g();
            this.f2693n = new y4.g();
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (getAndSet(null) != null) {
                this.f2692m.dispose();
                this.f2693n.dispose();
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = (Runnable) get();
            if (runnable != null) {
                try {
                    runnable.run();
                    lazySet(null);
                    y4.g gVar = this.f2692m;
                    EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
                    gVar.lazySet(enumC2134c);
                    this.f2693n.lazySet(enumC2134c);
                } catch (Throwable th) {
                    lazySet(null);
                    this.f2692m.lazySet(EnumC2134c.DISPOSED);
                    this.f2693n.lazySet(EnumC2134c.DISPOSED);
                    throw th;
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c extends r.c implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final boolean f2694m;

        /* renamed from: n, reason: collision with root package name */
        final Executor f2695n;

        /* renamed from: p, reason: collision with root package name */
        volatile boolean f2697p;

        /* renamed from: q, reason: collision with root package name */
        final AtomicInteger f2698q = new AtomicInteger();

        /* renamed from: r, reason: collision with root package name */
        final C2004b f2699r = new C2004b();

        /* renamed from: o, reason: collision with root package name */
        final I4.a f2696o = new I4.a();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static final class a extends AtomicBoolean implements Runnable, InterfaceC2005c {

            /* renamed from: m, reason: collision with root package name */
            final Runnable f2700m;

            a(Runnable runnable) {
                this.f2700m = runnable;
            }

            @Override // v4.InterfaceC2005c
            public void dispose() {
                lazySet(true);
            }

            @Override // v4.InterfaceC2005c
            public boolean e() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.f2700m.run();
                } finally {
                    lazySet(true);
                }
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static final class b extends AtomicInteger implements Runnable, InterfaceC2005c {

            /* renamed from: m, reason: collision with root package name */
            final Runnable f2701m;

            /* renamed from: n, reason: collision with root package name */
            final InterfaceC2133b f2702n;

            /* renamed from: o, reason: collision with root package name */
            volatile Thread f2703o;

            b(Runnable runnable, InterfaceC2133b interfaceC2133b) {
                this.f2701m = runnable;
                this.f2702n = interfaceC2133b;
            }

            void a() {
                InterfaceC2133b interfaceC2133b = this.f2702n;
                if (interfaceC2133b != null) {
                    interfaceC2133b.a(this);
                }
            }

            @Override // v4.InterfaceC2005c
            public void dispose() {
                while (true) {
                    int i6 = get();
                    if (i6 >= 2) {
                        return;
                    }
                    if (i6 == 0) {
                        if (compareAndSet(0, 4)) {
                            a();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.f2703o;
                        if (thread != null) {
                            thread.interrupt();
                            this.f2703o = null;
                        }
                        set(4);
                        a();
                        return;
                    }
                }
            }

            @Override // v4.InterfaceC2005c
            public boolean e() {
                return get() >= 2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.f2703o = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.f2703o = null;
                        return;
                    }
                    try {
                        this.f2701m.run();
                        this.f2703o = null;
                        if (compareAndSet(1, 2)) {
                            a();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th) {
                        this.f2703o = null;
                        if (compareAndSet(1, 2)) {
                            a();
                        } else {
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                        }
                        throw th;
                    }
                }
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: J4.d$c$c, reason: collision with other inner class name */
        final class RunnableC0060c implements Runnable {

            /* renamed from: m, reason: collision with root package name */
            private final y4.g f2704m;

            /* renamed from: n, reason: collision with root package name */
            private final Runnable f2705n;

            RunnableC0060c(y4.g gVar, Runnable runnable) {
                this.f2704m = gVar;
                this.f2705n = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2704m.a(c.this.b(this.f2705n));
            }
        }

        public c(Executor executor, boolean z6) {
            this.f2695n = executor;
            this.f2694m = z6;
        }

        @Override // u4.r.c
        public InterfaceC2005c b(Runnable runnable) {
            InterfaceC2005c aVar;
            if (this.f2697p) {
                return EnumC2135d.INSTANCE;
            }
            Runnable runnableR = P4.a.r(runnable);
            if (this.f2694m) {
                aVar = new b(runnableR, this.f2699r);
                this.f2699r.b(aVar);
            } else {
                aVar = new a(runnableR);
            }
            this.f2696o.offer(aVar);
            if (this.f2698q.getAndIncrement() != 0) {
                return aVar;
            }
            try {
                this.f2695n.execute(this);
                return aVar;
            } catch (RejectedExecutionException e6) {
                this.f2697p = true;
                this.f2696o.clear();
                P4.a.q(e6);
                return EnumC2135d.INSTANCE;
            }
        }

        @Override // u4.r.c
        public InterfaceC2005c c(Runnable runnable, long j6, TimeUnit timeUnit) {
            if (j6 <= 0) {
                return b(runnable);
            }
            if (this.f2697p) {
                return EnumC2135d.INSTANCE;
            }
            y4.g gVar = new y4.g();
            y4.g gVar2 = new y4.g(gVar);
            l lVar = new l(new RunnableC0060c(gVar2, P4.a.r(runnable)), this.f2699r);
            this.f2699r.b(lVar);
            Executor executor = this.f2695n;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    lVar.a(((ScheduledExecutorService) executor).schedule((Callable) lVar, j6, timeUnit));
                } catch (RejectedExecutionException e6) {
                    this.f2697p = true;
                    P4.a.q(e6);
                    return EnumC2135d.INSTANCE;
                }
            } else {
                lVar.a(new J4.c(d.f2687d.d(lVar, j6, timeUnit)));
            }
            gVar.a(lVar);
            return gVar2;
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f2697p) {
                return;
            }
            this.f2697p = true;
            this.f2699r.dispose();
            if (this.f2698q.getAndIncrement() == 0) {
                this.f2696o.clear();
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f2697p;
        }

        @Override // java.lang.Runnable
        public void run() {
            I4.a aVar = this.f2696o;
            int iAddAndGet = 1;
            while (!this.f2697p) {
                do {
                    Runnable runnable = (Runnable) aVar.poll();
                    if (runnable != null) {
                        runnable.run();
                    } else if (this.f2697p) {
                        aVar.clear();
                        return;
                    } else {
                        iAddAndGet = this.f2698q.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } while (!this.f2697p);
                aVar.clear();
                return;
            }
            aVar.clear();
        }
    }

    public d(Executor executor, boolean z6) {
        this.f2689c = executor;
        this.f2688b = z6;
    }

    @Override // u4.r
    public r.c a() {
        return new c(this.f2689c, this.f2688b);
    }

    @Override // u4.r
    public InterfaceC2005c c(Runnable runnable) {
        Runnable runnableR = P4.a.r(runnable);
        try {
            if (this.f2689c instanceof ExecutorService) {
                k kVar = new k(runnableR);
                kVar.a(((ExecutorService) this.f2689c).submit(kVar));
                return kVar;
            }
            if (this.f2688b) {
                c.b bVar = new c.b(runnableR, null);
                this.f2689c.execute(bVar);
                return bVar;
            }
            c.a aVar = new c.a(runnableR);
            this.f2689c.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e6) {
            P4.a.q(e6);
            return EnumC2135d.INSTANCE;
        }
    }

    @Override // u4.r
    public InterfaceC2005c d(Runnable runnable, long j6, TimeUnit timeUnit) {
        Runnable runnableR = P4.a.r(runnable);
        if (!(this.f2689c instanceof ScheduledExecutorService)) {
            b bVar = new b(runnableR);
            bVar.f2692m.a(f2687d.d(new a(bVar), j6, timeUnit));
            return bVar;
        }
        try {
            k kVar = new k(runnableR);
            kVar.a(((ScheduledExecutorService) this.f2689c).schedule(kVar, j6, timeUnit));
            return kVar;
        } catch (RejectedExecutionException e6) {
            P4.a.q(e6);
            return EnumC2135d.INSTANCE;
        }
    }

    @Override // u4.r
    public InterfaceC2005c e(Runnable runnable, long j6, long j7, TimeUnit timeUnit) {
        if (!(this.f2689c instanceof ScheduledExecutorService)) {
            return super.e(runnable, j6, j7, timeUnit);
        }
        try {
            j jVar = new j(P4.a.r(runnable));
            jVar.a(((ScheduledExecutorService) this.f2689c).scheduleAtFixedRate(jVar, j6, j7, timeUnit));
            return jVar;
        } catch (RejectedExecutionException e6) {
            P4.a.q(e6);
            return EnumC2135d.INSTANCE;
        }
    }
}
