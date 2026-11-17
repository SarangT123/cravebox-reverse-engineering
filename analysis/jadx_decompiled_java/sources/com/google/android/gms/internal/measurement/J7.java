package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class J7 {

    /* renamed from: a, reason: collision with root package name */
    final TreeMap f11533a = new TreeMap();

    /* renamed from: b, reason: collision with root package name */
    final TreeMap f11534b = new TreeMap();

    private static final int c(S1 s12, C1040p c1040p, InterfaceC1048q interfaceC1048q) {
        InterfaceC1048q interfaceC1048qA = c1040p.a(s12, Collections.singletonList(interfaceC1048q));
        if (interfaceC1048qA instanceof C0991j) {
            return AbstractC1074t2.g(interfaceC1048qA.d().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i6, C1040p c1040p, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f11534b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.f11533a;
        }
        if (treeMap.containsKey(Integer.valueOf(i6))) {
            i6 = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i6), c1040p);
    }

    public final void b(S1 s12, C0928c c0928c) {
        C1076t4 c1076t4 = new C1076t4(c0928c);
        TreeMap treeMap = this.f11533a;
        for (Integer num : treeMap.keySet()) {
            C0919b c0919bClone = c0928c.c().clone();
            int iC = c(s12, (C1040p) treeMap.get(num), c1076t4);
            if (iC == 2 || iC == -1) {
                c0928c.d(c0919bClone);
            }
        }
        TreeMap treeMap2 = this.f11534b;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            c(s12, (C1040p) treeMap2.get((Integer) it.next()), c1076t4);
        }
    }
}
