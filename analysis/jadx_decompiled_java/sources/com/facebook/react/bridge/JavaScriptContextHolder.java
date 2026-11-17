package com.facebook.react.bridge;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class JavaScriptContextHolder {
    private long context;

    public JavaScriptContextHolder(long j6) {
        this.context = j6;
    }

    public final synchronized void clear() {
        this.context = 0L;
    }

    public final long get() {
        return this.context;
    }
}
