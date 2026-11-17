package J4;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import z4.AbstractC2160a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class e implements Callable, InterfaceC2005c {

    /* renamed from: r, reason: collision with root package name */
    static final FutureTask f2707r = new FutureTask(AbstractC2160a.f18206b, null);

    /* renamed from: m, reason: collision with root package name */
    final Runnable f2708m;

    /* renamed from: p, reason: collision with root package name */
    final ExecutorService f2711p;

    /* renamed from: q, reason: collision with root package name */
    Thread f2712q;

    /* renamed from: o, reason: collision with root package name */
    final AtomicReference f2710o = new AtomicReference();

    /* renamed from: n, reason: collision with root package name */
    final AtomicReference f2709n = new AtomicReference();

    e(Runnable runnable, ExecutorService executorService) {
        this.f2708m = runnable;
        this.f2711p = executorService;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.f2712q = Thread.currentThread();
        try {
            this.f2708m.run();
            c(this.f2711p.submit(this));
            this.f2712q = null;
        } catch (Throwable th) {
            this.f2712q = null;
            P4.a.q(th);
        }
        return null;
    }

    void b(Future future) {
        Future future2;
        do {
            future2 = (Future) this.f2710o.get();
            if (future2 == f2707r) {
                future.cancel(this.f2712q != Thread.currentThread());
                return;
            }
        } while (!com.facebook.jni.a.a(this.f2710o, future2, future));
    }

    void c(Future future) {
        Future future2;
        do {
            future2 = (Future) this.f2709n.get();
            if (future2 == f2707r) {
                future.cancel(this.f2712q != Thread.currentThread());
                return;
            }
        } while (!com.facebook.jni.a.a(this.f2709n, future2, future));
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        AtomicReference atomicReference = this.f2710o;
        FutureTask futureTask = f2707r;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        if (future != null && future != futureTask) {
            future.cancel(this.f2712q != Thread.currentThread());
        }
        Future future2 = (Future) this.f2709n.getAndSet(futureTask);
        if (future2 == null || future2 == futureTask) {
            return;
        }
        future2.cancel(this.f2712q != Thread.currentThread());
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return this.f2710o.get() == f2707r;
    }
}
