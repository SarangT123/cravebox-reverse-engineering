package J4;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i extends AtomicLong implements ThreadFactory {

    /* renamed from: m, reason: collision with root package name */
    final String f2736m;

    /* renamed from: n, reason: collision with root package name */
    final int f2737n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f2738o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends Thread {
        a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public i(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f2736m + '-' + incrementAndGet();
        Thread aVar = this.f2738o ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f2737n);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f2736m + "]";
    }

    public i(String str, int i6) {
        this(str, i6, false);
    }

    public i(String str, int i6, boolean z6) {
        this.f2736m = str;
        this.f2737n = i6;
        this.f2738o = z6;
    }
}
