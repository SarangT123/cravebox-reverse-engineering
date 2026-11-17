package o5;

import X4.f;
import kotlin.jvm.functions.Function2;
import u5.AbstractC1989a;
import u5.AbstractC1990b;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1767i {
    public static final S a(K k6, X4.i iVar, M m6, Function2 function2) {
        X4.i iVarK = F.k(k6, iVar);
        T a02 = m6.j() ? new A0(iVarK, function2) : new T(iVarK, true);
        a02.Q0(m6, a02, function2);
        return a02;
    }

    public static /* synthetic */ S b(K k6, X4.i iVar, M m6, Function2 function2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            iVar = X4.j.f5475m;
        }
        if ((i6 & 2) != 0) {
            m6 = M.f16758m;
        }
        return AbstractC1763g.a(k6, iVar, m6, function2);
    }

    public static final t0 c(K k6, X4.i iVar, M m6, Function2 function2) {
        X4.i iVarK = F.k(k6, iVar);
        J0 b02 = m6.j() ? new B0(iVarK, function2) : new J0(iVarK, true);
        b02.Q0(m6, b02, function2);
        return b02;
    }

    public static /* synthetic */ t0 d(K k6, X4.i iVar, M m6, Function2 function2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            iVar = X4.j.f5475m;
        }
        if ((i6 & 2) != 0) {
            m6 = M.f16758m;
        }
        return AbstractC1763g.c(k6, iVar, m6, function2);
    }

    public static final Object e(X4.i iVar, Function2 function2, X4.e eVar) {
        Object objR0;
        X4.i context = eVar.getContext();
        X4.i iVarJ = F.j(context, iVar);
        v0.e(iVarJ);
        if (iVarJ == context) {
            t5.y yVar = new t5.y(iVarJ, eVar);
            objR0 = AbstractC1990b.b(yVar, yVar, function2);
        } else {
            f.b bVar = X4.f.f5473a;
            if (kotlin.jvm.internal.m.b(iVarJ.f(bVar), context.f(bVar))) {
                P0 p02 = new P0(iVarJ, eVar);
                X4.i context2 = p02.getContext();
                Object objI = t5.J.i(context2, null);
                try {
                    Object objB = AbstractC1990b.b(p02, p02, function2);
                    t5.J.f(context2, objI);
                    objR0 = objB;
                } catch (Throwable th) {
                    t5.J.f(context2, objI);
                    throw th;
                }
            } else {
                W w6 = new W(iVarJ, eVar);
                AbstractC1989a.c(function2, w6, w6);
                objR0 = w6.R0();
            }
        }
        if (objR0 == Y4.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objR0;
    }
}
