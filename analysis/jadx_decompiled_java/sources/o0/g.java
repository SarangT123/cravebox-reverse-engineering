package o0;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g extends AbstractScheduledExecutorServiceC1739c {

    /* renamed from: n, reason: collision with root package name */
    private static g f16731n;

    private g() {
        super(new Handler(Looper.getMainLooper()));
    }

    public static g y() {
        if (f16731n == null) {
            f16731n = new g();
        }
        return f16731n;
    }

    @Override // o0.AbstractScheduledExecutorServiceC1739c, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (f()) {
            runnable.run();
        } else {
            super.execute(runnable);
        }
    }
}
