package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1016m {
    static InterfaceC1048q i(InterfaceC1016m interfaceC1016m, InterfaceC1048q interfaceC1048q, S1 s12, List list) {
        if (interfaceC1016m.r(interfaceC1048q.c())) {
            InterfaceC1048q interfaceC1048qL = interfaceC1016m.l(interfaceC1048q.c());
            if (interfaceC1048qL instanceof AbstractC1000k) {
                return ((AbstractC1000k) interfaceC1048qL).a(s12, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", interfaceC1048q.c()));
        }
        if (!"hasOwnProperty".equals(interfaceC1048q.c())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", interfaceC1048q.c()));
        }
        AbstractC1074t2.a("hasOwnProperty", 1, list);
        return interfaceC1016m.r(s12.a((InterfaceC1048q) list.get(0)).c()) ? InterfaceC1048q.f12136g : InterfaceC1048q.f12137h;
    }

    static Iterator q(Map map) {
        return new C1008l(map.keySet().iterator());
    }

    InterfaceC1048q l(String str);

    void n(String str, InterfaceC1048q interfaceC1048q);

    boolean r(String str);
}
