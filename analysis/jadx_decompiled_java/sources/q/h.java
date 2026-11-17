package q;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import r.InterfaceC1854a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class h {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a implements ThreadFactory {

        /* renamed from: m, reason: collision with root package name */
        private String f16965m;

        /* renamed from: n, reason: collision with root package name */
        private int f16966n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: q.h$a$a, reason: collision with other inner class name */
        private static class C0252a extends Thread {

            /* renamed from: m, reason: collision with root package name */
            private final int f16967m;

            C0252a(Runnable runnable, String str, int i6) {
                super(runnable, str);
                this.f16967m = i6;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(this.f16967m);
                super.run();
            }
        }

        a(String str, int i6) {
            this.f16965m = str;
            this.f16966n = i6;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0252a(runnable, this.f16965m, this.f16966n);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private Callable f16968m;

        /* renamed from: n, reason: collision with root package name */
        private InterfaceC1854a f16969n;

        /* renamed from: o, reason: collision with root package name */
        private Handler f16970o;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements Runnable {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ InterfaceC1854a f16971m;

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ Object f16972n;

            a(InterfaceC1854a interfaceC1854a, Object obj) {
                this.f16971m = interfaceC1854a;
                this.f16972n = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f16971m.accept(this.f16972n);
            }
        }

        b(Handler handler, Callable callable, InterfaceC1854a interfaceC1854a) {
            this.f16968m = callable;
            this.f16969n = interfaceC1854a;
            this.f16970o = handler;
        }

        @Override // java.lang.Runnable
        public void run() throws Exception {
            Object objCall;
            try {
                objCall = this.f16968m.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f16970o.post(new a(this.f16969n, objCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i6, int i7) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i7, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i6));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static void b(Executor executor, Callable callable, InterfaceC1854a interfaceC1854a) {
        executor.execute(new b(AbstractC1814b.a(), callable, interfaceC1854a));
    }

    static Object c(ExecutorService executorService, Callable callable, int i6) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i6, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e6) {
            throw e6;
        } catch (ExecutionException e7) {
            throw new RuntimeException(e7);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
