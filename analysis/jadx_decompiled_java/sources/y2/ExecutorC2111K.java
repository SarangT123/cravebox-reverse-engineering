package y2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import s2.HandlerC1889a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class ExecutorC2111K implements Executor {

    /* renamed from: m, reason: collision with root package name */
    private final Handler f18119m = new HandlerC1889a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f18119m.post(runnable);
    }
}
