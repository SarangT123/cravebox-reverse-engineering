package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class D {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static InterfaceC1048q a(String str, C0955f c0955f, S1 s12, List list) {
        double dW;
        Double dValueOf = Double.valueOf(-1.0d);
        String strC = ",";
        double dW2 = 0.0d;
        AbstractC1000k abstractC1000k = null;
        int i6 = 0;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    AbstractC1074t2.a("toString", 0, list);
                    return new C1079u(c0955f.E(","));
                }
                throw new IllegalArgumentException("Command not supported");
            case -1354795244:
                if (str.equals("concat")) {
                    C0955f c0955f2 = (C0955f) c0955f.m();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) it.next());
                            if (interfaceC1048qA instanceof C0973h) {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                            int iW = c0955f2.w();
                            if (interfaceC1048qA instanceof C0955f) {
                                C0955f c0955f3 = (C0955f) interfaceC1048qA;
                                Iterator itV = c0955f3.v();
                                while (itV.hasNext()) {
                                    Integer num = (Integer) itV.next();
                                    c0955f2.z(num.intValue() + iW, c0955f3.y(num.intValue()));
                                }
                            } else {
                                c0955f2.z(iW, interfaceC1048qA);
                            }
                        }
                    }
                    return c0955f2;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1274492040:
                if (str.equals(ViewProps.FILTER)) {
                    AbstractC1074t2.a(ViewProps.FILTER, 1, list);
                    InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(0));
                    if (!(interfaceC1048qA2 instanceof C1040p)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c0955f.x() == 0) {
                        return new C0955f();
                    }
                    C0955f c0955f4 = (C0955f) c0955f.m();
                    C0955f c0955fC = c(c0955f, s12, (C1040p) interfaceC1048qA2, null, Boolean.TRUE);
                    C0955f c0955f5 = new C0955f();
                    Iterator itV2 = c0955fC.v();
                    while (itV2.hasNext()) {
                        c0955f5.z(c0955f5.w(), c0955f4.y(((Integer) itV2.next()).intValue()));
                    }
                    return c0955f5;
                }
                throw new IllegalArgumentException("Command not supported");
            case -934873754:
                if (str.equals("reduce")) {
                    return b(c0955f, s12, list, true);
                }
                throw new IllegalArgumentException("Command not supported");
            case -895859076:
                if (str.equals("splice")) {
                    if (list.isEmpty()) {
                        return new C0955f();
                    }
                    int i7 = (int) AbstractC1074t2.i(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue());
                    if (i7 < 0) {
                        i7 = Math.max(0, i7 + c0955f.w());
                    } else if (i7 > c0955f.w()) {
                        i7 = c0955f.w();
                    }
                    int iW2 = c0955f.w();
                    C0955f c0955f6 = new C0955f();
                    if (list.size() > 1) {
                        int iMax = Math.max(0, (int) AbstractC1074t2.i(s12.a((InterfaceC1048q) list.get(1)).d().doubleValue()));
                        if (iMax > 0) {
                            for (int i8 = i7; i8 < Math.min(iW2, i7 + iMax); i8++) {
                                c0955f6.z(c0955f6.w(), c0955f.y(i7));
                                c0955f.D(i7);
                            }
                        }
                        if (list.size() > 2) {
                            for (int i9 = 2; i9 < list.size(); i9++) {
                                InterfaceC1048q interfaceC1048qA3 = s12.a((InterfaceC1048q) list.get(i9));
                                if (interfaceC1048qA3 instanceof C0973h) {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                                c0955f.C((i7 + i9) - 2, interfaceC1048qA3);
                            }
                        }
                    } else {
                        while (i7 < iW2) {
                            c0955f6.z(c0955f6.w(), c0955f.y(i7));
                            c0955f.z(i7, null);
                            i7++;
                        }
                    }
                    return c0955f6;
                }
                throw new IllegalArgumentException("Command not supported");
            case -678635926:
                if (str.equals("forEach")) {
                    AbstractC1074t2.a("forEach", 1, list);
                    InterfaceC1048q interfaceC1048qA4 = s12.a((InterfaceC1048q) list.get(0));
                    if (!(interfaceC1048qA4 instanceof C1040p)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c0955f.x() == 0) {
                        return InterfaceC1048q.f12131b;
                    }
                    c(c0955f, s12, (C1040p) interfaceC1048qA4, null, null);
                    return InterfaceC1048q.f12131b;
                }
                throw new IllegalArgumentException("Command not supported");
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    AbstractC1074t2.c("lastIndexOf", 2, list);
                    InterfaceC1048q interfaceC1048qA5 = InterfaceC1048q.f12131b;
                    if (!list.isEmpty()) {
                        interfaceC1048qA5 = s12.a((InterfaceC1048q) list.get(0));
                    }
                    int iW3 = c0955f.w() - 1;
                    if (list.size() > 1) {
                        InterfaceC1048q interfaceC1048qA6 = s12.a((InterfaceC1048q) list.get(1));
                        dW = Double.isNaN(interfaceC1048qA6.d().doubleValue()) ? c0955f.w() - 1 : AbstractC1074t2.i(interfaceC1048qA6.d().doubleValue());
                        if (dW < 0.0d) {
                            dW += c0955f.w();
                        }
                    } else {
                        dW = iW3;
                    }
                    if (dW < 0.0d) {
                        return new C0991j(dValueOf);
                    }
                    for (int iMin = (int) Math.min(c0955f.w(), dW); iMin >= 0; iMin--) {
                        if (c0955f.A(iMin) && AbstractC1074t2.f(c0955f.y(iMin), interfaceC1048qA5)) {
                            return new C0991j(Double.valueOf(iMin));
                        }
                    }
                    return new C0991j(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            case -277637751:
                if (str.equals("unshift")) {
                    if (!list.isEmpty()) {
                        C0955f c0955f7 = new C0955f();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            InterfaceC1048q interfaceC1048qA7 = s12.a((InterfaceC1048q) it2.next());
                            if (interfaceC1048qA7 instanceof C0973h) {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                            c0955f7.z(c0955f7.w(), interfaceC1048qA7);
                        }
                        int iW4 = c0955f7.w();
                        Iterator itV3 = c0955f.v();
                        while (itV3.hasNext()) {
                            Integer num2 = (Integer) itV3.next();
                            c0955f7.z(num2.intValue() + iW4, c0955f.y(num2.intValue()));
                        }
                        c0955f.B();
                        Iterator itV4 = c0955f7.v();
                        while (itV4.hasNext()) {
                            Integer num3 = (Integer) itV4.next();
                            c0955f.z(num3.intValue(), c0955f7.y(num3.intValue()));
                        }
                    }
                    return new C0991j(Double.valueOf(c0955f.w()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 107868:
                if (str.equals("map")) {
                    AbstractC1074t2.a("map", 1, list);
                    InterfaceC1048q interfaceC1048qA8 = s12.a((InterfaceC1048q) list.get(0));
                    if (interfaceC1048qA8 instanceof C1040p) {
                        return c0955f.w() == 0 ? new C0955f() : c(c0955f, s12, (C1040p) interfaceC1048qA8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                throw new IllegalArgumentException("Command not supported");
            case 111185:
                if (str.equals("pop")) {
                    AbstractC1074t2.a("pop", 0, list);
                    int iW5 = c0955f.w();
                    if (iW5 == 0) {
                        return InterfaceC1048q.f12131b;
                    }
                    int i10 = iW5 - 1;
                    InterfaceC1048q interfaceC1048qY = c0955f.y(i10);
                    c0955f.D(i10);
                    return interfaceC1048qY;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3267882:
                if (str.equals("join")) {
                    AbstractC1074t2.c("join", 1, list);
                    if (c0955f.w() == 0) {
                        return InterfaceC1048q.f12138i;
                    }
                    if (!list.isEmpty()) {
                        InterfaceC1048q interfaceC1048qA9 = s12.a((InterfaceC1048q) list.get(0));
                        strC = ((interfaceC1048qA9 instanceof C1032o) || (interfaceC1048qA9 instanceof C1087v)) ? PointerEventHelper.POINTER_TYPE_UNKNOWN : interfaceC1048qA9.c();
                    }
                    return new C1079u(c0955f.E(strC));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3452698:
                if (str.equals("push")) {
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            c0955f.z(c0955f.w(), s12.a((InterfaceC1048q) it3.next()));
                        }
                    }
                    return new C0991j(Double.valueOf(c0955f.w()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536116:
                if (str.equals("some")) {
                    AbstractC1074t2.a("some", 1, list);
                    InterfaceC1048q interfaceC1048qA10 = s12.a((InterfaceC1048q) list.get(0));
                    if (!(interfaceC1048qA10 instanceof AbstractC1000k)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c0955f.w() == 0) {
                        return InterfaceC1048q.f12137h;
                    }
                    AbstractC1000k abstractC1000k2 = (AbstractC1000k) interfaceC1048qA10;
                    Iterator itV5 = c0955f.v();
                    while (itV5.hasNext()) {
                        int iIntValue = ((Integer) itV5.next()).intValue();
                        if (c0955f.A(iIntValue) && abstractC1000k2.a(s12, Arrays.asList(c0955f.y(iIntValue), new C0991j(Double.valueOf(iIntValue)), c0955f)).e().booleanValue()) {
                            return InterfaceC1048q.f12136g;
                        }
                    }
                    return InterfaceC1048q.f12137h;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536286:
                if (str.equals("sort")) {
                    AbstractC1074t2.c("sort", 1, list);
                    if (c0955f.w() >= 2) {
                        List listT = c0955f.t();
                        if (!list.isEmpty()) {
                            InterfaceC1048q interfaceC1048qA11 = s12.a((InterfaceC1048q) list.get(0));
                            if (!(interfaceC1048qA11 instanceof AbstractC1000k)) {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                            abstractC1000k = (AbstractC1000k) interfaceC1048qA11;
                        }
                        Collections.sort(listT, new B(abstractC1000k, s12));
                        c0955f.B();
                        Iterator it4 = listT.iterator();
                        while (it4.hasNext()) {
                            c0955f.z(i6, (InterfaceC1048q) it4.next());
                            i6++;
                        }
                    }
                    return c0955f;
                }
                throw new IllegalArgumentException("Command not supported");
            case 96891675:
                if (str.equals("every")) {
                    AbstractC1074t2.a("every", 1, list);
                    InterfaceC1048q interfaceC1048qA12 = s12.a((InterfaceC1048q) list.get(0));
                    if (interfaceC1048qA12 instanceof C1040p) {
                        return c0955f.w() == 0 ? InterfaceC1048q.f12136g : c(c0955f, s12, (C1040p) interfaceC1048qA12, Boolean.FALSE, Boolean.TRUE).w() != c0955f.w() ? InterfaceC1048q.f12137h : InterfaceC1048q.f12136g;
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                throw new IllegalArgumentException("Command not supported");
            case 109407362:
                if (str.equals("shift")) {
                    AbstractC1074t2.a("shift", 0, list);
                    if (c0955f.w() == 0) {
                        return InterfaceC1048q.f12131b;
                    }
                    InterfaceC1048q interfaceC1048qY2 = c0955f.y(0);
                    c0955f.D(0);
                    return interfaceC1048qY2;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109526418:
                if (str.equals("slice")) {
                    AbstractC1074t2.c("slice", 2, list);
                    if (list.isEmpty()) {
                        return c0955f.m();
                    }
                    double dW3 = c0955f.w();
                    double dI = AbstractC1074t2.i(s12.a((InterfaceC1048q) list.get(0)).d().doubleValue());
                    double dMax = dI < 0.0d ? Math.max(dI + dW3, 0.0d) : Math.min(dI, dW3);
                    if (list.size() == 2) {
                        double dI2 = AbstractC1074t2.i(s12.a((InterfaceC1048q) list.get(1)).d().doubleValue());
                        dW3 = dI2 < 0.0d ? Math.max(dW3 + dI2, 0.0d) : Math.min(dW3, dI2);
                    }
                    C0955f c0955f8 = new C0955f();
                    for (int i11 = (int) dMax; i11 < dW3; i11++) {
                        c0955f8.z(c0955f8.w(), c0955f.y(i11));
                    }
                    return c0955f8;
                }
                throw new IllegalArgumentException("Command not supported");
            case 965561430:
                if (str.equals("reduceRight")) {
                    return b(c0955f, s12, list, false);
                }
                throw new IllegalArgumentException("Command not supported");
            case 1099846370:
                if (str.equals("reverse")) {
                    AbstractC1074t2.a("reverse", 0, list);
                    int iW6 = c0955f.w();
                    if (iW6 != 0) {
                        while (i6 < iW6 / 2) {
                            if (c0955f.A(i6)) {
                                InterfaceC1048q interfaceC1048qY3 = c0955f.y(i6);
                                c0955f.z(i6, null);
                                int i12 = (iW6 - 1) - i6;
                                if (c0955f.A(i12)) {
                                    c0955f.z(i6, c0955f.y(i12));
                                }
                                c0955f.z(i12, interfaceC1048qY3);
                            }
                            i6++;
                        }
                    }
                    return c0955f;
                }
                throw new IllegalArgumentException("Command not supported");
            case 1943291465:
                if (str.equals("indexOf")) {
                    AbstractC1074t2.c("indexOf", 2, list);
                    InterfaceC1048q interfaceC1048qA13 = InterfaceC1048q.f12131b;
                    if (!list.isEmpty()) {
                        interfaceC1048qA13 = s12.a((InterfaceC1048q) list.get(0));
                    }
                    if (list.size() > 1) {
                        double dI3 = AbstractC1074t2.i(s12.a((InterfaceC1048q) list.get(1)).d().doubleValue());
                        if (dI3 >= c0955f.w()) {
                            return new C0991j(dValueOf);
                        }
                        dW2 = dI3 < 0.0d ? c0955f.w() + dI3 : dI3;
                    }
                    Iterator itV6 = c0955f.v();
                    while (itV6.hasNext()) {
                        int iIntValue2 = ((Integer) itV6.next()).intValue();
                        double d6 = iIntValue2;
                        if (d6 >= dW2 && AbstractC1074t2.f(c0955f.y(iIntValue2), interfaceC1048qA13)) {
                            return new C0991j(Double.valueOf(d6));
                        }
                    }
                    return new C0991j(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    private static InterfaceC1048q b(C0955f c0955f, S1 s12, List list, boolean z6) {
        InterfaceC1048q interfaceC1048qA;
        AbstractC1074t2.b("reduce", 1, list);
        AbstractC1074t2.c("reduce", 2, list);
        InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(0));
        if (!(interfaceC1048qA2 instanceof AbstractC1000k)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            interfaceC1048qA = s12.a((InterfaceC1048q) list.get(1));
            if (interfaceC1048qA instanceof C0973h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c0955f.w() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            interfaceC1048qA = null;
        }
        AbstractC1000k abstractC1000k = (AbstractC1000k) interfaceC1048qA2;
        int iW = c0955f.w();
        int i6 = z6 ? 0 : iW - 1;
        int i7 = z6 ? iW - 1 : 0;
        int i8 = true == z6 ? 1 : -1;
        if (interfaceC1048qA == null) {
            interfaceC1048qA = c0955f.y(i6);
            i6 += i8;
        }
        while ((i7 - i6) * i8 >= 0) {
            if (c0955f.A(i6)) {
                interfaceC1048qA = abstractC1000k.a(s12, Arrays.asList(interfaceC1048qA, c0955f.y(i6), new C0991j(Double.valueOf(i6)), c0955f));
                if (interfaceC1048qA instanceof C0973h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i6 += i8;
            } else {
                i6 += i8;
            }
        }
        return interfaceC1048qA;
    }

    private static C0955f c(C0955f c0955f, S1 s12, AbstractC1000k abstractC1000k, Boolean bool, Boolean bool2) {
        C0955f c0955f2 = new C0955f();
        Iterator itV = c0955f.v();
        while (itV.hasNext()) {
            int iIntValue = ((Integer) itV.next()).intValue();
            if (c0955f.A(iIntValue)) {
                InterfaceC1048q interfaceC1048qA = abstractC1000k.a(s12, Arrays.asList(c0955f.y(iIntValue), new C0991j(Double.valueOf(iIntValue)), c0955f));
                if (interfaceC1048qA.e().equals(bool)) {
                    break;
                }
                if (bool2 == null || interfaceC1048qA.e().equals(bool2)) {
                    c0955f2.z(iIntValue, interfaceC1048qA);
                }
            }
        }
        return c0955f2;
    }
}
