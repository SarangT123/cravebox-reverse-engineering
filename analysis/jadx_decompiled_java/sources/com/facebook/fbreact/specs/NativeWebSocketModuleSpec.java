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
public abstract class NativeWebSocketModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "WebSocketModule";

    public NativeWebSocketModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    @InterfaceC1858a
    public abstract void addListener(String str);

    @ReactMethod
    @InterfaceC1858a
    public abstract void close(double d6, String str, double d7);

    @ReactMethod
    @InterfaceC1858a
    public abstract void connect(String str, ReadableArray readableArray, ReadableMap readableMap, double d6);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "WebSocketModule";
    }

    @ReactMethod
    @InterfaceC1858a
    public abstract void ping(double d6);

    @ReactMethod
    @InterfaceC1858a
    public abstract void removeListeners(double d6);

    @ReactMethod
    @InterfaceC1858a
    public abstract void send(String str, double d6);

    @ReactMethod
    @InterfaceC1858a
    public abstract void sendBinary(String str, double d6);
}
