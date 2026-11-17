package com.google.firebase.messaging;

import Z1.AbstractC0467i;
import android.R;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.k;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.firebase.messaging.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1321d {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f13822a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.google.firebase.messaging.d$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final k.e f13823a;

        /* renamed from: b, reason: collision with root package name */
        public final String f13824b;

        /* renamed from: c, reason: collision with root package name */
        public final int f13825c;

        a(k.e eVar, String str, int i6) {
            this.f13823a = eVar;
            this.f13824b = str;
            this.f13825c = i6;
        }
    }

    private static PendingIntent a(Context context, N n6, String str, PackageManager packageManager) {
        Intent intentF = f(str, n6, packageManager);
        if (intentF == null) {
            return null;
        }
        intentF.addFlags(67108864);
        intentF.putExtras(n6.y());
        if (q(n6)) {
            intentF.putExtra("gcm.n.analytics_data", n6.x());
        }
        return PendingIntent.getActivity(context, g(), intentF, l(1073741824));
    }

    private static PendingIntent b(Context context, Context context2, N n6) {
        if (q(n6)) {
            return c(context, context2, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(n6.x()));
        }
        return null;
    }

    private static PendingIntent c(Context context, Context context2, Intent intent) {
        return PendingIntent.getBroadcast(context, g(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra("wrapped_intent", intent), l(1073741824));
    }

    public static a d(Context context, Context context2, N n6, String str, Bundle bundle) throws JSONException {
        String packageName = context2.getPackageName();
        Resources resources = context2.getResources();
        PackageManager packageManager = context2.getPackageManager();
        k.e eVar = new k.e(context2, str);
        String strN = n6.n(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strN)) {
            eVar.j(strN);
        }
        String strN2 = n6.n(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strN2)) {
            eVar.i(strN2);
            eVar.v(new k.c().h(strN2));
        }
        eVar.t(m(packageManager, resources, packageName, n6.p("gcm.n.icon"), bundle));
        Uri uriN = n(packageName, n6, resources);
        if (uriN != null) {
            eVar.u(uriN);
        }
        eVar.h(a(context, n6, packageName, packageManager));
        PendingIntent pendingIntentB = b(context, context2, n6);
        if (pendingIntentB != null) {
            eVar.l(pendingIntentB);
        }
        Integer numH = h(context2, n6.p("gcm.n.color"), bundle);
        if (numH != null) {
            eVar.g(numH.intValue());
        }
        eVar.e(!n6.a("gcm.n.sticky"));
        eVar.p(n6.a("gcm.n.local_only"));
        String strP = n6.p("gcm.n.ticker");
        if (strP != null) {
            eVar.w(strP);
        }
        Integer numM = n6.m();
        if (numM != null) {
            eVar.r(numM.intValue());
        }
        Integer numR = n6.r();
        if (numR != null) {
            eVar.y(numR.intValue());
        }
        Integer numL = n6.l();
        if (numL != null) {
            eVar.q(numL.intValue());
        }
        Long lJ = n6.j("gcm.n.event_time");
        if (lJ != null) {
            eVar.s(true);
            eVar.z(lJ.longValue());
        }
        long[] jArrQ = n6.q();
        if (jArrQ != null) {
            eVar.x(jArrQ);
        }
        int[] iArrE = n6.e();
        if (iArrE != null) {
            eVar.o(iArrE[0], iArrE[1], iArrE[2]);
        }
        eVar.k(i(n6));
        return new a(eVar, o(n6), 0);
    }

    static a e(Context context, N n6) throws PackageManager.NameNotFoundException {
        Bundle bundleJ = j(context.getPackageManager(), context.getPackageName());
        return d(context, context, n6, k(context, n6.k(), bundleJ), bundleJ);
    }

    private static Intent f(String str, N n6, PackageManager packageManager) {
        String strP = n6.p("gcm.n.click_action");
        if (!TextUtils.isEmpty(strP)) {
            Intent intent = new Intent(strP);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        Uri uriF = n6.f();
        if (uriF != null) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setPackage(str);
            intent2.setData(uriF);
            return intent2;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            Log.w("FirebaseMessaging", "No activity found to launch app");
        }
        return launchIntentForPackage;
    }

    private static int g() {
        return f13822a.incrementAndGet();
    }

    private static Integer h(Context context, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                Log.w("FirebaseMessaging", "Color is invalid: " + str + ". Notification will use default color.");
            }
        }
        int i6 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i6 == 0) {
            return null;
        }
        try {
            return Integer.valueOf(androidx.core.content.a.c(context, i6));
        } catch (Resources.NotFoundException unused2) {
            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int i(N n6) {
        boolean zA = n6.a("gcm.n.default_sound");
        ?? r02 = zA;
        if (n6.a("gcm.n.default_vibrate_timings")) {
            r02 = (zA ? 1 : 0) | 2;
        }
        return n6.a("gcm.n.default_light_settings") ? r02 | 4 : r02;
    }

    private static Bundle j(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            if (applicationInfo != null) {
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    return bundle;
                }
            }
        } catch (PackageManager.NameNotFoundException e6) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e6);
        }
        return Bundle.EMPTY;
    }

    public static String k(Context context, String str, Bundle bundle) {
        String string;
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(str)) {
                if (notificationManager.getNotificationChannel(str) != null) {
                    return str;
                }
                Log.w("FirebaseMessaging", "Notification Channel requested (" + str + ") has not been created by the app. Manifest configuration, or default, value will be used.");
            }
            String string2 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (TextUtils.isEmpty(string2)) {
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
            } else {
                if (notificationManager.getNotificationChannel(string2) != null) {
                    return string2;
                }
                Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
            }
            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                if (identifier == 0) {
                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                    string = "Misc";
                } else {
                    string = context.getString(identifier);
                }
                notificationManager.createNotificationChannel(AbstractC0467i.a("fcm_fallback_notification_channel", string, 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static int l(int i6) {
        return i6 | 67108864;
    }

    private static int m(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && p(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && p(resources, identifier2)) {
                return identifier2;
            }
            Log.w("FirebaseMessaging", "Icon resource " + str2 + " not found. Notification will use default icon.");
        }
        int i6 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i6 == 0 || !p(resources, i6)) {
            try {
                i6 = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e6) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e6);
            }
        }
        return (i6 == 0 || !p(resources, i6)) ? R.drawable.sym_def_app_icon : i6;
    }

    private static Uri n(String str, N n6, Resources resources) {
        String strO = n6.o();
        if (TextUtils.isEmpty(strO)) {
            return null;
        }
        if ("default".equals(strO) || resources.getIdentifier(strO, "raw", str) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        return Uri.parse("android.resource://" + str + "/raw/" + strO);
    }

    private static String o(N n6) {
        String strP = n6.p("gcm.n.tag");
        if (!TextUtils.isEmpty(strP)) {
            return strP;
        }
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    private static boolean p(Resources resources, int i6) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!AbstractC1320c.a(resources.getDrawable(i6, null))) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i6);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i6 + ", treating it as an invalid icon");
            return false;
        }
    }

    static boolean q(N n6) {
        return n6.a("google.c.a.e");
    }
}
