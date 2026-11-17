package com.facebook.react.reactperflogger;

import com.facebook.jni.HybridData;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class NativeModulePerfLogger {
    private final HybridData mHybridData;

    protected NativeModulePerfLogger() {
        maybeLoadOtherSoLibraries();
        this.mHybridData = initHybrid();
    }

    protected abstract HybridData initHybrid();

    protected final synchronized void maybeLoadOtherSoLibraries() {
    }

    public abstract void moduleCreateCacheHit(String str, int i6);

    public abstract void moduleCreateConstructEnd(String str, int i6);

    public abstract void moduleCreateConstructStart(String str, int i6);

    public abstract void moduleCreateEnd(String str, int i6);

    public abstract void moduleCreateFail(String str, int i6);

    public abstract void moduleCreateSetUpEnd(String str, int i6);

    public abstract void moduleCreateSetUpStart(String str, int i6);

    public abstract void moduleCreateStart(String str, int i6);

    public abstract void moduleDataCreateEnd(String str, int i6);

    public abstract void moduleDataCreateStart(String str, int i6);

    private static /* synthetic */ void getMHybridData$annotations() {
    }
}
