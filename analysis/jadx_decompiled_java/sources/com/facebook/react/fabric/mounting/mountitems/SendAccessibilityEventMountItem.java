package com.facebook.react.fabric.mounting.mountitems;

import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.fabric.mounting.MountingManager;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class SendAccessibilityEventMountItem implements MountItem {
    private final int eventType;
    private final int reactTag;
    private final int surfaceId;

    public SendAccessibilityEventMountItem(int i6, int i7, int i8) {
        this.surfaceId = i6;
        this.reactTag = i7;
        this.eventType = i8;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(MountingManager mountingManager) {
        m.f(mountingManager, "mountingManager");
        try {
            mountingManager.sendAccessibilityEvent(this.surfaceId, this.reactTag, this.eventType);
        } catch (RetryableMountingLayerException e6) {
            ReactSoftExceptionLogger.logSoftException("SendAccessibilityEventMountItem", new ReactNoCrashSoftException(e6));
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.surfaceId;
    }

    public String toString() {
        return "SendAccessibilityEventMountItem [" + this.reactTag + "] " + this.eventType;
    }
}
