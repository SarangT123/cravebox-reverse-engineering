package o5;

import S4.k;
import t5.C1942g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class Y {
    public static final void a(X x6, int i6) {
        X4.e eVarC = x6.c();
        boolean z6 = i6 == 4;
        if (z6 || !(eVarC instanceof C1942g) || b(i6) != b(x6.f16776o)) {
            d(x6, eVarC, z6);
            return;
        }
        C1942g c1942g = (C1942g) eVarC;
        H h6 = c1942g.f17391p;
        X4.i context = c1942g.getContext();
        if (h6.x0(context)) {
            h6.w0(context, x6);
        } else {
            e(x6);
        }
    }

    public static final boolean b(int i6) {
        return i6 == 1 || i6 == 2;
    }

    public static final boolean c(int i6) {
        return i6 == 2;
    }

    public static final void d(X x6, X4.e eVar, boolean z6) {
        Object objF;
        Object objH = x6.h();
        Throwable thD = x6.d(objH);
        if (thD != null) {
            k.a aVar = S4.k.f4417m;
            objF = S4.l.a(thD);
        } else {
            k.a aVar2 = S4.k.f4417m;
            objF = x6.f(objH);
        }
        Object objA = S4.k.a(objF);
        if (!z6) {
            eVar.resumeWith(objA);
            return;
        }
        kotlin.jvm.internal.m.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C1942g c1942g = (C1942g) eVar;
        X4.e eVar2 = c1942g.f17392q;
        Object obj = c1942g.f17394s;
        X4.i context = eVar2.getContext();
        Object objI = t5.J.i(context, obj);
        P0 p0M = objI != t5.J.f17375a ? F.m(eVar2, context, objI) : null;
        try {
            c1942g.f17392q.resumeWith(objA);
            S4.v vVar = S4.v.f4429a;
            if (p0M == null || p0M.R0()) {
                t5.J.f(context, objI);
            }
        } catch (Throwable th) {
            if (p0M == null || p0M.R0()) {
                t5.J.f(context, objI);
            }
            throw th;
        }
    }

    private static final void e(X x6) {
        AbstractC1758d0 abstractC1758d0B = N0.f16765a.b();
        if (abstractC1758d0B.H0()) {
            abstractC1758d0B.D0(x6);
            return;
        }
        abstractC1758d0B.F0(true);
        try {
            d(x6, x6.c(), true);
            do {
            } while (abstractC1758d0B.K0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
