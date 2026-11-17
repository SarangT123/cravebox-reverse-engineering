package a0;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0490b {

    /* renamed from: d, reason: collision with root package name */
    private static final C0490b f6522d = new C0490b();

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f6523a;

    /* renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f6524b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f6525c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: a0.b$b, reason: collision with other inner class name */
    private static class ExecutorC0134b implements Executor {

        /* renamed from: m, reason: collision with root package name */
        private ThreadLocal f6526m;

        private ExecutorC0134b() {
            this.f6526m = new ThreadLocal();
        }

        private int a() {
            Integer num = (Integer) this.f6526m.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() - 1;
            if (iIntValue == 0) {
                this.f6526m.remove();
                return iIntValue;
            }
            this.f6526m.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        private int b() {
            Integer num = (Integer) this.f6526m.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() + 1;
            this.f6526m.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    C0490b.a().execute(runnable);
                }
                a();
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
    }

    private C0490b() {
        this.f6523a = !c() ? Executors.newCachedThreadPool() : C0489a.b();
        this.f6524b = Executors.newSingleThreadScheduledExecutor();
        this.f6525c = new ExecutorC0134b();
    }

    public static ExecutorService a() {
        return f6522d.f6523a;
    }

    static Executor b() {
        return f6522d.f6525c;
    }

    private static boolean c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains("android");
    }
}
