package o5;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletionHandlerException;
import o5.InterfaceC1771k;
import t5.C1942g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1777n extends X implements InterfaceC1773l, kotlin.coroutines.jvm.internal.e, R0 {

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f16805r = AtomicIntegerFieldUpdater.newUpdater(C1777n.class, "_decisionAndIndex$volatile");

    /* renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f16806s = AtomicReferenceFieldUpdater.newUpdater(C1777n.class, Object.class, "_state$volatile");

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f16807t = AtomicReferenceFieldUpdater.newUpdater(C1777n.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: p, reason: collision with root package name */
    private final X4.e f16808p;

    /* renamed from: q, reason: collision with root package name */
    private final X4.i f16809q;

    public C1777n(X4.e eVar, int i6) {
        super(i6);
        this.f16808p = eVar;
        this.f16809q = eVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C1757d.f16783a;
    }

    private final String A() {
        Object objZ = z();
        return objZ instanceof F0 ? "Active" : objZ instanceof C1783q ? "Cancelled" : "Completed";
    }

    private final InterfaceC1752a0 F() {
        t0 t0Var = (t0) getContext().f(t0.f16820k);
        if (t0Var == null) {
            return null;
        }
        InterfaceC1752a0 interfaceC1752a0H = w0.h(t0Var, false, new r(this), 1, null);
        androidx.concurrent.futures.b.a(f16807t, this, null, interfaceC1752a0H);
        return interfaceC1752a0H;
    }

    private final void G(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16806s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C1757d) {
                if (androidx.concurrent.futures.b.a(f16806s, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof InterfaceC1771k) || (obj2 instanceof t5.z)) {
                K(obj, obj2);
            } else {
                if (obj2 instanceof C1749A) {
                    C1749A c1749a = (C1749A) obj2;
                    if (!c1749a.c()) {
                        K(obj, obj2);
                    }
                    if (obj2 instanceof C1783q) {
                        Throwable th = c1749a.f16746a;
                        if (obj instanceof InterfaceC1771k) {
                            n((InterfaceC1771k) obj, th);
                            return;
                        } else {
                            kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            r((t5.z) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof C1794z) {
                    C1794z c1794z = (C1794z) obj2;
                    if (c1794z.f16836b != null) {
                        K(obj, obj2);
                    }
                    if (obj instanceof t5.z) {
                        return;
                    }
                    kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC1771k interfaceC1771k = (InterfaceC1771k) obj;
                    if (c1794z.c()) {
                        n(interfaceC1771k, c1794z.f16839e);
                        return;
                    } else {
                        if (androidx.concurrent.futures.b.a(f16806s, this, obj2, C1794z.b(c1794z, null, interfaceC1771k, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof t5.z) {
                        return;
                    }
                    kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (androidx.concurrent.futures.b.a(f16806s, this, obj2, new C1794z(obj2, (InterfaceC1771k) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean J() {
        if (!Y.c(this.f16776o)) {
            return false;
        }
        X4.e eVar = this.f16808p;
        kotlin.jvm.internal.m.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C1942g) eVar).r();
    }

    private final void K(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v Q(Function1 function1, Throwable th, Object obj, X4.i iVar) {
        function1.d(th);
        return S4.v.f4429a;
    }

    public static /* synthetic */ void S(C1777n c1777n, Object obj, int i6, g5.o oVar, int i7, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i7 & 4) != 0) {
            oVar = null;
        }
        c1777n.R(obj, i6, oVar);
    }

    private final Object T(F0 f02, Object obj, int i6, g5.o oVar, Object obj2) {
        if (obj instanceof C1749A) {
            return obj;
        }
        if ((Y.b(i6) || obj2 != null) && !(oVar == null && !(f02 instanceof InterfaceC1771k) && obj2 == null)) {
            return new C1794z(obj, f02 instanceof InterfaceC1771k ? (InterfaceC1771k) f02 : null, oVar, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean U() {
        int i6;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f16805r;
        do {
            i6 = atomicIntegerFieldUpdater.get(this);
            int i7 = i6 >> 29;
            if (i7 != 0) {
                if (i7 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f16805r.compareAndSet(this, i6, 1073741824 + (536870911 & i6)));
        return true;
    }

    private final t5.C V(Object obj, Object obj2, g5.o oVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16806s;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof F0)) {
                Object obj4 = obj2;
                if ((obj3 instanceof C1794z) && obj4 != null && ((C1794z) obj3).f16838d == obj4) {
                    return AbstractC1779o.f16811a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            g5.o oVar2 = oVar;
            if (androidx.concurrent.futures.b.a(f16806s, this, obj3, T((F0) obj3, obj5, this.f16776o, oVar2, obj6))) {
                u();
                return AbstractC1779o.f16811a;
            }
            obj = obj5;
            oVar = oVar2;
            obj2 = obj6;
        }
    }

    private final boolean W() {
        int i6;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f16805r;
        do {
            i6 = atomicIntegerFieldUpdater.get(this);
            int i7 = i6 >> 29;
            if (i7 != 0) {
                if (i7 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f16805r.compareAndSet(this, i6, 536870912 + (536870911 & i6)));
        return true;
    }

    private final Void k(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void r(t5.z zVar, Throwable th) {
        int i6 = f16805r.get(this) & 536870911;
        if (i6 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            zVar.s(i6, th, getContext());
        } catch (Throwable th2) {
            J.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean s(Throwable th) {
        if (!J()) {
            return false;
        }
        X4.e eVar = this.f16808p;
        kotlin.jvm.internal.m.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C1942g) eVar).s(th);
    }

    private final void u() {
        if (J()) {
            return;
        }
        t();
    }

    private final void v(int i6) {
        if (U()) {
            return;
        }
        Y.a(this, i6);
    }

    private final InterfaceC1752a0 x() {
        return (InterfaceC1752a0) f16807t.get(this);
    }

    public void E() {
        InterfaceC1752a0 interfaceC1752a0F = F();
        if (interfaceC1752a0F != null && I()) {
            interfaceC1752a0F.dispose();
            f16807t.set(this, E0.f16751m);
        }
    }

    public final void H(InterfaceC1771k interfaceC1771k) {
        G(interfaceC1771k);
    }

    public boolean I() {
        return !(z() instanceof F0);
    }

    protected String L() {
        return "CancellableContinuation";
    }

    public final void M(Throwable th) {
        if (s(th)) {
            return;
        }
        m(th);
        u();
    }

    public final void N() {
        Throwable thU;
        X4.e eVar = this.f16808p;
        C1942g c1942g = eVar instanceof C1942g ? (C1942g) eVar : null;
        if (c1942g == null || (thU = c1942g.u(this)) == null) {
            return;
        }
        t();
        m(thU);
    }

    public final boolean O() {
        Object obj = f16806s.get(this);
        if ((obj instanceof C1794z) && ((C1794z) obj).f16838d != null) {
            t();
            return false;
        }
        f16805r.set(this, 536870911);
        f16806s.set(this, C1757d.f16783a);
        return true;
    }

    public void P(Object obj, final Function1 function1) {
        R(obj, this.f16776o, function1 != null ? new g5.o() { // from class: o5.m
            @Override // g5.o
            public final Object c(Object obj2, Object obj3, Object obj4) {
                return C1777n.Q(function1, (Throwable) obj2, obj3, (X4.i) obj4);
            }
        } : null);
    }

    public final void R(Object obj, int i6, g5.o oVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16806s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof F0)) {
                Object obj3 = obj;
                g5.o oVar2 = oVar;
                if (obj2 instanceof C1783q) {
                    C1783q c1783q = (C1783q) obj2;
                    if (c1783q.e()) {
                        if (oVar2 != null) {
                            p(oVar2, c1783q.f16746a, obj3);
                            return;
                        }
                        return;
                    }
                }
                k(obj3);
                throw new KotlinNothingValueException();
            }
            Object obj4 = obj;
            int i7 = i6;
            g5.o oVar3 = oVar;
            if (androidx.concurrent.futures.b.a(f16806s, this, obj2, T((F0) obj2, obj4, i7, oVar3, null))) {
                u();
                v(i7);
                return;
            } else {
                obj = obj4;
                i6 = i7;
                oVar = oVar3;
            }
        }
    }

    @Override // o5.X
    public void a(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16806s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof F0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C1749A) {
                return;
            }
            if (obj2 instanceof C1794z) {
                C1794z c1794z = (C1794z) obj2;
                if (c1794z.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (androidx.concurrent.futures.b.a(f16806s, this, obj2, C1794z.b(c1794z, null, null, null, null, th3, 15, null))) {
                    c1794z.d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (androidx.concurrent.futures.b.a(f16806s, this, obj2, new C1794z(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // o5.R0
    public void b(t5.z zVar, int i6) {
        int i7;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f16805r;
        do {
            i7 = atomicIntegerFieldUpdater.get(this);
            if ((i7 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, ((i7 >> 29) << 29) + i6));
        G(zVar);
    }

    @Override // o5.X
    public final X4.e c() {
        return this.f16808p;
    }

    @Override // o5.X
    public Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // o5.InterfaceC1773l
    public void e(Function1 function1) {
        AbstractC1781p.c(this, new InterfaceC1771k.a(function1));
    }

    @Override // o5.X
    public Object f(Object obj) {
        return obj instanceof C1794z ? ((C1794z) obj).f16835a : obj;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        X4.e eVar = this.f16808p;
        if (eVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // X4.e
    public X4.i getContext() {
        return this.f16809q;
    }

    @Override // o5.X
    public Object h() {
        return z();
    }

    @Override // o5.InterfaceC1773l
    public void j(Object obj, g5.o oVar) {
        R(obj, this.f16776o, oVar);
    }

    @Override // o5.InterfaceC1773l
    public Object l(Object obj, Object obj2, g5.o oVar) {
        return V(obj, obj2, oVar);
    }

    @Override // o5.InterfaceC1773l
    public boolean m(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16806s;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof F0)) {
                return false;
            }
        } while (!androidx.concurrent.futures.b.a(f16806s, this, obj, new C1783q(this, th, (obj instanceof InterfaceC1771k) || (obj instanceof t5.z))));
        F0 f02 = (F0) obj;
        if (f02 instanceof InterfaceC1771k) {
            n((InterfaceC1771k) obj, th);
        } else if (f02 instanceof t5.z) {
            r((t5.z) obj, th);
        }
        u();
        v(this.f16776o);
        return true;
    }

    public final void n(InterfaceC1771k interfaceC1771k, Throwable th) {
        try {
            interfaceC1771k.a(th);
        } catch (Throwable th2) {
            J.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // o5.InterfaceC1773l
    public void o(H h6, Object obj) {
        X4.e eVar = this.f16808p;
        C1942g c1942g = eVar instanceof C1942g ? (C1942g) eVar : null;
        S(this, obj, (c1942g != null ? c1942g.f17391p : null) == h6 ? 4 : this.f16776o, null, 4, null);
    }

    public final void p(g5.o oVar, Throwable th, Object obj) {
        try {
            oVar.c(th, obj, getContext());
        } catch (Throwable th2) {
            J.a(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // o5.InterfaceC1773l
    public void q(Object obj) {
        v(this.f16776o);
    }

    @Override // X4.e
    public void resumeWith(Object obj) {
        S(this, AbstractC1750B.c(obj, this), this.f16776o, null, 4, null);
    }

    public final void t() {
        InterfaceC1752a0 interfaceC1752a0X = x();
        if (interfaceC1752a0X == null) {
            return;
        }
        interfaceC1752a0X.dispose();
        f16807t.set(this, E0.f16751m);
    }

    public String toString() {
        return L() + '(' + O.c(this.f16808p) + "){" + A() + "}@" + O.b(this);
    }

    public Throwable w(t0 t0Var) {
        return t0Var.x();
    }

    public final Object y() {
        t0 t0Var;
        boolean zJ = J();
        if (W()) {
            if (x() == null) {
                F();
            }
            if (zJ) {
                N();
            }
            return Y4.b.e();
        }
        if (zJ) {
            N();
        }
        Object objZ = z();
        if (objZ instanceof C1749A) {
            throw ((C1749A) objZ).f16746a;
        }
        if (!Y.b(this.f16776o) || (t0Var = (t0) getContext().f(t0.f16820k)) == null || t0Var.h()) {
            return f(objZ);
        }
        CancellationException cancellationExceptionX = t0Var.x();
        a(objZ, cancellationExceptionX);
        throw cancellationExceptionX;
    }

    public final Object z() {
        return f16806s.get(this);
    }
}
