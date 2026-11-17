package Z0;

import X0.C0436d;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import c1.InterfaceC0704b;
import com.facebook.imagepipeline.producers.C0778a;
import com.facebook.imagepipeline.producers.C0784g;
import com.facebook.imagepipeline.producers.C0785h;
import com.facebook.imagepipeline.producers.C0786i;
import com.facebook.imagepipeline.producers.C0787j;
import com.facebook.imagepipeline.producers.C0788k;
import com.facebook.imagepipeline.producers.C0789l;
import com.facebook.imagepipeline.producers.C0792o;
import com.facebook.imagepipeline.producers.C0793p;
import com.facebook.imagepipeline.producers.C0795s;
import com.facebook.imagepipeline.producers.C0797u;
import com.facebook.imagepipeline.producers.C0798v;
import com.facebook.imagepipeline.producers.C0800x;
import com.facebook.imagepipeline.producers.C0801y;
import com.facebook.imagepipeline.producers.C0802z;
import com.facebook.imagepipeline.producers.LocalExifThumbnailProducer;
import com.facebook.imagepipeline.producers.X;
import com.facebook.imagepipeline.producers.Z;
import com.facebook.imagepipeline.producers.a0;
import com.facebook.imagepipeline.producers.c0;
import com.facebook.imagepipeline.producers.h0;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.imagepipeline.producers.m0;
import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.producers.q0;
import com.facebook.imagepipeline.producers.s0;
import com.facebook.imagepipeline.producers.t0;
import q0.InterfaceC1828n;
import t0.InterfaceC1925a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class C {

    /* renamed from: a, reason: collision with root package name */
    protected ContentResolver f5662a;

    /* renamed from: b, reason: collision with root package name */
    protected Resources f5663b;

    /* renamed from: c, reason: collision with root package name */
    protected AssetManager f5664c;

    /* renamed from: d, reason: collision with root package name */
    protected final InterfaceC1925a f5665d;

    /* renamed from: e, reason: collision with root package name */
    protected final InterfaceC0704b f5666e;

    /* renamed from: f, reason: collision with root package name */
    protected final c1.d f5667f;

    /* renamed from: g, reason: collision with root package name */
    protected final EnumC0450n f5668g;

    /* renamed from: h, reason: collision with root package name */
    protected final boolean f5669h;

    /* renamed from: i, reason: collision with root package name */
    protected final boolean f5670i;

    /* renamed from: j, reason: collision with root package name */
    protected final InterfaceC0452p f5671j;

    /* renamed from: k, reason: collision with root package name */
    protected final t0.h f5672k;

    /* renamed from: l, reason: collision with root package name */
    protected final InterfaceC1828n f5673l;

    /* renamed from: m, reason: collision with root package name */
    protected final X0.x f5674m;

    /* renamed from: n, reason: collision with root package name */
    protected final X0.x f5675n;

    /* renamed from: o, reason: collision with root package name */
    protected final X0.k f5676o;

    /* renamed from: p, reason: collision with root package name */
    protected final C0436d f5677p;

    /* renamed from: q, reason: collision with root package name */
    protected final C0436d f5678q;

    /* renamed from: r, reason: collision with root package name */
    protected final W0.b f5679r;

    /* renamed from: s, reason: collision with root package name */
    protected final int f5680s;

    /* renamed from: t, reason: collision with root package name */
    protected final int f5681t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f5682u;

    /* renamed from: v, reason: collision with root package name */
    protected final C0437a f5683v;

    /* renamed from: w, reason: collision with root package name */
    protected final int f5684w;

    /* renamed from: x, reason: collision with root package name */
    protected final boolean f5685x;

    public C(Context context, InterfaceC1925a interfaceC1925a, InterfaceC0704b interfaceC0704b, c1.d dVar, EnumC0450n enumC0450n, boolean z6, boolean z7, InterfaceC0452p interfaceC0452p, t0.h hVar, X0.x xVar, X0.x xVar2, InterfaceC1828n interfaceC1828n, X0.k kVar, W0.b bVar, int i6, int i7, boolean z8, int i8, C0437a c0437a, boolean z9, int i9) {
        this.f5662a = context.getApplicationContext().getContentResolver();
        this.f5663b = context.getApplicationContext().getResources();
        this.f5664c = context.getApplicationContext().getAssets();
        this.f5665d = interfaceC1925a;
        this.f5666e = interfaceC0704b;
        this.f5667f = dVar;
        this.f5668g = enumC0450n;
        this.f5669h = z6;
        this.f5670i = z7;
        this.f5671j = interfaceC0452p;
        this.f5672k = hVar;
        this.f5675n = xVar;
        this.f5674m = xVar2;
        this.f5673l = interfaceC1828n;
        this.f5676o = kVar;
        this.f5679r = bVar;
        this.f5677p = new C0436d(i9);
        this.f5678q = new C0436d(i9);
        this.f5680s = i6;
        this.f5681t = i7;
        this.f5682u = z8;
        this.f5684w = i8;
        this.f5683v = c0437a;
        this.f5685x = z9;
    }

    public static C0778a a(c0 c0Var) {
        return new C0778a(c0Var);
    }

    public static C0789l h(c0 c0Var, c0 c0Var2) {
        return new C0789l(c0Var, c0Var2);
    }

    public Z A(c0 c0Var) {
        return new Z(this.f5675n, this.f5676o, c0Var);
    }

    public a0 B(c0 c0Var) {
        return new a0(c0Var, this.f5679r, this.f5671j.c());
    }

    public h0 C() {
        return new h0(this.f5671j.e(), this.f5672k, this.f5662a);
    }

    public j0 D(c0 c0Var, boolean z6, l1.d dVar) {
        return new j0(this.f5671j.c(), this.f5672k, c0Var, z6, dVar);
    }

    public m0 E(c0 c0Var) {
        return new m0(c0Var);
    }

    public q0 F(c0 c0Var) {
        return new q0(5, this.f5671j.b(), c0Var);
    }

    public s0 G(t0[] t0VarArr) {
        return new s0(t0VarArr);
    }

    public c0 b(c0 c0Var, o0 o0Var) {
        return new n0(c0Var, o0Var);
    }

    public C0784g c(c0 c0Var) {
        return new C0784g(this.f5675n, this.f5676o, c0Var);
    }

    public C0785h d(c0 c0Var) {
        return new C0785h(this.f5676o, c0Var);
    }

    public C0786i e(c0 c0Var) {
        return new C0786i(this.f5675n, this.f5676o, c0Var);
    }

    public C0787j f(c0 c0Var) {
        return new C0787j(c0Var, this.f5680s, this.f5681t, this.f5682u);
    }

    public C0788k g(c0 c0Var) {
        return new C0788k(this.f5674m, this.f5673l, this.f5676o, this.f5677p, this.f5678q, c0Var);
    }

    public C0792o i() {
        return new C0792o(this.f5672k);
    }

    public C0793p j(c0 c0Var) {
        return new C0793p(this.f5665d, this.f5671j.a(), this.f5666e, this.f5667f, this.f5668g, this.f5669h, this.f5670i, c0Var, this.f5684w, this.f5683v, null, q0.o.f16984b);
    }

    public C0795s k(c0 c0Var) {
        return new C0795s(c0Var, this.f5671j.g());
    }

    public C0797u l(c0 c0Var) {
        return new C0797u(this.f5673l, this.f5676o, c0Var);
    }

    public C0798v m(c0 c0Var) {
        return new C0798v(this.f5673l, this.f5676o, c0Var);
    }

    public C0800x n(c0 c0Var) {
        return new C0800x(this.f5676o, this.f5685x, c0Var);
    }

    public c0 o(c0 c0Var) {
        return new C0801y(this.f5674m, this.f5676o, c0Var);
    }

    public C0802z p(c0 c0Var) {
        return new C0802z(this.f5673l, this.f5676o, this.f5677p, this.f5678q, c0Var);
    }

    public com.facebook.imagepipeline.producers.G q() {
        return new com.facebook.imagepipeline.producers.G(this.f5671j.e(), this.f5672k, this.f5664c);
    }

    public com.facebook.imagepipeline.producers.H r() {
        return new com.facebook.imagepipeline.producers.H(this.f5671j.e(), this.f5672k, this.f5662a);
    }

    public com.facebook.imagepipeline.producers.I s() {
        return new com.facebook.imagepipeline.producers.I(this.f5671j.e(), this.f5672k, this.f5662a);
    }

    public LocalExifThumbnailProducer t() {
        return new LocalExifThumbnailProducer(this.f5671j.f(), this.f5672k, this.f5662a);
    }

    public com.facebook.imagepipeline.producers.L u() {
        return new com.facebook.imagepipeline.producers.L(this.f5671j.e(), this.f5672k);
    }

    public com.facebook.imagepipeline.producers.M v() {
        return new com.facebook.imagepipeline.producers.M(this.f5671j.e(), this.f5672k, this.f5663b);
    }

    public com.facebook.imagepipeline.producers.Q w() {
        return new com.facebook.imagepipeline.producers.Q(this.f5671j.c(), this.f5662a);
    }

    public com.facebook.imagepipeline.producers.S x() {
        return new com.facebook.imagepipeline.producers.S(this.f5671j.e(), this.f5662a);
    }

    public c0 y(com.facebook.imagepipeline.producers.W w6) {
        return new com.facebook.imagepipeline.producers.V(this.f5672k, this.f5665d, w6);
    }

    public X z(c0 c0Var) {
        return new X(this.f5673l, this.f5676o, this.f5672k, this.f5665d, c0Var);
    }
}
