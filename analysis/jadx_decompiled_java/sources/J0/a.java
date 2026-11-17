package J0;

import I0.a;
import I0.c;
import N0.a;
import Q0.b;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import java.util.Map;
import java.util.concurrent.Executor;
import q0.AbstractC1823i;
import q0.AbstractC1825k;
import q0.C1821g;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements O0.a, a.InterfaceC0053a, a.InterfaceC0069a {

    /* renamed from: w, reason: collision with root package name */
    private static final Map f2538w = C1821g.of("component_tag", "drawee");

    /* renamed from: x, reason: collision with root package name */
    private static final Map f2539x = C1821g.of("origin", "memory_bitmap", "origin_sub", "shortcut");

    /* renamed from: y, reason: collision with root package name */
    private static final Class f2540y = a.class;

    /* renamed from: b, reason: collision with root package name */
    private final I0.a f2542b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f2543c;

    /* renamed from: d, reason: collision with root package name */
    private I0.d f2544d;

    /* renamed from: e, reason: collision with root package name */
    private N0.a f2545e;

    /* renamed from: f, reason: collision with root package name */
    protected d f2546f;

    /* renamed from: h, reason: collision with root package name */
    private O0.c f2548h;

    /* renamed from: i, reason: collision with root package name */
    private Drawable f2549i;

    /* renamed from: j, reason: collision with root package name */
    private String f2550j;

    /* renamed from: k, reason: collision with root package name */
    private Object f2551k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f2552l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f2553m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2554n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f2555o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f2556p;

    /* renamed from: q, reason: collision with root package name */
    private String f2557q;

    /* renamed from: r, reason: collision with root package name */
    private A0.c f2558r;

    /* renamed from: s, reason: collision with root package name */
    private Object f2559s;

    /* renamed from: v, reason: collision with root package name */
    protected Drawable f2562v;

    /* renamed from: a, reason: collision with root package name */
    private final I0.c f2541a = I0.c.a();

    /* renamed from: g, reason: collision with root package name */
    protected Q0.d f2547g = new Q0.d();

    /* renamed from: t, reason: collision with root package name */
    private boolean f2560t = true;

    /* renamed from: u, reason: collision with root package name */
    private boolean f2561u = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: J0.a$a, reason: collision with other inner class name */
    class C0055a extends A0.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2563a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f2564b;

        C0055a(String str, boolean z6) {
            this.f2563a = str;
            this.f2564b = z6;
        }

        @Override // A0.b
        public void onFailureImpl(A0.c cVar) {
            a.this.M(this.f2563a, cVar, cVar.c(), true);
        }

        @Override // A0.b
        public void onNewResultImpl(A0.c cVar) {
            boolean zB = cVar.b();
            boolean zE = cVar.e();
            float fD = cVar.d();
            Object result = cVar.getResult();
            if (result != null) {
                a.this.O(this.f2563a, cVar, result, fD, zB, this.f2564b, zE);
            } else if (zB) {
                a.this.M(this.f2563a, cVar, new NullPointerException(), true);
            }
        }

        @Override // A0.b, A0.e
        public void onProgressUpdate(A0.c cVar) {
            boolean zB = cVar.b();
            a.this.P(this.f2563a, cVar, cVar.d(), zB);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b extends f {
        private b() {
        }

        public static b d(d dVar, d dVar2) {
            if (k1.b.d()) {
                k1.b.a("AbstractDraweeController#createInternal");
            }
            b bVar = new b();
            bVar.a(dVar);
            bVar.a(dVar2);
            if (k1.b.d()) {
                k1.b.b();
            }
            return bVar;
        }
    }

    public a(I0.a aVar, Executor executor, String str, Object obj) {
        this.f2542b = aVar;
        this.f2543c = executor;
        D(str, obj);
    }

    private O0.c C() {
        O0.c cVar = this.f2548h;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException("mSettableDraweeHierarchy is null; Caller context: " + this.f2551k);
    }

    private synchronized void D(String str, Object obj) {
        I0.a aVar;
        try {
            if (k1.b.d()) {
                k1.b.a("AbstractDraweeController#init");
            }
            this.f2541a.b(c.a.ON_INIT_CONTROLLER);
            if (!this.f2560t && (aVar = this.f2542b) != null) {
                aVar.a(this);
            }
            this.f2552l = false;
            this.f2554n = false;
            R();
            this.f2556p = false;
            I0.d dVar = this.f2544d;
            if (dVar != null) {
                dVar.a();
            }
            N0.a aVar2 = this.f2545e;
            if (aVar2 != null) {
                aVar2.a();
                this.f2545e.f(this);
            }
            d dVar2 = this.f2546f;
            if (dVar2 instanceof b) {
                ((b) dVar2).b();
            } else {
                this.f2546f = null;
            }
            O0.c cVar = this.f2548h;
            if (cVar != null) {
                cVar.reset();
                this.f2548h.a(null);
                this.f2548h = null;
            }
            this.f2549i = null;
            if (AbstractC1855a.w(2)) {
                AbstractC1855a.A(f2540y, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.f2550j, str);
            }
            this.f2550j = str;
            this.f2551k = obj;
            if (k1.b.d()) {
                k1.b.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean F(String str, A0.c cVar) {
        if (cVar == null && this.f2558r == null) {
            return true;
        }
        return str.equals(this.f2550j) && cVar == this.f2558r && this.f2553m;
    }

    private void H(String str, Throwable th) {
        if (AbstractC1855a.w(2)) {
            AbstractC1855a.B(f2540y, "controller %x %s: %s: failure: %s", Integer.valueOf(System.identityHashCode(this)), this.f2550j, str, th);
        }
    }

    private void I(String str, Object obj) {
        if (AbstractC1855a.w(2)) {
            AbstractC1855a.C(f2540y, "controller %x %s: %s: image: %s %x", Integer.valueOf(System.identityHashCode(this)), this.f2550j, str, x(obj), Integer.valueOf(y(obj)));
        }
    }

    private b.a J(A0.c cVar, Object obj, Uri uri) {
        return K(cVar == null ? null : cVar.getExtras(), L(obj), uri);
    }

    private b.a K(Map map, Map map2, Uri uri) {
        String str;
        PointF pointFL;
        O0.c cVar = this.f2548h;
        if (cVar instanceof M0.a) {
            M0.a aVar = (M0.a) cVar;
            String strValueOf = String.valueOf(aVar.m());
            pointFL = aVar.l();
            str = strValueOf;
        } else {
            str = null;
            pointFL = null;
        }
        return P0.b.a(f2538w, f2539x, map, null, u(), str, pointFL, map2, p(), G(), uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(String str, A0.c cVar, Throwable th, boolean z6) {
        Drawable drawable;
        if (k1.b.d()) {
            k1.b.a("AbstractDraweeController#onFailureInternal");
        }
        if (!F(str, cVar)) {
            H("ignore_old_datasource @ onFailure", th);
            cVar.close();
            if (k1.b.d()) {
                k1.b.b();
                return;
            }
            return;
        }
        this.f2541a.b(z6 ? c.a.ON_DATASOURCE_FAILURE : c.a.ON_DATASOURCE_FAILURE_INT);
        if (z6) {
            H("final_failed @ onFailure", th);
            this.f2558r = null;
            this.f2555o = true;
            O0.c cVar2 = this.f2548h;
            if (cVar2 != null) {
                if (this.f2556p && (drawable = this.f2562v) != null) {
                    cVar2.f(drawable, 1.0f, true);
                } else if (h0()) {
                    cVar2.b(th);
                } else {
                    cVar2.c(th);
                }
            }
            U(th, cVar);
        } else {
            H("intermediate_failed @ onFailure", th);
            V(th);
        }
        if (k1.b.d()) {
            k1.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(String str, A0.c cVar, Object obj, float f6, boolean z6, boolean z7, boolean z8) {
        try {
            if (k1.b.d()) {
                k1.b.a("AbstractDraweeController#onNewResultInternal");
            }
            if (!F(str, cVar)) {
                I("ignore_old_datasource @ onNewResult", obj);
                S(obj);
                cVar.close();
                if (k1.b.d()) {
                    k1.b.b();
                    return;
                }
                return;
            }
            this.f2541a.b(z6 ? c.a.ON_DATASOURCE_RESULT : c.a.ON_DATASOURCE_RESULT_INT);
            try {
                Drawable drawableM = m(obj);
                Object obj2 = this.f2559s;
                Drawable drawable = this.f2562v;
                this.f2559s = obj;
                this.f2562v = drawableM;
                try {
                    if (z6) {
                        I("set_final_result @ onNewResult", obj);
                        this.f2558r = null;
                        C().f(drawableM, 1.0f, z7);
                        Z(str, obj, cVar);
                    } else if (z8) {
                        I("set_temporary_result @ onNewResult", obj);
                        C().f(drawableM, 1.0f, z7);
                        Z(str, obj, cVar);
                    } else {
                        I("set_intermediate_result @ onNewResult", obj);
                        C().f(drawableM, f6, z7);
                        W(str, obj);
                    }
                    if (drawable != null && drawable != drawableM) {
                        Q(drawable);
                    }
                    if (obj2 != null && obj2 != obj) {
                        I("release_previous_result @ onNewResult", obj2);
                        S(obj2);
                    }
                    if (k1.b.d()) {
                        k1.b.b();
                    }
                } catch (Throwable th) {
                    if (drawable != null && drawable != drawableM) {
                        Q(drawable);
                    }
                    if (obj2 != null && obj2 != obj) {
                        I("release_previous_result @ onNewResult", obj2);
                        S(obj2);
                    }
                    throw th;
                }
            } catch (Exception e6) {
                I("drawable_failed @ onNewResult", obj);
                S(obj);
                M(str, cVar, e6, z6);
                if (k1.b.d()) {
                    k1.b.b();
                }
            }
        } catch (Throwable th2) {
            if (k1.b.d()) {
                k1.b.b();
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(String str, A0.c cVar, float f6, boolean z6) {
        if (!F(str, cVar)) {
            H("ignore_old_datasource @ onProgress", null);
            cVar.close();
        } else {
            if (z6) {
                return;
            }
            this.f2548h.d(f6, false);
        }
    }

    private void R() {
        Map extras;
        boolean z6 = this.f2553m;
        this.f2553m = false;
        this.f2555o = false;
        A0.c cVar = this.f2558r;
        Map map = null;
        if (cVar != null) {
            extras = cVar.getExtras();
            this.f2558r.close();
            this.f2558r = null;
        } else {
            extras = null;
        }
        Drawable drawable = this.f2562v;
        if (drawable != null) {
            Q(drawable);
        }
        if (this.f2557q != null) {
            this.f2557q = null;
        }
        this.f2562v = null;
        Object obj = this.f2559s;
        if (obj != null) {
            Map mapL = L(z(obj));
            I("release", this.f2559s);
            S(this.f2559s);
            this.f2559s = null;
            map = mapL;
        }
        if (z6) {
            X(extras, map);
        }
    }

    private void U(Throwable th, A0.c cVar) {
        b.a aVarJ = J(cVar, null, null);
        q().onFailure(this.f2550j, th);
        r().i(this.f2550j, th, aVarJ);
    }

    private void V(Throwable th) {
        q().onIntermediateImageFailed(this.f2550j, th);
        r().x(this.f2550j);
    }

    private void W(String str, Object obj) {
        Object objZ = z(obj);
        q().onIntermediateImageSet(str, objZ);
        r().onIntermediateImageSet(str, objZ);
    }

    private void X(Map map, Map map2) {
        q().onRelease(this.f2550j);
        r().k(this.f2550j, K(map, map2, null));
    }

    private void Z(String str, Object obj, A0.c cVar) {
        Object objZ = z(obj);
        q().onFinalImageSet(str, objZ, n());
        r().h(str, objZ, J(cVar, objZ, null));
    }

    private boolean h0() {
        I0.d dVar;
        return this.f2555o && (dVar = this.f2544d) != null && dVar.e();
    }

    private Rect u() {
        O0.c cVar = this.f2548h;
        if (cVar == null) {
            return null;
        }
        return cVar.getBounds();
    }

    protected abstract Uri A();

    protected I0.d B() {
        if (this.f2544d == null) {
            this.f2544d = new I0.d();
        }
        return this.f2544d;
    }

    protected void E(String str, Object obj) {
        D(str, obj);
        this.f2560t = false;
        this.f2561u = false;
    }

    protected boolean G() {
        return this.f2561u;
    }

    public abstract Map L(Object obj);

    protected abstract void Q(Drawable drawable);

    protected abstract void S(Object obj);

    public void T(Q0.b bVar) {
        this.f2547g.D(bVar);
    }

    protected void Y(A0.c cVar, Object obj) {
        q().onSubmit(this.f2550j, this.f2551k);
        r().t(this.f2550j, this.f2551k, J(cVar, obj, A()));
    }

    @Override // I0.a.InterfaceC0053a
    public void a() {
        this.f2541a.b(c.a.ON_RELEASE_CONTROLLER);
        I0.d dVar = this.f2544d;
        if (dVar != null) {
            dVar.c();
        }
        N0.a aVar = this.f2545e;
        if (aVar != null) {
            aVar.e();
        }
        O0.c cVar = this.f2548h;
        if (cVar != null) {
            cVar.reset();
        }
        R();
    }

    public void a0(String str) {
        this.f2557q = str;
    }

    @Override // O0.a
    public void b() {
        if (k1.b.d()) {
            k1.b.a("AbstractDraweeController#onDetach");
        }
        if (AbstractC1855a.w(2)) {
            AbstractC1855a.z(f2540y, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(this)), this.f2550j);
        }
        this.f2541a.b(c.a.ON_DETACH_CONTROLLER);
        this.f2552l = false;
        this.f2542b.d(this);
        if (k1.b.d()) {
            k1.b.b();
        }
    }

    protected void b0(Drawable drawable) {
        this.f2549i = drawable;
        O0.c cVar = this.f2548h;
        if (cVar != null) {
            cVar.a(drawable);
        }
    }

    @Override // O0.a
    public O0.b c() {
        return this.f2548h;
    }

    @Override // O0.a
    public boolean d(MotionEvent motionEvent) {
        if (AbstractC1855a.w(2)) {
            AbstractC1855a.A(f2540y, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(this)), this.f2550j, motionEvent);
        }
        N0.a aVar = this.f2545e;
        if (aVar == null) {
            return false;
        }
        if (!aVar.b() && !g0()) {
            return false;
        }
        this.f2545e.d(motionEvent);
        return true;
    }

    protected void d0(N0.a aVar) {
        this.f2545e = aVar;
        if (aVar != null) {
            aVar.f(this);
        }
    }

    @Override // N0.a.InterfaceC0069a
    public boolean e() {
        if (AbstractC1855a.w(2)) {
            AbstractC1855a.z(f2540y, "controller %x %s: onClick", Integer.valueOf(System.identityHashCode(this)), this.f2550j);
        }
        if (!h0()) {
            return false;
        }
        this.f2544d.b();
        this.f2548h.reset();
        i0();
        return true;
    }

    protected void e0(boolean z6) {
        this.f2561u = z6;
    }

    @Override // O0.a
    public void f() {
        if (k1.b.d()) {
            k1.b.a("AbstractDraweeController#onAttach");
        }
        if (AbstractC1855a.w(2)) {
            AbstractC1855a.A(f2540y, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(this)), this.f2550j, this.f2553m ? "request already submitted" : "request needs submit");
        }
        this.f2541a.b(c.a.ON_ATTACH_CONTROLLER);
        AbstractC1825k.g(this.f2548h);
        this.f2542b.a(this);
        this.f2552l = true;
        if (!this.f2553m) {
            i0();
        }
        if (k1.b.d()) {
            k1.b.b();
        }
    }

    protected void f0(boolean z6) {
        this.f2556p = z6;
    }

    @Override // O0.a
    public void g(O0.b bVar) {
        if (AbstractC1855a.w(2)) {
            AbstractC1855a.A(f2540y, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.f2550j, bVar);
        }
        this.f2541a.b(bVar != null ? c.a.ON_SET_HIERARCHY : c.a.ON_CLEAR_HIERARCHY);
        if (this.f2553m) {
            this.f2542b.a(this);
            a();
        }
        O0.c cVar = this.f2548h;
        if (cVar != null) {
            cVar.a(null);
            this.f2548h = null;
        }
        if (bVar != null) {
            AbstractC1825k.b(Boolean.valueOf(bVar instanceof O0.c));
            O0.c cVar2 = (O0.c) bVar;
            this.f2548h = cVar2;
            cVar2.a(this.f2549i);
        }
    }

    protected boolean g0() {
        return h0();
    }

    protected void i0() {
        if (k1.b.d()) {
            k1.b.a("AbstractDraweeController#submitRequest");
        }
        Object objO = o();
        if (objO != null) {
            if (k1.b.d()) {
                k1.b.a("AbstractDraweeController#submitRequest->cache");
            }
            this.f2558r = null;
            this.f2553m = true;
            this.f2555o = false;
            this.f2541a.b(c.a.ON_SUBMIT_CACHE_HIT);
            Y(this.f2558r, z(objO));
            N(this.f2550j, objO);
            O(this.f2550j, this.f2558r, objO, 1.0f, true, true, true);
            if (k1.b.d()) {
                k1.b.b();
            }
            if (k1.b.d()) {
                k1.b.b();
                return;
            }
            return;
        }
        this.f2541a.b(c.a.ON_DATASOURCE_SUBMIT);
        this.f2548h.d(0.0f, true);
        this.f2553m = true;
        this.f2555o = false;
        A0.c cVarT = t();
        this.f2558r = cVarT;
        Y(cVarT, null);
        if (AbstractC1855a.w(2)) {
            AbstractC1855a.A(f2540y, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(this)), this.f2550j, Integer.valueOf(System.identityHashCode(this.f2558r)));
        }
        this.f2558r.f(new C0055a(this.f2550j, this.f2558r.a()), this.f2543c);
        if (k1.b.d()) {
            k1.b.b();
        }
    }

    public void k(d dVar) {
        AbstractC1825k.g(dVar);
        d dVar2 = this.f2546f;
        if (dVar2 instanceof b) {
            ((b) dVar2).a(dVar);
        } else if (dVar2 != null) {
            this.f2546f = b.d(dVar2, dVar);
        } else {
            this.f2546f = dVar;
        }
    }

    public void l(Q0.b bVar) {
        this.f2547g.y(bVar);
    }

    protected abstract Drawable m(Object obj);

    public Animatable n() {
        Object obj = this.f2562v;
        if (obj instanceof Animatable) {
            return (Animatable) obj;
        }
        return null;
    }

    protected abstract Object o();

    public Object p() {
        return this.f2551k;
    }

    protected d q() {
        d dVar = this.f2546f;
        return dVar == null ? c.a() : dVar;
    }

    protected Q0.b r() {
        return this.f2547g;
    }

    protected Drawable s() {
        return this.f2549i;
    }

    protected abstract A0.c t();

    public String toString() {
        return AbstractC1823i.b(this).c("isAttached", this.f2552l).c("isRequestSubmitted", this.f2553m).c("hasFetchFailed", this.f2555o).a("fetchedImage", y(this.f2559s)).b("events", this.f2541a.toString()).toString();
    }

    protected N0.a v() {
        return this.f2545e;
    }

    public String w() {
        return this.f2550j;
    }

    protected String x(Object obj) {
        return obj != null ? obj.getClass().getSimpleName() : "<null>";
    }

    protected abstract int y(Object obj);

    protected abstract Object z(Object obj);

    public void c0(e eVar) {
    }

    protected void N(String str, Object obj) {
    }
}
