package S5;

import H5.z;
import T4.E;
import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    private static final Map f4437b;

    /* renamed from: c, reason: collision with root package name */
    public static final e f4438c = new e();

    /* renamed from: a, reason: collision with root package name */
    private static final CopyOnWriteArraySet f4436a = new CopyOnWriteArraySet();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r22 = z.class.getPackage();
        String name = r22 != null ? r22.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = z.class.getName();
        kotlin.jvm.internal.m.e(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = P5.d.class.getName();
        kotlin.jvm.internal.m.e(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = L5.e.class.getName();
        kotlin.jvm.internal.m.e(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f4437b = E.r(linkedHashMap);
    }

    private e() {
    }

    private final void c(String str, String str2) throws SecurityException {
        Logger logger = Logger.getLogger(str);
        if (f4436a.add(logger)) {
            kotlin.jvm.internal.m.e(logger, "logger");
            logger.setUseParentHandlers(false);
            logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
            logger.addHandler(f.f4439a);
        }
    }

    private final String d(String str) {
        String str2 = (String) f4437b.get(str);
        return str2 != null ? str2 : AbstractC1715h.N0(str, 23);
    }

    public final void a(String loggerName, int i6, String message, Throwable th) {
        int iMin;
        kotlin.jvm.internal.m.f(loggerName, "loggerName");
        kotlin.jvm.internal.m.f(message, "message");
        String strD = d(loggerName);
        if (Log.isLoggable(strD, i6)) {
            if (th != null) {
                message = message + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Log.getStackTraceString(th);
            }
            String str = message;
            int length = str.length();
            int i7 = 0;
            while (i7 < length) {
                int iW = AbstractC1715h.W(str, '\n', i7, false, 4, null);
                if (iW == -1) {
                    iW = length;
                }
                while (true) {
                    iMin = Math.min(iW, i7 + 4000);
                    String strSubstring = str.substring(i7, iMin);
                    kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i6, strD, strSubstring);
                    if (iMin >= iW) {
                        break;
                    } else {
                        i7 = iMin;
                    }
                }
                i7 = iMin + 1;
            }
        }
    }

    public final void b() {
        for (Map.Entry entry : f4437b.entrySet()) {
            c((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
