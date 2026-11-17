package com.facebook.react.views.scroll;

import android.graphics.Rect;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.events.PointerEventHelper;
import g5.InterfaceC1490a;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class VirtualViewContainerKt {
    private static final String DEBUG_TAG = "VirtualViewContainerState";
    private static final boolean IS_DEBUG_BUILD;

    static {
        IS_DEBUG_BUILD = ReactBuildConfig.DEBUG || ReactBuildConfig.IS_INTERNAL_BUILD || ReactBuildConfig.ENABLE_PERFETTO;
    }

    private static final void debugLog(String str, InterfaceC1490a interfaceC1490a) {
        if (getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerState:" + str, (String) interfaceC1490a.invoke());
        }
    }

    static /* synthetic */ void debugLog$default(String str, InterfaceC1490a interfaceC1490a, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            interfaceC1490a = new InterfaceC1490a() { // from class: com.facebook.react.views.scroll.VirtualViewContainerKt.debugLog.1
                @Override // g5.InterfaceC1490a
                public final String invoke() {
                    return PointerEventHelper.POINTER_TYPE_UNKNOWN;
                }
            };
        }
        if (getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerState:" + str, (String) interfaceC1490a.invoke());
        }
    }

    public static final boolean getIS_DEBUG_BUILD() {
        return IS_DEBUG_BUILD;
    }

    public static final boolean rectsOverlap(Rect rect1, Rect rect2) {
        m.f(rect1, "rect1");
        m.f(rect2, "rect2");
        return rect1.top < rect2.bottom && rect2.top < rect1.bottom && rect1.left < rect2.right && rect2.left < rect1.right;
    }
}
