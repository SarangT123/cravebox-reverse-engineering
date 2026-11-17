package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1119z extends AbstractC1103x {
    public C1119z() {
        this.f12212a.add(N.EQUALS);
        this.f12212a.add(N.GREATER_THAN);
        this.f12212a.add(N.GREATER_THAN_EQUALS);
        this.f12212a.add(N.IDENTITY_EQUALS);
        this.f12212a.add(N.IDENTITY_NOT_EQUALS);
        this.f12212a.add(N.LESS_THAN);
        this.f12212a.add(N.LESS_THAN_EQUALS);
        this.f12212a.add(N.NOT_EQUALS);
    }

    private static boolean c(InterfaceC1048q interfaceC1048q, InterfaceC1048q interfaceC1048q2) {
        if (interfaceC1048q instanceof InterfaceC1016m) {
            interfaceC1048q = new C1079u(interfaceC1048q.c());
        }
        if (interfaceC1048q2 instanceof InterfaceC1016m) {
            interfaceC1048q2 = new C1079u(interfaceC1048q2.c());
        }
        if ((interfaceC1048q instanceof C1079u) && (interfaceC1048q2 instanceof C1079u)) {
            return interfaceC1048q.c().compareTo(interfaceC1048q2.c()) < 0;
        }
        double dDoubleValue = interfaceC1048q.d().doubleValue();
        double dDoubleValue2 = interfaceC1048q2.d().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    private static boolean d(InterfaceC1048q interfaceC1048q, InterfaceC1048q interfaceC1048q2) {
        if (interfaceC1048q.getClass().equals(interfaceC1048q2.getClass())) {
            if ((interfaceC1048q instanceof C1087v) || (interfaceC1048q instanceof C1032o)) {
                return true;
            }
            return interfaceC1048q instanceof C0991j ? (Double.isNaN(interfaceC1048q.d().doubleValue()) || Double.isNaN(interfaceC1048q2.d().doubleValue()) || interfaceC1048q.d().doubleValue() != interfaceC1048q2.d().doubleValue()) ? false : true : interfaceC1048q instanceof C1079u ? interfaceC1048q.c().equals(interfaceC1048q2.c()) : interfaceC1048q instanceof C0964g ? interfaceC1048q.e().equals(interfaceC1048q2.e()) : interfaceC1048q == interfaceC1048q2;
        }
        if (((interfaceC1048q instanceof C1087v) || (interfaceC1048q instanceof C1032o)) && ((interfaceC1048q2 instanceof C1087v) || (interfaceC1048q2 instanceof C1032o))) {
            return true;
        }
        boolean z6 = interfaceC1048q instanceof C0991j;
        if (z6 && (interfaceC1048q2 instanceof C1079u)) {
            return d(interfaceC1048q, new C0991j(interfaceC1048q2.d()));
        }
        boolean z7 = interfaceC1048q instanceof C1079u;
        if (z7 && (interfaceC1048q2 instanceof C0991j)) {
            return d(new C0991j(interfaceC1048q.d()), interfaceC1048q2);
        }
        if (interfaceC1048q instanceof C0964g) {
            return d(new C0991j(interfaceC1048q.d()), interfaceC1048q2);
        }
        if (interfaceC1048q2 instanceof C0964g) {
            return d(interfaceC1048q, new C0991j(interfaceC1048q2.d()));
        }
        if ((z7 || z6) && (interfaceC1048q2 instanceof InterfaceC1016m)) {
            return d(interfaceC1048q, new C1079u(interfaceC1048q2.c()));
        }
        if ((interfaceC1048q instanceof InterfaceC1016m) && ((interfaceC1048q2 instanceof C1079u) || (interfaceC1048q2 instanceof C0991j))) {
            return d(new C1079u(interfaceC1048q.c()), interfaceC1048q2);
        }
        return false;
    }

    private static boolean e(InterfaceC1048q interfaceC1048q, InterfaceC1048q interfaceC1048q2) {
        if (interfaceC1048q instanceof InterfaceC1016m) {
            interfaceC1048q = new C1079u(interfaceC1048q.c());
        }
        if (interfaceC1048q2 instanceof InterfaceC1016m) {
            interfaceC1048q2 = new C1079u(interfaceC1048q2.c());
        }
        return (((interfaceC1048q instanceof C1079u) && (interfaceC1048q2 instanceof C1079u)) || !(Double.isNaN(interfaceC1048q.d().doubleValue()) || Double.isNaN(interfaceC1048q2.d().doubleValue()))) && !c(interfaceC1048q2, interfaceC1048q);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1103x
    public final InterfaceC1048q a(String str, S1 s12, List list) {
        boolean zD;
        boolean zD2;
        AbstractC1074t2.a(AbstractC1074t2.e(str).name(), 2, list);
        InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(0));
        InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(1));
        int iOrdinal = AbstractC1074t2.e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zD2 = d(interfaceC1048qA, interfaceC1048qA2);
            } else if (iOrdinal == 42) {
                zD = c(interfaceC1048qA, interfaceC1048qA2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zD = c(interfaceC1048qA2, interfaceC1048qA);
                        break;
                    case 38:
                        zD = e(interfaceC1048qA2, interfaceC1048qA);
                        break;
                    case 39:
                        zD = AbstractC1074t2.f(interfaceC1048qA, interfaceC1048qA2);
                        break;
                    case 40:
                        zD2 = AbstractC1074t2.f(interfaceC1048qA, interfaceC1048qA2);
                        break;
                    default:
                        return super.b(str);
                }
            } else {
                zD = e(interfaceC1048qA, interfaceC1048qA2);
            }
            zD = !zD2;
        } else {
            zD = d(interfaceC1048qA, interfaceC1048qA2);
        }
        return zD ? InterfaceC1048q.f12136g : InterfaceC1048q.f12137h;
    }
}
