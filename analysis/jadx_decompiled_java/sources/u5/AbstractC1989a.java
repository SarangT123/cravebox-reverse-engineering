package u5;

import S4.k;
import S4.l;
import S4.v;
import X4.e;
import kotlin.jvm.functions.Function2;
import t5.AbstractC1943h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1989a {
    private static final void a(e eVar, Throwable th) throws Throwable {
        k.a aVar = k.f4417m;
        eVar.resumeWith(k.a(l.a(th)));
        throw th;
    }

    public static final void b(e eVar, e eVar2) throws Throwable {
        try {
            e eVarC = Y4.b.c(eVar);
            k.a aVar = k.f4417m;
            AbstractC1943h.b(eVarC, k.a(v.f4429a));
        } catch (Throwable th) {
            a(eVar2, th);
        }
    }

    public static final void c(Function2 function2, Object obj, e eVar) {
        try {
            e eVarC = Y4.b.c(Y4.b.a(function2, obj, eVar));
            k.a aVar = k.f4417m;
            AbstractC1943h.b(eVarC, k.a(v.f4429a));
        } catch (Throwable th) {
            a(eVar, th);
        }
    }
}
