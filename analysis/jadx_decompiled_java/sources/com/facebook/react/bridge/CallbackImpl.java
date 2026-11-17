package com.facebook.react.bridge;

import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class CallbackImpl implements Callback {
    private static final Companion Companion = new Companion(null);
    private final int callbackId;
    private boolean invoked;
    private final JSInstance jsInstance;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("CallbackImpl", LegacyArchitectureLogLevel.ERROR);
    }

    public CallbackImpl(JSInstance jsInstance, int i6) {
        kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
        this.jsInstance = jsInstance;
        this.callbackId = i6;
    }

    @Override // com.facebook.react.bridge.Callback
    public void invoke(Object... args) {
        kotlin.jvm.internal.m.f(args, "args");
        if (this.invoked) {
            throw new RuntimeException("Illegal callback invocation from native module. This callback type only permits a single invocation from native code.");
        }
        this.jsInstance.invokeCallback(this.callbackId, Arguments.fromJavaArgs(args));
        this.invoked = true;
    }
}
