package J0;

import A0.h;
import android.content.Context;
import android.graphics.drawable.Animatable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import q0.AbstractC1823i;
import q0.AbstractC1825k;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: q, reason: collision with root package name */
    private static final d f2566q = new a();

    /* renamed from: r, reason: collision with root package name */
    private static final NullPointerException f2567r = new NullPointerException("No image request was specified!");

    /* renamed from: s, reason: collision with root package name */
    private static final AtomicLong f2568s = new AtomicLong();

    /* renamed from: a, reason: collision with root package name */
    private final Context f2569a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f2570b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f2571c;

    /* renamed from: d, reason: collision with root package name */
    private Object f2572d;

    /* renamed from: e, reason: collision with root package name */
    private Object f2573e;

    /* renamed from: f, reason: collision with root package name */
    private Object f2574f;

    /* renamed from: g, reason: collision with root package name */
    private Object[] f2575g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2576h;

    /* renamed from: i, reason: collision with root package name */
    private InterfaceC1828n f2577i;

    /* renamed from: j, reason: collision with root package name */
    private d f2578j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f2579k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f2580l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f2581m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2582n = false;

    /* renamed from: o, reason: collision with root package name */
    private String f2583o;

    /* renamed from: p, reason: collision with root package name */
    private O0.a f2584p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends J0.c {
        a() {
        }

        @Override // J0.c, J0.d
        public void onFinalImageSet(String str, Object obj, Animatable animatable) {
            if (animatable != null) {
                animatable.start();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: J0.b$b, reason: collision with other inner class name */
    class C0056b implements InterfaceC1828n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ O0.a f2585a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2586b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f2587c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f2588d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ c f2589e;

        C0056b(O0.a aVar, String str, Object obj, Object obj2, c cVar) {
            this.f2585a = aVar;
            this.f2586b = str;
            this.f2587c = obj;
            this.f2588d = obj2;
            this.f2589e = cVar;
        }

        @Override // q0.InterfaceC1828n
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public A0.c get() {
            return b.this.g(this.f2585a, this.f2586b, this.f2587c, this.f2588d, this.f2589e);
        }

        public String toString() {
            return AbstractC1823i.b(this).b("request", this.f2587c.toString()).toString();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum c {
        FULL_FETCH,
        DISK_CACHE,
        BITMAP_MEMORY_CACHE
    }

    protected b(Context context, Set set, Set set2) {
        this.f2569a = context;
        this.f2570b = set;
        this.f2571c = set2;
        q();
    }

    protected static String c() {
        return String.valueOf(f2568s.getAndIncrement());
    }

    private void q() {
        this.f2572d = null;
        this.f2573e = null;
        this.f2574f = null;
        this.f2575g = null;
        this.f2576h = true;
        this.f2578j = null;
        this.f2579k = false;
        this.f2580l = false;
        this.f2582n = false;
        this.f2584p = null;
        this.f2583o = null;
    }

    public b A(d dVar) {
        this.f2578j = dVar;
        return p();
    }

    public b B(Object obj) {
        this.f2573e = obj;
        return p();
    }

    public b C(Object obj) {
        this.f2574f = obj;
        return p();
    }

    public b D(O0.a aVar) {
        this.f2584p = aVar;
        return p();
    }

    protected void E() {
        boolean z6 = true;
        AbstractC1825k.j(this.f2575g == null || this.f2573e == null, "Cannot specify both ImageRequest and FirstAvailableImageRequests!");
        if (this.f2577i != null && (this.f2575g != null || this.f2573e != null || this.f2574f != null)) {
            z6 = false;
        }
        AbstractC1825k.j(z6, "Cannot specify DataSourceSupplier with other ImageRequests! Use one or the other.");
    }

    public J0.a a() {
        Object obj;
        E();
        if (this.f2573e == null && this.f2575g == null && (obj = this.f2574f) != null) {
            this.f2573e = obj;
            this.f2574f = null;
        }
        return b();
    }

    protected J0.a b() {
        if (k1.b.d()) {
            k1.b.a("AbstractDraweeControllerBuilder#buildController");
        }
        J0.a aVarV = v();
        aVarV.e0(r());
        aVarV.f0(o());
        aVarV.a0(e());
        f();
        aVarV.c0(null);
        u(aVarV);
        s(aVarV);
        if (k1.b.d()) {
            k1.b.b();
        }
        return aVarV;
    }

    public Object d() {
        return this.f2572d;
    }

    public String e() {
        return this.f2583o;
    }

    public e f() {
        return null;
    }

    protected abstract A0.c g(O0.a aVar, String str, Object obj, Object obj2, c cVar);

    protected InterfaceC1828n h(O0.a aVar, String str, Object obj) {
        return i(aVar, str, obj, c.FULL_FETCH);
    }

    protected InterfaceC1828n i(O0.a aVar, String str, Object obj, c cVar) {
        return new C0056b(aVar, str, obj, d(), cVar);
    }

    protected InterfaceC1828n j(O0.a aVar, String str, Object[] objArr, boolean z6) {
        ArrayList arrayList = new ArrayList(objArr.length * 2);
        if (z6) {
            for (Object obj : objArr) {
                arrayList.add(i(aVar, str, obj, c.BITMAP_MEMORY_CACHE));
            }
        }
        for (Object obj2 : objArr) {
            arrayList.add(h(aVar, str, obj2));
        }
        return A0.f.b(arrayList);
    }

    public Object[] k() {
        return this.f2575g;
    }

    public Object l() {
        return this.f2573e;
    }

    public Object m() {
        return this.f2574f;
    }

    public O0.a n() {
        return this.f2584p;
    }

    public boolean o() {
        return this.f2581m;
    }

    public boolean r() {
        return this.f2582n;
    }

    protected void s(J0.a aVar) {
        Set set = this.f2570b;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                aVar.k((d) it.next());
            }
        }
        Set set2 = this.f2571c;
        if (set2 != null) {
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                aVar.l((Q0.b) it2.next());
            }
        }
        d dVar = this.f2578j;
        if (dVar != null) {
            aVar.k(dVar);
        }
        if (this.f2580l) {
            aVar.k(f2566q);
        }
    }

    protected void t(J0.a aVar) {
        if (aVar.v() == null) {
            aVar.d0(N0.a.c(this.f2569a));
        }
    }

    protected void u(J0.a aVar) {
        if (this.f2579k) {
            aVar.B().d(this.f2579k);
            t(aVar);
        }
    }

    protected abstract J0.a v();

    protected InterfaceC1828n w(O0.a aVar, String str) {
        InterfaceC1828n interfaceC1828nJ;
        InterfaceC1828n interfaceC1828n = this.f2577i;
        if (interfaceC1828n != null) {
            return interfaceC1828n;
        }
        Object obj = this.f2573e;
        if (obj != null) {
            interfaceC1828nJ = h(aVar, str, obj);
        } else {
            Object[] objArr = this.f2575g;
            interfaceC1828nJ = objArr != null ? j(aVar, str, objArr, this.f2576h) : null;
        }
        if (interfaceC1828nJ != null && this.f2574f != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(interfaceC1828nJ);
            arrayList.add(h(aVar, str, this.f2574f));
            interfaceC1828nJ = h.c(arrayList, false);
        }
        return interfaceC1828nJ == null ? A0.d.a(f2567r) : interfaceC1828nJ;
    }

    public b x() {
        q();
        return p();
    }

    public b y(boolean z6) {
        this.f2580l = z6;
        return p();
    }

    public b z(Object obj) {
        this.f2572d = obj;
        return p();
    }

    protected final b p() {
        return this;
    }
}
