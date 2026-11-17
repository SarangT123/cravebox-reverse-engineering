package com.facebook.fbreact.specs;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class NativeExceptionsManagerSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "ExceptionsManager";

    public NativeExceptionsManagerSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ExceptionsManager";
    }

    @ReactMethod
    @InterfaceC1858a
    public abstract void reportFatalException(String str, ReadableArray readableArray, double d6);

    @ReactMethod
    @InterfaceC1858a
    public abstract void reportSoftException(String str, ReadableArray readableArray, double d6);

    @ReactMethod
    @InterfaceC1858a
    public void dismissRedbox() {
    }

    @ReactMethod
    @InterfaceC1858a
    public void reportException(ReadableMap readableMap) {
    }
}
