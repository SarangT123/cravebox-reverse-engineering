package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1095w extends AbstractC1103x {
    public C1095w() {
        this.f12212a.add(N.BITWISE_AND);
        this.f12212a.add(N.BITWISE_LEFT_SHIFT);
        this.f12212a.add(N.BITWISE_NOT);
        this.f12212a.add(N.BITWISE_OR);
        this.f12212a.add(N.BITWISE_RIGHT_SHIFT);
        this.f12212a.add(N.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f12212a.add(N.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1103x
    public final InterfaceC1048q a(String str, S1 s12, List list) {
        N n6 = N.ADD;
        switch (AbstractC1074t2.e(str).ordinal()) {
            case 4:
                AbstractC1074t2.a(N.BITWISE_AND.name(), 2, list);
                return new C0991j(Double.valueOf(AbstractC1074t2.g(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue()) & AbstractC1074t2.g(s12.a((InterfaceC1048q) list.get(1)).d().doubleValue())));
            case 5:
                AbstractC1074t2.a(N.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new C0991j(Double.valueOf(AbstractC1074t2.g(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue()) << ((int) (AbstractC1074t2.h(s12.a((InterfaceC1048q) list.get(1)).d().doubleValue()) & 31))));
            case 6:
                AbstractC1074t2.a(N.BITWISE_NOT.name(), 1, list);
                return new C0991j(Double.valueOf(~AbstractC1074t2.g(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue())));
            case 7:
                AbstractC1074t2.a(N.BITWISE_OR.name(), 2, list);
                return new C0991j(Double.valueOf(AbstractC1074t2.g(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue()) | AbstractC1074t2.g(s12.a((InterfaceC1048q) list.get(1)).d().doubleValue())));
            case 8:
                AbstractC1074t2.a(N.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new C0991j(Double.valueOf(AbstractC1074t2.g(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue()) >> ((int) (AbstractC1074t2.h(s12.a((InterfaceC1048q) list.get(1)).d().doubleValue()) & 31))));
            case 9:
                AbstractC1074t2.a(N.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new C0991j(Double.valueOf(AbstractC1074t2.h(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue()) >>> ((int) (AbstractC1074t2.h(s12.a((InterfaceC1048q) list.get(1)).d().doubleValue()) & 31))));
            case 10:
                AbstractC1074t2.a(N.BITWISE_XOR.name(), 2, list);
                return new C0991j(Double.valueOf(AbstractC1074t2.g(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue()) ^ AbstractC1074t2.g(s12.a((InterfaceC1048q) list.get(1)).d().doubleValue())));
            default:
                return super.b(str);
        }
    }
}
