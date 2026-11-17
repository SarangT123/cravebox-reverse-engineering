package Z0;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class B implements ThreadFactory {

    /* renamed from: m, reason: collision with root package name */
    private final int f5658m;

    /* renamed from: n, reason: collision with root package name */
    private final String f5659n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f5660o;

    /* renamed from: p, reason: collision with root package name */
    private final AtomicInteger f5661p;

    public B(int i6, String prefix, boolean z6) {
        kotlin.jvm.internal.m.f(prefix, "prefix");
        this.f5658m = i6;
        this.f5659n = prefix;
        this.f5660o = z6;
        this.f5661p = new AtomicInteger(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(B this$0, Runnable runnable) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        kotlin.jvm.internal.m.f(runnable, "$runnable");
        try {
            Process.setThreadPriority(this$0.f5658m);
        } catch (Throwable unused) {
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        String str;
        kotlin.jvm.internal.m.f(runnable, "runnable");
        Runnable runnable2 = new Runnable() { // from class: Z0.A
            @Override // java.lang.Runnable
            public final void run() {
                B.b(this.f5656m, runnable);
            }
        };
        if (this.f5660o) {
            str = this.f5659n + "-" + this.f5661p.getAndIncrement();
        } else {
            str = this.f5659n;
        }
        return new Thread(runnable2, str);
    }
}
