package com.facebook.react.bridge;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DefaultJSExceptionHandler implements JSExceptionHandler {
    @Override // com.facebook.react.bridge.JSExceptionHandler
    public void handleException(Exception e6) {
        kotlin.jvm.internal.m.f(e6, "e");
        if (!(e6 instanceof RuntimeException)) {
            throw new RuntimeException(e6);
        }
    }
}
