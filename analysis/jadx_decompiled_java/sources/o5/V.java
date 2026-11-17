package o5;

import X4.i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class V {
    public static final Object a(long j6, X4.e eVar) {
        if (j6 <= 0) {
            return S4.v.f4429a;
        }
        C1777n c1777n = new C1777n(Y4.b.c(eVar), 1);
        c1777n.E();
        if (j6 < Long.MAX_VALUE) {
            b(c1777n.getContext()).n0(j6, c1777n);
        }
        Object objY = c1777n.y();
        if (objY == Y4.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY == Y4.b.e() ? objY : S4.v.f4429a;
    }

    public static final U b(X4.i iVar) {
        i.b bVarF = iVar.f(X4.f.f5473a);
        U u6 = bVarF instanceof U ? (U) bVarF : null;
        return u6 == null ? Q.a() : u6;
    }
}
