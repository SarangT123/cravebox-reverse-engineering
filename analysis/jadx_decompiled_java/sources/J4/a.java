package J4;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import z4.AbstractC2160a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class a extends AtomicReference implements InterfaceC2005c {

    /* renamed from: o, reason: collision with root package name */
    protected static final FutureTask f2668o;

    /* renamed from: p, reason: collision with root package name */
    protected static final FutureTask f2669p;

    /* renamed from: m, reason: collision with root package name */
    protected final Runnable f2670m;

    /* renamed from: n, reason: collision with root package name */
    protected Thread f2671n;

    static {
        Runnable runnable = AbstractC2160a.f18206b;
        f2668o = new FutureTask(runnable, null);
        f2669p = new FutureTask(runnable, null);
    }

    a(Runnable runnable) {
        this.f2670m = runnable;
    }

    public final void a(Future future) {
        Future future2;
        do {
            future2 = (Future) get();
            if (future2 == f2668o) {
                return;
            }
            if (future2 == f2669p) {
                future.cancel(this.f2671n != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // v4.InterfaceC2005c
    public final void dispose() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == f2668o || future == (futureTask = f2669p) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f2671n != Thread.currentThread());
    }

    @Override // v4.InterfaceC2005c
    public final boolean e() {
        Future future = (Future) get();
        return future == f2668o || future == f2669p;
    }
}
