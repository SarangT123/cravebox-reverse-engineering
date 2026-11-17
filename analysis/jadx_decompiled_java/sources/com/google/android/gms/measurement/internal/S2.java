package com.google.android.gms.measurement.internal;

import android.os.Process;
import c2.AbstractC0733p;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class S2 extends Thread {

    /* renamed from: m, reason: collision with root package name */
    private final Object f12582m;

    /* renamed from: n, reason: collision with root package name */
    private final BlockingQueue f12583n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f12584o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ T2 f12585p;

    public S2(T2 t22, String str, BlockingQueue blockingQueue) {
        Objects.requireNonNull(t22);
        this.f12585p = t22;
        this.f12584o = false;
        AbstractC0733p.l(str);
        AbstractC0733p.l(blockingQueue);
        this.f12582m = new Object();
        this.f12583n = blockingQueue;
        setName(str);
    }

    private final void b() {
        T2 t22 = this.f12585p;
        synchronized (t22.B()) {
            try {
                if (!this.f12584o) {
                    t22.C().release();
                    t22.B().notifyAll();
                    if (this == t22.x()) {
                        t22.y(null);
                    } else if (this == t22.z()) {
                        t22.A(null);
                    } else {
                        t22.f12243a.a().o().a("Current scheduler thread is neither worker nor network");
                    }
                    this.f12584o = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c(InterruptedException interruptedException) {
        this.f12585p.f12243a.a().r().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void a() {
        Object obj = this.f12582m;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws InterruptedException {
        boolean z6 = false;
        while (!z6) {
            try {
                this.f12585p.C().acquire();
                z6 = true;
            } catch (InterruptedException e6) {
                c(e6);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f12583n;
                R2 r22 = (R2) blockingQueue.poll();
                if (r22 != null) {
                    Process.setThreadPriority(true != r22.f12563n ? 10 : threadPriority);
                    r22.run();
                } else {
                    Object obj = this.f12582m;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.f12585p.D();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e7) {
                                c(e7);
                            }
                        }
                    }
                    synchronized (this.f12585p.B()) {
                        if (this.f12583n.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
