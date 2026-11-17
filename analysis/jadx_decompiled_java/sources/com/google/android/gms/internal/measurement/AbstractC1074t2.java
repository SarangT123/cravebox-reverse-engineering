package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.t2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1074t2 {
    public static void a(String str, int i6, List list) {
        if (list.size() != i6) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i6), Integer.valueOf(list.size())));
        }
    }

    public static void b(String str, int i6, List list) {
        if (list.size() < i6) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i6), Integer.valueOf(list.size())));
        }
    }

    public static void c(String str, int i6, List list) {
        if (list.size() > i6) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i6), Integer.valueOf(list.size())));
        }
    }

    public static boolean d(InterfaceC1048q interfaceC1048q) {
        if (interfaceC1048q == null) {
            return false;
        }
        Double d6 = interfaceC1048q.d();
        return !d6.isNaN() && d6.doubleValue() >= 0.0d && d6.equals(Double.valueOf(Math.floor(d6.doubleValue())));
    }

    public static N e(String str) {
        N nE = null;
        if (str != null && !str.isEmpty()) {
            nE = N.e(Integer.parseInt(str));
        }
        if (nE != null) {
            return nE;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static boolean f(InterfaceC1048q interfaceC1048q, InterfaceC1048q interfaceC1048q2) {
        if (!interfaceC1048q.getClass().equals(interfaceC1048q2.getClass())) {
            return false;
        }
        if ((interfaceC1048q instanceof C1087v) || (interfaceC1048q instanceof C1032o)) {
            return true;
        }
        if (!(interfaceC1048q instanceof C0991j)) {
            return interfaceC1048q instanceof C1079u ? interfaceC1048q.c().equals(interfaceC1048q2.c()) : interfaceC1048q instanceof C0964g ? interfaceC1048q.e().equals(interfaceC1048q2.e()) : interfaceC1048q == interfaceC1048q2;
        }
        if (Double.isNaN(interfaceC1048q.d().doubleValue()) || Double.isNaN(interfaceC1048q2.d().doubleValue())) {
            return false;
        }
        return interfaceC1048q.d().equals(interfaceC1048q2.d());
    }

    public static int g(double d6) {
        if (Double.isNaN(d6) || Double.isInfinite(d6) || d6 == 0.0d) {
            return 0;
        }
        return (int) (((d6 > 0.0d ? 1 : -1) * Math.floor(Math.abs(d6))) % 4.294967296E9d);
    }

    public static long h(double d6) {
        return g(d6) & 4294967295L;
    }

    public static double i(double d6) {
        if (Double.isNaN(d6)) {
            return 0.0d;
        }
        if (Double.isInfinite(d6) || d6 == 0.0d || d6 == 0.0d) {
            return d6;
        }
        return (d6 > 0.0d ? 1 : -1) * Math.floor(Math.abs(d6));
    }

    public static Object j(InterfaceC1048q interfaceC1048q) {
        if (InterfaceC1048q.f12132c.equals(interfaceC1048q)) {
            return null;
        }
        if (InterfaceC1048q.f12131b.equals(interfaceC1048q)) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        if (interfaceC1048q instanceof C1024n) {
            return k((C1024n) interfaceC1048q);
        }
        if (!(interfaceC1048q instanceof C0955f)) {
            return !interfaceC1048q.d().isNaN() ? interfaceC1048q.d() : interfaceC1048q.c();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((C0955f) interfaceC1048q).iterator();
        while (it.hasNext()) {
            Object objJ = j((InterfaceC1048q) it.next());
            if (objJ != null) {
                arrayList.add(objJ);
            }
        }
        return arrayList;
    }

    public static Map k(C1024n c1024n) {
        HashMap map = new HashMap();
        for (String str : c1024n.a()) {
            Object objJ = j(c1024n.l(str));
            if (objJ != null) {
                map.put(str, objJ);
            }
        }
        return map;
    }

    public static int l(S1 s12) {
        int iG = g(s12.h("runtime.counter").d().doubleValue() + 1.0d);
        if (iG > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        s12.e("runtime.counter", new C0991j(Double.valueOf(iG)));
        return iG;
    }
}
