package L;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class c {

    /* renamed from: q, reason: collision with root package name */
    private static Handler f2935q;

    /* renamed from: n, reason: collision with root package name */
    private volatile e f2937n = e.PENDING;

    /* renamed from: o, reason: collision with root package name */
    final AtomicBoolean f2938o = new AtomicBoolean();

    /* renamed from: p, reason: collision with root package name */
    final AtomicBoolean f2939p = new AtomicBoolean();

    /* renamed from: m, reason: collision with root package name */
    private final FutureTask f2936m = new b(new a());

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            c.this.f2939p.set(true);
            Object objB = null;
            try {
                Process.setThreadPriority(10);
                objB = c.this.b();
                Binder.flushPendingCommands();
                return objB;
            } finally {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends FutureTask {
        b(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                c.this.j(get());
            } catch (InterruptedException e6) {
                Log.w("AsyncTask", e6);
            } catch (CancellationException unused) {
                c.this.j(null);
            } catch (ExecutionException e7) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e7.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: L.c$c, reason: collision with other inner class name */
    class RunnableC0065c implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Object f2942m;

        RunnableC0065c(Object obj) {
            this.f2942m = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.d(this.f2942m);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2944a;

        static {
            int[] iArr = new int[e.values().length];
            f2944a = iArr;
            try {
                iArr[e.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2944a[e.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum e {
        PENDING,
        RUNNING,
        FINISHED
    }

    c() {
    }

    private static Handler e() {
        Handler handler;
        synchronized (c.class) {
            try {
                if (f2935q == null) {
                    f2935q = new Handler(Looper.getMainLooper());
                }
                handler = f2935q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final boolean a(boolean z6) {
        this.f2938o.set(true);
        return this.f2936m.cancel(z6);
    }

    protected abstract Object b();

    public final void c(Executor executor) {
        if (this.f2937n == e.PENDING) {
            this.f2937n = e.RUNNING;
            executor.execute(this.f2936m);
            return;
        }
        int i6 = d.f2944a[this.f2937n.ordinal()];
        if (i6 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i6 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    void d(Object obj) {
        if (f()) {
            g(obj);
        } else {
            h(obj);
        }
        this.f2937n = e.FINISHED;
    }

    public final boolean f() {
        return this.f2938o.get();
    }

    protected abstract void g(Object obj);

    protected abstract void h(Object obj);

    void i(Object obj) {
        e().post(new RunnableC0065c(obj));
    }

    void j(Object obj) {
        if (this.f2939p.get()) {
            return;
        }
        i(obj);
    }
}
