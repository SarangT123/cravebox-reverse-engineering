package a0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0489a {

    /* renamed from: b, reason: collision with root package name */
    private static final C0489a f6517b = new C0489a();

    /* renamed from: c, reason: collision with root package name */
    private static final int f6518c;

    /* renamed from: d, reason: collision with root package name */
    static final int f6519d;

    /* renamed from: e, reason: collision with root package name */
    static final int f6520e;

    /* renamed from: a, reason: collision with root package name */
    private final Executor f6521a = new b();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: a0.a$b */
    private static class b implements Executor {
        private b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f6518c = iAvailableProcessors;
        f6519d = iAvailableProcessors + 1;
        f6520e = (iAvailableProcessors * 2) + 1;
    }

    private C0489a() {
    }

    public static void a(ThreadPoolExecutor threadPoolExecutor, boolean z6) {
        threadPoolExecutor.allowCoreThreadTimeOut(z6);
    }

    public static ExecutorService b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f6519d, f6520e, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        a(threadPoolExecutor, true);
        return threadPoolExecutor;
    }

    public static Executor c() {
        return f6517b.f6521a;
    }
}
