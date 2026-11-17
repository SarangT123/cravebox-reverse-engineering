package io.invertase.firebase.app;

import android.util.Log;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.devsupport.StackTraceHelper;
import com.google.firebase.f;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import s4.AbstractC1895a;
import s4.C1896b;
import s4.C1901g;
import s4.C1903i;
import s4.C1904j;
import s4.C1905k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ReactNativeFirebaseAppModule extends ReactNativeFirebaseModule {
    private static final String TAG = "App";
    public static Map<String, String> authDomains = new HashMap();

    ReactNativeFirebaseAppModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext, TAG);
    }

    public static void configureAuthDomain(String str, String str2) {
        if (str2 == null) {
            authDomains.remove(str);
            return;
        }
        Log.d(TAG, str + " custom authDomain " + str2);
        authDomains.put(str, str2);
    }

    @ReactMethod
    public void deleteApp(String str, Promise promise) {
        f fVarP = f.p(str);
        if (fVarP != null) {
            fVarP.j();
        }
        promise.resolve(null);
    }

    @ReactMethod
    public void eventsAddListener(String str) {
        C1901g.i().e(str);
    }

    @ReactMethod
    public void eventsGetListeners(Promise promise) {
        promise.resolve(C1901g.i().h());
    }

    @ReactMethod
    public void eventsNotifyReady(Boolean bool) {
        C1901g.i().m(bool);
    }

    @ReactMethod
    public void eventsPing(String str, ReadableMap readableMap, Promise promise) {
        C1901g.i().o(new C1896b(str, AbstractC1895a.d(readableMap)));
        promise.resolve(AbstractC1895a.d(readableMap));
    }

    @ReactMethod
    public void eventsRemoveListener(String str, Boolean bool) {
        C1901g.i().n(str, bool);
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = f.n(getReactApplicationContext()).iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC1895a.a((f) it.next()));
        }
        map.put("NATIVE_FIREBASE_APPS", arrayList);
        map.put("FIREBASE_RAW_JSON", C1903i.h().g());
        return map;
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        C1901g.i().f(getContext());
    }

    @ReactMethod
    public void initializeApp(ReadableMap readableMap, ReadableMap readableMap2, Promise promise) {
        f fVarC = AbstractC1895a.c(readableMap, readableMap2, getContext());
        configureAuthDomain(readableMap2.getString(StackTraceHelper.NAME_KEY), readableMap.getString("authDomain"));
        promise.resolve(AbstractC1895a.b(fVarC));
    }

    @ReactMethod
    public void jsonGetAll(Promise promise) {
        promise.resolve(C1903i.h().b());
    }

    @ReactMethod
    public void metaGetAll(Promise promise) {
        promise.resolve(C1904j.d().a());
    }

    @ReactMethod
    public void preferencesClearAll(Promise promise) {
        C1905k.f().a();
        promise.resolve(null);
    }

    @ReactMethod
    public void preferencesGetAll(Promise promise) {
        promise.resolve(C1905k.f().c());
    }

    @ReactMethod
    public void preferencesSetBool(String str, boolean z6, Promise promise) {
        C1905k.f().g(str, z6);
        promise.resolve(null);
    }

    @ReactMethod
    public void preferencesSetString(String str, String str2, Promise promise) {
        C1905k.f().h(str, str2);
        promise.resolve(null);
    }

    @ReactMethod
    public void setAutomaticDataCollectionEnabled(String str, Boolean bool) {
        f.p(str).D(bool);
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
