package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class NativeAccessibilityInfoSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "AccessibilityInfo";

    public NativeAccessibilityInfoSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    @InterfaceC1858a
    public abstract void announceForAccessibility(String str);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AccessibilityInfo";
    }

    @ReactMethod
    @InterfaceC1858a
    public abstract void isReduceMotionEnabled(Callback callback);

    @ReactMethod
    @InterfaceC1858a
    public abstract void isTouchExplorationEnabled(Callback callback);

    @ReactMethod
    @InterfaceC1858a
    public abstract void setAccessibilityFocus(double d6);

    @ReactMethod
    @InterfaceC1858a
    public void isAccessibilityServiceEnabled(Callback callback) {
    }

    @ReactMethod
    @InterfaceC1858a
    public void isGrayscaleEnabled(Callback callback) {
    }

    @ReactMethod
    @InterfaceC1858a
    public void isHighTextContrastEnabled(Callback callback) {
    }

    @ReactMethod
    @InterfaceC1858a
    public void isInvertColorsEnabled(Callback callback) {
    }

    @ReactMethod
    @InterfaceC1858a
    public void getRecommendedTimeoutMillis(double d6, Callback callback) {
    }
}
