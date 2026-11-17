package W5;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0430f extends F {

    /* renamed from: i, reason: collision with root package name */
    public static final a f5280i = new a(null);

    /* renamed from: j, reason: collision with root package name */
    private static final ReentrantLock f5281j;

    /* renamed from: k, reason: collision with root package name */
    private static final Condition f5282k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f5283l;

    /* renamed from: m, reason: collision with root package name */
    private static final long f5284m;

    /* renamed from: n, reason: collision with root package name */
    private static C0430f f5285n;

    /* renamed from: f, reason: collision with root package name */
    private boolean f5286f;

    /* renamed from: g, reason: collision with root package name */
    private C0430f f5287g;

    /* renamed from: h, reason: collision with root package name */
    private long f5288h;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: W5.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(C0430f c0430f) {
            ReentrantLock reentrantLockF = C0430f.f5280i.f();
            reentrantLockF.lock();
            try {
                if (!c0430f.f5286f) {
                    return false;
                }
                c0430f.f5286f = false;
                for (C0430f c0430f2 = C0430f.f5285n; c0430f2 != null; c0430f2 = c0430f2.f5287g) {
                    if (c0430f2.f5287g == c0430f) {
                        c0430f2.f5287g = c0430f.f5287g;
                        c0430f.f5287g = null;
                        return false;
                    }
                }
                reentrantLockF.unlock();
                return true;
            } finally {
                reentrantLockF.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(C0430f c0430f, long j6, boolean z6) {
            ReentrantLock reentrantLockF = C0430f.f5280i.f();
            reentrantLockF.lock();
            try {
                if (c0430f.f5286f) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                c0430f.f5286f = true;
                if (C0430f.f5285n == null) {
                    C0430f.f5285n = new C0430f();
                    new b().start();
                }
                long jNanoTime = System.nanoTime();
                if (j6 != 0 && z6) {
                    c0430f.f5288h = Math.min(j6, c0430f.c() - jNanoTime) + jNanoTime;
                } else if (j6 != 0) {
                    c0430f.f5288h = j6 + jNanoTime;
                } else {
                    if (!z6) {
                        throw new AssertionError();
                    }
                    c0430f.f5288h = c0430f.c();
                }
                long jY = c0430f.y(jNanoTime);
                C0430f c0430f2 = C0430f.f5285n;
                kotlin.jvm.internal.m.c(c0430f2);
                while (c0430f2.f5287g != null) {
                    C0430f c0430f3 = c0430f2.f5287g;
                    kotlin.jvm.internal.m.c(c0430f3);
                    if (jY < c0430f3.y(jNanoTime)) {
                        break;
                    }
                    c0430f2 = c0430f2.f5287g;
                    kotlin.jvm.internal.m.c(c0430f2);
                }
                c0430f.f5287g = c0430f2.f5287g;
                c0430f2.f5287g = c0430f;
                if (c0430f2 == C0430f.f5285n) {
                    C0430f.f5280i.e().signal();
                }
                S4.v vVar = S4.v.f4429a;
                reentrantLockF.unlock();
            } catch (Throwable th) {
                reentrantLockF.unlock();
                throw th;
            }
        }

        public final C0430f c() throws InterruptedException {
            C0430f c0430f = C0430f.f5285n;
            kotlin.jvm.internal.m.c(c0430f);
            C0430f c0430f2 = c0430f.f5287g;
            if (c0430f2 == null) {
                long jNanoTime = System.nanoTime();
                e().await(C0430f.f5283l, TimeUnit.MILLISECONDS);
                C0430f c0430f3 = C0430f.f5285n;
                kotlin.jvm.internal.m.c(c0430f3);
                if (c0430f3.f5287g != null || System.nanoTime() - jNanoTime < C0430f.f5284m) {
                    return null;
                }
                return C0430f.f5285n;
            }
            long jY = c0430f2.y(System.nanoTime());
            if (jY > 0) {
                e().await(jY, TimeUnit.NANOSECONDS);
                return null;
            }
            C0430f c0430f4 = C0430f.f5285n;
            kotlin.jvm.internal.m.c(c0430f4);
            c0430f4.f5287g = c0430f2.f5287g;
            c0430f2.f5287g = null;
            return c0430f2;
        }

        public final Condition e() {
            return C0430f.f5282k;
        }

        public final ReentrantLock f() {
            return C0430f.f5281j;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: W5.f$b */
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock reentrantLockF;
            C0430f c0430fC;
            while (true) {
                try {
                    a aVar = C0430f.f5280i;
                    reentrantLockF = aVar.f();
                    reentrantLockF.lock();
                    try {
                        c0430fC = aVar.c();
                    } finally {
                        reentrantLockF.unlock();
                    }
                } catch (InterruptedException unused) {
                }
                if (c0430fC == C0430f.f5285n) {
                    C0430f.f5285n = null;
                    return;
                }
                S4.v vVar = S4.v.f4429a;
                reentrantLockF.unlock();
                if (c0430fC != null) {
                    c0430fC.B();
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: W5.f$c */
    public static final class c implements C {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ C f5290n;

        c(C c6) {
            this.f5290n = c6;
        }

        @Override // W5.C, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C0430f c0430f = C0430f.this;
            C c6 = this.f5290n;
            c0430f.v();
            try {
                c6.close();
                S4.v vVar = S4.v.f4429a;
                if (c0430f.w()) {
                    throw c0430f.p(null);
                }
            } catch (IOException e6) {
                if (!c0430f.w()) {
                    throw e6;
                }
                throw c0430f.p(e6);
            } finally {
                c0430f.w();
            }
        }

        @Override // W5.C
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C0430f timeout() {
            return C0430f.this;
        }

        @Override // W5.C, java.io.Flushable
        public void flush() throws IOException {
            C0430f c0430f = C0430f.this;
            C c6 = this.f5290n;
            c0430f.v();
            try {
                c6.flush();
                S4.v vVar = S4.v.f4429a;
                if (c0430f.w()) {
                    throw c0430f.p(null);
                }
            } catch (IOException e6) {
                if (!c0430f.w()) {
                    throw e6;
                }
                throw c0430f.p(e6);
            } finally {
                c0430f.w();
            }
        }

        @Override // W5.C
        public void r(C0432h source, long j6) throws IOException {
            kotlin.jvm.internal.m.f(source, "source");
            AbstractC0429e.b(source.size(), 0L, j6);
            while (true) {
                long j7 = 0;
                if (j6 <= 0) {
                    return;
                }
                z zVar = source.f5293m;
                kotlin.jvm.internal.m.c(zVar);
                while (true) {
                    if (j7 >= 65536) {
                        break;
                    }
                    j7 += zVar.f5342c - zVar.f5341b;
                    if (j7 >= j6) {
                        j7 = j6;
                        break;
                    } else {
                        zVar = zVar.f5345f;
                        kotlin.jvm.internal.m.c(zVar);
                    }
                }
                C0430f c0430f = C0430f.this;
                C c6 = this.f5290n;
                c0430f.v();
                try {
                    try {
                        c6.r(source, j7);
                        S4.v vVar = S4.v.f4429a;
                        if (c0430f.w()) {
                            throw c0430f.p(null);
                        }
                        j6 -= j7;
                    } catch (IOException e6) {
                        if (!c0430f.w()) {
                            throw e6;
                        }
                        throw c0430f.p(e6);
                    }
                } catch (Throwable th) {
                    c0430f.w();
                    throw th;
                }
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f5290n + ')';
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: W5.f$d */
    public static final class d implements E {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ E f5292n;

        d(E e6) {
            this.f5292n = e6;
        }

        @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C0430f c0430f = C0430f.this;
            E e6 = this.f5292n;
            c0430f.v();
            try {
                e6.close();
                S4.v vVar = S4.v.f4429a;
                if (c0430f.w()) {
                    throw c0430f.p(null);
                }
            } catch (IOException e7) {
                if (!c0430f.w()) {
                    throw e7;
                }
                throw c0430f.p(e7);
            } finally {
                c0430f.w();
            }
        }

        @Override // W5.E
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C0430f timeout() {
            return C0430f.this;
        }

        @Override // W5.E
        public long read(C0432h sink, long j6) throws IOException {
            kotlin.jvm.internal.m.f(sink, "sink");
            C0430f c0430f = C0430f.this;
            E e6 = this.f5292n;
            c0430f.v();
            try {
                long j7 = e6.read(sink, j6);
                if (c0430f.w()) {
                    throw c0430f.p(null);
                }
                return j7;
            } catch (IOException e7) {
                if (c0430f.w()) {
                    throw c0430f.p(e7);
                }
                throw e7;
            } finally {
                c0430f.w();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f5292n + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f5281j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        kotlin.jvm.internal.m.e(conditionNewCondition, "lock.newCondition()");
        f5282k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f5283l = millis;
        f5284m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(long j6) {
        return this.f5288h - j6;
    }

    public final E A(E source) {
        kotlin.jvm.internal.m.f(source, "source");
        return new d(source);
    }

    public final IOException p(IOException iOException) {
        return x(iOException);
    }

    public final void v() {
        long jH = h();
        boolean zE = e();
        if (jH != 0 || zE) {
            f5280i.g(this, jH, zE);
        }
    }

    public final boolean w() {
        return f5280i.d(this);
    }

    protected IOException x(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final C z(C sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        return new c(sink);
    }

    protected void B() {
    }
}
