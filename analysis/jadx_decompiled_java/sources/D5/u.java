package D5;

import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class u {
    public static final int a(B5.d dVar, B5.d[] typeParams) {
        kotlin.jvm.internal.m.f(dVar, "<this>");
        kotlin.jvm.internal.m.f(typeParams, "typeParams");
        int iHashCode = (dVar.a().hashCode() * 31) + Arrays.hashCode(typeParams);
        Iterable iterableA = B5.e.a(dVar);
        Iterator it = iterableA.iterator();
        int iHashCode2 = 1;
        int i6 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i7 = i6 * 31;
            String strA = ((B5.d) it.next()).a();
            if (strA != null) {
                iHashCode3 = strA.hashCode();
            }
            i6 = i7 + iHashCode3;
        }
        Iterator it2 = iterableA.iterator();
        while (it2.hasNext()) {
            int i8 = iHashCode2 * 31;
            B5.f fVarE = ((B5.d) it2.next()).e();
            iHashCode2 = i8 + (fVarE != null ? fVarE.hashCode() : 0);
        }
        return (((iHashCode * 31) + i6) * 31) + iHashCode2;
    }
}
