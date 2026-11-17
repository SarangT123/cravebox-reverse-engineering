package com.facebook.react.bridge;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class GuardedRunnable implements Runnable {
    private final JSExceptionHandler exceptionHandler;

    public GuardedRunnable(JSExceptionHandler exceptionHandler) {
        kotlin.jvm.internal.m.f(exceptionHandler, "exceptionHandler");
        this.exceptionHandler = exceptionHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            runGuarded();
        } catch (RuntimeException e6) {
            this.exceptionHandler.handleException(e6);
        }
    }

    public abstract void runGuarded();

    /* JADX WARN: Illegal instructions before constructor call */
    public GuardedRunnable(ReactContext reactContext) {
        kotlin.jvm.internal.m.f(reactContext, "reactContext");
        JSExceptionHandler exceptionHandler = reactContext.getExceptionHandler();
        kotlin.jvm.internal.m.e(exceptionHandler, "getExceptionHandler(...)");
        this(exceptionHandler);
    }
}
