package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class G5 {

    /* renamed from: a, reason: collision with root package name */
    private static final O5 f11502a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f11503b = 0;

    static {
        int i6 = B5.f11443d;
        f11502a = new Q5();
    }

    static int A(List list) {
        return list.size() * 4;
    }

    static int B(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (F4.E(i6 << 3) + 4);
    }

    static int C(List list) {
        return list.size() * 8;
    }

    static int D(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (F4.E(i6 << 3) + 8);
    }

    static int E(int i6, Object obj, E5 e52) {
        return F4.E(i6 << 3) + F4.d((InterfaceC1077t5) obj, e52);
    }

    public static O5 a() {
        return f11502a;
    }

    static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static void c(K4 k42, Object obj, Object obj2) {
        androidx.appcompat.app.y.a(obj2);
        throw null;
    }

    static void d(O5 o52, Object obj, Object obj2) {
        V4 v42 = (V4) obj;
        P5 p5C = v42.zzc;
        P5 p52 = ((V4) obj2).zzc;
        if (!P5.a().equals(p52)) {
            if (P5.a().equals(p5C)) {
                p5C = P5.c(p5C, p52);
            } else {
                p5C.k(p52);
            }
        }
        v42.zzc = p5C;
    }

    static Object e(Object obj, int i6, int i7, Object obj2, O5 o52) {
        if (obj2 == null) {
            obj2 = o52.a(obj);
        }
        ((P5) obj2).j(i6 << 3, Long.valueOf(i7));
        return obj2;
    }

    public static void f(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.s(i6, list, z6);
    }

    public static void g(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.x(i6, list, z6);
    }

    public static void h(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.e(i6, list, z6);
    }

    public static void i(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.c(i6, list, z6);
    }

    public static void j(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.w(i6, list, z6);
    }

    public static void k(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.n(i6, list, z6);
    }

    public static void l(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.k(i6, list, z6);
    }

    public static void m(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.J(i6, list, z6);
    }

    public static void n(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.q(i6, list, z6);
    }

    public static void o(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.A(i6, list, z6);
    }

    public static void p(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.E(i6, list, z6);
    }

    public static void q(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.j(i6, list, z6);
    }

    public static void r(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.I(i6, list, z6);
    }

    public static void s(int i6, List list, InterfaceC0926b6 interfaceC0926b6, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926b6.D(i6, list, z6);
    }

    static int t(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0979h5)) {
            int iA = 0;
            while (i6 < size) {
                iA += F4.a(((Long) list.get(i6)).longValue());
                i6++;
            }
            return iA;
        }
        C0979h5 c0979h5 = (C0979h5) list;
        int iA2 = 0;
        while (i6 < size) {
            iA2 += F4.a(c0979h5.p(i6));
            i6++;
        }
        return iA2;
    }

    static int u(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0979h5)) {
            int iA = 0;
            while (i6 < size) {
                iA += F4.a(((Long) list.get(i6)).longValue());
                i6++;
            }
            return iA;
        }
        C0979h5 c0979h5 = (C0979h5) list;
        int iA2 = 0;
        while (i6 < size) {
            iA2 += F4.a(c0979h5.p(i6));
            i6++;
        }
        return iA2;
    }

    static int v(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0979h5)) {
            int iA = 0;
            while (i6 < size) {
                long jLongValue = ((Long) list.get(i6)).longValue();
                iA += F4.a((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i6++;
            }
            return iA;
        }
        C0979h5 c0979h5 = (C0979h5) list;
        int iA2 = 0;
        while (i6 < size) {
            long jP = c0979h5.p(i6);
            iA2 += F4.a((jP >> 63) ^ (jP + jP));
            i6++;
        }
        return iA2;
    }

    static int w(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof W4)) {
            int iA = 0;
            while (i6 < size) {
                iA += F4.a(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return iA;
        }
        W4 w42 = (W4) list;
        int iA2 = 0;
        while (i6 < size) {
            iA2 += F4.a(w42.e(i6));
            i6++;
        }
        return iA2;
    }

    static int x(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof W4)) {
            int iA = 0;
            while (i6 < size) {
                iA += F4.a(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return iA;
        }
        W4 w42 = (W4) list;
        int iA2 = 0;
        while (i6 < size) {
            iA2 += F4.a(w42.e(i6));
            i6++;
        }
        return iA2;
    }

    static int y(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof W4)) {
            int iE = 0;
            while (i6 < size) {
                iE += F4.E(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return iE;
        }
        W4 w42 = (W4) list;
        int iE2 = 0;
        while (i6 < size) {
            iE2 += F4.E(w42.e(i6));
            i6++;
        }
        return iE2;
    }

    static int z(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof W4)) {
            int iE = 0;
            while (i6 < size) {
                int iIntValue = ((Integer) list.get(i6)).intValue();
                iE += F4.E((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i6++;
            }
            return iE;
        }
        W4 w42 = (W4) list;
        int iE2 = 0;
        while (i6 < size) {
            int iE3 = w42.e(i6);
            iE2 += F4.E((iE3 >> 31) ^ (iE3 + iE3));
            i6++;
        }
        return iE2;
    }
}
