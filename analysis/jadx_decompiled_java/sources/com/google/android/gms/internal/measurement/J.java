package com.google.android.gms.internal.measurement;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.facebook.react.views.text.TextAttributeProps;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class J extends AbstractC1103x {
    protected J() {
        this.f12212a.add(N.FOR_IN);
        this.f12212a.add(N.FOR_IN_CONST);
        this.f12212a.add(N.FOR_IN_LET);
        this.f12212a.add(N.FOR_LET);
        this.f12212a.add(N.FOR_OF);
        this.f12212a.add(N.FOR_OF_CONST);
        this.f12212a.add(N.FOR_OF_LET);
        this.f12212a.add(N.WHILE);
    }

    private static InterfaceC1048q c(H h6, InterfaceC1048q interfaceC1048q, InterfaceC1048q interfaceC1048q2) {
        return e(h6, interfaceC1048q.f(), interfaceC1048q2);
    }

    private static InterfaceC1048q d(H h6, InterfaceC1048q interfaceC1048q, InterfaceC1048q interfaceC1048q2) {
        if (interfaceC1048q instanceof Iterable) {
            return e(h6, ((Iterable) interfaceC1048q).iterator(), interfaceC1048q2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    private static InterfaceC1048q e(H h6, Iterator it, InterfaceC1048q interfaceC1048q) {
        if (it != null) {
            while (it.hasNext()) {
                InterfaceC1048q interfaceC1048qB = h6.a((InterfaceC1048q) it.next()).b((C0955f) interfaceC1048q);
                if (interfaceC1048qB instanceof C0973h) {
                    C0973h c0973h = (C0973h) interfaceC1048qB;
                    if ("break".equals(c0973h.b())) {
                        return InterfaceC1048q.f12131b;
                    }
                    if ("return".equals(c0973h.b())) {
                        return c0973h;
                    }
                }
            }
        }
        return InterfaceC1048q.f12131b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1103x
    public final InterfaceC1048q a(String str, S1 s12, List list) {
        N n6 = N.ADD;
        int iOrdinal = AbstractC1074t2.e(str).ordinal();
        if (iOrdinal == 65) {
            AbstractC1074t2.a(N.WHILE.name(), 4, list);
            InterfaceC1048q interfaceC1048q = (InterfaceC1048q) list.get(0);
            InterfaceC1048q interfaceC1048q2 = (InterfaceC1048q) list.get(1);
            InterfaceC1048q interfaceC1048q3 = (InterfaceC1048q) list.get(2);
            InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(3));
            if (s12.a(interfaceC1048q3).e().booleanValue()) {
                InterfaceC1048q interfaceC1048qB = s12.b((C0955f) interfaceC1048qA);
                if (interfaceC1048qB instanceof C0973h) {
                    C0973h c0973h = (C0973h) interfaceC1048qB;
                    if ("break".equals(c0973h.b())) {
                        return InterfaceC1048q.f12131b;
                    }
                    if ("return".equals(c0973h.b())) {
                        return c0973h;
                    }
                }
            }
            while (s12.a(interfaceC1048q).e().booleanValue()) {
                InterfaceC1048q interfaceC1048qB2 = s12.b((C0955f) interfaceC1048qA);
                if (interfaceC1048qB2 instanceof C0973h) {
                    C0973h c0973h2 = (C0973h) interfaceC1048qB2;
                    if ("break".equals(c0973h2.b())) {
                        return InterfaceC1048q.f12131b;
                    }
                    if ("return".equals(c0973h2.b())) {
                        return c0973h2;
                    }
                }
                s12.a(interfaceC1048q2);
            }
            return InterfaceC1048q.f12131b;
        }
        switch (iOrdinal) {
            case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                AbstractC1074t2.a(N.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof C1079u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return c(new I(s12, ((InterfaceC1048q) list.get(0)).c()), s12.a((InterfaceC1048q) list.get(1)), s12.a((InterfaceC1048q) list.get(2)));
            case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                AbstractC1074t2.a(N.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C1079u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return c(new F(s12, ((InterfaceC1048q) list.get(0)).c()), s12.a((InterfaceC1048q) list.get(1)), s12.a((InterfaceC1048q) list.get(2)));
            case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                AbstractC1074t2.a(N.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof C1079u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return c(new G(s12, ((InterfaceC1048q) list.get(0)).c()), s12.a((InterfaceC1048q) list.get(1)), s12.a((InterfaceC1048q) list.get(2)));
            case 29:
                AbstractC1074t2.a(N.FOR_LET.name(), 4, list);
                InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(0));
                if (!(interfaceC1048qA2 instanceof C0955f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                C0955f c0955f = (C0955f) interfaceC1048qA2;
                InterfaceC1048q interfaceC1048q4 = (InterfaceC1048q) list.get(1);
                InterfaceC1048q interfaceC1048q5 = (InterfaceC1048q) list.get(2);
                InterfaceC1048q interfaceC1048qA3 = s12.a((InterfaceC1048q) list.get(3));
                S1 s1C = s12.c();
                for (int i6 = 0; i6 < c0955f.w(); i6++) {
                    String strC = c0955f.y(i6).c();
                    s1C.e(strC, s12.h(strC));
                }
                while (s12.a(interfaceC1048q4).e().booleanValue()) {
                    InterfaceC1048q interfaceC1048qB3 = s12.b((C0955f) interfaceC1048qA3);
                    if (interfaceC1048qB3 instanceof C0973h) {
                        C0973h c0973h3 = (C0973h) interfaceC1048qB3;
                        if ("break".equals(c0973h3.b())) {
                            return InterfaceC1048q.f12131b;
                        }
                        if ("return".equals(c0973h3.b())) {
                            return c0973h3;
                        }
                    }
                    S1 s1C2 = s12.c();
                    for (int i7 = 0; i7 < c0955f.w(); i7++) {
                        String strC2 = c0955f.y(i7).c();
                        s1C2.e(strC2, s1C.h(strC2));
                    }
                    s1C2.a(interfaceC1048q5);
                    s1C = s1C2;
                }
                return InterfaceC1048q.f12131b;
            case 30:
                AbstractC1074t2.a(N.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof C1079u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return d(new I(s12, ((InterfaceC1048q) list.get(0)).c()), s12.a((InterfaceC1048q) list.get(1)), s12.a((InterfaceC1048q) list.get(2)));
            case 31:
                AbstractC1074t2.a(N.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C1079u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return d(new F(s12, ((InterfaceC1048q) list.get(0)).c()), s12.a((InterfaceC1048q) list.get(1)), s12.a((InterfaceC1048q) list.get(2)));
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                AbstractC1074t2.a(N.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof C1079u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return d(new G(s12, ((InterfaceC1048q) list.get(0)).c()), s12.a((InterfaceC1048q) list.get(1)), s12.a((InterfaceC1048q) list.get(2)));
            default:
                return super.b(str);
        }
    }
}
