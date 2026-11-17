package androidx.concurrent.futures;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements com.google.common.util.concurrent.d {

    /* renamed from: p, reason: collision with root package name */
    static final boolean f7786p = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: q, reason: collision with root package name */
    private static final Logger f7787q = Logger.getLogger(a.class.getName());

    /* renamed from: r, reason: collision with root package name */
    static final b f7788r;

    /* renamed from: s, reason: collision with root package name */
    private static final Object f7789s;

    /* renamed from: m, reason: collision with root package name */
    volatile Object f7790m;

    /* renamed from: n, reason: collision with root package name */
    volatile e f7791n;

    /* renamed from: o, reason: collision with root package name */
    volatile h f7792o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, h hVar, h hVar2);

        abstract void d(h hVar, h hVar2);

        abstract void e(h hVar, Thread thread);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c {

        /* renamed from: c, reason: collision with root package name */
        static final c f7793c;

        /* renamed from: d, reason: collision with root package name */
        static final c f7794d;

        /* renamed from: a, reason: collision with root package name */
        final boolean f7795a;

        /* renamed from: b, reason: collision with root package name */
        final Throwable f7796b;

        static {
            if (a.f7786p) {
                f7794d = null;
                f7793c = null;
            } else {
                f7794d = new c(false, null);
                f7793c = new c(true, null);
            }
        }

        c(boolean z6, Throwable th) {
            this.f7795a = z6;
            this.f7796b = th;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class d {

        /* renamed from: b, reason: collision with root package name */
        static final d f7797b = new d(new C0146a("Failure occurred while trying to finish a future."));

        /* renamed from: a, reason: collision with root package name */
        final Throwable f7798a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.concurrent.futures.a$d$a, reason: collision with other inner class name */
        class C0146a extends Throwable {
            C0146a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f7798a = (Throwable) a.n(th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class e {

        /* renamed from: d, reason: collision with root package name */
        static final e f7799d = new e(null, null);

        /* renamed from: a, reason: collision with root package name */
        final Runnable f7800a;

        /* renamed from: b, reason: collision with root package name */
        final Executor f7801b;

        /* renamed from: c, reason: collision with root package name */
        e f7802c;

        e(Runnable runnable, Executor executor) {
            this.f7800a = runnable;
            this.f7801b = executor;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class f extends b {

        /* renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f7803a;

        /* renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f7804b;

        /* renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f7805c;

        /* renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f7806d;

        /* renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f7807e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f7803a = atomicReferenceFieldUpdater;
            this.f7804b = atomicReferenceFieldUpdater2;
            this.f7805c = atomicReferenceFieldUpdater3;
            this.f7806d = atomicReferenceFieldUpdater4;
            this.f7807e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f7806d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f7807e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            return androidx.concurrent.futures.b.a(this.f7805c, aVar, hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            this.f7804b.lazySet(hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            this.f7803a.lazySet(hVar, thread);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class g extends b {
        g() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f7791n != eVar) {
                        return false;
                    }
                    aVar.f7791n = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f7790m != obj) {
                        return false;
                    }
                    aVar.f7790m = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f7792o != hVar) {
                        return false;
                    }
                    aVar.f7792o = hVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            hVar.f7810b = hVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            hVar.f7809a = thread;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class h {

        /* renamed from: c, reason: collision with root package name */
        static final h f7808c = new h(false);

        /* renamed from: a, reason: collision with root package name */
        volatile Thread f7809a;

        /* renamed from: b, reason: collision with root package name */
        volatile h f7810b;

        h(boolean z6) {
        }

        void a(h hVar) {
            a.f7788r.d(this, hVar);
        }

        void b() {
            Thread thread = this.f7809a;
            if (thread != null) {
                this.f7809a = null;
                LockSupport.unpark(thread);
            }
        }

        h() {
            a.f7788r.e(this, Thread.currentThread());
        }
    }

    static {
        b gVar;
        try {
            gVar = new f(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, h.class, "o"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "n"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "m"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gVar = new g();
        }
        f7788r = gVar;
        if (th != null) {
            f7787q.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f7789s = new Object();
    }

    protected a() {
    }

    private void i(StringBuilder sb) {
        try {
            Object objS = s(this);
            sb.append("SUCCESS, result=[");
            sb.append(z(objS));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e6) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e6.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e7) {
            sb.append("FAILURE, cause=[");
            sb.append(e7.getCause());
            sb.append("]");
        }
    }

    private static CancellationException m(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static Object n(Object obj) {
        obj.getClass();
        return obj;
    }

    private e o(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f7791n;
        } while (!f7788r.a(this, eVar2, e.f7799d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f7802c;
            eVar4.f7802c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void p(a aVar) {
        aVar.v();
        aVar.j();
        e eVarO = aVar.o(null);
        while (eVarO != null) {
            e eVar = eVarO.f7802c;
            q(eVarO.f7800a, eVarO.f7801b);
            eVarO = eVar;
        }
    }

    private static void q(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e6) {
            f7787q.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e6);
        }
    }

    private Object r(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m("Task was cancelled.", ((c) obj).f7796b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f7798a);
        }
        if (obj == f7789s) {
            return null;
        }
        return obj;
    }

    static Object s(Future future) {
        Object obj;
        boolean z6 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z6 = true;
            } catch (Throwable th) {
                if (z6) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void v() {
        h hVar;
        do {
            hVar = this.f7792o;
        } while (!f7788r.c(this, hVar, h.f7808c));
        while (hVar != null) {
            hVar.b();
            hVar = hVar.f7810b;
        }
    }

    private void w(h hVar) {
        hVar.f7809a = null;
        while (true) {
            h hVar2 = this.f7792o;
            if (hVar2 == h.f7808c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f7810b;
                if (hVar2.f7809a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f7810b = hVar4;
                    if (hVar3.f7809a == null) {
                        break;
                    }
                } else if (!f7788r.c(this, hVar2, hVar4)) {
                    break;
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    private String z(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    protected final boolean A() {
        Object obj = this.f7790m;
        return (obj instanceof c) && ((c) obj).f7795a;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z6) {
        Object obj = this.f7790m;
        if (obj == null) {
            if (f7788r.b(this, obj, f7786p ? new c(z6, new CancellationException("Future.cancel() was called.")) : z6 ? c.f7793c : c.f7794d)) {
                if (z6) {
                    t();
                }
                p(this);
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.util.concurrent.d
    public final void e(Runnable runnable, Executor executor) {
        n(runnable);
        n(executor);
        e eVar = this.f7791n;
        if (eVar != e.f7799d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f7802c = eVar;
                if (f7788r.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f7791n;
                }
            } while (eVar != e.f7799d);
        }
        q(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j6);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f7790m;
        if (obj != null) {
            return r(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.f7792o;
            if (hVar != h.f7808c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f7788r.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                w(hVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f7790m;
                            if (obj2 != null) {
                                return r(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        w(hVar2);
                    } else {
                        hVar = this.f7792o;
                    }
                } while (hVar != h.f7808c);
            }
            return r(this.f7790m);
        }
        while (nanos > 0) {
            Object obj3 = this.f7790m;
            if (obj3 != null) {
                return r(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j6 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j7 = -nanos;
            long jConvert = timeUnit.convert(j7, TimeUnit.NANOSECONDS);
            long nanos2 = j7 - timeUnit.toNanos(jConvert);
            boolean z6 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z6) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z6) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7790m instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f7790m != null;
    }

    public String toString() {
        String strU;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            try {
                strU = u();
            } catch (RuntimeException e6) {
                strU = "Exception thrown from implementation: " + e6.getClass();
            }
            if (strU != null && !strU.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strU);
                sb.append("]");
            } else if (isDone()) {
                i(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String u() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean x(Object obj) {
        if (obj == null) {
            obj = f7789s;
        }
        if (!f7788r.b(this, null, obj)) {
            return false;
        }
        p(this);
        return true;
    }

    protected boolean y(Throwable th) {
        if (!f7788r.b(this, null, new d((Throwable) n(th)))) {
            return false;
        }
        p(this);
        return true;
    }

    protected void j() {
    }

    protected void t() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f7790m;
            if (obj2 != null) {
                return r(obj2);
            }
            h hVar = this.f7792o;
            if (hVar != h.f7808c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f7788r.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f7790m;
                            } else {
                                w(hVar2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return r(obj);
                    }
                    hVar = this.f7792o;
                } while (hVar != h.f7808c);
            }
            return r(this.f7790m);
        }
        throw new InterruptedException();
    }
}
