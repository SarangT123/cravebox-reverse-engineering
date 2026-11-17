package f4;

import android.util.Log;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import d4.C1384C;
import i4.AbstractC1587b;
import i4.C1586a;
import i4.C1588c;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f15405a = Pattern.compile("\\$\\d+$");

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f15406b = new ThreadLocal();

    /* renamed from: c, reason: collision with root package name */
    private static final C1384C.b f15407c;

    /* renamed from: d, reason: collision with root package name */
    private static C1586a f15408d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements C1384C.b {
        a() {
        }

        @Override // d4.C1384C.b
        public void a(int i6, String str, String str2) {
            Log.println(i6, str, str2);
        }
    }

    static {
        a aVar = new a();
        f15407c = aVar;
        f15408d = new C1586a(ViewDefaults.NUMBER_OF_LINES, ViewDefaults.NUMBER_OF_LINES, ViewDefaults.NUMBER_OF_LINES, false, true, aVar);
    }

    private static String a() {
        ThreadLocal threadLocal = f15406b;
        String str = (String) threadLocal.get();
        if (str != null) {
            threadLocal.remove();
            return str;
        }
        List listAsList = Arrays.asList(p.class.getName(), AbstractC1587b.class.getName(), C1588c.class.getName());
        Throwable th = new Throwable();
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i6 = 0;
        while (i6 < stackTrace.length && listAsList.contains(stackTrace[i6].getClassName())) {
            i6++;
        }
        if (stackTrace.length <= i6) {
            throw new IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?", th);
        }
        String className = stackTrace[i6].getClassName();
        Matcher matcher = f15405a.matcher(className);
        if (matcher.find()) {
            className = matcher.replaceAll(PointerEventHelper.POINTER_TYPE_UNKNOWN);
        }
        String strReplace = className.replace("Impl", PointerEventHelper.POINTER_TYPE_UNKNOWN).replace("RxBle", PointerEventHelper.POINTER_TYPE_UNKNOWN);
        int iIndexOf = strReplace.indexOf(36);
        return "RxBle#" + (iIndexOf <= 0 ? strReplace.substring(strReplace.lastIndexOf(46) + 1) : strReplace.substring(strReplace.lastIndexOf(46) + 1, iIndexOf));
    }

    public static void b(String str, Object... objArr) {
        o(3, null, str, objArr);
    }

    public static void c(Throwable th, String str, Object... objArr) {
        o(3, th, str, objArr);
    }

    public static void d(String str, Object... objArr) {
        o(6, null, str, objArr);
    }

    public static void e(Throwable th, String str, Object... objArr) {
        o(6, th, str, objArr);
    }

    private static String f(String str, Object... objArr) {
        return objArr.length == 0 ? str : String.format(str, objArr);
    }

    public static int g() {
        return f15408d.f15783b;
    }

    public static boolean h() {
        return f15408d.f15785d;
    }

    public static boolean i() {
        return f15408d.f15786e;
    }

    public static int j() {
        return f15408d.f15784c;
    }

    public static void k(String str, Object... objArr) {
        o(4, null, str, objArr);
    }

    public static boolean l(int i6) {
        return f15408d.f15782a <= i6;
    }

    private static void m(int i6, String str, String str2) {
        if (str2.length() < 4000) {
            f15408d.f15787f.a(i6, str, str2);
            return;
        }
        for (String str3 : str2.split(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE)) {
            f15408d.f15787f.a(i6, str, str3);
        }
    }

    public static void n(int i6) {
        p(new C1384C.a().b(Integer.valueOf(i6)).a());
    }

    private static void o(int i6, Throwable th, String str, Object... objArr) {
        if (i6 < f15408d.f15782a) {
            return;
        }
        String strF = f(str, objArr);
        if (strF == null || strF.length() == 0) {
            if (th == null) {
                return;
            } else {
                strF = Log.getStackTraceString(th);
            }
        } else if (th != null) {
            strF = strF + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Log.getStackTraceString(th);
        }
        m(i6, a(), strF);
    }

    public static void p(C1384C c1384c) {
        C1586a c1586a = f15408d;
        C1586a c1586aA = c1586a.a(c1384c);
        b("Received new options (%s) and merged with old setup: %s. New setup: %s", c1384c, c1586a, c1586aA);
        f15408d = c1586aA;
    }

    public static void q(String str, Object... objArr) {
        o(2, null, str, objArr);
    }

    public static void r(String str, Object... objArr) {
        o(5, null, str, objArr);
    }

    public static void s(Throwable th, String str, Object... objArr) {
        o(5, th, str, objArr);
    }
}
