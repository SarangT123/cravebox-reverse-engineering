package H5;

import M5.e;
import T4.AbstractC0390o;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    private Runnable f2323c;

    /* renamed from: d, reason: collision with root package name */
    private ExecutorService f2324d;

    /* renamed from: a, reason: collision with root package name */
    private int f2321a = 64;

    /* renamed from: b, reason: collision with root package name */
    private int f2322b = 5;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayDeque f2325e = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private final ArrayDeque f2326f = new ArrayDeque();

    /* renamed from: g, reason: collision with root package name */
    private final ArrayDeque f2327g = new ArrayDeque();

    private final e.a e(String str) {
        Iterator it = this.f2326f.iterator();
        while (it.hasNext()) {
            e.a aVar = (e.a) it.next();
            if (kotlin.jvm.internal.m.b(aVar.d(), str)) {
                return aVar;
            }
        }
        Iterator it2 = this.f2325e.iterator();
        while (it2.hasNext()) {
            e.a aVar2 = (e.a) it2.next();
            if (kotlin.jvm.internal.m.b(aVar2.d(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    private final void f(Deque deque, Object obj) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f2323c;
            S4.v vVar = S4.v.f4429a;
        }
        if (i() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private final boolean i() {
        int i6;
        boolean z6;
        if (I5.c.f2532h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            kotlin.jvm.internal.m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f2325e.iterator();
                kotlin.jvm.internal.m.e(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    e.a asyncCall = (e.a) it.next();
                    if (this.f2326f.size() >= this.f2321a) {
                        break;
                    }
                    if (asyncCall.c().get() < this.f2322b) {
                        it.remove();
                        asyncCall.c().incrementAndGet();
                        kotlin.jvm.internal.m.e(asyncCall, "asyncCall");
                        arrayList.add(asyncCall);
                        this.f2326f.add(asyncCall);
                    }
                }
                z6 = l() > 0;
                S4.v vVar = S4.v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i6 = 0; i6 < size; i6++) {
            ((e.a) arrayList.get(i6)).a(d());
        }
        return z6;
    }

    public final ExecutorService a() {
        return d();
    }

    public final void b(e.a call) {
        e.a aVarE;
        kotlin.jvm.internal.m.f(call, "call");
        synchronized (this) {
            try {
                this.f2325e.add(call);
                if (!call.b().o() && (aVarE = e(call.d())) != null) {
                    call.e(aVarE);
                }
                S4.v vVar = S4.v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
        i();
    }

    public final synchronized void c(M5.e call) {
        kotlin.jvm.internal.m.f(call, "call");
        this.f2327g.add(call);
    }

    public final synchronized ExecutorService d() {
        ExecutorService executorService;
        try {
            if (this.f2324d == null) {
                this.f2324d = new ThreadPoolExecutor(0, ViewDefaults.NUMBER_OF_LINES, 60L, TimeUnit.SECONDS, new SynchronousQueue(), I5.c.K(I5.c.f2533i + " Dispatcher", false));
            }
            executorService = this.f2324d;
            kotlin.jvm.internal.m.c(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final void g(e.a call) {
        kotlin.jvm.internal.m.f(call, "call");
        call.c().decrementAndGet();
        f(this.f2326f, call);
    }

    public final void h(M5.e call) {
        kotlin.jvm.internal.m.f(call, "call");
        f(this.f2327g, call);
    }

    public final synchronized List j() {
        List listUnmodifiableList;
        try {
            ArrayDeque arrayDeque = this.f2325e;
            ArrayList arrayList = new ArrayList(AbstractC0390o.q(arrayDeque, 10));
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                arrayList.add(((e.a) it.next()).b());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.m.e(listUnmodifiableList, "Collections.unmodifiable…yncCalls.map { it.call })");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized List k() {
        List listUnmodifiableList;
        try {
            ArrayDeque arrayDeque = this.f2327g;
            ArrayDeque arrayDeque2 = this.f2326f;
            ArrayList arrayList = new ArrayList(AbstractC0390o.q(arrayDeque2, 10));
            Iterator it = arrayDeque2.iterator();
            while (it.hasNext()) {
                arrayList.add(((e.a) it.next()).b());
            }
            listUnmodifiableList = Collections.unmodifiableList(AbstractC0390o.X(arrayDeque, arrayList));
            kotlin.jvm.internal.m.e(listUnmodifiableList, "Collections.unmodifiable…yncCalls.map { it.call })");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized int l() {
        return this.f2326f.size() + this.f2327g.size();
    }
}
