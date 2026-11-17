package com.facebook.react.fabric.mounting.mountitems;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class DispatchCommandMountItem implements MountItem {
    private int numRetries;

    public final int getRetries() {
        return this.numRetries;
    }

    public final void incrementRetries() {
        this.numRetries++;
    }
}
