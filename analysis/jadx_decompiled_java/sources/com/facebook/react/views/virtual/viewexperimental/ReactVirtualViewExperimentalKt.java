package com.facebook.react.views.virtual.viewexperimental;

import com.facebook.react.common.build.ReactBuildConfig;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactVirtualViewExperimentalKt {
    private static final String DEBUG_TAG = "ReactVirtualViewExperimental";
    private static final boolean IS_DEBUG_BUILD;

    static {
        IS_DEBUG_BUILD = ReactBuildConfig.DEBUG || ReactBuildConfig.IS_INTERNAL_BUILD || ReactBuildConfig.ENABLE_PERFETTO;
    }
}
