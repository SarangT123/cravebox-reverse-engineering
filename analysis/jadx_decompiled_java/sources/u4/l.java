package u4;

import G4.B;
import G4.C;
import G4.C0318b;
import G4.C0320d;
import G4.C0322f;
import G4.C0323g;
import G4.C0324h;
import G4.C0325i;
import G4.C0326j;
import G4.C0327k;
import G4.C0328l;
import G4.C0329m;
import G4.C0330n;
import G4.C0331o;
import G4.C0333q;
import G4.C0334s;
import G4.C0335t;
import G4.C0336u;
import G4.C0337v;
import G4.C0338w;
import G4.C0340y;
import G4.C0341z;
import G4.CallableC0339x;
import G4.D;
import G4.E;
import G4.F;
import G4.G;
import G4.H;
import G4.K;
import G4.M;
import G4.N;
import G4.O;
import G4.P;
import G4.Q;
import G4.S;
import G4.T;
import G4.U;
import G4.V;
import G4.W;
import G4.X;
import G4.Y;
import G4.b0;
import G4.c0;
import G4.d0;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import x4.InterfaceC2053e;
import x4.InterfaceC2055g;
import z4.AbstractC2160a;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l implements o {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17521a;

        static {
            int[] iArr = new int[EnumC1982a.values().length];
            f17521a = iArr;
            try {
                iArr[EnumC1982a.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17521a[EnumC1982a.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17521a[EnumC1982a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17521a[EnumC1982a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static l A0(long j6, TimeUnit timeUnit, r rVar) {
        AbstractC2161b.e(timeUnit, "unit is null");
        AbstractC2161b.e(rVar, "scheduler is null");
        return P4.a.n(new b0(Math.max(j6, 0L), timeUnit, rVar));
    }

    public static l D() {
        return P4.a.n(C0334s.f1744m);
    }

    public static l E(Throwable th) {
        AbstractC2161b.e(th, "exception is null");
        return F(AbstractC2160a.f(th));
    }

    public static l F(Callable callable) {
        AbstractC2161b.e(callable, "errorSupplier is null");
        return P4.a.n(new C0335t(callable));
    }

    public static l F0(o oVar) {
        AbstractC2161b.e(oVar, "source is null");
        return oVar instanceof l ? P4.a.n((l) oVar) : P4.a.n(new C0340y(oVar));
    }

    public static l N(Object... objArr) {
        AbstractC2161b.e(objArr, "items is null");
        return objArr.length == 0 ? D() : objArr.length == 1 ? T(objArr[0]) : P4.a.n(new C0338w(objArr));
    }

    public static l O(Callable callable) {
        AbstractC2161b.e(callable, "supplier is null");
        return P4.a.n(new CallableC0339x(callable));
    }

    public static l S(long j6, long j7, TimeUnit timeUnit, r rVar) {
        AbstractC2161b.e(timeUnit, "unit is null");
        AbstractC2161b.e(rVar, "scheduler is null");
        return P4.a.n(new C(Math.max(0L, j6), Math.max(0L, j7), timeUnit, rVar));
    }

    public static l T(Object obj) {
        AbstractC2161b.e(obj, "item is null");
        return P4.a.n(new D(obj));
    }

    public static l V(o oVar, o oVar2) {
        AbstractC2161b.e(oVar, "source1 is null");
        AbstractC2161b.e(oVar2, "source2 is null");
        return N(oVar, oVar2).L(AbstractC2160a.e(), false, 2);
    }

    public static l W(o oVar, o oVar2, o oVar3) {
        AbstractC2161b.e(oVar, "source1 is null");
        AbstractC2161b.e(oVar2, "source2 is null");
        AbstractC2161b.e(oVar3, "source3 is null");
        return N(oVar, oVar2, oVar3).L(AbstractC2160a.e(), false, 3);
    }

    public static l Z() {
        return P4.a.n(G.f1428m);
    }

    public static l g(Iterable iterable) {
        AbstractC2161b.e(iterable, "sources is null");
        return P4.a.n(new C0318b(null, iterable));
    }

    public static l h(o... oVarArr) {
        AbstractC2161b.e(oVarArr, "sources is null");
        int length = oVarArr.length;
        return length == 0 ? D() : length == 1 ? F0(oVarArr[0]) : P4.a.n(new C0318b(oVarArr, null));
    }

    public static int i() {
        return AbstractC1988g.b();
    }

    public static l l(o... oVarArr) {
        return oVarArr.length == 0 ? D() : oVarArr.length == 1 ? F0(oVarArr[0]) : P4.a.n(new C0320d(N(oVarArr), AbstractC2160a.e(), i(), M4.e.BOUNDARY));
    }

    public static l n(n nVar) {
        AbstractC2161b.e(nVar, "source is null");
        return P4.a.n(new C0323g(nVar));
    }

    public static l p(Callable callable) {
        AbstractC2161b.e(callable, "supplier is null");
        return P4.a.n(new C0325i(callable));
    }

    private l w(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2049a interfaceC2049a2) {
        AbstractC2161b.e(interfaceC2052d, "onNext is null");
        AbstractC2161b.e(interfaceC2052d2, "onError is null");
        AbstractC2161b.e(interfaceC2049a, "onComplete is null");
        AbstractC2161b.e(interfaceC2049a2, "onAfterTerminate is null");
        return P4.a.n(new C0330n(this, interfaceC2052d, interfaceC2052d2, interfaceC2049a, interfaceC2049a2));
    }

    private l y0(o oVar, InterfaceC2053e interfaceC2053e, o oVar2) {
        AbstractC2161b.e(interfaceC2053e, "itemTimeoutIndicator is null");
        return P4.a.n(new Y(this, oVar, interfaceC2053e, oVar2));
    }

    public static l z0(long j6, TimeUnit timeUnit) {
        return A0(j6, timeUnit, Q4.a.a());
    }

    public final l A(InterfaceC2049a interfaceC2049a) {
        AbstractC2161b.e(interfaceC2049a, "onTerminate is null");
        return w(AbstractC2160a.d(), AbstractC2160a.a(interfaceC2049a), interfaceC2049a, AbstractC2160a.f18207c);
    }

    public final i B(long j6) {
        if (j6 >= 0) {
            return P4.a.m(new C0333q(this, j6));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j6);
    }

    public final AbstractC1988g B0(EnumC1982a enumC1982a) {
        D4.i iVar = new D4.i(this);
        int i6 = a.f17521a[enumC1982a.ordinal()];
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? iVar.n() : P4.a.l(new D4.o(iVar)) : iVar : iVar.q() : iVar.p();
    }

    public final s C(long j6) {
        if (j6 >= 0) {
            return P4.a.o(new G4.r(this, j6, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j6);
    }

    public final l C0(r rVar) {
        AbstractC2161b.e(rVar, "scheduler is null");
        return P4.a.n(new c0(this, rVar));
    }

    public final l D0(o oVar) {
        return E0(oVar, i());
    }

    public final l E0(o oVar, int i6) {
        AbstractC2161b.e(oVar, "boundary is null");
        AbstractC2161b.f(i6, "bufferSize");
        return P4.a.n(new d0(this, oVar, i6));
    }

    public final l G(InterfaceC2055g interfaceC2055g) {
        AbstractC2161b.e(interfaceC2055g, "predicate is null");
        return P4.a.n(new C0336u(this, interfaceC2055g));
    }

    public final i H() {
        return B(0L);
    }

    public final s I() {
        return C(0L);
    }

    public final l J(InterfaceC2053e interfaceC2053e) {
        return K(interfaceC2053e, false);
    }

    public final l K(InterfaceC2053e interfaceC2053e, boolean z6) {
        return L(interfaceC2053e, z6, ViewDefaults.NUMBER_OF_LINES);
    }

    public final l L(InterfaceC2053e interfaceC2053e, boolean z6, int i6) {
        return M(interfaceC2053e, z6, i6, i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l M(InterfaceC2053e interfaceC2053e, boolean z6, int i6, int i7) {
        AbstractC2161b.e(interfaceC2053e, "mapper is null");
        AbstractC2161b.f(i6, "maxConcurrency");
        AbstractC2161b.f(i7, "bufferSize");
        if (!(this instanceof A4.f)) {
            return P4.a.n(new C0337v(this, interfaceC2053e, z6, i6, i7));
        }
        Object objCall = ((A4.f) this).call();
        return objCall == null ? D() : P.a(objCall, interfaceC2053e);
    }

    public final l P(InterfaceC2053e interfaceC2053e) {
        return Q(interfaceC2053e, AbstractC2160a.e(), false, i());
    }

    public final l Q(InterfaceC2053e interfaceC2053e, InterfaceC2053e interfaceC2053e2, boolean z6, int i6) {
        AbstractC2161b.e(interfaceC2053e, "keySelector is null");
        AbstractC2161b.e(interfaceC2053e2, "valueSelector is null");
        AbstractC2161b.f(i6, "bufferSize");
        return P4.a.n(new C0341z(this, interfaceC2053e, interfaceC2053e2, i6, z6));
    }

    public final AbstractC1983b R() {
        return P4.a.k(new B(this));
    }

    public final l U(InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(interfaceC2053e, "mapper is null");
        return P4.a.n(new E(this, interfaceC2053e));
    }

    public final l X(InterfaceC1985d interfaceC1985d) {
        AbstractC2161b.e(interfaceC1985d, "other is null");
        return P4.a.n(new F(this, interfaceC1985d));
    }

    public final l Y(o oVar) {
        AbstractC2161b.e(oVar, "other is null");
        return V(this, oVar);
    }

    @Override // u4.o
    public final void a(q qVar) {
        AbstractC2161b.e(qVar, "observer is null");
        try {
            q qVarW = P4.a.w(this, qVar);
            AbstractC2161b.e(qVarW, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            n0(qVarW);
        } catch (NullPointerException e6) {
            throw e6;
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            P4.a.q(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final N4.a a0() {
        return H.L0(this);
    }

    public final l b0(InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(interfaceC2053e, "selector is null");
        return P4.a.n(new K(this, interfaceC2053e));
    }

    public final l c0(InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(interfaceC2053e, "handler is null");
        return P4.a.n(new M(this, interfaceC2053e));
    }

    public final N4.a d0() {
        return N.N0(this);
    }

    public final N4.a e0(int i6) {
        AbstractC2161b.f(i6, "bufferSize");
        return N.L0(this, i6);
    }

    public final l f0(long j6, InterfaceC2055g interfaceC2055g) {
        if (j6 >= 0) {
            AbstractC2161b.e(interfaceC2055g, "predicate is null");
            return P4.a.n(new O(this, j6, interfaceC2055g));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j6);
    }

    public final l g0(InterfaceC2055g interfaceC2055g) {
        return f0(Long.MAX_VALUE, interfaceC2055g);
    }

    public final l h0() {
        return a0().K0();
    }

    public final l i0(long j6) {
        return j6 <= 0 ? P4.a.n(this) : P4.a.n(new Q(this, j6));
    }

    public final l j(Class cls) {
        AbstractC2161b.e(cls, "clazz is null");
        return U(AbstractC2160a.c(cls));
    }

    public final l j0(Object obj) {
        AbstractC2161b.e(obj, "item is null");
        return l(T(obj), this);
    }

    public final l k(p pVar) {
        return F0(((p) AbstractC2161b.e(pVar, "composer is null")).a(this));
    }

    public final InterfaceC2005c k0(InterfaceC2052d interfaceC2052d) {
        return m0(interfaceC2052d, AbstractC2160a.f18210f, AbstractC2160a.f18207c, AbstractC2160a.d());
    }

    public final InterfaceC2005c l0(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2) {
        return m0(interfaceC2052d, interfaceC2052d2, AbstractC2160a.f18207c, AbstractC2160a.d());
    }

    public final s m() {
        return P4.a.o(new C0322f(this));
    }

    public final InterfaceC2005c m0(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2052d interfaceC2052d3) {
        AbstractC2161b.e(interfaceC2052d, "onNext is null");
        AbstractC2161b.e(interfaceC2052d2, "onError is null");
        AbstractC2161b.e(interfaceC2049a, "onComplete is null");
        AbstractC2161b.e(interfaceC2052d3, "onSubscribe is null");
        B4.h hVar = new B4.h(interfaceC2052d, interfaceC2052d2, interfaceC2049a, interfaceC2052d3);
        a(hVar);
        return hVar;
    }

    protected abstract void n0(q qVar);

    public final l o(long j6, TimeUnit timeUnit, r rVar) {
        AbstractC2161b.e(timeUnit, "unit is null");
        AbstractC2161b.e(rVar, "scheduler is null");
        return P4.a.n(new C0324h(this, j6, timeUnit, rVar));
    }

    public final l o0(r rVar) {
        AbstractC2161b.e(rVar, "scheduler is null");
        return P4.a.n(new S(this, rVar));
    }

    public final q p0(q qVar) {
        a(qVar);
        return qVar;
    }

    public final l q(long j6, TimeUnit timeUnit, r rVar) {
        return r(j6, timeUnit, rVar, false);
    }

    public final l q0(InterfaceC2053e interfaceC2053e) {
        return r0(interfaceC2053e, i());
    }

    public final l r(long j6, TimeUnit timeUnit, r rVar, boolean z6) {
        AbstractC2161b.e(timeUnit, "unit is null");
        AbstractC2161b.e(rVar, "scheduler is null");
        return P4.a.n(new C0326j(this, j6, timeUnit, rVar, z6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l r0(InterfaceC2053e interfaceC2053e, int i6) {
        AbstractC2161b.e(interfaceC2053e, "mapper is null");
        AbstractC2161b.f(i6, "bufferSize");
        if (!(this instanceof A4.f)) {
            return P4.a.n(new T(this, interfaceC2053e, i6, false));
        }
        Object objCall = ((A4.f) this).call();
        return objCall == null ? D() : P.a(objCall, interfaceC2053e);
    }

    public final l s(o oVar) {
        AbstractC2161b.e(oVar, "other is null");
        return P4.a.n(new C0327k(this, oVar));
    }

    public final l s0(long j6) {
        if (j6 >= 0) {
            return P4.a.n(new U(this, j6));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j6);
    }

    public final l t() {
        return u(AbstractC2160a.e());
    }

    public final l t0(long j6, TimeUnit timeUnit, r rVar) {
        return u0(A0(j6, timeUnit, rVar));
    }

    public final l u(InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(interfaceC2053e, "keySelector is null");
        return P4.a.n(new C0328l(this, interfaceC2053e, AbstractC2161b.d()));
    }

    public final l u0(o oVar) {
        AbstractC2161b.e(oVar, "other is null");
        return P4.a.n(new V(this, oVar));
    }

    public final l v(InterfaceC2049a interfaceC2049a) {
        AbstractC2161b.e(interfaceC2049a, "onFinally is null");
        return P4.a.n(new C0329m(this, interfaceC2049a));
    }

    public final l v0(InterfaceC2055g interfaceC2055g) {
        AbstractC2161b.e(interfaceC2055g, "stopPredicate is null");
        return P4.a.n(new W(this, interfaceC2055g));
    }

    public final l w0(InterfaceC2055g interfaceC2055g) {
        AbstractC2161b.e(interfaceC2055g, "predicate is null");
        return P4.a.n(new X(this, interfaceC2055g));
    }

    public final l x(InterfaceC2052d interfaceC2052d, InterfaceC2049a interfaceC2049a) {
        AbstractC2161b.e(interfaceC2052d, "onSubscribe is null");
        AbstractC2161b.e(interfaceC2049a, "onDispose is null");
        return P4.a.n(new C0331o(this, interfaceC2052d, interfaceC2049a));
    }

    public final l x0(o oVar, InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(oVar, "firstTimeoutIndicator is null");
        return y0(oVar, interfaceC2053e, null);
    }

    public final l y(InterfaceC2052d interfaceC2052d) {
        InterfaceC2052d interfaceC2052dD = AbstractC2160a.d();
        InterfaceC2049a interfaceC2049a = AbstractC2160a.f18207c;
        return w(interfaceC2052d, interfaceC2052dD, interfaceC2049a, interfaceC2049a);
    }

    public final l z(InterfaceC2052d interfaceC2052d) {
        return x(interfaceC2052d, AbstractC2160a.f18207c);
    }
}
