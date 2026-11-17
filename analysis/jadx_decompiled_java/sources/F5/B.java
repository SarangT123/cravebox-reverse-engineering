package F5;

import B5.f;
import B5.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class B {
    public static final B5.d a(B5.d dVar, G5.b module) {
        B5.d dVarA;
        kotlin.jvm.internal.m.f(dVar, "<this>");
        kotlin.jvm.internal.m.f(module, "module");
        if (!kotlin.jvm.internal.m.b(dVar.e(), f.a.f200a)) {
            return dVar.isInline() ? a(dVar.i(0), module) : dVar;
        }
        B5.d dVarB = B5.a.b(module, dVar);
        return (dVarB == null || (dVarA = a(dVarB, module)) == null) ? dVar : dVarA;
    }

    public static final A b(E5.b bVar, B5.d desc) {
        kotlin.jvm.internal.m.f(bVar, "<this>");
        kotlin.jvm.internal.m.f(desc, "desc");
        B5.f fVarE = desc.e();
        if (fVarE instanceof B5.b) {
            return A.f1200r;
        }
        if (kotlin.jvm.internal.m.b(fVarE, g.b.f203a)) {
            return A.f1198p;
        }
        if (!kotlin.jvm.internal.m.b(fVarE, g.c.f204a)) {
            return A.f1197o;
        }
        B5.d dVarA = a(desc.i(0), bVar.d());
        B5.f fVarE2 = dVarA.e();
        if ((fVarE2 instanceof B5.c) || kotlin.jvm.internal.m.b(fVarE2, f.b.f201a)) {
            return A.f1199q;
        }
        if (bVar.c().c()) {
            return A.f1198p;
        }
        throw n.b(dVarA);
    }
}
