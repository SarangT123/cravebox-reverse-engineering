package F0;

import Q0.l;
import X0.x;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.drawee.drawable.AbstractC0772a;
import com.facebook.drawee.drawable.InterfaceC0774c;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.q;
import d1.InterfaceC1374a;
import e1.InterfaceC1429d;
import g1.C1478c;
import g1.InterfaceC1480e;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import q0.AbstractC1823i;
import q0.AbstractC1825k;
import q0.C1820f;
import q0.InterfaceC1828n;
import r0.AbstractC1855a;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e extends J0.a {

    /* renamed from: M, reason: collision with root package name */
    private static final Class f945M = e.class;

    /* renamed from: A, reason: collision with root package name */
    private final InterfaceC1374a f946A;

    /* renamed from: B, reason: collision with root package name */
    private final C1820f f947B;

    /* renamed from: C, reason: collision with root package name */
    private final x f948C;

    /* renamed from: D, reason: collision with root package name */
    private k0.d f949D;

    /* renamed from: E, reason: collision with root package name */
    private InterfaceC1828n f950E;

    /* renamed from: F, reason: collision with root package name */
    private boolean f951F;

    /* renamed from: G, reason: collision with root package name */
    private C1820f f952G;

    /* renamed from: H, reason: collision with root package name */
    private G0.a f953H;

    /* renamed from: I, reason: collision with root package name */
    private Set f954I;

    /* renamed from: J, reason: collision with root package name */
    private com.facebook.imagepipeline.request.b f955J;

    /* renamed from: K, reason: collision with root package name */
    private com.facebook.imagepipeline.request.b[] f956K;

    /* renamed from: L, reason: collision with root package name */
    private com.facebook.imagepipeline.request.b f957L;

    /* renamed from: z, reason: collision with root package name */
    private final Resources f958z;

    public e(Resources resources, I0.a aVar, InterfaceC1374a interfaceC1374a, InterfaceC1374a interfaceC1374a2, Executor executor, x xVar, C1820f c1820f) {
        super(aVar, executor, null, null);
        this.f958z = resources;
        this.f946A = new a(resources, interfaceC1374a, interfaceC1374a2);
        this.f947B = c1820f;
        this.f948C = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static o l0(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof o) {
            return (o) drawable;
        }
        if (drawable instanceof InterfaceC0774c) {
            return l0(((InterfaceC0774c) drawable).getDrawable());
        }
        if (drawable instanceof AbstractC0772a) {
            AbstractC0772a abstractC0772a = (AbstractC0772a) drawable;
            int iD = abstractC0772a.d();
            for (int i6 = 0; i6 < iD; i6++) {
                o oVarL0 = l0(abstractC0772a.b(i6));
                if (oVarL0 != null) {
                    return oVarL0;
                }
            }
        }
        return null;
    }

    private void r0(InterfaceC1828n interfaceC1828n) {
        this.f950E = interfaceC1828n;
        v0(null);
    }

    private Drawable u0(C1820f c1820f, InterfaceC1429d interfaceC1429d) {
        Drawable drawableA;
        if (c1820f == null) {
            return null;
        }
        int size = c1820f.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = c1820f.get(i6);
            i6++;
            InterfaceC1374a interfaceC1374a = (InterfaceC1374a) obj;
            if (interfaceC1374a.b(interfaceC1429d) && (drawableA = interfaceC1374a.a(interfaceC1429d)) != null) {
                return drawableA;
            }
        }
        return null;
    }

    private void v0(InterfaceC1429d interfaceC1429d) {
        if (this.f951F) {
            if (s() == null) {
                K0.a aVar = new K0.a();
                k(new L0.a(aVar));
                b0(aVar);
            }
            if (s() instanceof K0.a) {
                C0(interfaceC1429d, (K0.a) s());
            }
        }
    }

    @Override // J0.a
    protected Uri A() {
        return l.a(this.f955J, this.f957L, this.f956K, com.facebook.imagepipeline.request.b.REQUEST_TO_URI_FN);
    }

    public void A0(C1820f c1820f) {
        this.f952G = c1820f;
    }

    public void B0(boolean z6) {
        this.f951F = z6;
    }

    protected void C0(InterfaceC1429d interfaceC1429d, K0.a aVar) {
        o oVarL0;
        aVar.j(w());
        O0.b bVarC = c();
        q qVarL = null;
        if (bVarC != null && (oVarL0 = l0(bVarC.e())) != null) {
            qVarL = oVarL0.l();
        }
        aVar.m(qVarL);
        String strN0 = n0();
        if (strN0 != null) {
            aVar.b("cc", strN0);
        }
        if (interfaceC1429d == null) {
            aVar.i();
        } else {
            aVar.k(interfaceC1429d.e(), interfaceC1429d.b());
            aVar.l(interfaceC1429d.l0());
        }
    }

    @Override // J0.a, O0.a
    public void g(O0.b bVar) {
        super.g(bVar);
        v0(null);
    }

    public synchronized void j0(InterfaceC1480e interfaceC1480e) {
        try {
            if (this.f954I == null) {
                this.f954I = new HashSet();
            }
            this.f954I.add(interfaceC1480e);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.a
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public Drawable m(AbstractC1951a abstractC1951a) {
        try {
            if (k1.b.d()) {
                k1.b.a("PipelineDraweeController#createDrawable");
            }
            AbstractC1825k.i(AbstractC1951a.Z(abstractC1951a));
            InterfaceC1429d interfaceC1429d = (InterfaceC1429d) abstractC1951a.V();
            v0(interfaceC1429d);
            Drawable drawableU0 = u0(this.f952G, interfaceC1429d);
            if (drawableU0 != null) {
                if (k1.b.d()) {
                    k1.b.b();
                }
                return drawableU0;
            }
            Drawable drawableU02 = u0(this.f947B, interfaceC1429d);
            if (drawableU02 != null) {
                if (k1.b.d()) {
                    k1.b.b();
                }
                return drawableU02;
            }
            Drawable drawableA = this.f946A.a(interfaceC1429d);
            if (drawableA != null) {
                if (k1.b.d()) {
                    k1.b.b();
                }
                return drawableA;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + interfaceC1429d);
        } catch (Throwable th) {
            if (k1.b.d()) {
                k1.b.b();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.a
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public AbstractC1951a o() {
        k0.d dVar;
        if (k1.b.d()) {
            k1.b.a("PipelineDraweeController#getCachedImage");
        }
        try {
            x xVar = this.f948C;
            if (xVar != null && (dVar = this.f949D) != null) {
                AbstractC1951a abstractC1951a = xVar.get(dVar);
                if (abstractC1951a != null && !((InterfaceC1429d) abstractC1951a.V()).L().a()) {
                    abstractC1951a.close();
                    return null;
                }
                if (k1.b.d()) {
                    k1.b.b();
                }
                return abstractC1951a;
            }
            if (k1.b.d()) {
                k1.b.b();
            }
            return null;
        } finally {
            if (k1.b.d()) {
                k1.b.b();
            }
        }
    }

    protected String n0() {
        Object objP = p();
        if (objP == null) {
            return null;
        }
        return objP.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.a
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public int y(AbstractC1951a abstractC1951a) {
        if (abstractC1951a != null) {
            return abstractC1951a.W();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.a
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public e1.l z(AbstractC1951a abstractC1951a) {
        AbstractC1825k.i(AbstractC1951a.Z(abstractC1951a));
        return ((InterfaceC1429d) abstractC1951a.V()).Q();
    }

    public synchronized InterfaceC1480e q0() {
        Set set = this.f954I;
        if (set == null) {
            return null;
        }
        return new C1478c(set);
    }

    public void s0(InterfaceC1828n interfaceC1828n, String str, k0.d dVar, Object obj, C1820f c1820f) {
        if (k1.b.d()) {
            k1.b.a("PipelineDraweeController#initialize");
        }
        super.E(str, obj);
        r0(interfaceC1828n);
        this.f949D = dVar;
        A0(c1820f);
        v0(null);
        if (k1.b.d()) {
            k1.b.b();
        }
    }

    @Override // J0.a
    protected A0.c t() {
        if (k1.b.d()) {
            k1.b.a("PipelineDraweeController#getDataSource");
        }
        if (AbstractC1855a.w(2)) {
            AbstractC1855a.y(f945M, "controller %x: getDataSource", Integer.valueOf(System.identityHashCode(this)));
        }
        A0.c cVar = (A0.c) this.f950E.get();
        if (k1.b.d()) {
            k1.b.b();
        }
        return cVar;
    }

    protected synchronized void t0(Q0.g gVar, J0.b bVar) {
        try {
            G0.a aVar = this.f953H;
            if (aVar != null) {
                aVar.f();
            }
            if (gVar != null) {
                if (this.f953H == null) {
                    this.f953H = new G0.a(AwakeTimeSinceBootClock.get(), this);
                }
                this.f953H.c(gVar);
                this.f953H.g(true);
            }
            this.f955J = (com.facebook.imagepipeline.request.b) bVar.l();
            this.f956K = (com.facebook.imagepipeline.request.b[]) bVar.k();
            this.f957L = (com.facebook.imagepipeline.request.b) bVar.m();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // J0.a
    public String toString() {
        return AbstractC1823i.b(this).b("super", super.toString()).b("dataSourceSupplier", this.f950E).toString();
    }

    @Override // J0.a
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public Map L(e1.l lVar) {
        if (lVar == null) {
            return null;
        }
        return lVar.getExtras();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.a
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public void N(String str, AbstractC1951a abstractC1951a) {
        super.N(str, abstractC1951a);
        synchronized (this) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.a
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public void S(AbstractC1951a abstractC1951a) {
        AbstractC1951a.T(abstractC1951a);
    }

    public synchronized void z0(InterfaceC1480e interfaceC1480e) {
        Set set = this.f954I;
        if (set == null) {
            return;
        }
        set.remove(interfaceC1480e);
    }

    @Override // J0.a
    protected void Q(Drawable drawable) {
    }
}
