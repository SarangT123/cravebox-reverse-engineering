package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class T2 extends B3 {

    /* renamed from: k, reason: collision with root package name */
    private static final AtomicLong f12600k = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: c, reason: collision with root package name */
    private S2 f12601c;

    /* renamed from: d, reason: collision with root package name */
    private S2 f12602d;

    /* renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue f12603e;

    /* renamed from: f, reason: collision with root package name */
    private final BlockingQueue f12604f;

    /* renamed from: g, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f12605g;

    /* renamed from: h, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f12606h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f12607i;

    /* renamed from: j, reason: collision with root package name */
    private final Semaphore f12608j;

    T2(X2 x22) {
        super(x22);
        this.f12607i = new Object();
        this.f12608j = new Semaphore(2);
        this.f12603e = new PriorityBlockingQueue();
        this.f12604f = new LinkedBlockingQueue();
        this.f12605g = new Q2(this, "Thread death: Uncaught exception on worker thread");
        this.f12606h = new Q2(this, "Thread death: Uncaught exception on network thread");
    }

    private final void F(R2 r22) {
        synchronized (this.f12607i) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f12603e;
                priorityBlockingQueue.add(r22);
                S2 s22 = this.f12601c;
                if (s22 == null) {
                    S2 s23 = new S2(this, "Measurement Worker", priorityBlockingQueue);
                    this.f12601c = s23;
                    s23.setUncaughtExceptionHandler(this.f12605g);
                    this.f12601c.start();
                } else {
                    s22.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ void A(S2 s22) {
        this.f12602d = null;
    }

    final /* synthetic */ Object B() {
        return this.f12607i;
    }

    final /* synthetic */ Semaphore C() {
        return this.f12608j;
    }

    final /* synthetic */ boolean D() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.A3
    public final void g() {
        if (Thread.currentThread() != this.f12602d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.A3
    public final void h() {
        if (Thread.currentThread() != this.f12601c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.B3
    protected final boolean i() {
        return false;
    }

    public final void o() {
        if (Thread.currentThread() == this.f12601c) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final boolean p() {
        return Thread.currentThread() == this.f12601c;
    }

    public final boolean q() {
        return Thread.currentThread() == this.f12602d;
    }

    public final Future r(Callable callable) {
        l();
        AbstractC0733p.l(callable);
        R2 r22 = new R2(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.f12601c) {
            F(r22);
            return r22;
        }
        if (!this.f12603e.isEmpty()) {
            this.f12243a.a().r().a("Callable skipped the worker queue.");
        }
        r22.run();
        return r22;
    }

    public final Future s(Callable callable) {
        l();
        AbstractC0733p.l(callable);
        R2 r22 = new R2(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f12601c) {
            r22.run();
            return r22;
        }
        F(r22);
        return r22;
    }

    public final void t(Runnable runnable) {
        l();
        AbstractC0733p.l(runnable);
        F(new R2(this, runnable, false, "Task exception on worker thread"));
    }

    final Object u(AtomicReference atomicReference, long j6, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f12243a.b().t(runnable);
            try {
                atomicReference.wait(j6);
            } catch (InterruptedException unused) {
                C1238o2 c1238o2R = this.f12243a.a().r();
                StringBuilder sb = new StringBuilder(str.length() + 24);
                sb.append("Interrupted waiting for ");
                sb.append(str);
                c1238o2R.a(sb.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f12243a.a().r().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void v(Runnable runnable) {
        l();
        AbstractC0733p.l(runnable);
        F(new R2(this, runnable, true, "Task exception on worker thread"));
    }

    public final void w(Runnable runnable) {
        l();
        AbstractC0733p.l(runnable);
        R2 r22 = new R2(this, runnable, false, "Task exception on network thread");
        synchronized (this.f12607i) {
            try {
                BlockingQueue blockingQueue = this.f12604f;
                blockingQueue.add(r22);
                S2 s22 = this.f12602d;
                if (s22 == null) {
                    S2 s23 = new S2(this, "Measurement Network", blockingQueue);
                    this.f12602d = s23;
                    s23.setUncaughtExceptionHandler(this.f12606h);
                    this.f12602d.start();
                } else {
                    s22.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ S2 x() {
        return this.f12601c;
    }

    final /* synthetic */ void y(S2 s22) {
        this.f12601c = null;
    }

    final /* synthetic */ S2 z() {
        return this.f12602d;
    }
}
