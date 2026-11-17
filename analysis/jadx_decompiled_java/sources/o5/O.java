package o5;

import S4.k;
import t5.C1942g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class O {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(X4.e eVar) {
        Object objA;
        if (eVar instanceof C1942g) {
            return ((C1942g) eVar).toString();
        }
        try {
            k.a aVar = S4.k.f4417m;
            objA = S4.k.a(eVar + '@' + b(eVar));
        } catch (Throwable th) {
            k.a aVar2 = S4.k.f4417m;
            objA = S4.k.a(S4.l.a(th));
        }
        if (S4.k.b(objA) != null) {
            objA = eVar.getClass().getName() + '@' + b(eVar);
        }
        return (String) objA;
    }
}
