package D5;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    private static final B5.d[] f535a = new B5.d[0];

    public static final Set a(B5.d dVar) {
        kotlin.jvm.internal.m.f(dVar, "<this>");
        if (dVar instanceof c) {
            return ((c) dVar).b();
        }
        HashSet hashSet = new HashSet(dVar.f());
        int iF = dVar.f();
        for (int i6 = 0; i6 < iF; i6++) {
            hashSet.add(dVar.g(i6));
        }
        return hashSet;
    }

    public static final B5.d[] b(List list) {
        B5.d[] dVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (dVarArr = (B5.d[]) list.toArray(new B5.d[0])) == null) ? f535a : dVarArr;
    }
}
