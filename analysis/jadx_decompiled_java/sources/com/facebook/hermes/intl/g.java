package com.facebook.hermes.intl;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class g {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum a {
        BOOLEAN,
        STRING
    }

    public static Object a(String str, Object obj, Object obj2, Object obj3, Object obj4) throws JSRangeErrorException {
        if (S0.d.n(obj)) {
            return obj4;
        }
        if (!S0.d.k(obj)) {
            throw new JSRangeErrorException(str + " value is invalid.");
        }
        double dF = S0.d.f(obj);
        if (!Double.isNaN(dF) && dF <= S0.d.f(obj3) && dF >= S0.d.f(obj2)) {
            return obj;
        }
        throw new JSRangeErrorException(str + " value is invalid.");
    }

    public static Object b(Object obj, String str, Object obj2, Object obj3, Object obj4) {
        return a(str, S0.d.a(obj, str), obj2, obj3, obj4);
    }

    public static Object c(Object obj, String str, a aVar, Object obj2, Object obj3) throws JSRangeErrorException {
        Object objA = S0.d.a(obj, str);
        if (S0.d.n(objA)) {
            return obj3;
        }
        if (S0.d.j(objA)) {
            objA = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        if (aVar == a.BOOLEAN && !S0.d.i(objA)) {
            throw new JSRangeErrorException("Boolean option expected but not found");
        }
        if (aVar == a.STRING && !S0.d.m(objA)) {
            throw new JSRangeErrorException("String option expected but not found");
        }
        if (S0.d.n(obj2) || Arrays.asList((Object[]) obj2).contains(objA)) {
            return objA;
        }
        throw new JSRangeErrorException("String option expected but not found");
    }

    public static Enum d(Class cls, Object obj) {
        if (S0.d.n(obj)) {
            return Enum.valueOf(cls, "UNDEFINED");
        }
        if (S0.d.j(obj)) {
            return null;
        }
        String strH = S0.d.h(obj);
        if (strH.equals("2-digit")) {
            return Enum.valueOf(cls, "DIGIT2");
        }
        for (Enum r32 : (Enum[]) cls.getEnumConstants()) {
            if (r32.name().compareToIgnoreCase(strH) == 0) {
                return r32;
            }
        }
        return null;
    }
}
