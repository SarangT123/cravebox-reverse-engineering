package Z0;

import X0.InterfaceC0433a;
import X0.x;
import android.content.Context;
import c1.C0703a;
import c1.InterfaceC0704b;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.producers.p0;
import d1.InterfaceC1374a;
import java.util.Set;
import n1.C1721a;
import n1.C1722b;
import q0.AbstractC1825k;
import q0.InterfaceC1828n;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class y {

    /* renamed from: o, reason: collision with root package name */
    private static final Class f5955o = y.class;

    /* renamed from: p, reason: collision with root package name */
    private static y f5956p;

    /* renamed from: q, reason: collision with root package name */
    private static C0455t f5957q;

    /* renamed from: r, reason: collision with root package name */
    private static boolean f5958r;

    /* renamed from: a, reason: collision with root package name */
    private final o0 f5959a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0457v f5960b;

    /* renamed from: c, reason: collision with root package name */
    private final C0437a f5961c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1828n f5962d;

    /* renamed from: e, reason: collision with root package name */
    private X0.n f5963e;

    /* renamed from: f, reason: collision with root package name */
    private X0.u f5964f;

    /* renamed from: g, reason: collision with root package name */
    private X0.n f5965g;

    /* renamed from: h, reason: collision with root package name */
    private X0.u f5966h;

    /* renamed from: i, reason: collision with root package name */
    private InterfaceC0704b f5967i;

    /* renamed from: j, reason: collision with root package name */
    private l1.d f5968j;

    /* renamed from: k, reason: collision with root package name */
    private C f5969k;

    /* renamed from: l, reason: collision with root package name */
    private W f5970l;

    /* renamed from: m, reason: collision with root package name */
    private W0.b f5971m;

    /* renamed from: n, reason: collision with root package name */
    private i1.f f5972n;

    public y(InterfaceC0457v interfaceC0457v) {
        if (k1.b.d()) {
            k1.b.a("ImagePipelineConfig()");
        }
        InterfaceC0457v interfaceC0457v2 = (InterfaceC0457v) AbstractC1825k.g(interfaceC0457v);
        this.f5960b = interfaceC0457v2;
        this.f5959a = interfaceC0457v2.F().F() ? new com.facebook.imagepipeline.producers.A(interfaceC0457v.H().b()) : new p0(interfaceC0457v.H().b());
        this.f5961c = new C0437a(interfaceC0457v.e());
        if (k1.b.d()) {
            k1.b.b();
        }
        this.f5962d = interfaceC0457v2.d();
        if (interfaceC0457v2.F().z()) {
            U0.e.e().g(true);
        }
    }

    private C0455t a() {
        W wP = p();
        Set setJ = this.f5960b.j();
        Set setB = this.f5960b.b();
        InterfaceC1828n interfaceC1828nU = this.f5960b.u();
        X0.u uVarE = e();
        X0.u uVarH = h();
        InterfaceC1828n interfaceC1828n = this.f5962d;
        X0.k kVarL = this.f5960b.l();
        o0 o0Var = this.f5959a;
        InterfaceC1828n interfaceC1828nT = this.f5960b.F().t();
        InterfaceC1828n interfaceC1828nH = this.f5960b.F().H();
        this.f5960b.C();
        return new C0455t(wP, setJ, setB, interfaceC1828nU, uVarE, uVarH, interfaceC1828n, kVarL, o0Var, interfaceC1828nT, interfaceC1828nH, null, this.f5960b);
    }

    private V0.a c() {
        W0.b bVarM = m();
        InterfaceC0452p interfaceC0452pH = this.f5960b.H();
        X0.n nVarD = d();
        boolean zJ = this.f5960b.F().j();
        boolean zV = this.f5960b.F().v();
        int iC = this.f5960b.F().c();
        int iD = this.f5960b.F().d();
        this.f5960b.v();
        V0.b.a(bVarM, interfaceC0452pH, nVarD, zJ, zV, iC, iD, null);
        return null;
    }

    private InterfaceC0704b i() {
        if (this.f5967i == null) {
            if (this.f5960b.E() != null) {
                this.f5967i = this.f5960b.E();
            } else {
                c();
                InterfaceC0704b interfaceC0704bR = r();
                this.f5960b.z();
                this.f5967i = new C0703a(null, null, interfaceC0704bR, n());
            }
        }
        return this.f5967i;
    }

    private l1.d k() {
        if (this.f5968j == null) {
            if (this.f5960b.x() == null && this.f5960b.w() == null && this.f5960b.F().I()) {
                this.f5968j = new l1.h(this.f5960b.F().m());
            } else {
                this.f5968j = new l1.f(this.f5960b.F().m(), this.f5960b.F().x(), this.f5960b.x(), this.f5960b.w(), this.f5960b.F().E());
            }
        }
        return this.f5968j;
    }

    public static y l() {
        return (y) AbstractC1825k.h(f5956p, "ImagePipelineFactory was not initialized!");
    }

    private C o() {
        if (this.f5969k == null) {
            this.f5969k = this.f5960b.F().p().a(this.f5960b.getContext(), this.f5960b.a().i(), i(), this.f5960b.p(), this.f5960b.B(), this.f5960b.m(), this.f5960b.F().A(), this.f5960b.H(), this.f5960b.a().g(this.f5960b.c()), this.f5960b.a().h(), e(), h(), this.f5962d, this.f5960b.l(), m(), this.f5960b.F().g(), this.f5960b.F().f(), this.f5960b.F().e(), this.f5960b.F().m(), f(), this.f5960b.F().l(), this.f5960b.F().u());
        }
        return this.f5969k;
    }

    private W p() {
        boolean zW = this.f5960b.F().w();
        if (this.f5970l == null) {
            this.f5970l = new W(this.f5960b.getContext().getApplicationContext().getContentResolver(), o(), this.f5960b.g(), this.f5960b.m(), this.f5960b.F().K(), this.f5959a, this.f5960b.B(), zW, this.f5960b.F().J(), this.f5960b.A(), k(), this.f5960b.F().D(), this.f5960b.F().B(), this.f5960b.F().a(), this.f5960b.o());
        }
        return this.f5970l;
    }

    public static synchronized void s(InterfaceC0457v interfaceC0457v) {
        if (f5956p != null) {
            AbstractC1855a.E(f5955o, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
            if (f5958r) {
                return;
            }
        }
        f5956p = new y(interfaceC0457v);
    }

    public static synchronized void t(Context context) {
        try {
            if (k1.b.d()) {
                k1.b.a("ImagePipelineFactory#initialize");
            }
            s(C0456u.K(context).a());
            if (k1.b.d()) {
                k1.b.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public InterfaceC1374a b(Context context) {
        c();
        return null;
    }

    public X0.n d() {
        if (this.f5963e == null) {
            InterfaceC0433a interfaceC0433aF = this.f5960b.f();
            InterfaceC1828n interfaceC1828nD = this.f5960b.D();
            t0.d dVarY = this.f5960b.y();
            x.a aVarN = this.f5960b.n();
            boolean zR = this.f5960b.F().r();
            boolean zQ = this.f5960b.F().q();
            this.f5960b.t();
            this.f5963e = interfaceC0433aF.a(interfaceC1828nD, dVarY, aVarN, zR, zQ, null);
        }
        return this.f5963e;
    }

    public X0.u e() {
        if (this.f5964f == null) {
            this.f5964f = X0.v.a(d(), this.f5960b.s());
        }
        return this.f5964f;
    }

    public C0437a f() {
        return this.f5961c;
    }

    public X0.n g() {
        if (this.f5965g == null) {
            this.f5965g = X0.r.a(this.f5960b.G(), this.f5960b.y(), this.f5960b.k());
        }
        return this.f5965g;
    }

    public X0.u h() {
        if (this.f5966h == null) {
            this.f5966h = X0.s.a(this.f5960b.h() != null ? this.f5960b.h() : g(), this.f5960b.s());
        }
        return this.f5966h;
    }

    public C0455t j() {
        if (f5957q == null) {
            f5957q = a();
        }
        return f5957q;
    }

    public W0.b m() {
        if (this.f5971m == null) {
            this.f5971m = W0.c.a(this.f5960b.a(), n(), f());
        }
        return this.f5971m;
    }

    public i1.f n() {
        if (this.f5972n == null) {
            this.f5972n = i1.g.a(this.f5960b.a(), this.f5960b.F().G(), this.f5960b.F().s(), this.f5960b.F().o());
        }
        return this.f5972n;
    }

    public InterfaceC1374a q() {
        if (this.f5960b.F().z()) {
            return new C1721a();
        }
        return null;
    }

    public InterfaceC0704b r() {
        if (this.f5960b.F().z()) {
            return new C1722b(this.f5960b.getContext().getApplicationContext().getResources());
        }
        return null;
    }
}
