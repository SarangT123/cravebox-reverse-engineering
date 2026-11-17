package com.facebook.react.fabric.mounting.mountitems;

import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class PrefetchResourcesMountItem implements MountItem {
    private final String componentName;
    private final ReadableMapBuffer params;
    private final int surfaceId;

    public PrefetchResourcesMountItem(int i6, String componentName, ReadableMapBuffer params) {
        m.f(componentName, "componentName");
        m.f(params, "params");
        this.surfaceId = i6;
        this.componentName = componentName;
        this.params = params;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(MountingManager mountingManager) {
        m.f(mountingManager, "mountingManager");
        SurfaceMountingManager surfaceManager = mountingManager.getSurfaceManager(this.surfaceId);
        if (surfaceManager != null) {
            surfaceManager.experimental_prefetchResources(this.surfaceId, this.componentName, this.params);
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.surfaceId;
    }

    public String toString() {
        return "PrefetchResourcesMountItem";
    }
}
