package com.google.android.gms.internal.measurement;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class M extends AbstractC1103x {
    protected M() {
        this.f12212a.add(N.ASSIGN);
        this.f12212a.add(N.CONST);
        this.f12212a.add(N.CREATE_ARRAY);
        this.f12212a.add(N.CREATE_OBJECT);
        this.f12212a.add(N.EXPRESSION_LIST);
        this.f12212a.add(N.GET);
        this.f12212a.add(N.GET_INDEX);
        this.f12212a.add(N.GET_PROPERTY);
        this.f12212a.add(N.NULL);
        this.f12212a.add(N.SET_PROPERTY);
        this.f12212a.add(N.TYPEOF);
        this.f12212a.add(N.UNDEFINED);
        this.f12212a.add(N.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1103x
    public final InterfaceC1048q a(String str, S1 s12, List list) {
        String str2;
        N n6 = N.ADD;
        int iOrdinal = AbstractC1074t2.e(str).ordinal();
        int i6 = 0;
        if (iOrdinal == 3) {
            AbstractC1074t2.a(N.ASSIGN.name(), 2, list);
            InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(0));
            if (!(interfaceC1048qA instanceof C1079u)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", interfaceC1048qA.getClass().getCanonicalName()));
            }
            if (!s12.d(interfaceC1048qA.c())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", interfaceC1048qA.c()));
            }
            InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(1));
            s12.e(interfaceC1048qA.c(), interfaceC1048qA2);
            return interfaceC1048qA2;
        }
        if (iOrdinal == 14) {
            AbstractC1074t2.b(N.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            while (i6 < list.size() - 1) {
                InterfaceC1048q interfaceC1048qA3 = s12.a((InterfaceC1048q) list.get(i6));
                if (!(interfaceC1048qA3 instanceof C1079u)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", interfaceC1048qA3.getClass().getCanonicalName()));
                }
                s12.g(interfaceC1048qA3.c(), s12.a((InterfaceC1048q) list.get(i6 + 1)));
                i6 += 2;
            }
            return InterfaceC1048q.f12131b;
        }
        if (iOrdinal == 24) {
            AbstractC1074t2.b(N.EXPRESSION_LIST.name(), 1, list);
            InterfaceC1048q interfaceC1048qA4 = InterfaceC1048q.f12131b;
            while (i6 < list.size()) {
                interfaceC1048qA4 = s12.a((InterfaceC1048q) list.get(i6));
                if (interfaceC1048qA4 instanceof C0973h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i6++;
            }
            return interfaceC1048qA4;
        }
        if (iOrdinal == 33) {
            AbstractC1074t2.a(N.GET.name(), 1, list);
            InterfaceC1048q interfaceC1048qA5 = s12.a((InterfaceC1048q) list.get(0));
            if (interfaceC1048qA5 instanceof C1079u) {
                return s12.h(interfaceC1048qA5.c());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", interfaceC1048qA5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            AbstractC1074t2.a(N.NULL.name(), 0, list);
            return InterfaceC1048q.f12132c;
        }
        if (iOrdinal == 58) {
            AbstractC1074t2.a(N.SET_PROPERTY.name(), 3, list);
            InterfaceC1048q interfaceC1048qA6 = s12.a((InterfaceC1048q) list.get(0));
            InterfaceC1048q interfaceC1048qA7 = s12.a((InterfaceC1048q) list.get(1));
            InterfaceC1048q interfaceC1048qA8 = s12.a((InterfaceC1048q) list.get(2));
            if (interfaceC1048qA6 == InterfaceC1048q.f12131b || interfaceC1048qA6 == InterfaceC1048q.f12132c) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", interfaceC1048qA7.c(), interfaceC1048qA6.c()));
            }
            if ((interfaceC1048qA6 instanceof C0955f) && (interfaceC1048qA7 instanceof C0991j)) {
                ((C0955f) interfaceC1048qA6).z(interfaceC1048qA7.d().intValue(), interfaceC1048qA8);
                return interfaceC1048qA8;
            }
            if (!(interfaceC1048qA6 instanceof InterfaceC1016m)) {
                return interfaceC1048qA8;
            }
            ((InterfaceC1016m) interfaceC1048qA6).n(interfaceC1048qA7.c(), interfaceC1048qA8);
            return interfaceC1048qA8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new C0955f();
            }
            C0955f c0955f = new C0955f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC1048q interfaceC1048qA9 = s12.a((InterfaceC1048q) it.next());
                if (interfaceC1048qA9 instanceof C0973h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                c0955f.z(i6, interfaceC1048qA9);
                i6++;
            }
            return c0955f;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new C1024n();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            C1024n c1024n = new C1024n();
            while (i6 < list.size() - 1) {
                InterfaceC1048q interfaceC1048qA10 = s12.a((InterfaceC1048q) list.get(i6));
                InterfaceC1048q interfaceC1048qA11 = s12.a((InterfaceC1048q) list.get(i6 + 1));
                if ((interfaceC1048qA10 instanceof C0973h) || (interfaceC1048qA11 instanceof C0973h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                c1024n.n(interfaceC1048qA10.c(), interfaceC1048qA11);
                i6 += 2;
            }
            return c1024n;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            AbstractC1074t2.a(N.GET_PROPERTY.name(), 2, list);
            InterfaceC1048q interfaceC1048qA12 = s12.a((InterfaceC1048q) list.get(0));
            InterfaceC1048q interfaceC1048qA13 = s12.a((InterfaceC1048q) list.get(1));
            if ((interfaceC1048qA12 instanceof C0955f) && AbstractC1074t2.d(interfaceC1048qA13)) {
                return ((C0955f) interfaceC1048qA12).y(interfaceC1048qA13.d().intValue());
            }
            if (interfaceC1048qA12 instanceof InterfaceC1016m) {
                return ((InterfaceC1016m) interfaceC1048qA12).l(interfaceC1048qA13.c());
            }
            if (interfaceC1048qA12 instanceof C1079u) {
                if ("length".equals(interfaceC1048qA13.c())) {
                    return new C0991j(Double.valueOf(interfaceC1048qA12.c().length()));
                }
                if (AbstractC1074t2.d(interfaceC1048qA13) && interfaceC1048qA13.d().doubleValue() < interfaceC1048qA12.c().length()) {
                    return new C1079u(String.valueOf(interfaceC1048qA12.c().charAt(interfaceC1048qA13.d().intValue())));
                }
            }
            return InterfaceC1048q.f12131b;
        }
        switch (iOrdinal) {
            case 62:
                AbstractC1074t2.a(N.TYPEOF.name(), 1, list);
                InterfaceC1048q interfaceC1048qA14 = s12.a((InterfaceC1048q) list.get(0));
                if (interfaceC1048qA14 instanceof C1087v) {
                    str2 = "undefined";
                } else if (interfaceC1048qA14 instanceof C0964g) {
                    str2 = "boolean";
                } else if (interfaceC1048qA14 instanceof C0991j) {
                    str2 = "number";
                } else if (interfaceC1048qA14 instanceof C1079u) {
                    str2 = "string";
                } else if (interfaceC1048qA14 instanceof C1040p) {
                    str2 = "function";
                } else {
                    if ((interfaceC1048qA14 instanceof r) || (interfaceC1048qA14 instanceof C0973h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", interfaceC1048qA14));
                    }
                    str2 = "object";
                }
                return new C1079u(str2);
            case 63:
                AbstractC1074t2.a(N.UNDEFINED.name(), 0, list);
                return InterfaceC1048q.f12131b;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                AbstractC1074t2.b(N.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC1048q interfaceC1048qA15 = s12.a((InterfaceC1048q) it2.next());
                    if (!(interfaceC1048qA15 instanceof C1079u)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", interfaceC1048qA15.getClass().getCanonicalName()));
                    }
                    s12.f(interfaceC1048qA15.c(), InterfaceC1048q.f12131b);
                }
                return InterfaceC1048q.f12131b;
            default:
                return super.b(str);
        }
    }
}
