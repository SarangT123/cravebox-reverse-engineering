package L5;

import S4.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private boolean f3134a;

    /* renamed from: b, reason: collision with root package name */
    private a f3135b;

    /* renamed from: c, reason: collision with root package name */
    private final List f3136c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3137d;

    /* renamed from: e, reason: collision with root package name */
    private final e f3138e;

    /* renamed from: f, reason: collision with root package name */
    private final String f3139f;

    public d(e taskRunner, String name) {
        m.f(taskRunner, "taskRunner");
        m.f(name, "name");
        this.f3138e = taskRunner;
        this.f3139f = name;
        this.f3136c = new ArrayList();
    }

    public static /* synthetic */ void j(d dVar, a aVar, long j6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            j6 = 0;
        }
        dVar.i(aVar, j6);
    }

    public final void a() {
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
        synchronized (this.f3138e) {
            try {
                if (b()) {
                    this.f3138e.h(this);
                }
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        a aVar = this.f3135b;
        if (aVar != null) {
            m.c(aVar);
            if (aVar.a()) {
                this.f3137d = true;
            }
        }
        boolean z6 = false;
        for (int size = this.f3136c.size() - 1; size >= 0; size--) {
            if (((a) this.f3136c.get(size)).a()) {
                a aVar2 = (a) this.f3136c.get(size);
                if (e.f3142j.a().isLoggable(Level.FINE)) {
                    b.c(aVar2, this, "canceled");
                }
                this.f3136c.remove(size);
                z6 = true;
            }
        }
        return z6;
    }

    public final a c() {
        return this.f3135b;
    }

    public final boolean d() {
        return this.f3137d;
    }

    public final List e() {
        return this.f3136c;
    }

    public final String f() {
        return this.f3139f;
    }

    public final boolean g() {
        return this.f3134a;
    }

    public final e h() {
        return this.f3138e;
    }

    public final void i(a task, long j6) {
        m.f(task, "task");
        synchronized (this.f3138e) {
            if (!this.f3134a) {
                if (k(task, j6, false)) {
                    this.f3138e.h(this);
                }
                v vVar = v.f4429a;
            } else if (task.a()) {
                if (e.f3142j.a().isLoggable(Level.FINE)) {
                    b.c(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (e.f3142j.a().isLoggable(Level.FINE)) {
                    b.c(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean k(a task, long j6, boolean z6) {
        String str;
        m.f(task, "task");
        task.e(this);
        long jB = this.f3138e.g().b();
        long j7 = jB + j6;
        int iIndexOf = this.f3136c.indexOf(task);
        if (iIndexOf != -1) {
            if (task.c() <= j7) {
                if (e.f3142j.a().isLoggable(Level.FINE)) {
                    b.c(task, this, "already scheduled");
                }
                return false;
            }
            this.f3136c.remove(iIndexOf);
        }
        task.g(j7);
        if (e.f3142j.a().isLoggable(Level.FINE)) {
            if (z6) {
                str = "run again after " + b.b(j7 - jB);
            } else {
                str = "scheduled after " + b.b(j7 - jB);
            }
            b.c(task, this, str);
        }
        Iterator it = this.f3136c.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((a) it.next()).c() - jB > j6) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f3136c.size();
        }
        this.f3136c.add(size, task);
        return size == 0;
    }

    public final void l(a aVar) {
        this.f3135b = aVar;
    }

    public final void m(boolean z6) {
        this.f3137d = z6;
    }

    public final void n() {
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
        synchronized (this.f3138e) {
            try {
                this.f3134a = true;
                if (b()) {
                    this.f3138e.h(this);
                }
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return this.f3139f;
    }
}
