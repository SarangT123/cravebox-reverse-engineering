package com.facebook.react.internal.turbomodule.core;

import com.facebook.react.reactperflogger.NativeModulePerfLogger;
import com.facebook.soloader.SoLoader;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class TurboModulePerfLogger {
    public static final TurboModulePerfLogger INSTANCE = new TurboModulePerfLogger();
    private static NativeModulePerfLogger nativeModulePerfLogger;

    static {
        SoLoader.t("turbomodulejsijni");
    }

    private TurboModulePerfLogger() {
    }

    @InterfaceC1858a
    private final native void jniEnableCppLogging(NativeModulePerfLogger nativeModulePerfLogger2);

    public static final void moduleCreateCacheHit(String str, int i6) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            nativeModulePerfLogger2.moduleCreateCacheHit(str, i6);
        }
    }

    public static final void moduleCreateConstructEnd(String str, int i6) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            nativeModulePerfLogger2.moduleCreateConstructEnd(str, i6);
        }
    }

    public static final void moduleCreateConstructStart(String str, int i6) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            nativeModulePerfLogger2.moduleCreateConstructStart(str, i6);
        }
    }

    public static final void moduleCreateEnd(String str, int i6) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            nativeModulePerfLogger2.moduleCreateEnd(str, i6);
        }
    }

    public static final void moduleCreateFail(String str, int i6) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            nativeModulePerfLogger2.moduleCreateFail(str, i6);
        }
    }

    public static final void moduleCreateSetUpEnd(String str, int i6) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            nativeModulePerfLogger2.moduleCreateSetUpEnd(str, i6);
        }
    }

    public static final void moduleCreateSetUpStart(String str, int i6) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            nativeModulePerfLogger2.moduleCreateSetUpStart(str, i6);
        }
    }

    public static final void moduleCreateStart(String str, int i6) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            nativeModulePerfLogger2.moduleCreateStart(str, i6);
        }
    }

    public final void enableLogging(NativeModulePerfLogger nativeModulePerfLogger2) {
        if (nativeModulePerfLogger2 != null) {
            nativeModulePerfLogger = nativeModulePerfLogger2;
            jniEnableCppLogging(nativeModulePerfLogger2);
        }
    }
}
