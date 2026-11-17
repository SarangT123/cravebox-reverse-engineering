package c2;

import Z1.AbstractC0470l;
import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.views.text.TextAttributeProps;
import i2.C1582e;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0706A {

    /* renamed from: a, reason: collision with root package name */
    private static final m.g f9549a = new m.g();

    /* renamed from: b, reason: collision with root package name */
    private static Locale f9550b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            return C1582e.a(context).d(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String b(Context context, int i6) {
        Resources resources = context.getResources();
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? resources.getString(R.string.ok) : resources.getString(X1.b.f5426a) : resources.getString(X1.b.f5435j) : resources.getString(X1.b.f5429d);
    }

    public static String c(Context context, int i6) {
        Resources resources = context.getResources();
        String strA = a(context);
        if (i6 == 1) {
            return resources.getString(X1.b.f5430e, strA);
        }
        if (i6 == 2) {
            return com.google.android.gms.common.util.i.d(context) ? resources.getString(X1.b.f5439n) : resources.getString(X1.b.f5436k, strA);
        }
        if (i6 == 3) {
            return resources.getString(X1.b.f5427b, strA);
        }
        if (i6 == 5) {
            return g(context, "common_google_play_services_invalid_account_text", strA);
        }
        if (i6 == 7) {
            return g(context, "common_google_play_services_network_error_text", strA);
        }
        if (i6 == 9) {
            return resources.getString(X1.b.f5434i, strA);
        }
        if (i6 == 20) {
            return g(context, "common_google_play_services_restricted_profile_text", strA);
        }
        switch (i6) {
            case 16:
                return g(context, "common_google_play_services_api_unavailable_text", strA);
            case 17:
                return g(context, "common_google_play_services_sign_in_failed_text", strA);
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                return resources.getString(X1.b.f5438m, strA);
            default:
                return resources.getString(Z1.r.f6051a, strA);
        }
    }

    public static String d(Context context, int i6) {
        return (i6 == 6 || i6 == 19) ? g(context, "common_google_play_services_resolution_required_text", a(context)) : c(context, i6);
    }

    public static String e(Context context, int i6) {
        String strH = i6 == 6 ? h(context, "common_google_play_services_resolution_required_title") : f(context, i6);
        return strH == null ? context.getResources().getString(X1.b.f5433h) : strH;
    }

    public static String f(Context context, int i6) {
        Resources resources = context.getResources();
        switch (i6) {
            case 1:
                return resources.getString(X1.b.f5431f);
            case 2:
                return resources.getString(X1.b.f5437l);
            case 3:
                return resources.getString(X1.b.f5428c);
            case 4:
            case 6:
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return h(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return h(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i6);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return h(context, "common_google_play_services_sign_in_failed_title");
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    private static String g(Context context, String str, String str2) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        String strH = h(context, str);
        if (strH == null) {
            strH = resources.getString(Z1.r.f6051a);
        }
        return String.format(resources.getConfiguration().locale, strH, str2);
    }

    private static String h(Context context, String str) {
        m.g gVar = f9549a;
        synchronized (gVar) {
            try {
                Locale localeC = androidx.core.os.e.a(context.getResources().getConfiguration()).c(0);
                if (!localeC.equals(f9550b)) {
                    gVar.clear();
                    f9550b = localeC;
                }
                String str2 = (String) gVar.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources resourcesC = AbstractC0470l.c(context);
                if (resourcesC == null) {
                    return null;
                }
                int identifier = resourcesC.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                String string = resourcesC.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    gVar.put(str, string);
                    return string;
                }
                Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
