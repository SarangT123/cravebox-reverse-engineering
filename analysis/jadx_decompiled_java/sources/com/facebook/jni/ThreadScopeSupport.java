package com.facebook.jni;

import com.facebook.jni.annotations.DoNotStrip;
import z1.AbstractC2140a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@DoNotStrip
/* loaded from: classes.dex */
public class ThreadScopeSupport {
    static {
        AbstractC2140a.d("fbjni");
    }

    @DoNotStrip
    private static void runStdFunction(long j6) {
        runStdFunctionImpl(j6);
    }

    private static native void runStdFunctionImpl(long j6);
}
