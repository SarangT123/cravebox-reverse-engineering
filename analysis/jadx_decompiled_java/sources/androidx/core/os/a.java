package androidx.core.os;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f8036a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final int f8037b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f8038c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f8039d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f8040e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.os.a$a, reason: collision with other inner class name */
    private static final class C0157a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0157a f8041a = new C0157a();

        private C0157a() {
        }

        public final int a(int i6) {
            return SdkExtensions.getExtensionVersion(i6);
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        f8037b = i6 >= 30 ? C0157a.f8041a.a(30) : 0;
        f8038c = i6 >= 30 ? C0157a.f8041a.a(31) : 0;
        f8039d = i6 >= 30 ? C0157a.f8041a.a(33) : 0;
        f8040e = i6 >= 30 ? C0157a.f8041a.a(1000000) : 0;
    }

    private a() {
    }

    public static final boolean a(String codename, String buildCodename) {
        kotlin.jvm.internal.m.f(codename, "codename");
        kotlin.jvm.internal.m.f(buildCodename, "buildCodename");
        if (kotlin.jvm.internal.m.b("REL", buildCodename)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        kotlin.jvm.internal.m.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = codename.toUpperCase(locale);
        kotlin.jvm.internal.m.e(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    public static final boolean b() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33) {
            return true;
        }
        if (i6 < 32) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        kotlin.jvm.internal.m.e(CODENAME, "CODENAME");
        return a("Tiramisu", CODENAME);
    }
}
