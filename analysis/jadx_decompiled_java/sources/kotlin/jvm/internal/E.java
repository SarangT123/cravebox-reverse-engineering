package kotlin.jvm.internal;

import g5.InterfaceC1490a;
import h5.InterfaceC1569a;
import h5.InterfaceC1570b;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class E {
    public static Map a(Object obj) {
        if ((obj instanceof InterfaceC1569a) && !(obj instanceof InterfaceC1570b)) {
            i(obj, "kotlin.collections.MutableMap");
        }
        return c(obj);
    }

    public static Object b(Object obj, int i6) {
        if (obj != null && !e(obj, i6)) {
            i(obj, "kotlin.jvm.functions.Function" + i6);
        }
        return obj;
    }

    public static Map c(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e6) {
            throw h(e6);
        }
    }

    public static int d(Object obj) {
        if (obj instanceof i) {
            return ((i) obj).getArity();
        }
        if (obj instanceof InterfaceC1490a) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        return obj instanceof g5.o ? 3 : -1;
    }

    public static boolean e(Object obj, int i6) {
        return (obj instanceof S4.c) && d(obj) == i6;
    }

    public static boolean f(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof InterfaceC1569a) || (obj instanceof InterfaceC1570b);
        }
        return false;
    }

    private static Throwable g(Throwable th) {
        return m.l(th, E.class.getName());
    }

    public static ClassCastException h(ClassCastException classCastException) {
        throw ((ClassCastException) g(classCastException));
    }

    public static void i(Object obj, String str) {
        j((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void j(String str) {
        throw h(new ClassCastException(str));
    }
}
