package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class E extends AbstractC1103x {
    protected E() {
        this.f12212a.add(N.AND);
        this.f12212a.add(N.NOT);
        this.f12212a.add(N.OR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1103x
    public final InterfaceC1048q a(String str, S1 s12, List list) {
        N n6 = N.ADD;
        int iOrdinal = AbstractC1074t2.e(str).ordinal();
        if (iOrdinal == 1) {
            AbstractC1074t2.a(N.AND.name(), 2, list);
            InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(0));
            return interfaceC1048qA.e().booleanValue() ? s12.a((InterfaceC1048q) list.get(1)) : interfaceC1048qA;
        }
        if (iOrdinal == 47) {
            AbstractC1074t2.a(N.NOT.name(), 1, list);
            return new C0964g(Boolean.valueOf(!s12.a((InterfaceC1048q) list.get(0)).e().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.b(str);
        }
        AbstractC1074t2.a(N.OR.name(), 2, list);
        InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(0));
        return !interfaceC1048qA2.e().booleanValue() ? s12.a((InterfaceC1048q) list.get(1)) : interfaceC1048qA2;
    }
}
