package o5;

import S4.k;
import java.util.concurrent.CancellationException;
import t5.C1942g;
import v5.AbstractRunnableC2013h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class X extends AbstractRunnableC2013h {

    /* renamed from: o, reason: collision with root package name */
    public int f16776o;

    public X(int i6) {
        this.f16776o = i6;
    }

    public abstract X4.e c();

    public Throwable d(Object obj) {
        C1749A c1749a = obj instanceof C1749A ? (C1749A) obj : null;
        if (c1749a != null) {
            return c1749a.f16746a;
        }
        return null;
    }

    public final void g(Throwable th) {
        J.a(c().getContext(), new N("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            X4.e eVarC = c();
            kotlin.jvm.internal.m.d(eVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C1942g c1942g = (C1942g) eVarC;
            X4.e eVar = c1942g.f17392q;
            Object obj = c1942g.f17394s;
            X4.i context = eVar.getContext();
            Object objI = t5.J.i(context, obj);
            t0 t0Var = null;
            P0 p0M = objI != t5.J.f17375a ? F.m(eVar, context, objI) : null;
            try {
                X4.i context2 = eVar.getContext();
                Object objH = h();
                Throwable thD = d(objH);
                if (thD == null && Y.b(this.f16776o)) {
                    t0Var = (t0) context2.f(t0.f16820k);
                }
                if (t0Var != null && !t0Var.h()) {
                    CancellationException cancellationExceptionX = t0Var.x();
                    a(objH, cancellationExceptionX);
                    k.a aVar = S4.k.f4417m;
                    eVar.resumeWith(S4.k.a(S4.l.a(cancellationExceptionX)));
                } else if (thD != null) {
                    k.a aVar2 = S4.k.f4417m;
                    eVar.resumeWith(S4.k.a(S4.l.a(thD)));
                } else {
                    k.a aVar3 = S4.k.f4417m;
                    eVar.resumeWith(S4.k.a(f(objH)));
                }
                S4.v vVar = S4.v.f4429a;
                if (p0M != null && !p0M.R0()) {
                    return;
                }
                t5.J.f(context, objI);
            } catch (Throwable th) {
                if (p0M == null || p0M.R0()) {
                    t5.J.f(context, objI);
                }
                throw th;
            }
        } catch (Throwable th2) {
            g(th2);
        }
    }

    public Object f(Object obj) {
        return obj;
    }

    public void a(Object obj, Throwable th) {
    }
}
