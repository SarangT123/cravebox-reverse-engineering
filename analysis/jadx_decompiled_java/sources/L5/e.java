package L5;

import S4.v;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: i, reason: collision with root package name */
    private static final Logger f3141i;

    /* renamed from: a, reason: collision with root package name */
    private int f3143a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3144b;

    /* renamed from: c, reason: collision with root package name */
    private long f3145c;

    /* renamed from: d, reason: collision with root package name */
    private final List f3146d;

    /* renamed from: e, reason: collision with root package name */
    private final List f3147e;

    /* renamed from: f, reason: collision with root package name */
    private final Runnable f3148f;

    /* renamed from: g, reason: collision with root package name */
    private final a f3149g;

    /* renamed from: j, reason: collision with root package name */
    public static final b f3142j = new b(null);

    /* renamed from: h, reason: collision with root package name */
    public static final e f3140h = new e(new c(I5.c.K(I5.c.f2533i + " TaskRunner", true)));

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        long b();

        void c(e eVar);

        void d(e eVar, long j6);

        void execute(Runnable runnable);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        public final Logger a() {
            return e.f3141i;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c implements a {

        /* renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f3150a;

        public c(ThreadFactory threadFactory) {
            m.f(threadFactory, "threadFactory");
            this.f3150a = new ThreadPoolExecutor(0, ViewDefaults.NUMBER_OF_LINES, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // L5.e.a
        public long b() {
            return System.nanoTime();
        }

        @Override // L5.e.a
        public void c(e taskRunner) {
            m.f(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // L5.e.a
        public void d(e taskRunner, long j6) throws InterruptedException {
            m.f(taskRunner, "taskRunner");
            long j7 = j6 / 1000000;
            long j8 = j6 - (1000000 * j7);
            if (j7 > 0 || j6 > 0) {
                taskRunner.wait(j7, (int) j8);
            }
        }

        @Override // L5.e.a
        public void execute(Runnable runnable) {
            m.f(runnable, "runnable");
            this.f3150a.execute(runnable);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            L5.a aVarD;
            long jB;
            while (true) {
                synchronized (e.this) {
                    aVarD = e.this.d();
                }
                if (aVarD == null) {
                    return;
                }
                L5.d dVarD = aVarD.d();
                m.c(dVarD);
                boolean zIsLoggable = e.f3142j.a().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jB = dVarD.h().g().b();
                    L5.b.c(aVarD, dVarD, "starting");
                } else {
                    jB = -1;
                }
                try {
                    try {
                        e.this.j(aVarD);
                        v vVar = v.f4429a;
                        if (zIsLoggable) {
                            L5.b.c(aVarD, dVarD, "finished run in " + L5.b.b(dVarD.h().g().b() - jB));
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    if (zIsLoggable) {
                        L5.b.c(aVarD, dVarD, "failed a run in " + L5.b.b(dVarD.h().g().b() - jB));
                    }
                    throw th;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        m.e(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        f3141i = logger;
    }

    public e(a backend) {
        m.f(backend, "backend");
        this.f3149g = backend;
        this.f3143a = 10000;
        this.f3146d = new ArrayList();
        this.f3147e = new ArrayList();
        this.f3148f = new d();
    }

    private final void c(L5.a aVar, long j6) {
        if (I5.c.f2532h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        L5.d dVarD = aVar.d();
        m.c(dVarD);
        if (!(dVarD.c() == aVar)) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zD = dVarD.d();
        dVarD.m(false);
        dVarD.l(null);
        this.f3146d.remove(dVarD);
        if (j6 != -1 && !zD && !dVarD.g()) {
            dVarD.k(aVar, j6, true);
        }
        if (dVarD.e().isEmpty()) {
            return;
        }
        this.f3147e.add(dVarD);
    }

    private final void e(L5.a aVar) {
        if (!I5.c.f2532h || Thread.holdsLock(this)) {
            aVar.g(-1L);
            L5.d dVarD = aVar.d();
            m.c(dVarD);
            dVarD.e().remove(aVar);
            this.f3147e.remove(dVarD);
            dVarD.l(aVar);
            this.f3146d.add(dVarD);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        m.e(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(L5.a aVar) {
        if (I5.c.f2532h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        Thread currentThread = Thread.currentThread();
        m.e(currentThread, "currentThread");
        String name = currentThread.getName();
        currentThread.setName(aVar.b());
        try {
            long jF = aVar.f();
            synchronized (this) {
                c(aVar, jF);
                v vVar = v.f4429a;
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                c(aVar, -1L);
                v vVar2 = v.f4429a;
                currentThread.setName(name);
                throw th;
            }
        }
    }

    public final L5.a d() {
        boolean z6;
        if (I5.c.f2532h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        while (!this.f3147e.isEmpty()) {
            long jB = this.f3149g.b();
            Iterator it = this.f3147e.iterator();
            long jMin = Long.MAX_VALUE;
            L5.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z6 = false;
                    break;
                }
                L5.a aVar2 = (L5.a) ((L5.d) it.next()).e().get(0);
                long jMax = Math.max(0L, aVar2.c() - jB);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z6 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                e(aVar);
                if (z6 || (!this.f3144b && !this.f3147e.isEmpty())) {
                    this.f3149g.execute(this.f3148f);
                }
                return aVar;
            }
            if (this.f3144b) {
                if (jMin < this.f3145c - jB) {
                    this.f3149g.c(this);
                }
                return null;
            }
            this.f3144b = true;
            this.f3145c = jB + jMin;
            try {
                try {
                    this.f3149g.d(this, jMin);
                } catch (InterruptedException unused) {
                    f();
                }
            } finally {
                this.f3144b = false;
            }
        }
        return null;
    }

    public final void f() {
        for (int size = this.f3146d.size() - 1; size >= 0; size--) {
            ((L5.d) this.f3146d.get(size)).b();
        }
        for (int size2 = this.f3147e.size() - 1; size2 >= 0; size2--) {
            L5.d dVar = (L5.d) this.f3147e.get(size2);
            dVar.b();
            if (dVar.e().isEmpty()) {
                this.f3147e.remove(size2);
            }
        }
    }

    public final a g() {
        return this.f3149g;
    }

    public final void h(L5.d taskQueue) {
        m.f(taskQueue, "taskQueue");
        if (I5.c.f2532h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (taskQueue.c() == null) {
            if (taskQueue.e().isEmpty()) {
                this.f3147e.remove(taskQueue);
            } else {
                I5.c.a(this.f3147e, taskQueue);
            }
        }
        if (this.f3144b) {
            this.f3149g.c(this);
        } else {
            this.f3149g.execute(this.f3148f);
        }
    }

    public final L5.d i() {
        int i6;
        synchronized (this) {
            i6 = this.f3143a;
            this.f3143a = i6 + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i6);
        return new L5.d(this, sb.toString());
    }
}
