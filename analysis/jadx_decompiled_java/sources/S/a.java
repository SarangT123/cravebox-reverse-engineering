package S;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static long f4345a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f4346b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f4347c;

    /* renamed from: d, reason: collision with root package name */
    private static Method f4348d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f4349e;

    public static void a(String str, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            c.a(str, i6);
        } else {
            b(str, i6);
        }
    }

    private static void b(String str, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (f4347c == null) {
                f4347c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f4347c.invoke(null, Long.valueOf(f4345a), str, Integer.valueOf(i6));
        } catch (Exception e6) {
            g("asyncTraceBegin", e6);
        }
    }

    public static void c(String str) {
        b.a(str);
    }

    public static void d(String str, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            c.b(str, i6);
        } else {
            e(str, i6);
        }
    }

    private static void e(String str, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (f4348d == null) {
                f4348d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f4348d.invoke(null, Long.valueOf(f4345a), str, Integer.valueOf(i6));
        } catch (Exception e6) {
            g("asyncTraceEnd", e6);
        }
    }

    public static void f() {
        b.b();
    }

    private static void g(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static boolean h() {
        return Build.VERSION.SDK_INT >= 29 ? c.c() : i();
    }

    private static boolean i() {
        try {
            if (f4346b == null) {
                f4345a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f4346b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f4346b.invoke(null, Long.valueOf(f4345a))).booleanValue();
        } catch (Exception e6) {
            g("isTagEnabled", e6);
            return false;
        }
    }

    public static void j(String str, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            c.d(str, i6);
        } else {
            k(str, i6);
        }
    }

    private static void k(String str, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (f4349e == null) {
                f4349e = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            f4349e.invoke(null, Long.valueOf(f4345a), str, Integer.valueOf(i6));
        } catch (Exception e6) {
            g("traceCounter", e6);
        }
    }
}
