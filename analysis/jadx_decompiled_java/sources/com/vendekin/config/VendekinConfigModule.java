package com.vendekin.config;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.uimanager.events.PointerEventHelper;
import kotlin.jvm.internal.m;
import q4.AbstractC1852a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class VendekinConfigModule extends ReactContextBaseJavaModule {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VendekinConfigModule(ReactApplicationContext reactContext) {
        super(reactContext);
        m.f(reactContext, "reactContext");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "VendekinConfig";
    }

    @ReactMethod
    public final void getWebAppUrl(Promise promise) {
        m.f(promise, "promise");
        try {
            promise.resolve(getReactApplicationContext().getString(AbstractC1852a.f17009b));
        } catch (Exception unused) {
            promise.resolve(PointerEventHelper.POINTER_TYPE_UNKNOWN);
        }
    }
}
