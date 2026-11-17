package h2;

import android.os.Process;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1518b implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    private final Runnable f15514m;

    public RunnableC1518b(Runnable runnable, int i6) {
        this.f15514m = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(0);
        this.f15514m.run();
    }
}
