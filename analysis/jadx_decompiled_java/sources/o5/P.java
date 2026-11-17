package o5;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import o5.AbstractC1760e0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class P extends AbstractC1760e0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: u, reason: collision with root package name */
    public static final P f16768u;

    /* renamed from: v, reason: collision with root package name */
    private static final long f16769v;

    static {
        Long l6;
        P p6 = new P();
        f16768u = p6;
        AbstractC1758d0.G0(p6, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l6 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l6 = 1000L;
        }
        f16769v = timeUnit.toNanos(l6.longValue());
    }

    private P() {
    }

    private final synchronized void f1() {
        if (i1()) {
            debugStatus = 3;
            a1();
            kotlin.jvm.internal.m.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread g1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f16768u.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean h1() {
        return debugStatus == 4;
    }

    private final boolean i1() {
        int i6 = debugStatus;
        return i6 == 2 || i6 == 3;
    }

    private final synchronized boolean j1() {
        if (i1()) {
            return false;
        }
        debugStatus = 1;
        kotlin.jvm.internal.m.d(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void k1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // o5.AbstractC1762f0
    protected Thread M0() {
        Thread thread = _thread;
        return thread == null ? g1() : thread;
    }

    @Override // o5.AbstractC1762f0
    protected void N0(long j6, AbstractC1760e0.b bVar) {
        k1();
    }

    @Override // o5.AbstractC1760e0
    public void S0(Runnable runnable) {
        if (h1()) {
            k1();
        }
        super.S0(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zY0;
        N0.f16765a.d(this);
        AbstractC1755c.a();
        try {
            if (!j1()) {
                if (zY0) {
                    return;
                } else {
                    return;
                }
            }
            long j6 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jJ0 = J0();
                if (jJ0 == Long.MAX_VALUE) {
                    AbstractC1755c.a();
                    long jNanoTime = System.nanoTime();
                    if (j6 == Long.MAX_VALUE) {
                        j6 = f16769v + jNanoTime;
                    }
                    long j7 = j6 - jNanoTime;
                    if (j7 <= 0) {
                        _thread = null;
                        f1();
                        AbstractC1755c.a();
                        if (Y0()) {
                            return;
                        }
                        M0();
                        return;
                    }
                    jJ0 = j5.d.g(jJ0, j7);
                } else {
                    j6 = Long.MAX_VALUE;
                }
                if (jJ0 > 0) {
                    if (i1()) {
                        _thread = null;
                        f1();
                        AbstractC1755c.a();
                        if (Y0()) {
                            return;
                        }
                        M0();
                        return;
                    }
                    AbstractC1755c.a();
                    LockSupport.parkNanos(this, jJ0);
                }
            }
        } finally {
            _thread = null;
            f1();
            AbstractC1755c.a();
            if (!Y0()) {
                M0();
            }
        }
    }

    @Override // o5.AbstractC1760e0, o5.AbstractC1758d0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // o5.H
    public String toString() {
        return "DefaultExecutor";
    }
}
