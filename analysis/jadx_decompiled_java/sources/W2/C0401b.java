package W2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0401b {

    /* renamed from: a, reason: collision with root package name */
    public final String f5138a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5139b;

    /* renamed from: c, reason: collision with root package name */
    public final List f5140c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5141d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5142e;

    /* renamed from: f, reason: collision with root package name */
    public final String f5143f;

    /* renamed from: g, reason: collision with root package name */
    public final String f5144g;

    /* renamed from: h, reason: collision with root package name */
    public final T2.f f5145h;

    public C0401b(String str, String str2, List list, String str3, String str4, String str5, String str6, T2.f fVar) {
        this.f5138a = str;
        this.f5139b = str2;
        this.f5140c = list;
        this.f5141d = str3;
        this.f5142e = str4;
        this.f5143f = str5;
        this.f5144g = str6;
        this.f5145h = fVar;
    }

    public static C0401b a(Context context, M m6, String str, String str2, List list, T2.f fVar) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strG = m6.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strB = b(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new C0401b(str, str2, list, strG, packageName, strB, str3, fVar);
    }

    private static String b(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }
}
