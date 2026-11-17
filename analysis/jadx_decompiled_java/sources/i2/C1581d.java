package i2;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.common.util.l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1581d {

    /* renamed from: a, reason: collision with root package name */
    protected final Context f15779a;

    public C1581d(Context context) {
        this.f15779a = context;
    }

    public int a(String str) {
        return this.f15779a.checkCallingOrSelfPermission(str);
    }

    public int b(String str, String str2) {
        return this.f15779a.getPackageManager().checkPermission(str, str2);
    }

    public ApplicationInfo c(String str, int i6) {
        return this.f15779a.getPackageManager().getApplicationInfo(str, i6);
    }

    public CharSequence d(String str) {
        Context context = this.f15779a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    public PackageInfo e(String str, int i6) {
        return this.f15779a.getPackageManager().getPackageInfo(str, i6);
    }

    public boolean f() {
        if (Binder.getCallingUid() == Process.myUid()) {
            return AbstractC1579b.a(this.f15779a);
        }
        if (!l.e()) {
            return false;
        }
        Context context = this.f15779a;
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }

    public final boolean g(int i6, String str) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) this.f15779a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i6, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
