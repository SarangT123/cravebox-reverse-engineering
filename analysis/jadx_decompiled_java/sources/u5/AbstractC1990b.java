package u5;

import S4.k;
import S4.l;
import X4.e;
import X4.i;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.E;
import o5.C1749A;
import o5.z0;
import t5.J;
import t5.y;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1990b {
    public static final void a(Function2 function2, Object obj, e eVar) {
        e eVarA = h.a(eVar);
        try {
            i context = eVarA.getContext();
            Object objI = J.i(context, null);
            try {
                h.b(eVarA);
                Object objD = !(function2 instanceof kotlin.coroutines.jvm.internal.a) ? Y4.b.d(function2, obj, eVarA) : ((Function2) E.b(function2, 2)).invoke(obj, eVarA);
                J.f(context, objI);
                if (objD != Y4.b.e()) {
                    eVarA.resumeWith(k.a(objD));
                }
            } catch (Throwable th) {
                J.f(context, objI);
                throw th;
            }
        } catch (Throwable th2) {
            k.a aVar = k.f4417m;
            eVarA.resumeWith(k.a(l.a(th2)));
        }
    }

    public static final Object b(y yVar, Object obj, Function2 function2) {
        Object c1749a;
        try {
            c1749a = !(function2 instanceof kotlin.coroutines.jvm.internal.a) ? Y4.b.d(function2, obj, yVar) : ((Function2) E.b(function2, 2)).invoke(obj, yVar);
        } catch (Throwable th) {
            c1749a = new C1749A(th, false, 2, null);
        }
        if (c1749a == Y4.b.e()) {
            return Y4.b.e();
        }
        Object objR0 = yVar.r0(c1749a);
        if (objR0 == z0.f16841b) {
            return Y4.b.e();
        }
        if (objR0 instanceof C1749A) {
            throw ((C1749A) objR0).f16746a;
        }
        return z0.h(objR0);
    }
}
