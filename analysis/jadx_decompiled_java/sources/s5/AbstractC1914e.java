package s5;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.E;
import r5.InterfaceC1873d;
import t5.J;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1914e {
    public static final Object b(X4.i iVar, Object obj, Object obj2, Function2 function2, X4.e eVar) {
        Object objI = J.i(iVar, obj2);
        try {
            s sVar = new s(eVar, iVar);
            Object objD = !(function2 instanceof kotlin.coroutines.jvm.internal.a) ? Y4.b.d(function2, obj, sVar) : ((Function2) E.b(function2, 2)).invoke(obj, sVar);
            J.f(iVar, objI);
            if (objD == Y4.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(eVar);
            }
            return objD;
        } catch (Throwable th) {
            J.f(iVar, objI);
            throw th;
        }
    }

    public static /* synthetic */ Object c(X4.i iVar, Object obj, Object obj2, Function2 function2, X4.e eVar, int i6, Object obj3) {
        if ((i6 & 4) != 0) {
            obj2 = J.g(iVar);
        }
        return b(iVar, obj, obj2, function2, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1873d d(InterfaceC1873d interfaceC1873d, X4.i iVar) {
        return !(interfaceC1873d instanceof r) ? new t(interfaceC1873d, iVar) : interfaceC1873d;
    }
}
