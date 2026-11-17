package q0;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1822h extends HashSet {
    private C1822h(Set set) {
        super(set);
    }

    public static C1822h c(Object... objArr) {
        HashSet hashSet = new HashSet(objArr.length);
        Collections.addAll(hashSet, objArr);
        return new C1822h(hashSet);
    }
}
