package com.facebook.react.fabric.mounting.mountitems;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.MountingManager;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class SynchronousMountItem implements MountItem {
    private final ReadableMap props;
    private final int reactTag;

    public SynchronousMountItem(int i6, ReadableMap props) {
        m.f(props, "props");
        this.reactTag = i6;
        this.props = props;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(MountingManager mountingManager) {
        m.f(mountingManager, "mountingManager");
        try {
            mountingManager.storeSynchronousMountPropsOverride(this.reactTag, this.props);
            mountingManager.updatePropsSynchronously(this.reactTag, this.props);
        } catch (Exception unused) {
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return -1;
    }

    public String toString() {
        String string = FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT ? this.props.toHashMap().toString() : "<hidden>";
        m.c(string);
        return "SYNC UPDATE PROPS [" + this.reactTag + "]: " + string;
    }
}
