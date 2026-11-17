package X0;

import X0.n;
import X0.x;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import q0.AbstractC1825k;
import q0.InterfaceC1826l;
import q0.InterfaceC1828n;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class w implements n, x {

    /* renamed from: a, reason: collision with root package name */
    final m f5405a;

    /* renamed from: b, reason: collision with root package name */
    final m f5406b;

    /* renamed from: d, reason: collision with root package name */
    private final D f5408d;

    /* renamed from: e, reason: collision with root package name */
    private final x.a f5409e;

    /* renamed from: f, reason: collision with root package name */
    private final InterfaceC1828n f5410f;

    /* renamed from: g, reason: collision with root package name */
    protected y f5411g;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f5413i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f5414j;

    /* renamed from: c, reason: collision with root package name */
    final Map f5407c = new WeakHashMap();

    /* renamed from: h, reason: collision with root package name */
    private long f5412h = SystemClock.uptimeMillis();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements D {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ D f5415a;

        a(D d6) {
            this.f5415a = d6;
        }

        @Override // X0.D
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(n.a aVar) {
            return w.this.f5413i ? aVar.f5395f : this.f5415a.a(aVar.f5391b.V());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements u0.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ n.a f5417a;

        b(n.a aVar) {
            this.f5417a = aVar;
        }

        @Override // u0.g
        public void release(Object obj) {
            w.this.x(this.f5417a);
        }
    }

    public w(D d6, x.a aVar, InterfaceC1828n interfaceC1828n, n.b bVar, boolean z6, boolean z7) {
        this.f5408d = d6;
        this.f5405a = new m(z(d6));
        this.f5406b = new m(z(d6));
        this.f5409e = aVar;
        this.f5410f = interfaceC1828n;
        this.f5411g = (y) AbstractC1825k.h((y) interfaceC1828n.get(), "mMemoryCacheParamsSupplier returned null");
        this.f5413i = z6;
        this.f5414j = z7;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean h(int r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            X0.y r0 = r3.f5411g     // Catch: java.lang.Throwable -> L1f
            int r0 = r0.f5423e     // Catch: java.lang.Throwable -> L1f
            if (r4 > r0) goto L21
            int r0 = r3.j()     // Catch: java.lang.Throwable -> L1f
            X0.y r1 = r3.f5411g     // Catch: java.lang.Throwable -> L1f
            int r1 = r1.f5420b     // Catch: java.lang.Throwable -> L1f
            r2 = 1
            int r1 = r1 - r2
            if (r0 > r1) goto L21
            int r0 = r3.k()     // Catch: java.lang.Throwable -> L1f
            X0.y r1 = r3.f5411g     // Catch: java.lang.Throwable -> L1f
            int r1 = r1.f5419a     // Catch: java.lang.Throwable -> L1f
            int r1 = r1 - r4
            if (r0 > r1) goto L21
            goto L22
        L1f:
            r4 = move-exception
            goto L24
        L21:
            r2 = 0
        L22:
            monitor-exit(r3)
            return r2
        L24:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1f
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X0.w.h(int):boolean");
    }

    private synchronized void i(n.a aVar) {
        AbstractC1825k.g(aVar);
        AbstractC1825k.i(aVar.f5392c > 0);
        aVar.f5392c--;
    }

    private synchronized void l(n.a aVar) {
        AbstractC1825k.g(aVar);
        AbstractC1825k.i(!aVar.f5393d);
        aVar.f5392c++;
    }

    private synchronized void m(n.a aVar) {
        AbstractC1825k.g(aVar);
        AbstractC1825k.i(!aVar.f5393d);
        aVar.f5393d = true;
    }

    private synchronized void n(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                m((n.a) obj);
            }
        }
    }

    private synchronized boolean o(n.a aVar) {
        if (aVar.f5393d || aVar.f5392c != 0) {
            return false;
        }
        this.f5405a.g(aVar.f5390a, aVar);
        return true;
    }

    private void p(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                AbstractC1951a.T(w((n.a) obj));
            }
        }
    }

    private void t(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                s((n.a) obj);
            }
        }
    }

    private synchronized void u() {
        if (this.f5412h + this.f5411g.f5424f > SystemClock.uptimeMillis()) {
            return;
        }
        this.f5412h = SystemClock.uptimeMillis();
        this.f5411g = (y) AbstractC1825k.h((y) this.f5410f.get(), "mMemoryCacheParamsSupplier returned null");
    }

    private synchronized AbstractC1951a v(n.a aVar) {
        l(aVar);
        return AbstractC1951a.h0(aVar.f5391b.V(), new b(aVar));
    }

    private synchronized AbstractC1951a w(n.a aVar) {
        AbstractC1825k.g(aVar);
        return (aVar.f5393d && aVar.f5392c == 0) ? aVar.f5391b : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(n.a aVar) {
        boolean zO;
        AbstractC1951a abstractC1951aW;
        AbstractC1825k.g(aVar);
        synchronized (this) {
            i(aVar);
            zO = o(aVar);
            abstractC1951aW = w(aVar);
        }
        AbstractC1951a.T(abstractC1951aW);
        if (!zO) {
            aVar = null;
        }
        r(aVar);
        u();
        q();
    }

    private synchronized ArrayList y(int i6, int i7) {
        int iMax = Math.max(i6, 0);
        int iMax2 = Math.max(i7, 0);
        if (this.f5405a.b() <= iMax && this.f5405a.e() <= iMax2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (this.f5405a.b() <= iMax && this.f5405a.e() <= iMax2) {
                break;
            }
            Object objC = this.f5405a.c();
            if (objC != null) {
                this.f5405a.h(objC);
                arrayList.add((n.a) this.f5406b.h(objC));
            } else {
                if (!this.f5414j) {
                    throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(this.f5405a.b()), Integer.valueOf(this.f5405a.e())));
                }
                this.f5405a.j();
            }
        }
        return arrayList;
    }

    private D z(D d6) {
        return new a(d6);
    }

    @Override // X0.x
    public void a(Object obj) {
        AbstractC1825k.g(obj);
        synchronized (this) {
            try {
                n.a aVar = (n.a) this.f5405a.h(obj);
                if (aVar != null) {
                    this.f5405a.g(obj, aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // X0.x
    public int b(InterfaceC1826l interfaceC1826l) {
        ArrayList arrayListI;
        ArrayList arrayListI2;
        synchronized (this) {
            arrayListI = this.f5405a.i(interfaceC1826l);
            arrayListI2 = this.f5406b.i(interfaceC1826l);
            n(arrayListI2);
        }
        p(arrayListI2);
        t(arrayListI);
        u();
        q();
        return arrayListI2.size();
    }

    @Override // X0.x
    public synchronized boolean c(InterfaceC1826l interfaceC1826l) {
        return !this.f5406b.d(interfaceC1826l).isEmpty();
    }

    @Override // X0.x
    public AbstractC1951a d(Object obj, AbstractC1951a abstractC1951a) {
        return g(obj, abstractC1951a, null);
    }

    public AbstractC1951a g(Object obj, AbstractC1951a abstractC1951a, n.b bVar) {
        n.a aVar;
        AbstractC1951a abstractC1951aV;
        AbstractC1951a abstractC1951aW;
        AbstractC1825k.g(obj);
        AbstractC1825k.g(abstractC1951a);
        u();
        synchronized (this) {
            try {
                aVar = (n.a) this.f5405a.h(obj);
                n.a aVar2 = (n.a) this.f5406b.h(obj);
                abstractC1951aV = null;
                if (aVar2 != null) {
                    m(aVar2);
                    abstractC1951aW = w(aVar2);
                } else {
                    abstractC1951aW = null;
                }
                int iA = this.f5408d.a(abstractC1951a.V());
                if (h(iA)) {
                    n.a aVarA = this.f5413i ? n.a.a(obj, abstractC1951a, iA, bVar) : n.a.b(obj, abstractC1951a, bVar);
                    this.f5406b.g(obj, aVarA);
                    abstractC1951aV = v(aVarA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC1951a.T(abstractC1951aW);
        s(aVar);
        q();
        return abstractC1951aV;
    }

    @Override // X0.x
    public AbstractC1951a get(Object obj) {
        n.a aVar;
        AbstractC1951a abstractC1951aV;
        AbstractC1825k.g(obj);
        synchronized (this) {
            try {
                aVar = (n.a) this.f5405a.h(obj);
                n.a aVar2 = (n.a) this.f5406b.a(obj);
                abstractC1951aV = aVar2 != null ? v(aVar2) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        s(aVar);
        u();
        q();
        return abstractC1951aV;
    }

    public synchronized int j() {
        return this.f5406b.b() - this.f5405a.b();
    }

    public synchronized int k() {
        return this.f5406b.e() - this.f5405a.e();
    }

    public void q() {
        ArrayList arrayListY;
        synchronized (this) {
            y yVar = this.f5411g;
            int iMin = Math.min(yVar.f5422d, yVar.f5420b - j());
            y yVar2 = this.f5411g;
            arrayListY = y(iMin, Math.min(yVar2.f5421c, yVar2.f5419a - k()));
            n(arrayListY);
        }
        p(arrayListY);
        t(arrayListY);
    }

    private static void r(n.a aVar) {
    }

    private static void s(n.a aVar) {
    }
}
