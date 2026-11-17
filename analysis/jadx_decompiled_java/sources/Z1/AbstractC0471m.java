package Z1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import c2.AbstractC0733p;
import i2.C1582e;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0471m {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6043a = 12451000;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f6045c = false;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f6046d = false;

    /* renamed from: b, reason: collision with root package name */
    static final AtomicBoolean f6044b = new AtomicBoolean();

    /* renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f6047e = new AtomicBoolean();

    public static int a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    public static String b(int i6) {
        return C0460b.o(i6);
    }

    public static Resources c(Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static boolean d(Context context) {
        try {
            if (!f6046d) {
                try {
                    PackageInfo packageInfoE = C1582e.a(context).e("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                    C0475q.a(context);
                    if (packageInfoE == null || C0475q.d(packageInfoE, false) || !C0475q.d(packageInfoE, true)) {
                        f6045c = false;
                    } else {
                        f6045c = true;
                    }
                    f6046d = true;
                } catch (PackageManager.NameNotFoundException e6) {
                    Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e6);
                    f6046d = true;
                }
            }
            return f6045c || !com.google.android.gms.common.util.i.b();
        } catch (Throwable th) {
            f6046d = true;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int e(android.content.Context r11, int r12) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.AbstractC0471m.e(android.content.Context, int):int");
    }

    public static boolean f(Context context, int i6) {
        if (i6 == 18) {
            return true;
        }
        if (i6 == 1) {
            return j(context, "com.google.android.gms");
        }
        return false;
    }

    public static boolean g(Context context) {
        Object systemService = context.getSystemService("user");
        AbstractC0733p.l(systemService);
        Bundle applicationRestrictions = ((UserManager) systemService).getApplicationRestrictions(context.getPackageName());
        return applicationRestrictions != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }

    public static boolean h(int i6) {
        return i6 == 1 || i6 == 2 || i6 == 3 || i6 == 9;
    }

    public static boolean i(Context context, int i6, String str) {
        return com.google.android.gms.common.util.q.b(context, i6, str);
    }

    static boolean j(Context context, String str) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        boolean zEquals = str.equals("com.google.android.gms");
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            applicationInfo = context.getPackageManager().getApplicationInfo(str, 8192);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
        return zEquals ? applicationInfo.enabled : applicationInfo.enabled && !g(context);
    }
}
