package com.facebook.react.views.scroll;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class VirtualViewContainerState {
    public static final Companion Companion = new Companion(null);
    private final Rect emptyRect;
    private final double hysteresisRatio;
    private final Rect hysteresisRect;
    private final ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener;
    private final double prerenderRatio;
    private final Rect prerenderRect;
    private final ViewGroup scrollView;
    private final Rect visibleRect;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VirtualViewContainerState create(ViewGroup scrollView) {
            m.f(scrollView, "scrollView");
            return ReactNativeFeatureFlags.enableVirtualViewContainerStateExperimental() ? new VirtualViewContainerStateExperimental(scrollView) : new VirtualViewContainerStateClassic(scrollView);
        }

        private Companion() {
        }
    }

    public VirtualViewContainerState(ViewGroup scrollView) {
        m.f(scrollView, "scrollView");
        this.prerenderRatio = ReactNativeFeatureFlags.virtualViewPrerenderRatio();
        this.hysteresisRatio = ReactNativeFeatureFlags.virtualViewHysteresisRatio();
        this.emptyRect = new Rect();
        this.visibleRect = new Rect();
        this.prerenderRect = new Rect();
        this.hysteresisRect = new Rect();
        ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = ReactNativeFeatureFlags.enableVirtualViewWindowFocusDetection() ? new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.facebook.react.views.scroll.b
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z6) {
                VirtualViewContainerState.onWindowFocusChangeListener$lambda$0(this.f11006a, z6);
            }
        } : null;
        this.onWindowFocusChangeListener = onWindowFocusChangeListener;
        this.scrollView = scrollView;
        if (onWindowFocusChangeListener != null) {
            scrollView.getViewTreeObserver().addOnWindowFocusChangeListener(onWindowFocusChangeListener);
        }
    }

    public static final VirtualViewContainerState create(ViewGroup viewGroup) {
        return Companion.create(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onWindowFocusChangeListener$lambda$0(VirtualViewContainerState virtualViewContainerState, boolean z6) {
        if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerState:onWindowFocusChanged", PointerEventHelper.POINTER_TYPE_UNKNOWN);
        }
        updateModes$default(virtualViewContainerState, null, 1, null);
    }

    public static /* synthetic */ void updateModes$default(VirtualViewContainerState virtualViewContainerState, VirtualView virtualView, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateModes");
        }
        if ((i6 & 1) != 0) {
            virtualView = null;
        }
        virtualViewContainerState.updateModes(virtualView);
    }

    public final void cleanup() {
        if (this.onWindowFocusChangeListener != null) {
            this.scrollView.getViewTreeObserver().removeOnWindowFocusChangeListener(this.onWindowFocusChangeListener);
        }
    }

    protected final Rect getEmptyRect() {
        return this.emptyRect;
    }

    protected final double getHysteresisRatio() {
        return this.hysteresisRatio;
    }

    protected final Rect getHysteresisRect() {
        return this.hysteresisRect;
    }

    protected final ViewTreeObserver.OnWindowFocusChangeListener getOnWindowFocusChangeListener() {
        return this.onWindowFocusChangeListener;
    }

    protected final double getPrerenderRatio() {
        return this.prerenderRatio;
    }

    protected final Rect getPrerenderRect() {
        return this.prerenderRect;
    }

    protected final ViewGroup getScrollView() {
        return this.scrollView;
    }

    protected abstract Collection<VirtualView> getVirtualViews();

    protected final Rect getVisibleRect() {
        return this.visibleRect;
    }

    public void onChange(VirtualView virtualView) {
        m.f(virtualView, "virtualView");
        if (getVirtualViews().add(virtualView)) {
            if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
                AbstractC1855a.b("VirtualViewContainerState:add", "virtualViewID=" + virtualView.getVirtualViewID());
            }
        } else if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerState:update", "virtualViewID=" + virtualView.getVirtualViewID());
        }
        updateModes(virtualView);
    }

    public void remove(VirtualView virtualView) {
        m.f(virtualView, "virtualView");
        getVirtualViews().remove(virtualView);
        if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerState:remove", "virtualViewID=" + virtualView.getVirtualViewID());
        }
    }

    protected abstract void updateModes(VirtualView virtualView);

    protected final void updateRects() {
        this.scrollView.getDrawingRect(this.visibleRect);
        if (this.visibleRect.isEmpty()) {
            if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
                AbstractC1855a.b("VirtualViewContainerState:updateRects", "scrollView visibleRect is empty");
            }
            this.prerenderRect.set(this.visibleRect);
            this.hysteresisRect.set(this.prerenderRect);
            return;
        }
        this.prerenderRect.set(this.visibleRect);
        this.prerenderRect.inset((int) ((-r0.width()) * this.prerenderRatio), (int) ((-this.prerenderRect.height()) * this.prerenderRatio));
        this.hysteresisRect.set(this.prerenderRect);
        this.hysteresisRect.inset((int) ((-this.visibleRect.width()) * this.hysteresisRatio), (int) ((-this.visibleRect.height()) * this.hysteresisRatio));
        if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerState:updateRects", "visibleRect " + this.visibleRect + " prerenderRect " + this.prerenderRect + " hysteresisRect " + this.hysteresisRect);
        }
    }

    public final void updateState() {
        if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerState:updateState", PointerEventHelper.POINTER_TYPE_UNKNOWN);
        }
        updateModes$default(this, null, 1, null);
    }
}
