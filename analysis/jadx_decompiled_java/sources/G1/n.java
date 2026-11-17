package G1;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class n implements Executor {

    /* renamed from: m, reason: collision with root package name */
    private final Executor f1359m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private final Runnable f1360m;

        a(Runnable runnable) {
            this.f1360m = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1360m.run();
            } catch (Exception e6) {
                K1.a.d("Executor", "Background execution failure.", e6);
            }
        }
    }

    n(Executor executor) {
        this.f1359m = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f1359m.execute(new a(runnable));
    }
}
