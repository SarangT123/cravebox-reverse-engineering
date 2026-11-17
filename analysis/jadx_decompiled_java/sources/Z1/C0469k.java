package Z1;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.react.devsupport.StackTraceHelper;
import i2.C1582e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0469k {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6040a = AbstractC0471m.f6043a;

    /* renamed from: b, reason: collision with root package name */
    private static final C0469k f6041b = new C0469k();

    C0469k() {
    }

    public static C0469k f() {
        return f6041b;
    }

    public int a(Context context) {
        return AbstractC0471m.a(context);
    }

    public Intent b(Context context, int i6, String str) {
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && com.google.android.gms.common.util.i.d(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f6040a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(C1582e.a(context).e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter(StackTraceHelper.ID_KEY, "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    public PendingIntent c(Context context, int i6, int i7) {
        return d(context, i6, i7, null);
    }

    public PendingIntent d(Context context, int i6, int i7, String str) {
        Intent intentB = b(context, i6, str);
        if (intentB == null) {
            return null;
        }
        return androidx.core.app.q.b(context, i7, intentB, 134217728, false);
    }

    public String e(int i6) {
        return AbstractC0471m.b(i6);
    }

    public int g(Context context) {
        return h(context, f6040a);
    }

    public int h(Context context, int i6) {
        int iE = AbstractC0471m.e(context, i6);
        if (AbstractC0471m.f(context, iE)) {
            return 18;
        }
        return iE;
    }

    public boolean i(Context context, String str) {
        return AbstractC0471m.j(context, str);
    }

    public boolean j(int i6) {
        return AbstractC0471m.h(i6);
    }
}
