package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.t4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1076t4 extends C1024n {

    /* renamed from: n, reason: collision with root package name */
    private final C0928c f12182n;

    public C1076t4(C0928c c0928c) {
        this.f12182n = c0928c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.measurement.C1024n, com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q o(String str, S1 s12, List list) {
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    AbstractC1074t2.a("getEventName", 0, list);
                    return new C1079u(this.f12182n.c().b());
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    AbstractC1074t2.a("getTimestamp", 0, list);
                    return new C0991j(Double.valueOf(this.f12182n.c().a()));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    AbstractC1074t2.a("getParamValue", 1, list);
                    return U2.a(this.f12182n.c().e(s12.a((InterfaceC1048q) list.get(0)).c()));
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    AbstractC1074t2.a("getParams", 0, list);
                    Map mapF = this.f12182n.c().f();
                    C1024n c1024n = new C1024n();
                    for (String str2 : mapF.keySet()) {
                        c1024n.n(str2, U2.a(mapF.get(str2)));
                    }
                    return c1024n;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    AbstractC1074t2.a("setParamValue", 2, list);
                    String strC = s12.a((InterfaceC1048q) list.get(0)).c();
                    InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(1));
                    this.f12182n.c().d(strC, AbstractC1074t2.j(interfaceC1048qA));
                    return interfaceC1048qA;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    AbstractC1074t2.a("setEventName", 1, list);
                    InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(0));
                    if (InterfaceC1048q.f12131b.equals(interfaceC1048qA2) || InterfaceC1048q.f12132c.equals(interfaceC1048qA2)) {
                        throw new IllegalArgumentException("Illegal event name");
                    }
                    this.f12182n.c().c(interfaceC1048qA2.c());
                    return new C1079u(interfaceC1048qA2.c());
                }
                break;
        }
        return super.o(str, s12, list);
    }
}
