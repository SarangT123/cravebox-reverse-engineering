package W2;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class J {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements ThreadFactory {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f5114m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ AtomicLong f5115n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: W2.J$a$a, reason: collision with other inner class name */
        class C0104a extends AbstractRunnableC0404e {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ Runnable f5116m;

            C0104a(Runnable runnable) {
                this.f5116m = runnable;
            }

            @Override // W2.AbstractRunnableC0404e
            public void a() {
                this.f5116m.run();
            }
        }

        a(String str, AtomicLong atomicLong) {
            this.f5114m = str;
            this.f5115n = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C0104a(runnable));
            threadNewThread.setName(this.f5114m + this.f5115n.getAndIncrement());
            return threadNewThread;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractRunnableC0404e {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f5118m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ ExecutorService f5119n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ long f5120o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ TimeUnit f5121p;

        b(String str, ExecutorService executorService, long j6, TimeUnit timeUnit) {
            this.f5118m = str;
            this.f5119n = executorService;
            this.f5120o = j6;
            this.f5121p = timeUnit;
        }

        @Override // W2.AbstractRunnableC0404e
        public void a() {
            try {
                T2.g.f().b("Executing shutdown hook for " + this.f5118m);
                this.f5119n.shutdown();
                if (this.f5119n.awaitTermination(this.f5120o, this.f5121p)) {
                    return;
                }
                T2.g.f().b(this.f5118m + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f5119n.shutdownNow();
            } catch (InterruptedException unused) {
                T2.g.f().b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f5118m));
                this.f5119n.shutdownNow();
            }
        }
    }

    private static void a(String str, ExecutorService executorService) {
        b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    private static void b(String str, ExecutorService executorService, long j6, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j6, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    public static ExecutorService c(String str) {
        ExecutorService executorServiceE = e(d(str), new ThreadPoolExecutor.DiscardPolicy());
        a(str, executorServiceE);
        return executorServiceE;
    }

    public static ThreadFactory d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    private static ExecutorService e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
