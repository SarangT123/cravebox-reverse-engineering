package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class K extends AbstractC1103x {
    protected K() {
        this.f12212a.add(N.ADD);
        this.f12212a.add(N.DIVIDE);
        this.f12212a.add(N.MODULUS);
        this.f12212a.add(N.MULTIPLY);
        this.f12212a.add(N.NEGATE);
        this.f12212a.add(N.POST_DECREMENT);
        this.f12212a.add(N.POST_INCREMENT);
        this.f12212a.add(N.PRE_DECREMENT);
        this.f12212a.add(N.PRE_INCREMENT);
        this.f12212a.add(N.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1103x
    public final InterfaceC1048q a(String str, S1 s12, List list) {
        N n6 = N.ADD;
        int iOrdinal = AbstractC1074t2.e(str).ordinal();
        if (iOrdinal == 0) {
            AbstractC1074t2.a(N.ADD.name(), 2, list);
            InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(0));
            InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(1));
            if (!(interfaceC1048qA instanceof InterfaceC1016m) && !(interfaceC1048qA instanceof C1079u) && !(interfaceC1048qA2 instanceof InterfaceC1016m) && !(interfaceC1048qA2 instanceof C1079u)) {
                return new C0991j(Double.valueOf(interfaceC1048qA.d().doubleValue() + interfaceC1048qA2.d().doubleValue()));
            }
            return new C1079u(String.valueOf(interfaceC1048qA.c()).concat(String.valueOf(interfaceC1048qA2.c())));
        }
        if (iOrdinal == 21) {
            AbstractC1074t2.a(N.DIVIDE.name(), 2, list);
            return new C0991j(Double.valueOf(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue() / s12.a((InterfaceC1048q) list.get(1)).d().doubleValue()));
        }
        if (iOrdinal == 59) {
            AbstractC1074t2.a(N.SUBTRACT.name(), 2, list);
            return new C0991j(Double.valueOf(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue() + new C0991j(Double.valueOf(-s12.a((InterfaceC1048q) list.get(1)).d().doubleValue())).d().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            AbstractC1074t2.a(str, 2, list);
            InterfaceC1048q interfaceC1048qA3 = s12.a((InterfaceC1048q) list.get(0));
            s12.a((InterfaceC1048q) list.get(1));
            return interfaceC1048qA3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            AbstractC1074t2.a(str, 1, list);
            return s12.a((InterfaceC1048q) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                AbstractC1074t2.a(N.MODULUS.name(), 2, list);
                return new C0991j(Double.valueOf(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue() % s12.a((InterfaceC1048q) list.get(1)).d().doubleValue()));
            case 45:
                AbstractC1074t2.a(N.MULTIPLY.name(), 2, list);
                return new C0991j(Double.valueOf(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue() * s12.a((InterfaceC1048q) list.get(1)).d().doubleValue()));
            case 46:
                AbstractC1074t2.a(N.NEGATE.name(), 1, list);
                return new C0991j(Double.valueOf(-s12.a((InterfaceC1048q) list.get(0)).d().doubleValue()));
            default:
                return super.b(str);
        }
    }
}
