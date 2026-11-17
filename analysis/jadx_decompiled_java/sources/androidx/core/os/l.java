package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private static long f8052a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f8053b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f8054c;

    /* renamed from: d, reason: collision with root package name */
    private static Method f8055d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f8056e;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f8052a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f8053b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f8054c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f8055d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f8056e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e6) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e6);
            }
        }
    }

    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}
