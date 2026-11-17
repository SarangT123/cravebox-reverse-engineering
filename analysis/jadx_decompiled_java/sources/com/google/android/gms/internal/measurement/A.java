package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.text.TextAttributeProps;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class A extends AbstractC1103x {
    protected A() {
        this.f12212a.add(N.APPLY);
        this.f12212a.add(N.BLOCK);
        this.f12212a.add(N.BREAK);
        this.f12212a.add(N.CASE);
        this.f12212a.add(N.DEFAULT);
        this.f12212a.add(N.CONTINUE);
        this.f12212a.add(N.DEFINE_FUNCTION);
        this.f12212a.add(N.FN);
        this.f12212a.add(N.IF);
        this.f12212a.add(N.QUOTE);
        this.f12212a.add(N.RETURN);
        this.f12212a.add(N.SWITCH);
        this.f12212a.add(N.TERNARY);
    }

    private static InterfaceC1048q c(S1 s12, List list) {
        AbstractC1074t2.b(N.FN.name(), 2, list);
        InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(0));
        InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(1));
        if (!(interfaceC1048qA2 instanceof C0955f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", interfaceC1048qA2.getClass().getCanonicalName()));
        }
        List listT = ((C0955f) interfaceC1048qA2).t();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new C1040p(interfaceC1048qA.c(), listT, arrayList, s12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1103x
    public final InterfaceC1048q a(String str, S1 s12, List list) {
        N n6 = N.ADD;
        int iOrdinal = AbstractC1074t2.e(str).ordinal();
        if (iOrdinal == 2) {
            AbstractC1074t2.a(N.APPLY.name(), 3, list);
            InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(0));
            String strC = s12.a((InterfaceC1048q) list.get(1)).c();
            InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(2));
            if (!(interfaceC1048qA2 instanceof C0955f)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", interfaceC1048qA2.getClass().getCanonicalName()));
            }
            if (strC.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return interfaceC1048qA.o(strC, s12, ((C0955f) interfaceC1048qA2).t());
        }
        if (iOrdinal == 15) {
            AbstractC1074t2.a(N.BREAK.name(), 0, list);
            return InterfaceC1048q.f12133d;
        }
        if (iOrdinal == 25) {
            return c(s12, list);
        }
        if (iOrdinal == 41) {
            AbstractC1074t2.b(N.IF.name(), 2, list);
            InterfaceC1048q interfaceC1048qA3 = s12.a((InterfaceC1048q) list.get(0));
            InterfaceC1048q interfaceC1048qA4 = s12.a((InterfaceC1048q) list.get(1));
            InterfaceC1048q interfaceC1048qA5 = list.size() > 2 ? s12.a((InterfaceC1048q) list.get(2)) : null;
            InterfaceC1048q interfaceC1048q = InterfaceC1048q.f12131b;
            InterfaceC1048q interfaceC1048qB = interfaceC1048qA3.e().booleanValue() ? s12.b((C0955f) interfaceC1048qA4) : interfaceC1048qA5 != null ? s12.b((C0955f) interfaceC1048qA5) : interfaceC1048q;
            return true != (interfaceC1048qB instanceof C0973h) ? interfaceC1048q : interfaceC1048qB;
        }
        if (iOrdinal == 54) {
            return new C0955f(list);
        }
        if (iOrdinal == 57) {
            if (list.isEmpty()) {
                return InterfaceC1048q.f12135f;
            }
            AbstractC1074t2.a(N.RETURN.name(), 1, list);
            return new C0973h("return", s12.a((InterfaceC1048q) list.get(0)));
        }
        if (iOrdinal != 19) {
            if (iOrdinal == 20) {
                AbstractC1074t2.b(N.DEFINE_FUNCTION.name(), 2, list);
                C1040p c1040p = (C1040p) c(s12, list);
                if (c1040p.b() == null) {
                    s12.e(PointerEventHelper.POINTER_TYPE_UNKNOWN, c1040p);
                    return c1040p;
                }
                s12.e(c1040p.b(), c1040p);
                return c1040p;
            }
            if (iOrdinal == 60) {
                AbstractC1074t2.a(N.SWITCH.name(), 3, list);
                InterfaceC1048q interfaceC1048qA6 = s12.a((InterfaceC1048q) list.get(0));
                InterfaceC1048q interfaceC1048qA7 = s12.a((InterfaceC1048q) list.get(1));
                InterfaceC1048q interfaceC1048qA8 = s12.a((InterfaceC1048q) list.get(2));
                if (!(interfaceC1048qA7 instanceof C0955f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(interfaceC1048qA8 instanceof C0955f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                C0955f c0955f = (C0955f) interfaceC1048qA7;
                C0955f c0955f2 = (C0955f) interfaceC1048qA8;
                boolean z6 = false;
                for (int i6 = 0; i6 < c0955f.w(); i6++) {
                    if (z6 || interfaceC1048qA6.equals(s12.a(c0955f.y(i6)))) {
                        InterfaceC1048q interfaceC1048qA9 = s12.a(c0955f2.y(i6));
                        if (interfaceC1048qA9 instanceof C0973h) {
                            return ((C0973h) interfaceC1048qA9).b().equals("break") ? InterfaceC1048q.f12131b : interfaceC1048qA9;
                        }
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
                if (c0955f.w() + 1 == c0955f2.w()) {
                    InterfaceC1048q interfaceC1048qA10 = s12.a(c0955f2.y(c0955f.w()));
                    if (interfaceC1048qA10 instanceof C0973h) {
                        String strB = ((C0973h) interfaceC1048qA10).b();
                        if (strB.equals("return") || strB.equals("continue")) {
                            return interfaceC1048qA10;
                        }
                    }
                }
                return InterfaceC1048q.f12131b;
            }
            if (iOrdinal == 61) {
                AbstractC1074t2.a(N.TERNARY.name(), 3, list);
                return s12.a((InterfaceC1048q) list.get(0)).e().booleanValue() ? s12.a((InterfaceC1048q) list.get(1)) : s12.a((InterfaceC1048q) list.get(2));
            }
            switch (iOrdinal) {
                case 11:
                    return s12.c().b(new C0955f(list));
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    AbstractC1074t2.a(N.BREAK.name(), 0, list);
                    return InterfaceC1048q.f12134e;
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                    break;
                default:
                    return super.b(str);
            }
        }
        if (list.isEmpty()) {
            return InterfaceC1048q.f12131b;
        }
        InterfaceC1048q interfaceC1048qA11 = s12.a((InterfaceC1048q) list.get(0));
        return interfaceC1048qA11 instanceof C0955f ? s12.b((C0955f) interfaceC1048qA11) : InterfaceC1048q.f12131b;
    }
}
