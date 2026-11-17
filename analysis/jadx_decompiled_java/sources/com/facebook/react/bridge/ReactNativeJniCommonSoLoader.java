package com.facebook.react.bridge;

import com.facebook.soloader.SoLoader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactNativeJniCommonSoLoader {
    public static final ReactNativeJniCommonSoLoader INSTANCE = new ReactNativeJniCommonSoLoader();
    private static volatile boolean initialized;

    private ReactNativeJniCommonSoLoader() {
    }

    public static final boolean isInitialized() {
        return initialized;
    }

    public static final synchronized void staticInit() {
        if (initialized) {
            return;
        }
        ReactMarker.logMarker(ReactMarkerConstants.LOAD_REACT_NATIVE_SO_FILE_START);
        SoLoader.t("reactnativejni_common");
        ReactMarker.logMarker(ReactMarkerConstants.LOAD_REACT_NATIVE_SO_FILE_END);
        initialized = true;
    }
}
