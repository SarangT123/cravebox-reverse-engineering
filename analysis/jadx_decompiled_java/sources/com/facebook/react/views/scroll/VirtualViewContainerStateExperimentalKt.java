package com.facebook.react.views.scroll;

import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.events.PointerEventHelper;
import g5.InterfaceC1490a;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class VirtualViewContainerStateExperimentalKt {
    private static final String DEBUG_TAG = "VirtualViewContainerStateExperimental";

    private static final void debugLog(String str, InterfaceC1490a interfaceC1490a) {
        if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerStateExperimental:" + str, (String) interfaceC1490a.invoke());
        }
    }

    static /* synthetic */ void debugLog$default(String str, InterfaceC1490a interfaceC1490a, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            interfaceC1490a = new InterfaceC1490a() { // from class: com.facebook.react.views.scroll.VirtualViewContainerStateExperimentalKt.debugLog.1
                @Override // g5.InterfaceC1490a
                public final String invoke() {
                    return PointerEventHelper.POINTER_TYPE_UNKNOWN;
                }
            };
        }
        if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerStateExperimental:" + str, (String) interfaceC1490a.invoke());
        }
    }
}
