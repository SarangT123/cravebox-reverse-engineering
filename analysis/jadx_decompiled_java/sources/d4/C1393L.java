package d4;

import com.polidea.rxandroidble2.exceptions.BleScanException;
import d4.C1386E;
import d4.InterfaceC1399a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import k4.C1629C;
import k4.InterfaceC1630D;
import l4.InterfaceC1668a;
import m4.C1694F;
import m4.C1696H;
import m4.C1700c;
import m4.C1707j;
import n4.InterfaceC1729a;
import x4.InterfaceC2052d;
import x4.InterfaceC2053e;
import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1393L extends AbstractC1388G {

    /* renamed from: a, reason: collision with root package name */
    final InterfaceC1668a f15111a;

    /* renamed from: b, reason: collision with root package name */
    private final C1696H f15112b;

    /* renamed from: c, reason: collision with root package name */
    private final f4.n f15113c;

    /* renamed from: d, reason: collision with root package name */
    final InterfaceC1630D f15114d;

    /* renamed from: e, reason: collision with root package name */
    final k4.s f15115e;

    /* renamed from: f, reason: collision with root package name */
    final InterfaceC2053e f15116f;

    /* renamed from: g, reason: collision with root package name */
    private final InterfaceC1399a.b f15117g;

    /* renamed from: h, reason: collision with root package name */
    final u4.r f15118h;

    /* renamed from: i, reason: collision with root package name */
    final Map f15119i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private final C1700c f15120j;

    /* renamed from: k, reason: collision with root package name */
    private final C1694F f15121k;

    /* renamed from: l, reason: collision with root package name */
    private final u4.l f15122l;

    /* renamed from: m, reason: collision with root package name */
    private final m4.w f15123m;

    /* renamed from: n, reason: collision with root package name */
    private final X.a f15124n;

    /* renamed from: o, reason: collision with root package name */
    private final InterfaceC1729a f15125o;

    /* renamed from: p, reason: collision with root package name */
    private final m4.p f15126p;

    /* renamed from: q, reason: collision with root package name */
    private final C1707j f15127q;

    C1393L(C1700c c1700c, C1694F c1694f, InterfaceC1668a interfaceC1668a, u4.l lVar, C1696H c1696h, m4.w wVar, X.a aVar, f4.n nVar, InterfaceC1630D interfaceC1630D, k4.s sVar, InterfaceC2053e interfaceC2053e, u4.r rVar, InterfaceC1399a.b bVar, InterfaceC1729a interfaceC1729a, m4.p pVar, C1707j c1707j) {
        this.f15111a = interfaceC1668a;
        this.f15120j = c1700c;
        this.f15121k = c1694f;
        this.f15122l = lVar;
        this.f15112b = c1696h;
        this.f15123m = wVar;
        this.f15124n = aVar;
        this.f15113c = nVar;
        this.f15114d = interfaceC1630D;
        this.f15115e = sVar;
        this.f15116f = interfaceC2053e;
        this.f15118h = rVar;
        this.f15117g = bVar;
        this.f15125o = interfaceC1729a;
        this.f15126p = pVar;
        this.f15127q = c1707j;
    }

    public static /* synthetic */ u4.o d(C1393L c1393l, n4.g gVar, n4.d[] dVarArr) {
        c1393l.f15115e.a(gVar.h());
        C1629C c1629cA = c1393l.f15114d.a(gVar, dVarArr);
        return c1393l.f15111a.a(c1629cA.f16066a).C0(c1393l.f15118h).k(c1629cA.f16067b).U(c1393l.f15116f).y(new InterfaceC2052d() { // from class: d4.I
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                C1393L.f((n4.f) obj);
            }
        }).Y(c1393l.h());
    }

    public static /* synthetic */ boolean e(C1386E.b bVar) {
        return bVar != C1386E.b.f15095c;
    }

    public static /* synthetic */ void f(n4.f fVar) {
        if (f4.p.i()) {
            f4.p.k("%s", fVar);
        }
    }

    private void i() {
        if (!this.f15121k.b()) {
            throw new UnsupportedOperationException("RxAndroidBle library needs a BluetoothAdapter to be available in the system to work. If this is a test on an emulator then you can use 'https://github.com/Polidea/RxAndroidBle/tree/master/mockrxandroidble'");
        }
    }

    @Override // d4.AbstractC1388G
    public InterfaceC1397P b(String str) {
        i();
        return this.f15113c.a(str);
    }

    @Override // d4.AbstractC1388G
    public u4.l c(final n4.g gVar, final n4.d... dVarArr) {
        return u4.l.p(new Callable() { // from class: d4.H
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C1393L.d(this.f15108m, gVar, dVarArr);
            }
        });
    }

    protected void finalize() throws Throwable {
        this.f15117g.a();
        super.finalize();
    }

    u4.l h() {
        return this.f15122l.G(new InterfaceC2055g() { // from class: d4.J
            @Override // x4.InterfaceC2055g
            public final boolean test(Object obj) {
                return C1393L.e((C1386E.b) obj);
            }
        }).H().d(new InterfaceC2053e() { // from class: d4.K
            @Override // x4.InterfaceC2053e
            public final Object apply(Object obj) {
                return u4.i.c(new BleScanException(1));
            }
        }).h();
    }
}
