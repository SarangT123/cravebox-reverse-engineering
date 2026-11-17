package io.invertase.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import s4.AbstractC1902h;
import s4.C1903i;
import s4.C1904j;
import s4.C1905k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ReactNativeFirebaseCrashlyticsInitProvider extends AbstractC1902h {
    static boolean a() {
        boolean zB;
        C1903i c1903iH = C1903i.h();
        C1904j c1904jD = C1904j.d();
        C1905k c1905kF = C1905k.f();
        if (c1905kF.b("crashlytics_auto_collection_enabled")) {
            zB = c1905kF.d("crashlytics_auto_collection_enabled", true);
            Log.d("RNFBCrashlyticsInit", "isCrashlyticsCollectionEnabled via RNFBPreferences: " + zB);
        } else if (c1903iH.a("crashlytics_auto_collection_enabled")) {
            zB = c1903iH.d("crashlytics_auto_collection_enabled", true);
            Log.d("RNFBCrashlyticsInit", "isCrashlyticsCollectionEnabled via RNFBJSON: " + zB);
        } else {
            zB = c1904jD.b("crashlytics_auto_collection_enabled", true);
            Log.d("RNFBCrashlyticsInit", "isCrashlyticsCollectionEnabled via RNFBMeta: " + zB);
        }
        Log.d("RNFBCrashlyticsInit", "isCrashlyticsCollectionEnabled final value: " + zB);
        return zB;
    }

    static boolean b() {
        boolean zB;
        C1903i c1903iH = C1903i.h();
        C1904j c1904jD = C1904j.d();
        C1905k c1905kF = C1905k.f();
        if (c1905kF.b("crashlytics_javascript_exception_handler_chaining_enabled")) {
            zB = c1905kF.d("crashlytics_javascript_exception_handler_chaining_enabled", true);
            Log.d("RNFBCrashlyticsInit", "isCrashlyticsJavascriptExceptionHandlerChainingEnabled via RNFBPreferences: " + zB);
        } else if (c1903iH.a("crashlytics_javascript_exception_handler_chaining_enabled")) {
            zB = c1903iH.d("crashlytics_javascript_exception_handler_chaining_enabled", true);
            Log.d("RNFBCrashlyticsInit", "isCrashlyticsJavascriptExceptionHandlerChainingEnabled via RNFBJSON: " + zB);
        } else {
            zB = c1904jD.b("crashlytics_javascript_exception_handler_chaining_enabled", true);
            Log.d("RNFBCrashlyticsInit", "isCrashlyticsJavascriptExceptionHandlerChainingEnabled via RNFBMeta: " + zB);
        }
        Log.d("RNFBCrashlyticsInit", "isCrashlyticsJavascriptExceptionHandlerChainingEnabled final value: " + zB);
        return zB;
    }

    static boolean c() {
        boolean zB;
        C1903i c1903iH = C1903i.h();
        C1904j c1904jD = C1904j.d();
        C1905k c1905kF = C1905k.f();
        if (c1905kF.b("crashlytics_is_error_generation_on_js_crash_enabled")) {
            zB = c1905kF.d("crashlytics_is_error_generation_on_js_crash_enabled", true);
            Log.d("RNFBCrashlyticsInit", "isErrorGenerationOnJSCrashEnabled via RNFBPreferences: " + zB);
        } else if (c1903iH.a("crashlytics_is_error_generation_on_js_crash_enabled")) {
            zB = c1903iH.d("crashlytics_is_error_generation_on_js_crash_enabled", true);
            Log.d("RNFBCrashlyticsInit", "isErrorGenerationOnJSCrashEnabled via RNFBJSON: " + zB);
        } else {
            zB = c1904jD.b("crashlytics_is_error_generation_on_js_crash_enabled", true);
            Log.d("RNFBCrashlyticsInit", "isErrorGenerationOnJSCrashEnabled via RNFBMeta: " + zB);
        }
        Log.d("RNFBCrashlyticsInit", "isErrorGenerationOnJSCrashEnabled final value: " + zB);
        return zB;
    }

    @Override // s4.AbstractC1902h, android.content.ContentProvider
    public boolean onCreate() {
        super.onCreate();
        try {
            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(a());
            Log.i("RNFBCrashlyticsInit", "initialization successful");
            return true;
        } catch (Exception e6) {
            Log.e("RNFBCrashlyticsInit", "initialization failed", e6);
            return false;
        }
    }
}
