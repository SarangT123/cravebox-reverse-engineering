package Q0;

import Q0.b;
import T4.AbstractC0390o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j extends h {

    /* renamed from: A, reason: collision with root package name */
    private long f3960A;

    /* renamed from: B, reason: collision with root package name */
    private long f3961B;

    /* renamed from: C, reason: collision with root package name */
    private long f3962C;

    /* renamed from: D, reason: collision with root package name */
    private boolean f3963D;

    /* renamed from: E, reason: collision with root package name */
    private int f3964E;

    /* renamed from: F, reason: collision with root package name */
    private int f3965F;

    /* renamed from: G, reason: collision with root package name */
    private Throwable f3966G;

    /* renamed from: H, reason: collision with root package name */
    private e f3967H;

    /* renamed from: I, reason: collision with root package name */
    private n f3968I;

    /* renamed from: J, reason: collision with root package name */
    private long f3969J;

    /* renamed from: K, reason: collision with root package name */
    private long f3970K;

    /* renamed from: L, reason: collision with root package name */
    private b.a f3971L;

    /* renamed from: s, reason: collision with root package name */
    private String f3972s;

    /* renamed from: t, reason: collision with root package name */
    private String f3973t;

    /* renamed from: u, reason: collision with root package name */
    private Object f3974u;

    /* renamed from: v, reason: collision with root package name */
    private Object f3975v;

    /* renamed from: w, reason: collision with root package name */
    private Object f3976w;

    /* renamed from: x, reason: collision with root package name */
    private long f3977x;

    /* renamed from: y, reason: collision with root package name */
    private long f3978y;

    /* renamed from: z, reason: collision with root package name */
    private long f3979z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k infra) {
        super(infra);
        kotlin.jvm.internal.m.f(infra, "infra");
        this.f3977x = -1L;
        this.f3978y = -1L;
        this.f3979z = -1L;
        this.f3960A = -1L;
        this.f3961B = -1L;
        this.f3962C = -1L;
        this.f3964E = -1;
        this.f3965F = -1;
        this.f3967H = e.f3892p;
        this.f3968I = n.f3989p;
        this.f3969J = -1L;
        this.f3970K = -1L;
    }

    public final void A(long j6) {
        this.f3979z = j6;
    }

    public final void B(String str) {
        this.f3972s = str;
    }

    public final void C(long j6) {
        this.f3978y = j6;
    }

    public final void D(long j6) {
        this.f3977x = j6;
    }

    public final void E(Throwable th) {
        this.f3966G = th;
    }

    public final void F(b.a aVar) {
        this.f3971L = aVar;
    }

    public final void G(Object obj) {
        this.f3976w = obj;
    }

    public final void H(e eVar) {
        kotlin.jvm.internal.m.f(eVar, "<set-?>");
        this.f3967H = eVar;
    }

    public final void I(Object obj) {
        this.f3974u = obj;
    }

    public final void J(long j6) {
        this.f3962C = j6;
    }

    public final void K(long j6) {
        this.f3961B = j6;
    }

    public final void L(long j6) {
        this.f3970K = j6;
    }

    public final void M(int i6) {
        this.f3965F = i6;
    }

    public final void N(int i6) {
        this.f3964E = i6;
    }

    public final void O(boolean z6) {
        this.f3963D = z6;
    }

    public final void P(String str) {
        this.f3973t = str;
    }

    public final void Q(long j6) {
        this.f3969J = j6;
    }

    public final void R(boolean z6) {
        this.f3968I = z6 ? n.f3990q : n.f3991r;
    }

    public final f S() {
        return new f(j(), this.f3972s, this.f3973t, this.f3974u, this.f3975v, this.f3976w, this.f3977x, this.f3978y, this.f3979z, this.f3960A, this.f3961B, this.f3962C, f(), n(), this.f3963D, this.f3964E, this.f3965F, this.f3966G, this.f3968I, this.f3969J, this.f3970K, null, this.f3971L, a(), o(), c(), d(), b(), r(), q(), l(), p(), AbstractC0390o.f0(k()), m(), h(), i(), g(), e());
    }

    public final void w() {
        this.f3973t = null;
        this.f3974u = null;
        this.f3975v = null;
        this.f3976w = null;
        this.f3963D = false;
        this.f3964E = -1;
        this.f3965F = -1;
        this.f3966G = null;
        this.f3967H = e.f3892p;
        this.f3968I = n.f3989p;
        this.f3971L = null;
        x();
        s();
    }

    public final void x() {
        this.f3961B = -1L;
        this.f3962C = -1L;
        this.f3977x = -1L;
        this.f3979z = -1L;
        this.f3960A = -1L;
        this.f3969J = -1L;
        this.f3970K = -1L;
        k().clear();
        u(false);
        t(null);
        v(null);
    }

    public final void y(Object obj) {
        this.f3975v = obj;
    }

    public final void z(long j6) {
        this.f3960A = j6;
    }
}
