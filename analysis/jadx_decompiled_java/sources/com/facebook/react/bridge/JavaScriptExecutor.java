package com.facebook.react.bridge;

import com.facebook.jni.HybridData;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class JavaScriptExecutor {
    private final HybridData mHybridData;

    protected JavaScriptExecutor(HybridData mHybridData) {
        kotlin.jvm.internal.m.f(mHybridData, "mHybridData");
        this.mHybridData = mHybridData;
    }

    public void close() {
        this.mHybridData.resetNative();
    }

    public abstract String getName();
}
