package io.invertase.firebase.appcheck;

import I2.e;
import android.content.pm.PackageManager;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import s4.C1896b;
import s4.C1901g;
import s4.C1903i;
import s4.C1904j;
import s4.C1905k;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2119e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ReactNativeFirebaseAppCheckModule extends ReactNativeFirebaseModule {
    private static final String KEY_APPCHECK_TOKEN_REFRESH_ENABLED = "app_check_token_auto_refresh";
    private static final String LOGTAG = "RNFBAppCheck";
    private static final String TAG = "AppCheck";
    private static HashMap<String, e.a> mAppCheckListeners = new HashMap<>();
    h providerFactory;

    ReactNativeFirebaseAppCheckModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext, TAG);
        this.providerFactory = new h();
        I2.e.c().h(isAppCheckTokenRefreshEnabled());
    }

    public static /* synthetic */ void a(String str, I2.c cVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("appName", str);
        writableMapCreateMap.putString("token", cVar.b());
        writableMapCreateMap.putDouble("expireTimeMillis", cVar.a());
        C1901g.i().o(new C1896b("appCheck_token_changed", writableMapCreateMap, str));
    }

    public static /* synthetic */ I2.c b(com.google.firebase.f fVar) {
        return (I2.c) AbstractC2127m.a(I2.e.d(fVar).e());
    }

    public static /* synthetic */ I2.c c(com.google.firebase.f fVar, boolean z6) {
        return (I2.c) AbstractC2127m.a(I2.e.d(fVar).b(z6));
    }

    public static /* synthetic */ void d(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("token", ((I2.c) abstractC2124j.j()).b());
            promise.resolve(writableMapCreateMap);
        } else {
            Log.e(LOGTAG, "RNFB: Unknown error while fetching AppCheck token " + abstractC2124j.i().getMessage());
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "token-error", abstractC2124j.i().getMessage());
        }
    }

    public static /* synthetic */ void e(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("token", ((I2.c) abstractC2124j.j()).b());
            promise.resolve(writableMapCreateMap);
        } else {
            Log.e(LOGTAG, "Unknown error while fetching limited-use AppCheck token " + abstractC2124j.i().getMessage());
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "token-error", abstractC2124j.i().getMessage());
        }
    }

    static boolean isAppCheckTokenRefreshEnabled() {
        boolean zB;
        C1903i c1903iH = C1903i.h();
        C1904j c1904jD = C1904j.d();
        C1905k c1905kF = C1905k.f();
        if (c1905kF.b(KEY_APPCHECK_TOKEN_REFRESH_ENABLED)) {
            zB = c1905kF.d(KEY_APPCHECK_TOKEN_REFRESH_ENABLED, true);
            Log.d(LOGTAG, "isAppCheckCollectionEnabled via RNFBPreferences: " + zB);
        } else if (c1903iH.a(KEY_APPCHECK_TOKEN_REFRESH_ENABLED)) {
            zB = c1903iH.d(KEY_APPCHECK_TOKEN_REFRESH_ENABLED, true);
            Log.d(LOGTAG, "isAppCheckCollectionEnabled via RNFBJSON: " + zB);
        } else {
            zB = c1904jD.b(KEY_APPCHECK_TOKEN_REFRESH_ENABLED, true);
            Log.d(LOGTAG, "isAppCheckCollectionEnabled via RNFBMeta: " + zB);
        }
        Log.d(LOGTAG, "isAppCheckTokenRefreshEnabled final value: " + zB);
        return zB;
    }

    private boolean isAppDebuggable() {
        PackageManager packageManager = getContext().getPackageManager();
        boolean z6 = false;
        if (packageManager != null && (packageManager.getApplicationInfo(getContext().getPackageName(), 0).flags & 2) != 0) {
            z6 = true;
        }
        Log.d(LOGTAG, "debuggable status? " + z6);
        return z6;
    }

    @ReactMethod
    public void activate(String str, String str2, boolean z6, Promise promise) {
        try {
            I2.e.d(com.google.firebase.f.p(str)).h(z6);
            if (isAppDebuggable()) {
                Log.d(LOGTAG, "app is debuggable, configuring AppCheck for testing mode");
                Log.d(LOGTAG, "no debug app check token found in BuildConfig. Check Log for dynamic test token to configure in console.");
                this.providerFactory.b(str, "debug", null);
            } else {
                this.providerFactory.b(str, "safetyNet", null);
            }
            I2.e.d(com.google.firebase.f.p(str)).f(this.providerFactory);
            promise.resolve(null);
        } catch (Exception e6) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "unknown", "internal-error", e6.getMessage());
        }
    }

    @ReactMethod
    public void addAppCheckListener(final String str) {
        Log.d(TAG, "addAppCheckListener " + str);
        I2.e eVarD = I2.e.d(com.google.firebase.f.p(str));
        if (mAppCheckListeners.get(str) == null) {
            e.a aVar = new e.a() { // from class: io.invertase.firebase.appcheck.a
                @Override // I2.e.a
                public final void a(I2.c cVar) {
                    ReactNativeFirebaseAppCheckModule.a(str, cVar);
                }
            };
            eVarD.a(aVar);
            mAppCheckListeners.put(str, aVar);
        }
    }

    @ReactMethod
    public void configureProvider(String str, String str2, String str3, Promise promise) {
        StringBuilder sb = new StringBuilder();
        sb.append("configureProvider - appName/providerName/debugToken: ");
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        sb.append(str3 != null ? "/(not shown)" : "/null");
        Log.d(LOGTAG, sb.toString());
        try {
            this.providerFactory.b(str, str2, str3);
            I2.e.d(com.google.firebase.f.p(str)).f(this.providerFactory);
            promise.resolve(null);
        } catch (Exception e6) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "unknown", "internal-error", e6.getMessage());
        }
    }

    @ReactMethod
    public void getLimitedUseToken(String str, final Promise promise) {
        Log.d(LOGTAG, "getLimitedUseToken appName: " + str);
        final com.google.firebase.f fVarP = com.google.firebase.f.p(str);
        AbstractC2127m.c(getExecutor(), new Callable() { // from class: io.invertase.firebase.appcheck.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseAppCheckModule.b(fVarP);
            }
        }).b(getExecutor(), new InterfaceC2119e() { // from class: io.invertase.firebase.appcheck.e
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseAppCheckModule.e(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void getToken(String str, final boolean z6, final Promise promise) {
        Log.d(LOGTAG, "getToken appName/forceRefresh: " + str + "/" + z6);
        final com.google.firebase.f fVarP = com.google.firebase.f.p(str);
        AbstractC2127m.c(getExecutor(), new Callable() { // from class: io.invertase.firebase.appcheck.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseAppCheckModule.c(fVarP, z6);
            }
        }).b(getExecutor(), new InterfaceC2119e() { // from class: io.invertase.firebase.appcheck.c
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseAppCheckModule.d(promise, abstractC2124j);
            }
        });
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        super.invalidate();
        Log.d(TAG, "instance-destroyed");
        Iterator<Map.Entry<String, e.a>> it = mAppCheckListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, e.a> next = it.next();
            I2.e.d(com.google.firebase.f.p(next.getKey())).g(next.getValue());
            it.remove();
        }
    }

    @ReactMethod
    public void removeAppCheckListener(String str) {
        Log.d(TAG, "removeAppCheckListener " + str);
        I2.e eVarD = I2.e.d(com.google.firebase.f.p(str));
        e.a aVar = mAppCheckListeners.get(str);
        if (aVar != null) {
            eVarD.g(aVar);
            mAppCheckListeners.remove(str);
        }
    }

    @ReactMethod
    public void setTokenAutoRefreshEnabled(String str, boolean z6) {
        I2.e.d(com.google.firebase.f.p(str)).h(z6);
    }
}
