package o0;

import android.os.Handler;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d implements RunnableFuture, ScheduledFuture {

    /* renamed from: m, reason: collision with root package name */
    private final Handler f16728m;

    /* renamed from: n, reason: collision with root package name */
    private final FutureTask f16729n;

    public d(Handler handler, Callable callable) {
        this.f16728m = handler;
        this.f16729n = new FutureTask(callable);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z6) {
        return this.f16729n.cancel(z6);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f16729n.get();
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f16729n.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f16729n.isDone();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        this.f16729n.run();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j6, TimeUnit timeUnit) {
        return this.f16729n.get(j6, timeUnit);
    }

    public d(Handler handler, Runnable runnable, Object obj) {
        this.f16728m = handler;
        this.f16729n = new FutureTask(runnable, obj);
    }
}
