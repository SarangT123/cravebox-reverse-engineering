package com.facebook.react.devsupport;

import com.facebook.soloader.SoLoader;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class InspectorFlags {
    public static final InspectorFlags INSTANCE = new InspectorFlags();

    static {
        SoLoader.t("react_devsupportjni");
    }

    private InspectorFlags() {
    }

    @InterfaceC1858a
    public static final native boolean getFuseboxEnabled();

    @InterfaceC1858a
    public static final native boolean getIsProfilingBuild();
}
