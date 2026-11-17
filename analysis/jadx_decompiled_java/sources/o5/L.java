package o5;

import kotlin.jvm.functions.Function2;
import t5.C1939d;
import u5.AbstractC1990b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class L {
    public static final K a(X4.i iVar) {
        if (iVar.f(t0.f16820k) == null) {
            iVar = iVar.Z(w0.b(null, 1, null));
        }
        return new C1939d(iVar);
    }

    public static final Object b(Function2 function2, X4.e eVar) {
        t5.y yVar = new t5.y(eVar.getContext(), eVar);
        Object objB = AbstractC1990b.b(yVar, yVar, function2);
        if (objB == Y4.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objB;
    }

    public static final void c(K k6) {
        v0.e(k6.g());
    }
}
