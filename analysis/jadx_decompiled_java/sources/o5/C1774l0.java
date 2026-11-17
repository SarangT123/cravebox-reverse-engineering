package o5;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1774l0 extends AbstractC1772k0 implements U {

    /* renamed from: p, reason: collision with root package name */
    private final Executor f16803p;

    public C1774l0(Executor executor) {
        this.f16803p = executor;
        if (B0() instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) B0()).setRemoveOnCancelPolicy(true);
        }
    }

    private final void A0(X4.i iVar, RejectedExecutionException rejectedExecutionException) {
        v0.c(iVar, AbstractC1768i0.a("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture C0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, X4.i iVar, long j6) {
        try {
            return scheduledExecutorService.schedule(runnable, j6, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e6) {
            A0(iVar, e6);
            return null;
        }
    }

    public Executor B0() {
        return this.f16803p;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorB0 = B0();
        ExecutorService executorService = executorB0 instanceof ExecutorService ? (ExecutorService) executorB0 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1774l0) && ((C1774l0) obj).B0() == B0();
    }

    public int hashCode() {
        return System.identityHashCode(B0());
    }

    @Override // o5.U
    public void n0(long j6, InterfaceC1773l interfaceC1773l) {
        long j7;
        Executor executorB0 = B0();
        ScheduledFuture scheduledFutureC0 = null;
        ScheduledExecutorService scheduledExecutorService = executorB0 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorB0 : null;
        if (scheduledExecutorService != null) {
            j7 = j6;
            scheduledFutureC0 = C0(scheduledExecutorService, new I0(this, interfaceC1773l), interfaceC1773l.getContext(), j7);
        } else {
            j7 = j6;
        }
        if (scheduledFutureC0 != null) {
            AbstractC1781p.c(interfaceC1773l, new C1769j(scheduledFutureC0));
        } else {
            P.f16768u.n0(j7, interfaceC1773l);
        }
    }

    @Override // o5.H
    public String toString() {
        return B0().toString();
    }

    @Override // o5.H
    public void w0(X4.i iVar, Runnable runnable) {
        try {
            Executor executorB0 = B0();
            AbstractC1755c.a();
            executorB0.execute(runnable);
        } catch (RejectedExecutionException e6) {
            AbstractC1755c.a();
            A0(iVar, e6);
            Z.b().w0(iVar, runnable);
        }
    }
}
