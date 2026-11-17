package Q2;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import o3.C1746a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class s implements o3.d, o3.c {

    /* renamed from: a, reason: collision with root package name */
    private final Map f4059a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private Queue f4060b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    private final Executor f4061c;

    s(Executor executor) {
        this.f4061c = executor;
    }

    private synchronized Set g(C1746a c1746a) {
        Map map;
        try {
            map = (Map) this.f4059a.get(c1746a.b());
        } catch (Throwable th) {
            throw th;
        }
        return map == null ? Collections.EMPTY_SET : map.entrySet();
    }

    @Override // o3.c
    public void a(final C1746a c1746a) {
        z.b(c1746a);
        synchronized (this) {
            try {
                Queue queue = this.f4060b;
                if (queue != null) {
                    queue.add(c1746a);
                    return;
                }
                for (final Map.Entry entry : g(c1746a)) {
                    ((Executor) entry.getValue()).execute(new Runnable() { // from class: Q2.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((o3.b) entry.getKey()).a(c1746a);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o3.d
    public void b(Class cls, o3.b bVar) {
        d(cls, this.f4061c, bVar);
    }

    @Override // o3.d
    public synchronized void c(Class cls, o3.b bVar) {
        z.b(cls);
        z.b(bVar);
        if (this.f4059a.containsKey(cls)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f4059a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.f4059a.remove(cls);
            }
        }
    }

    @Override // o3.d
    public synchronized void d(Class cls, Executor executor, o3.b bVar) {
        try {
            z.b(cls);
            z.b(bVar);
            z.b(executor);
            if (!this.f4059a.containsKey(cls)) {
                this.f4059a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f4059a.get(cls)).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    void f() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f4060b;
                if (queue != null) {
                    this.f4060b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                a((C1746a) it.next());
            }
        }
    }
}
