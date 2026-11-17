package com.facebook.fbreact.specs;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class NativeDevSettingsSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "DevSettings";

    public NativeDevSettingsSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    @InterfaceC1858a
    public abstract void addListener(String str);

    @ReactMethod
    @InterfaceC1858a
    public abstract void addMenuItem(String str);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "DevSettings";
    }

    @ReactMethod
    @InterfaceC1858a
    public abstract void reload();

    @ReactMethod
    @InterfaceC1858a
    public abstract void removeListeners(double d6);

    @ReactMethod
    @InterfaceC1858a
    public abstract void setHotLoadingEnabled(boolean z6);

    @ReactMethod
    @InterfaceC1858a
    public abstract void setIsShakeToShowDevMenuEnabled(boolean z6);

    @ReactMethod
    @InterfaceC1858a
    public abstract void setProfilingEnabled(boolean z6);

    @ReactMethod
    @InterfaceC1858a
    public abstract void toggleElementInspector();

    @ReactMethod
    @InterfaceC1858a
    public void onFastRefresh() {
    }

    @ReactMethod
    @InterfaceC1858a
    public void openDebugger() {
    }

    @ReactMethod
    @InterfaceC1858a
    public void reloadWithReason(String str) {
    }
}
