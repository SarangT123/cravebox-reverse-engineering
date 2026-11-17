package E3;

import F3.c;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Map;
import k3.InterfaceC1625a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public static final L f671a = new L();

    /* renamed from: b, reason: collision with root package name */
    private static final InterfaceC1625a f672b;

    static {
        InterfaceC1625a interfaceC1625aI = new m3.d().j(C0292c.f778a).k(true).i();
        kotlin.jvm.internal.m.e(interfaceC1625aI, "build(...)");
        f672b = interfaceC1625aI;
    }

    private L() {
    }

    private final EnumC0293d d(F3.c cVar) {
        return cVar == null ? EnumC0293d.f816o : cVar.a() ? EnumC0293d.f817p : EnumC0293d.f818q;
    }

    public final K a(com.google.firebase.f firebaseApp, J sessionDetails, H3.j sessionsSettings, Map subscribers, String firebaseInstallationId, String firebaseAuthenticationToken) {
        kotlin.jvm.internal.m.f(firebaseApp, "firebaseApp");
        kotlin.jvm.internal.m.f(sessionDetails, "sessionDetails");
        kotlin.jvm.internal.m.f(sessionsSettings, "sessionsSettings");
        kotlin.jvm.internal.m.f(subscribers, "subscribers");
        kotlin.jvm.internal.m.f(firebaseInstallationId, "firebaseInstallationId");
        kotlin.jvm.internal.m.f(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        return new K(EnumC0299j.f832o, new S(sessionDetails.b(), sessionDetails.a(), sessionDetails.c(), sessionDetails.d(), new C0294e(d((F3.c) subscribers.get(c.a.f1184n)), d((F3.c) subscribers.get(c.a.f1183m)), sessionsSettings.a()), firebaseInstallationId, firebaseAuthenticationToken), b(firebaseApp));
    }

    public final C0291b b(com.google.firebase.f firebaseApp) throws PackageManager.NameNotFoundException {
        kotlin.jvm.internal.m.f(firebaseApp, "firebaseApp");
        Context contextM = firebaseApp.m();
        kotlin.jvm.internal.m.e(contextM, "getApplicationContext(...)");
        String packageName = contextM.getPackageName();
        PackageInfo packageInfo = contextM.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        String strC = firebaseApp.r().c();
        kotlin.jvm.internal.m.e(strC, "getApplicationId(...)");
        String MODEL = Build.MODEL;
        kotlin.jvm.internal.m.e(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        kotlin.jvm.internal.m.e(RELEASE, "RELEASE");
        EnumC0311w enumC0311w = EnumC0311w.f860q;
        kotlin.jvm.internal.m.c(packageName);
        String str = packageInfo.versionName;
        String str2 = str == null ? strValueOf : str;
        String MANUFACTURER = Build.MANUFACTURER;
        kotlin.jvm.internal.m.e(MANUFACTURER, "MANUFACTURER");
        F f6 = F.f655a;
        Context contextM2 = firebaseApp.m();
        kotlin.jvm.internal.m.e(contextM2, "getApplicationContext(...)");
        E eB = f6.b(contextM2);
        Context contextM3 = firebaseApp.m();
        kotlin.jvm.internal.m.e(contextM3, "getApplicationContext(...)");
        return new C0291b(strC, MODEL, "3.0.4", RELEASE, enumC0311w, new C0290a(packageName, str2, strValueOf, MANUFACTURER, eB, f6.a(contextM3)));
    }

    public final InterfaceC1625a c() {
        return f672b;
    }
}
