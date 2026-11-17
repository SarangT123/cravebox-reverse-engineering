package com.facebook.react.fabric.mounting.mountitems;

import S4.o;
import T4.E;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import java.util.Map;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class FabricNameComponentMapping {
    public static final FabricNameComponentMapping INSTANCE = new FabricNameComponentMapping();
    private static final Map<String, String> componentNames = E.j(o.a("View", "RCTView"), o.a("Image", ReactImageManager.REACT_CLASS), o.a("ScrollView", ReactScrollViewManager.REACT_CLASS), o.a("Slider", "RCTSlider"), o.a("ModalHostView", ReactModalHostManager.REACT_CLASS), o.a("Paragraph", "RCTText"), o.a("Text", "RCTText"), o.a("RawText", "RCTRawText"), o.a("ActivityIndicatorView", ReactProgressBarViewManager.REACT_CLASS), o.a("ShimmeringView", "RKShimmeringView"), o.a("TemplateView", "RCTTemplateView"), o.a("AxialGradientView", "RCTAxialGradientView"), o.a("Video", "RCTVideo"), o.a("Map", "RCTMap"), o.a("WebView", "RCTWebView"), o.a("Keyframes", "RCTKeyframes"), o.a("ImpressionTrackingView", "RCTImpressionTrackingView"));

    private FabricNameComponentMapping() {
    }

    public static final String getFabricComponentName(String componentName) {
        m.f(componentName, "componentName");
        String str = componentNames.get(componentName);
        return str == null ? componentName : str;
    }
}
