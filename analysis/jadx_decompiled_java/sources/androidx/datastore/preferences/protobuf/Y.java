package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0604t;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class Y {

    /* renamed from: a, reason: collision with root package name */
    private static final Class f8369a = A();

    /* renamed from: b, reason: collision with root package name */
    private static final c0 f8370b = B();

    /* renamed from: c, reason: collision with root package name */
    private static final c0 f8371c = new e0();

    private static Class A() {
        if (S.f8358d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static c0 B() {
        try {
            Class clsC = C();
            if (clsC == null) {
                return null;
            }
            return (c0) clsC.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class C() {
        if (S.f8358d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static void D(AbstractC0598m abstractC0598m, Object obj, Object obj2) {
        C0601p c0601pC = abstractC0598m.c(obj2);
        if (c0601pC.j()) {
            return;
        }
        abstractC0598m.d(obj).p(c0601pC);
    }

    static void E(C c6, Object obj, Object obj2, long j6) {
        f0.O(obj, j6, c6.a(f0.z(obj, j6), f0.z(obj2, j6)));
    }

    static void F(c0 c0Var, Object obj, Object obj2) {
        c0Var.p(obj, c0Var.k(c0Var.g(obj), c0Var.g(obj2)));
    }

    public static void G(Class cls) {
        Class cls2;
        if (!AbstractC0603s.class.isAssignableFrom(cls) && !S.f8358d && (cls2 = f8369a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean H(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static Object I(Object obj, int i6, int i7, Object obj2, c0 c0Var) {
        if (obj2 == null) {
            obj2 = c0Var.f(obj);
        }
        c0Var.e(obj2, i6, i7);
        return obj2;
    }

    public static c0 J() {
        return f8370b;
    }

    public static c0 K() {
        return f8371c;
    }

    public static void L(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.A(i6, list, z6);
    }

    public static void M(int i6, List list, i0 i0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.N(i6, list);
    }

    public static void N(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.K(i6, list, z6);
    }

    public static void O(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.J(i6, list, z6);
    }

    public static void P(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.y(i6, list, z6);
    }

    public static void Q(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.u(i6, list, z6);
    }

    public static void R(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.a(i6, list, z6);
    }

    public static void S(int i6, List list, i0 i0Var, W w6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.l(i6, list, w6);
    }

    public static void T(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.o(i6, list, z6);
    }

    public static void U(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.I(i6, list, z6);
    }

    public static void V(int i6, List list, i0 i0Var, W w6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.j(i6, list, w6);
    }

    public static void W(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.v(i6, list, z6);
    }

    public static void X(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.f(i6, list, z6);
    }

    public static void Y(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.G(i6, list, z6);
    }

    public static void Z(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.C(i6, list, z6);
    }

    static int a(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z6 ? CodedOutputStream.O(i6) + CodedOutputStream.y(size) : size * CodedOutputStream.c(i6, true);
    }

    public static void a0(int i6, List list, i0 i0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.k(i6, list);
    }

    static int b(List list) {
        return list.size();
    }

    public static void b0(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.B(i6, list, z6);
    }

    static int c(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = size * CodedOutputStream.O(i6);
        for (int i7 = 0; i7 < list.size(); i7++) {
            iO += CodedOutputStream.g((AbstractC0591f) list.get(i7));
        }
        return iO;
    }

    public static void c0(int i6, List list, i0 i0Var, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i0Var.g(i6, list, z6);
    }

    static int d(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z6 ? CodedOutputStream.O(i6) + CodedOutputStream.y(iE) : iE + (size * CodedOutputStream.O(i6));
    }

    static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK = 0;
        for (int i6 = 0; i6 < size; i6++) {
            iK += CodedOutputStream.k(((Integer) list.get(i6)).intValue());
        }
        return iK;
    }

    static int f(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z6 ? CodedOutputStream.O(i6) + CodedOutputStream.y(size * 4) : size * CodedOutputStream.l(i6, 0);
    }

    static int g(List list) {
        return list.size() * 4;
    }

    static int h(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z6 ? CodedOutputStream.O(i6) + CodedOutputStream.y(size * 8) : size * CodedOutputStream.n(i6, 0L);
    }

    static int i(List list) {
        return list.size() * 8;
    }

    static int j(int i6, List list, W w6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iR += CodedOutputStream.r(i6, (H) list.get(i7), w6);
        }
        return iR;
    }

    static int k(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z6 ? CodedOutputStream.O(i6) + CodedOutputStream.y(iL) : iL + (size * CodedOutputStream.O(i6));
    }

    static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = 0;
        for (int i6 = 0; i6 < size; i6++) {
            iV += CodedOutputStream.v(((Integer) list.get(i6)).intValue());
        }
        return iV;
    }

    static int m(int i6, List list, boolean z6) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z6 ? CodedOutputStream.O(i6) + CodedOutputStream.y(iN) : iN + (list.size() * CodedOutputStream.O(i6));
    }

    static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX = 0;
        for (int i6 = 0; i6 < size; i6++) {
            iX += CodedOutputStream.x(((Long) list.get(i6)).longValue());
        }
        return iX;
    }

    static int o(int i6, Object obj, W w6) {
        return CodedOutputStream.z(i6, (H) obj, w6);
    }

    static int p(int i6, List list, W w6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = CodedOutputStream.O(i6) * size;
        for (int i7 = 0; i7 < size; i7++) {
            iO += CodedOutputStream.B((H) list.get(i7), w6);
        }
        return iO;
    }

    static int q(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z6 ? CodedOutputStream.O(i6) + CodedOutputStream.y(iR) : iR + (size * CodedOutputStream.O(i6));
    }

    static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i6 = 0; i6 < size; i6++) {
            iJ += CodedOutputStream.J(((Integer) list.get(i6)).intValue());
        }
        return iJ;
    }

    static int s(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z6 ? CodedOutputStream.O(i6) + CodedOutputStream.y(iT) : iT + (size * CodedOutputStream.O(i6));
    }

    static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = 0;
        for (int i6 = 0; i6 < size; i6++) {
            iL += CodedOutputStream.L(((Long) list.get(i6)).longValue());
        }
        return iL;
    }

    static int u(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = CodedOutputStream.O(i6) * size;
        for (int i7 = 0; i7 < size; i7++) {
            Object obj = list.get(i7);
            iO += obj instanceof AbstractC0591f ? CodedOutputStream.g((AbstractC0591f) obj) : CodedOutputStream.N((String) obj);
        }
        return iO;
    }

    static int v(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z6 ? CodedOutputStream.O(i6) + CodedOutputStream.y(iW) : iW + (size * CodedOutputStream.O(i6));
    }

    static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ = 0;
        for (int i6 = 0; i6 < size; i6++) {
            iQ += CodedOutputStream.Q(((Integer) list.get(i6)).intValue());
        }
        return iQ;
    }

    static int x(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z6 ? CodedOutputStream.O(i6) + CodedOutputStream.y(iY) : iY + (size * CodedOutputStream.O(i6));
    }

    static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = 0;
        for (int i6 = 0; i6 < size; i6++) {
            iS += CodedOutputStream.S(((Long) list.get(i6)).longValue());
        }
        return iS;
    }

    static Object z(Object obj, int i6, List list, AbstractC0604t.a aVar, Object obj2, c0 c0Var) {
        if (aVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!aVar.a(iIntValue)) {
                    obj2 = I(obj, i6, iIntValue, obj2, c0Var);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            Integer num = (Integer) list.get(i8);
            int iIntValue2 = num.intValue();
            if (aVar.a(iIntValue2)) {
                if (i8 != i7) {
                    list.set(i7, num);
                }
                i7++;
            } else {
                obj2 = I(obj, i6, iIntValue2, obj2, c0Var);
            }
        }
        if (i7 != size) {
            list.subList(i7, size).clear();
        }
        return obj2;
    }
}
