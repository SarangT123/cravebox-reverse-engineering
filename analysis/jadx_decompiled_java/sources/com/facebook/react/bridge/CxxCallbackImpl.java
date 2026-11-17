package com.facebook.react.bridge;

import com.facebook.jni.HybridClassBase;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class CxxCallbackImpl extends HybridClassBase implements Callback {
    @InterfaceC1858a
    private CxxCallbackImpl() {
    }

    private final native void nativeInvoke(NativeArray nativeArray);

    @Override // com.facebook.react.bridge.Callback
    public void invoke(Object... args) {
        kotlin.jvm.internal.m.f(args, "args");
        nativeInvoke(Arguments.fromJavaArgs(args));
    }
}
