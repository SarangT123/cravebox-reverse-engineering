package o5;

import X4.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import o5.t0;
import t5.C1949n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class y0 implements t0, InterfaceC1789u, G0 {

    /* renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f16824m = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_state$volatile");

    /* renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f16825n = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a extends C1777n {

        /* renamed from: u, reason: collision with root package name */
        private final y0 f16826u;

        public a(X4.e eVar, y0 y0Var) {
            super(eVar, 1);
            this.f16826u = y0Var;
        }

        @Override // o5.C1777n
        protected String L() {
            return "AwaitContinuation";
        }

        @Override // o5.C1777n
        public Throwable w(t0 t0Var) {
            Throwable thD;
            Object objB0 = this.f16826u.b0();
            return (!(objB0 instanceof c) || (thD = ((c) objB0).d()) == null) ? objB0 instanceof C1749A ? ((C1749A) objB0).f16746a : t0Var.x() : thD;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b extends x0 {

        /* renamed from: q, reason: collision with root package name */
        private final y0 f16827q;

        /* renamed from: r, reason: collision with root package name */
        private final c f16828r;

        /* renamed from: s, reason: collision with root package name */
        private final C1788t f16829s;

        /* renamed from: t, reason: collision with root package name */
        private final Object f16830t;

        public b(y0 y0Var, c cVar, C1788t c1788t, Object obj) {
            this.f16827q = y0Var;
            this.f16828r = cVar;
            this.f16829s = c1788t;
            this.f16830t = obj;
        }

        @Override // o5.x0
        public boolean v() {
            return false;
        }

        @Override // o5.x0
        public void w(Throwable th) {
            this.f16827q.K(this.f16828r, this.f16829s, this.f16830t);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c implements InterfaceC1782p0 {

        /* renamed from: n, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f16831n = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* renamed from: o, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f16832o = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* renamed from: p, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f16833p = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* renamed from: m, reason: collision with root package name */
        private final D0 f16834m;

        public c(D0 d02, boolean z6, Throwable th) {
            this.f16834m = d02;
            this._isCompleting$volatile = z6 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList b() {
            return new ArrayList(4);
        }

        private final Object c() {
            return f16833p.get(this);
        }

        private final void o(Object obj) {
            f16833p.set(this, obj);
        }

        public final void a(Throwable th) {
            Throwable thD = d();
            if (thD == null) {
                p(th);
                return;
            }
            if (th == thD) {
                return;
            }
            Object objC = c();
            if (objC == null) {
                o(th);
                return;
            }
            if (objC instanceof Throwable) {
                if (th == objC) {
                    return;
                }
                ArrayList arrayListB = b();
                arrayListB.add(objC);
                arrayListB.add(th);
                o(arrayListB);
                return;
            }
            if (objC instanceof ArrayList) {
                ((ArrayList) objC).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objC).toString());
        }

        public final Throwable d() {
            return (Throwable) f16832o.get(this);
        }

        @Override // o5.InterfaceC1782p0
        public boolean h() {
            return d() == null;
        }

        @Override // o5.InterfaceC1782p0
        public D0 i() {
            return this.f16834m;
        }

        public final boolean j() {
            return d() != null;
        }

        public final boolean k() {
            return f16831n.get(this) != 0;
        }

        public final boolean l() {
            return c() == z0.f16844e;
        }

        public final List m(Throwable th) {
            ArrayList arrayListB;
            Object objC = c();
            if (objC == null) {
                arrayListB = b();
            } else if (objC instanceof Throwable) {
                ArrayList arrayListB2 = b();
                arrayListB2.add(objC);
                arrayListB = arrayListB2;
            } else {
                if (!(objC instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objC).toString());
                }
                arrayListB = (ArrayList) objC;
            }
            Throwable thD = d();
            if (thD != null) {
                arrayListB.add(0, thD);
            }
            if (th != null && !kotlin.jvm.internal.m.b(th, thD)) {
                arrayListB.add(th);
            }
            o(z0.f16844e);
            return arrayListB;
        }

        public final void n(boolean z6) {
            f16831n.set(this, z6 ? 1 : 0);
        }

        public final void p(Throwable th) {
            f16832o.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + d() + ", exceptions=" + c() + ", list=" + i() + ']';
        }
    }

    public y0(boolean z6) {
        this._state$volatile = z6 ? z0.f16846g : z0.f16845f;
    }

    private final void A0(x0 x0Var) {
        x0Var.c(new D0());
        androidx.concurrent.futures.b.a(f16824m, this, x0Var, x0Var.l());
    }

    private final int D0(Object obj) {
        if (obj instanceof C1756c0) {
            if (((C1756c0) obj).h()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(f16824m, this, obj, z0.f16846g)) {
                return -1;
            }
            y0();
            return 1;
        }
        if (!(obj instanceof C1780o0)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(f16824m, this, obj, ((C1780o0) obj).i())) {
            return -1;
        }
        y0();
        return 1;
    }

    private final Object E(Object obj) {
        Object objK0;
        do {
            Object objB0 = b0();
            if (!(objB0 instanceof InterfaceC1782p0) || ((objB0 instanceof c) && ((c) objB0).k())) {
                return z0.f16840a;
            }
            objK0 = K0(objB0, new C1749A(L(obj), false, 2, null));
        } while (objK0 == z0.f16842c);
        return objK0;
    }

    private final String E0(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof InterfaceC1782p0 ? ((InterfaceC1782p0) obj).h() ? "Active" : "New" : obj instanceof C1749A ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.j() ? "Cancelling" : cVar.k() ? "Completing" : "Active";
    }

    private final boolean G(Throwable th) {
        if (n0()) {
            return true;
        }
        boolean z6 = th instanceof CancellationException;
        InterfaceC1786s interfaceC1786sA0 = a0();
        return (interfaceC1786sA0 == null || interfaceC1786sA0 == E0.f16751m) ? z6 : interfaceC1786sA0.e(th) || z6;
    }

    public static /* synthetic */ CancellationException G0(y0 y0Var, Throwable th, String str, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i6 & 1) != 0) {
            str = null;
        }
        return y0Var.F0(th, str);
    }

    private final boolean I0(InterfaceC1782p0 interfaceC1782p0, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.b.a(f16824m, this, interfaceC1782p0, z0.g(obj))) {
            return false;
        }
        w0(null);
        x0(obj);
        J(interfaceC1782p0, obj);
        return true;
    }

    private final void J(InterfaceC1782p0 interfaceC1782p0, Object obj) throws Throwable {
        InterfaceC1786s interfaceC1786sA0 = a0();
        if (interfaceC1786sA0 != null) {
            interfaceC1786sA0.dispose();
            C0(E0.f16751m);
        }
        C1749A c1749a = obj instanceof C1749A ? (C1749A) obj : null;
        Throwable th = c1749a != null ? c1749a.f16746a : null;
        if (!(interfaceC1782p0 instanceof x0)) {
            D0 d0I = interfaceC1782p0.i();
            if (d0I != null) {
                v0(d0I, th);
                return;
            }
            return;
        }
        try {
            ((x0) interfaceC1782p0).w(th);
        } catch (Throwable th2) {
            k0(new CompletionHandlerException("Exception in completion handler " + interfaceC1782p0 + " for " + this, th2));
        }
    }

    private final boolean J0(InterfaceC1782p0 interfaceC1782p0, Throwable th) throws Throwable {
        D0 d0U = U(interfaceC1782p0);
        if (d0U == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(f16824m, this, interfaceC1782p0, new c(d0U, false, th))) {
            return false;
        }
        u0(d0U, th);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(c cVar, C1788t c1788t, Object obj) {
        C1788t c1788tT0 = t0(c1788t);
        if (c1788tT0 == null || !M0(cVar, c1788tT0, obj)) {
            cVar.i().d(2);
            C1788t c1788tT02 = t0(c1788t);
            if (c1788tT02 == null || !M0(cVar, c1788tT02, obj)) {
                v(N(cVar, obj));
            }
        }
    }

    private final Object K0(Object obj, Object obj2) {
        return !(obj instanceof InterfaceC1782p0) ? z0.f16840a : ((!(obj instanceof C1756c0) && !(obj instanceof x0)) || (obj instanceof C1788t) || (obj2 instanceof C1749A)) ? L0((InterfaceC1782p0) obj, obj2) : I0((InterfaceC1782p0) obj, obj2) ? obj2 : z0.f16842c;
    }

    private final Throwable L(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(H(), null, this) : th;
        }
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((G0) obj).e0();
    }

    private final Object L0(InterfaceC1782p0 interfaceC1782p0, Object obj) throws Throwable {
        D0 d0U = U(interfaceC1782p0);
        if (d0U == null) {
            return z0.f16842c;
        }
        c cVar = interfaceC1782p0 instanceof c ? (c) interfaceC1782p0 : null;
        if (cVar == null) {
            cVar = new c(d0U, false, null);
        }
        kotlin.jvm.internal.A a6 = new kotlin.jvm.internal.A();
        synchronized (cVar) {
            if (cVar.k()) {
                return z0.f16840a;
            }
            cVar.n(true);
            if (cVar != interfaceC1782p0 && !androidx.concurrent.futures.b.a(f16824m, this, interfaceC1782p0, cVar)) {
                return z0.f16842c;
            }
            boolean zJ = cVar.j();
            C1749A c1749a = obj instanceof C1749A ? (C1749A) obj : null;
            if (c1749a != null) {
                cVar.a(c1749a.f16746a);
            }
            Throwable thD = zJ ? null : cVar.d();
            a6.f16152m = thD;
            S4.v vVar = S4.v.f4429a;
            if (thD != null) {
                u0(d0U, thD);
            }
            C1788t c1788tT0 = t0(d0U);
            if (c1788tT0 != null && M0(cVar, c1788tT0, obj)) {
                return z0.f16841b;
            }
            d0U.d(2);
            C1788t c1788tT02 = t0(d0U);
            return (c1788tT02 == null || !M0(cVar, c1788tT02, obj)) ? N(cVar, obj) : z0.f16841b;
        }
    }

    private final boolean M0(c cVar, C1788t c1788t, Object obj) {
        while (v0.g(c1788t.f16819q, false, new b(this, cVar, c1788t, obj)) == E0.f16751m) {
            c1788t = t0(c1788t);
            if (c1788t == null) {
                return false;
            }
        }
        return true;
    }

    private final Object N(c cVar, Object obj) throws Throwable {
        boolean zJ;
        Throwable thQ;
        C1749A c1749a = obj instanceof C1749A ? (C1749A) obj : null;
        Throwable th = c1749a != null ? c1749a.f16746a : null;
        synchronized (cVar) {
            zJ = cVar.j();
            List listM = cVar.m(th);
            thQ = Q(cVar, listM);
            if (thQ != null) {
                u(thQ, listM);
            }
        }
        if (thQ != null && thQ != th) {
            obj = new C1749A(thQ, false, 2, null);
        }
        if (thQ != null && (G(thQ) || f0(thQ))) {
            kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((C1749A) obj).c();
        }
        if (!zJ) {
            w0(thQ);
        }
        x0(obj);
        androidx.concurrent.futures.b.a(f16824m, this, cVar, z0.g(obj));
        J(cVar, obj);
        return obj;
    }

    private final Throwable P(Object obj) {
        C1749A c1749a = obj instanceof C1749A ? (C1749A) obj : null;
        if (c1749a != null) {
            return c1749a.f16746a;
        }
        return null;
    }

    private final Throwable Q(c cVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.j()) {
                return new JobCancellationException(H(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th3 = (Throwable) next2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final D0 U(InterfaceC1782p0 interfaceC1782p0) {
        D0 d0I = interfaceC1782p0.i();
        if (d0I != null) {
            return d0I;
        }
        if (interfaceC1782p0 instanceof C1756c0) {
            return new D0();
        }
        if (interfaceC1782p0 instanceof x0) {
            A0((x0) interfaceC1782p0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC1782p0).toString());
    }

    private final Object o0(Object obj) throws Throwable {
        Throwable thL = null;
        while (true) {
            Object objB0 = b0();
            if (objB0 instanceof c) {
                synchronized (objB0) {
                    if (((c) objB0).l()) {
                        return z0.f16843d;
                    }
                    boolean zJ = ((c) objB0).j();
                    if (obj != null || !zJ) {
                        if (thL == null) {
                            thL = L(obj);
                        }
                        ((c) objB0).a(thL);
                    }
                    Throwable thD = zJ ? null : ((c) objB0).d();
                    if (thD != null) {
                        u0(((c) objB0).i(), thD);
                    }
                    return z0.f16840a;
                }
            }
            if (!(objB0 instanceof InterfaceC1782p0)) {
                return z0.f16843d;
            }
            if (thL == null) {
                thL = L(obj);
            }
            InterfaceC1782p0 interfaceC1782p0 = (InterfaceC1782p0) objB0;
            if (!interfaceC1782p0.h()) {
                Object objK0 = K0(objB0, new C1749A(thL, false, 2, null));
                if (objK0 == z0.f16840a) {
                    throw new IllegalStateException(("Cannot happen in " + objB0).toString());
                }
                if (objK0 != z0.f16842c) {
                    return objK0;
                }
            } else if (J0(interfaceC1782p0, thL)) {
                return z0.f16840a;
            }
        }
    }

    private final C1788t t0(C1949n c1949n) {
        while (c1949n.q()) {
            c1949n = c1949n.m();
        }
        while (true) {
            c1949n = c1949n.l();
            if (!c1949n.q()) {
                if (c1949n instanceof C1788t) {
                    return (C1788t) c1949n;
                }
                if (c1949n instanceof D0) {
                    return null;
                }
            }
        }
    }

    private final void u(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                S4.a.a(th, th2);
            }
        }
    }

    private final void u0(D0 d02, Throwable th) throws Throwable {
        w0(th);
        d02.d(4);
        Object objK = d02.k();
        kotlin.jvm.internal.m.d(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (C1949n c1949nL = (C1949n) objK; !kotlin.jvm.internal.m.b(c1949nL, d02); c1949nL = c1949nL.l()) {
            if ((c1949nL instanceof x0) && ((x0) c1949nL).v()) {
                try {
                    ((x0) c1949nL).w(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        S4.a.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + c1949nL + " for " + this, th2);
                        S4.v vVar = S4.v.f4429a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            k0(completionHandlerException);
        }
        G(th);
    }

    private final void v0(D0 d02, Throwable th) throws Throwable {
        d02.d(1);
        Object objK = d02.k();
        kotlin.jvm.internal.m.d(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (C1949n c1949nL = (C1949n) objK; !kotlin.jvm.internal.m.b(c1949nL, d02); c1949nL = c1949nL.l()) {
            if (c1949nL instanceof x0) {
                try {
                    ((x0) c1949nL).w(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        S4.a.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + c1949nL + " for " + this, th2);
                        S4.v vVar = S4.v.f4429a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            k0(completionHandlerException);
        }
    }

    private final Object z(X4.e eVar) {
        a aVar = new a(Y4.b.c(eVar), this);
        aVar.E();
        AbstractC1781p.a(aVar, w0.h(this, false, new H0(aVar), 1, null));
        Object objY = aVar.y();
        if (objY == Y4.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [o5.o0] */
    private final void z0(C1756c0 c1756c0) {
        D0 d02 = new D0();
        if (!c1756c0.h()) {
            d02 = new C1780o0(d02);
        }
        androidx.concurrent.futures.b.a(f16824m, this, c1756c0, d02);
    }

    public final boolean A(Throwable th) {
        return B(th);
    }

    public final boolean B(Object obj) throws Throwable {
        Object objO0 = z0.f16840a;
        if (T() && (objO0 = E(obj)) == z0.f16841b) {
            return true;
        }
        if (objO0 == z0.f16840a) {
            objO0 = o0(obj);
        }
        if (objO0 == z0.f16840a || objO0 == z0.f16841b) {
            return true;
        }
        if (objO0 == z0.f16843d) {
            return false;
        }
        v(objO0);
        return true;
    }

    public final void B0(x0 x0Var) {
        Object objB0;
        do {
            objB0 = b0();
            if (!(objB0 instanceof x0)) {
                if (!(objB0 instanceof InterfaceC1782p0) || ((InterfaceC1782p0) objB0).i() == null) {
                    return;
                }
                x0Var.r();
                return;
            }
            if (objB0 != x0Var) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f16824m, this, objB0, z0.f16846g));
    }

    public void C(Throwable th) throws Throwable {
        B(th);
    }

    public final void C0(InterfaceC1786s interfaceC1786s) {
        f16825n.set(this, interfaceC1786s);
    }

    @Override // o5.t0
    public final InterfaceC1786s D(InterfaceC1789u interfaceC1789u) {
        C1788t c1788t = new C1788t(interfaceC1789u);
        c1788t.x(this);
        while (true) {
            Object objB0 = b0();
            if (objB0 instanceof C1756c0) {
                C1756c0 c1756c0 = (C1756c0) objB0;
                if (!c1756c0.h()) {
                    z0(c1756c0);
                } else if (androidx.concurrent.futures.b.a(f16824m, this, objB0, c1788t)) {
                    return c1788t;
                }
            } else {
                if (!(objB0 instanceof InterfaceC1782p0)) {
                    Object objB02 = b0();
                    C1749A c1749a = objB02 instanceof C1749A ? (C1749A) objB02 : null;
                    c1788t.w(c1749a != null ? c1749a.f16746a : null);
                    return E0.f16751m;
                }
                D0 d0I = ((InterfaceC1782p0) objB0).i();
                if (d0I != null) {
                    if (!d0I.a(c1788t, 7)) {
                        boolean zA = d0I.a(c1788t, 3);
                        Object objB03 = b0();
                        if (objB03 instanceof c) {
                            thD = ((c) objB03).d();
                        } else {
                            C1749A c1749a2 = objB03 instanceof C1749A ? (C1749A) objB03 : null;
                            if (c1749a2 != null) {
                                thD = c1749a2.f16746a;
                            }
                        }
                        c1788t.w(thD);
                        if (!zA) {
                            return E0.f16751m;
                        }
                    }
                    return c1788t;
                }
                kotlin.jvm.internal.m.d(objB0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                A0((x0) objB0);
            }
        }
    }

    protected final CancellationException F0(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = H();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String H() {
        return "Job was cancelled";
    }

    public final String H0() {
        return s0() + '{' + E0(b0()) + '}';
    }

    public boolean I(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return B(th) && S();
    }

    public final Object O() throws Throwable {
        Object objB0 = b0();
        if (objB0 instanceof InterfaceC1782p0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objB0 instanceof C1749A) {
            throw ((C1749A) objB0).f16746a;
        }
        return z0.h(objB0);
    }

    @Override // o5.t0
    public final InterfaceC1752a0 R(Function1 function1) {
        return m0(true, new C1787s0(function1));
    }

    public boolean S() {
        return true;
    }

    public boolean T() {
        return false;
    }

    public t0 X() {
        InterfaceC1786s interfaceC1786sA0 = a0();
        if (interfaceC1786sA0 != null) {
            return interfaceC1786sA0.getParent();
        }
        return null;
    }

    @Override // X4.i
    public X4.i Z(X4.i iVar) {
        return t0.a.e(this, iVar);
    }

    public final InterfaceC1786s a0() {
        return (InterfaceC1786s) f16825n.get(this);
    }

    public final Object b0() {
        return f16824m.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // o5.G0
    public CancellationException e0() {
        CancellationException cancellationExceptionD;
        Object objB0 = b0();
        if (objB0 instanceof c) {
            cancellationExceptionD = ((c) objB0).d();
        } else if (objB0 instanceof C1749A) {
            cancellationExceptionD = ((C1749A) objB0).f16746a;
        } else {
            if (objB0 instanceof InterfaceC1782p0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objB0).toString());
            }
            cancellationExceptionD = null;
        }
        CancellationException cancellationException = cancellationExceptionD instanceof CancellationException ? cancellationExceptionD : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + E0(objB0), cancellationExceptionD, this);
    }

    @Override // X4.i.b, X4.i
    public i.b f(i.c cVar) {
        return t0.a.c(this, cVar);
    }

    protected boolean f0(Throwable th) {
        return false;
    }

    @Override // X4.i
    public X4.i g0(i.c cVar) {
        return t0.a.d(this, cVar);
    }

    @Override // X4.i.b
    public final i.c getKey() {
        return t0.f16820k;
    }

    @Override // o5.t0
    public boolean h() {
        Object objB0 = b0();
        return (objB0 instanceof InterfaceC1782p0) && ((InterfaceC1782p0) objB0).h();
    }

    @Override // o5.InterfaceC1789u
    public final void h0(G0 g02) throws Throwable {
        B(g02);
    }

    @Override // o5.t0
    public void i(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(H(), null, this);
        }
        C(cancellationException);
    }

    @Override // o5.t0
    public final boolean isCancelled() {
        Object objB0 = b0();
        if (objB0 instanceof C1749A) {
            return true;
        }
        return (objB0 instanceof c) && ((c) objB0).j();
    }

    @Override // o5.t0
    public final boolean isCompleted() {
        return !(b0() instanceof InterfaceC1782p0);
    }

    @Override // X4.i
    public Object j0(Object obj, Function2 function2) {
        return t0.a.b(this, obj, function2);
    }

    protected final void l0(t0 t0Var) {
        if (t0Var == null) {
            C0(E0.f16751m);
            return;
        }
        t0Var.start();
        InterfaceC1786s interfaceC1786sD = t0Var.D(this);
        C0(interfaceC1786sD);
        if (isCompleted()) {
            interfaceC1786sD.dispose();
            C0(E0.f16751m);
        }
    }

    public final InterfaceC1752a0 m0(boolean z6, x0 x0Var) {
        boolean z7;
        boolean zA;
        x0Var.x(this);
        while (true) {
            Object objB0 = b0();
            z7 = true;
            if (!(objB0 instanceof C1756c0)) {
                if (!(objB0 instanceof InterfaceC1782p0)) {
                    z7 = false;
                    break;
                }
                InterfaceC1782p0 interfaceC1782p0 = (InterfaceC1782p0) objB0;
                D0 d0I = interfaceC1782p0.i();
                if (d0I == null) {
                    kotlin.jvm.internal.m.d(objB0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    A0((x0) objB0);
                } else {
                    if (x0Var.v()) {
                        c cVar = interfaceC1782p0 instanceof c ? (c) interfaceC1782p0 : null;
                        Throwable thD = cVar != null ? cVar.d() : null;
                        if (thD != null) {
                            if (z6) {
                                x0Var.w(thD);
                            }
                            return E0.f16751m;
                        }
                        zA = d0I.a(x0Var, 5);
                    } else {
                        zA = d0I.a(x0Var, 1);
                    }
                    if (zA) {
                        break;
                    }
                }
            } else {
                C1756c0 c1756c0 = (C1756c0) objB0;
                if (!c1756c0.h()) {
                    z0(c1756c0);
                } else if (androidx.concurrent.futures.b.a(f16824m, this, objB0, x0Var)) {
                    break;
                }
            }
        }
        if (z7) {
            return x0Var;
        }
        if (z6) {
            Object objB02 = b0();
            C1749A c1749a = objB02 instanceof C1749A ? (C1749A) objB02 : null;
            x0Var.w(c1749a != null ? c1749a.f16746a : null);
        }
        return E0.f16751m;
    }

    protected boolean n0() {
        return false;
    }

    public final boolean q0(Object obj) {
        Object objK0;
        do {
            objK0 = K0(b0(), obj);
            if (objK0 == z0.f16840a) {
                return false;
            }
            if (objK0 == z0.f16841b) {
                return true;
            }
        } while (objK0 == z0.f16842c);
        v(objK0);
        return true;
    }

    public final Object r0(Object obj) {
        Object objK0;
        do {
            objK0 = K0(b0(), obj);
            if (objK0 == z0.f16840a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, P(obj));
            }
        } while (objK0 == z0.f16842c);
        return objK0;
    }

    public String s0() {
        return O.a(this);
    }

    @Override // o5.t0
    public final boolean start() {
        int iD0;
        do {
            iD0 = D0(b0());
            if (iD0 == 0) {
                return false;
            }
        } while (iD0 != 1);
        return true;
    }

    @Override // o5.t0
    public final InterfaceC1752a0 t(boolean z6, boolean z7, Function1 function1) {
        return m0(z7, z6 ? new C1785r0(function1) : new C1787s0(function1));
    }

    public String toString() {
        return H0() + '@' + O.b(this);
    }

    protected final Object w(X4.e eVar) throws Throwable {
        Object objB0;
        do {
            objB0 = b0();
            if (!(objB0 instanceof InterfaceC1782p0)) {
                if (objB0 instanceof C1749A) {
                    throw ((C1749A) objB0).f16746a;
                }
                return z0.h(objB0);
            }
        } while (D0(objB0) < 0);
        return z(eVar);
    }

    @Override // o5.t0
    public final CancellationException x() {
        Object objB0 = b0();
        if (!(objB0 instanceof c)) {
            if (objB0 instanceof InterfaceC1782p0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objB0 instanceof C1749A) {
                return G0(this, ((C1749A) objB0).f16746a, null, 1, null);
            }
            return new JobCancellationException(O.a(this) + " has completed normally", null, this);
        }
        Throwable thD = ((c) objB0).d();
        if (thD != null) {
            CancellationException cancellationExceptionF0 = F0(thD, O.a(this) + " is cancelling");
            if (cancellationExceptionF0 != null) {
                return cancellationExceptionF0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    protected void y0() {
    }

    public void k0(Throwable th) throws Throwable {
        throw th;
    }

    protected void v(Object obj) {
    }

    protected void w0(Throwable th) {
    }

    protected void x0(Object obj) {
    }
}
