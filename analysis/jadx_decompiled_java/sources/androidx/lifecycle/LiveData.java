package androidx.lifecycle;

import androidx.lifecycle.AbstractC0631g;
import java.util.Map;
import k.C1618b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class LiveData {

    /* renamed from: k, reason: collision with root package name */
    static final Object f9124k = new Object();

    /* renamed from: a, reason: collision with root package name */
    final Object f9125a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private C1618b f9126b = new C1618b();

    /* renamed from: c, reason: collision with root package name */
    int f9127c = 0;

    /* renamed from: d, reason: collision with root package name */
    private boolean f9128d;

    /* renamed from: e, reason: collision with root package name */
    private volatile Object f9129e;

    /* renamed from: f, reason: collision with root package name */
    volatile Object f9130f;

    /* renamed from: g, reason: collision with root package name */
    private int f9131g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9132h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f9133i;

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f9134j;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class LifecycleBoundObserver extends androidx.lifecycle.LiveData.c implements InterfaceC0634j {

        /* renamed from: q, reason: collision with root package name */
        final l f9135q;

        LifecycleBoundObserver(l lVar, q qVar) {
            super(qVar);
            this.f9135q = lVar;
        }

        @Override // androidx.lifecycle.InterfaceC0634j
        public void c(l lVar, AbstractC0631g.a aVar) {
            AbstractC0631g.b bVarB = this.f9135q.getLifecycle().b();
            if (bVarB == AbstractC0631g.b.DESTROYED) {
                LiveData.this.m(this.f9139m);
                return;
            }
            AbstractC0631g.b bVar = null;
            while (bVar != bVarB) {
                g(k());
                bVar = bVarB;
                bVarB = this.f9135q.getLifecycle().b();
            }
        }

        void i() {
            this.f9135q.getLifecycle().c(this);
        }

        boolean j(l lVar) {
            return this.f9135q == lVar;
        }

        boolean k() {
            return this.f9135q.getLifecycle().b().i(AbstractC0631g.b.STARTED);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f9125a) {
                obj = LiveData.this.f9130f;
                LiveData.this.f9130f = LiveData.f9124k;
            }
            LiveData.this.n(obj);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class b extends c {
        b(q qVar) {
            super(qVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean k() {
            return true;
        }
    }

    public LiveData() {
        Object obj = f9124k;
        this.f9130f = obj;
        this.f9134j = new a();
        this.f9129e = obj;
        this.f9131g = -1;
    }

    static void b(String str) {
        if (j.c.f().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(c cVar) {
        if (cVar.f9140n) {
            if (!cVar.k()) {
                cVar.g(false);
                return;
            }
            int i6 = cVar.f9141o;
            int i7 = this.f9131g;
            if (i6 >= i7) {
                return;
            }
            cVar.f9141o = i7;
            cVar.f9139m.a(this.f9129e);
        }
    }

    void c(int i6) {
        int i7 = this.f9127c;
        this.f9127c = i6 + i7;
        if (this.f9128d) {
            return;
        }
        this.f9128d = true;
        while (true) {
            try {
                int i8 = this.f9127c;
                if (i7 == i8) {
                    this.f9128d = false;
                    return;
                }
                boolean z6 = i7 == 0 && i8 > 0;
                boolean z7 = i7 > 0 && i8 == 0;
                if (z6) {
                    j();
                } else if (z7) {
                    k();
                }
                i7 = i8;
            } catch (Throwable th) {
                this.f9128d = false;
                throw th;
            }
        }
    }

    void e(c cVar) {
        if (this.f9132h) {
            this.f9133i = true;
            return;
        }
        this.f9132h = true;
        do {
            this.f9133i = false;
            if (cVar != null) {
                d(cVar);
                cVar = null;
            } else {
                C1618b.d dVarE = this.f9126b.e();
                while (dVarE.hasNext()) {
                    d((c) ((Map.Entry) dVarE.next()).getValue());
                    if (this.f9133i) {
                        break;
                    }
                }
            }
        } while (this.f9133i);
        this.f9132h = false;
    }

    public Object f() {
        Object obj = this.f9129e;
        if (obj != f9124k) {
            return obj;
        }
        return null;
    }

    public boolean g() {
        return this.f9127c > 0;
    }

    public void h(l lVar, q qVar) {
        b("observe");
        if (lVar.getLifecycle().b() == AbstractC0631g.b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(lVar, qVar);
        c cVar = (c) this.f9126b.l(qVar, lifecycleBoundObserver);
        if (cVar != null && !cVar.j(lVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVar != null) {
            return;
        }
        lVar.getLifecycle().a(lifecycleBoundObserver);
    }

    public void i(q qVar) {
        b("observeForever");
        b bVar = new b(qVar);
        c cVar = (c) this.f9126b.l(qVar, bVar);
        if (cVar instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVar != null) {
            return;
        }
        bVar.g(true);
    }

    protected void l(Object obj) {
        boolean z6;
        synchronized (this.f9125a) {
            z6 = this.f9130f == f9124k;
            this.f9130f = obj;
        }
        if (z6) {
            j.c.f().c(this.f9134j);
        }
    }

    public void m(q qVar) {
        b("removeObserver");
        c cVar = (c) this.f9126b.m(qVar);
        if (cVar == null) {
            return;
        }
        cVar.i();
        cVar.g(false);
    }

    protected void n(Object obj) {
        b("setValue");
        this.f9131g++;
        this.f9129e = obj;
        e(null);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private abstract class c {

        /* renamed from: m, reason: collision with root package name */
        final q f9139m;

        /* renamed from: n, reason: collision with root package name */
        boolean f9140n;

        /* renamed from: o, reason: collision with root package name */
        int f9141o = -1;

        c(q qVar) {
            this.f9139m = qVar;
        }

        void g(boolean z6) {
            if (z6 == this.f9140n) {
                return;
            }
            this.f9140n = z6;
            LiveData.this.c(z6 ? 1 : -1);
            if (this.f9140n) {
                LiveData.this.e(this);
            }
        }

        boolean j(l lVar) {
            return false;
        }

        abstract boolean k();

        void i() {
        }
    }

    protected void j() {
    }

    protected void k() {
    }
}
