package A0;

import android.util.Pair;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements A0.c {

    /* renamed from: a, reason: collision with root package name */
    private Map f17a;

    /* renamed from: d, reason: collision with root package name */
    private Object f20d = null;

    /* renamed from: e, reason: collision with root package name */
    private Throwable f21e = null;

    /* renamed from: f, reason: collision with root package name */
    private float f22f = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    private boolean f19c = false;

    /* renamed from: b, reason: collision with root package name */
    private d f18b = d.IN_PROGRESS;

    /* renamed from: g, reason: collision with root package name */
    private final ConcurrentLinkedQueue f23g = new ConcurrentLinkedQueue();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: A0.a$a, reason: collision with other inner class name */
    class RunnableC0001a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f24m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ e f25n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f26o;

        RunnableC0001a(boolean z6, e eVar, boolean z7) {
            this.f24m = z6;
            this.f25n = eVar;
            this.f26o = z7;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f24m) {
                this.f25n.onFailure(a.this);
            } else if (this.f26o) {
                this.f25n.onCancellation(a.this);
            } else {
                this.f25n.onNewResult(a.this);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ e f28m;

        b(e eVar) {
            this.f28m = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f28m.onProgressUpdate(a.this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface c {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private enum d {
        IN_PROGRESS,
        SUCCESS,
        FAILURE
    }

    protected a() {
    }

    public static c h() {
        return null;
    }

    private void l() {
        boolean zI = i();
        boolean zV = v();
        Iterator it = this.f23g.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            k((e) pair.first, (Executor) pair.second, zI, zV);
        }
    }

    private synchronized boolean q(Throwable th, Map map) {
        if (!this.f19c && this.f18b == d.IN_PROGRESS) {
            this.f18b = d.FAILURE;
            this.f21e = th;
            this.f17a = map;
            return true;
        }
        return false;
    }

    private synchronized boolean s(float f6) {
        if (!this.f19c && this.f18b == d.IN_PROGRESS) {
            if (f6 < this.f22f) {
                return false;
            }
            this.f22f = f6;
            return true;
        }
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0019 -> B:32:0x003a). Please report as a decompilation issue!!! */
    private boolean u(Object obj, boolean z6) {
        Object obj2;
        Object obj3 = null;
        try {
            synchronized (this) {
                try {
                    try {
                        if (!this.f19c && this.f18b == d.IN_PROGRESS) {
                            if (z6) {
                                this.f18b = d.SUCCESS;
                                this.f22f = 1.0f;
                            }
                            Object obj4 = this.f20d;
                            if (obj4 != obj) {
                                try {
                                    this.f20d = obj;
                                    obj2 = obj4;
                                } catch (Throwable th) {
                                    th = th;
                                    obj3 = obj4;
                                    throw th;
                                }
                            } else {
                                obj2 = null;
                            }
                            return true;
                        }
                        if (obj != null) {
                            g(obj);
                        }
                        return false;
                    } catch (Throwable th2) {
                        obj3 = obj;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } finally {
            if (obj3 != null) {
                g(obj3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean v() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.j()     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L11
            boolean r0 = r1.b()     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            r0 = 1
            goto L12
        Lf:
            r0 = move-exception
            goto L14
        L11:
            r0 = 0
        L12:
            monitor-exit(r1)
            return r0
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.a.v():boolean");
    }

    @Override // A0.c
    public synchronized boolean a() {
        return this.f20d != null;
    }

    @Override // A0.c
    public synchronized boolean b() {
        return this.f18b != d.IN_PROGRESS;
    }

    @Override // A0.c
    public synchronized Throwable c() {
        return this.f21e;
    }

    @Override // A0.c
    public boolean close() {
        synchronized (this) {
            try {
                if (this.f19c) {
                    return false;
                }
                this.f19c = true;
                Object obj = this.f20d;
                this.f20d = null;
                if (obj != null) {
                    g(obj);
                }
                if (!b()) {
                    l();
                }
                synchronized (this) {
                    this.f23g.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A0.c
    public synchronized float d() {
        return this.f22f;
    }

    @Override // A0.c
    public boolean e() {
        return false;
    }

    @Override // A0.c
    public void f(e eVar, Executor executor) {
        AbstractC1825k.g(eVar);
        AbstractC1825k.g(executor);
        synchronized (this) {
            try {
                if (this.f19c) {
                    return;
                }
                if (this.f18b == d.IN_PROGRESS) {
                    this.f23g.add(Pair.create(eVar, executor));
                }
                boolean z6 = a() || b() || v();
                if (z6) {
                    k(eVar, executor, i(), v());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A0.c
    public Map getExtras() {
        return this.f17a;
    }

    @Override // A0.c
    public synchronized Object getResult() {
        return this.f20d;
    }

    public synchronized boolean i() {
        return this.f18b == d.FAILURE;
    }

    public synchronized boolean j() {
        return this.f19c;
    }

    protected void k(e eVar, Executor executor, boolean z6, boolean z7) {
        RunnableC0001a runnableC0001a = new RunnableC0001a(z6, eVar, z7);
        h();
        executor.execute(runnableC0001a);
    }

    protected void m() {
        Iterator it = this.f23g.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ((Executor) pair.second).execute(new b((e) pair.first));
        }
    }

    protected void n(Map map) {
        this.f17a = map;
    }

    protected boolean o(Throwable th) {
        return p(th, null);
    }

    protected boolean p(Throwable th, Map map) {
        boolean zQ = q(th, map);
        if (zQ) {
            l();
        }
        return zQ;
    }

    protected boolean r(float f6) {
        boolean zS = s(f6);
        if (zS) {
            m();
        }
        return zS;
    }

    protected boolean t(Object obj, boolean z6, Map map) {
        n(map);
        boolean zU = u(obj, z6);
        if (zU) {
            l();
        }
        return zU;
    }

    protected void g(Object obj) {
    }
}
