package o5;

import X4.i;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class F {
    private static final X4.i d(X4.i iVar, X4.i iVar2, final boolean z6) {
        boolean zH = h(iVar);
        boolean zH2 = h(iVar2);
        if (!zH && !zH2) {
            return iVar.Z(iVar2);
        }
        final kotlin.jvm.internal.A a6 = new kotlin.jvm.internal.A();
        a6.f16152m = iVar2;
        X4.j jVar = X4.j.f5475m;
        X4.i iVar3 = (X4.i) iVar.j0(jVar, new Function2() { // from class: o5.D
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return F.e(a6, z6, (X4.i) obj, (i.b) obj2);
            }
        });
        if (zH2) {
            a6.f16152m = ((X4.i) a6.f16152m).j0(jVar, new Function2() { // from class: o5.E
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return F.f((X4.i) obj, (i.b) obj2);
                }
            });
        }
        return iVar3.Z((X4.i) a6.f16152m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final X4.i e(kotlin.jvm.internal.A a6, boolean z6, X4.i iVar, i.b bVar) {
        return iVar.Z(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final X4.i f(X4.i iVar, i.b bVar) {
        return iVar.Z(bVar);
    }

    public static final String g(X4.i iVar) {
        return null;
    }

    private static final boolean h(X4.i iVar) {
        return ((Boolean) iVar.j0(Boolean.FALSE, new Function2() { // from class: o5.C
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(F.i(((Boolean) obj).booleanValue(), (i.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(boolean z6, i.b bVar) {
        return z6;
    }

    public static final X4.i j(X4.i iVar, X4.i iVar2) {
        return !h(iVar2) ? iVar.Z(iVar2) : d(iVar, iVar2, false);
    }

    public static final X4.i k(K k6, X4.i iVar) {
        X4.i iVarD = d(k6.g(), iVar, true);
        return (iVarD == Z.a() || iVarD.f(X4.f.f5473a) != null) ? iVarD : iVarD.Z(Z.a());
    }

    public static final P0 l(kotlin.coroutines.jvm.internal.e eVar) {
        while (!(eVar instanceof W) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof P0) {
                return (P0) eVar;
            }
        }
        return null;
    }

    public static final P0 m(X4.e eVar, X4.i iVar, Object obj) {
        if (!(eVar instanceof kotlin.coroutines.jvm.internal.e) || iVar.f(Q0.f16773m) == null) {
            return null;
        }
        P0 p0L = l((kotlin.coroutines.jvm.internal.e) eVar);
        if (p0L != null) {
            p0L.S0(iVar, obj);
        }
        return p0L;
    }
}
