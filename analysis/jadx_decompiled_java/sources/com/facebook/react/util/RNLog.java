package com.facebook.react.util;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.ViewProps;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class RNLog {
    public static final int ADVICE = 4;
    public static final int ERROR = 6;
    public static final RNLog INSTANCE = new RNLog();
    public static final int LOG = 2;
    public static final int MINIMUM_LEVEL_FOR_UI = 5;
    public static final int TRACE = 3;
    public static final int WARN = 5;

    private RNLog() {
    }

    public static final void a(String message) {
        m.f(message, "message");
        AbstractC1855a.I("ReactNative", "(ADVICE)" + message);
    }

    public static final void e(ReactContext reactContext, String message) {
        m.f(message, "message");
        INSTANCE.logInternal(reactContext, message, 6);
        AbstractC1855a.m("ReactNative", message);
    }

    public static final void l(String message) {
        m.f(message, "message");
        AbstractC1855a.s("ReactNative", message);
    }

    private final String levelToString(int i6) {
        return (i6 == 2 || i6 == 3) ? "log" : (i6 == 4 || i6 == 5) ? "warn" : i6 != 6 ? ViewProps.NONE : "error";
    }

    private final void logInternal(ReactContext reactContext, String str, int i6) {
        if (i6 < 5 || reactContext == null || !reactContext.hasActiveReactInstance() || str == null) {
            return;
        }
        ((RCTLog) reactContext.getJSModule(RCTLog.class)).logIfNoNativeHook(levelToString(i6), str);
    }

    public static final void t(String message) {
        m.f(message, "message");
        AbstractC1855a.s("ReactNative", message);
    }

    public static final void w(ReactContext reactContext, String message) {
        m.f(message, "message");
        INSTANCE.logInternal(reactContext, message, 5);
        AbstractC1855a.I("ReactNative", message);
    }

    public static final void e(String message) {
        m.f(message, "message");
        AbstractC1855a.m("ReactNative", message);
    }
}
