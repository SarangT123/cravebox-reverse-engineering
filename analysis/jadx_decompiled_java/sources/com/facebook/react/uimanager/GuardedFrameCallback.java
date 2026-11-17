package com.facebook.react.uimanager;

import android.view.Choreographer;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class GuardedFrameCallback implements Choreographer.FrameCallback {
    private final JSExceptionHandler exceptionHandler;

    protected GuardedFrameCallback(JSExceptionHandler exceptionHandler) {
        kotlin.jvm.internal.m.f(exceptionHandler, "exceptionHandler");
        this.exceptionHandler = exceptionHandler;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j6) {
        try {
            doFrameGuarded(j6);
        } catch (RuntimeException e6) {
            this.exceptionHandler.handleException(e6);
        }
    }

    protected abstract void doFrameGuarded(long j6);

    /* JADX WARN: Illegal instructions before constructor call */
    protected GuardedFrameCallback(ReactContext reactContext) {
        kotlin.jvm.internal.m.f(reactContext, "reactContext");
        JSExceptionHandler exceptionHandler = reactContext.getExceptionHandler();
        kotlin.jvm.internal.m.e(exceptionHandler, "getExceptionHandler(...)");
        this(exceptionHandler);
    }
}
