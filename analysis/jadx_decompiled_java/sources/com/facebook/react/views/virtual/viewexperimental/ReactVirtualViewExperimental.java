package com.facebook.react.views.virtual.viewexperimental;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.R;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.ReactClippingViewGroup;
import com.facebook.react.uimanager.ReactRoot;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.scroll.VirtualView;
import com.facebook.react.views.scroll.VirtualViewContainer;
import com.facebook.react.views.scroll.VirtualViewContainerState;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.virtual.VirtualViewMode;
import com.facebook.react.views.virtual.VirtualViewModeChangeEmitter;
import com.facebook.react.views.virtual.VirtualViewRenderState;
import g5.InterfaceC1490a;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactVirtualViewExperimental extends ReactViewGroup implements VirtualView, View.OnLayoutChangeListener {
    private final Rect containerRelativeRect;
    private boolean hadLayout;
    private final Rect lastClippingRect;
    private final Rect lastContainerRelativeRect;
    private VirtualViewMode mode;
    private VirtualViewModeChangeEmitter modeChangeEmitter;
    private int offsetX;
    private int offsetY;
    private VirtualViewRenderState renderState;
    private VirtualViewContainer scrollView;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VirtualViewMode.values().length];
            try {
                iArr[VirtualViewMode.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VirtualViewMode.Prerender.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VirtualViewMode.Hidden.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactVirtualViewExperimental(Context context) {
        super(context);
        m.f(context, "context");
        this.renderState = VirtualViewRenderState.Unknown;
        this.lastContainerRelativeRect = new Rect();
        this.lastClippingRect = new Rect();
        this.containerRelativeRect = new Rect();
    }

    private final void cleanupLayoutListeners() {
        traverseParentStack(false);
    }

    public static /* synthetic */ void debugLog$ReactAndroid_release$default(ReactVirtualViewExperimental reactVirtualViewExperimental, String subtag, InterfaceC1490a block, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            block = new InterfaceC1490a() { // from class: com.facebook.react.views.virtual.viewexperimental.ReactVirtualViewExperimental$debugLog$1
                @Override // g5.InterfaceC1490a
                public final String invoke() {
                    return PointerEventHelper.POINTER_TYPE_UNKNOWN;
                }
            };
        }
        m.f(subtag, "subtag");
        m.f(block, "block");
        if (ReactVirtualViewExperimentalKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("ReactVirtualViewExperimental:[" + reactVirtualViewExperimental.getVirtualViewID() + "]:" + subtag, (String) block.invoke());
        }
    }

    private final VirtualViewContainer getScrollView() {
        return traverseParentStack(true);
    }

    private final void reportRectChangeToContainer() {
        VirtualViewContainerState virtualViewContainerState;
        if (!m.b(this.lastContainerRelativeRect, getContainerRelativeRect())) {
            VirtualViewContainer virtualViewContainer = this.scrollView;
            if (virtualViewContainer != null) {
                if (virtualViewContainer != null && (virtualViewContainerState = virtualViewContainer.getVirtualViewContainerState()) != null) {
                    virtualViewContainerState.onChange(this);
                }
                this.lastContainerRelativeRect.set(getContainerRelativeRect());
                return;
            }
            return;
        }
        if (ReactVirtualViewExperimentalKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("ReactVirtualViewExperimental:[" + getVirtualViewID() + "]:reportRectChangeToContainer", "no rect change " + getContainerRelativeRect());
        }
    }

    private final VirtualViewContainer traverseParentStack(boolean z6) {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof VirtualViewContainer) {
                return (VirtualViewContainer) parent;
            }
            if (parent instanceof ReactRoot) {
                return null;
            }
            if (parent instanceof View) {
                View view = (View) parent;
                view.removeOnLayoutChangeListener(this);
                if (z6) {
                    view.addOnLayoutChangeListener(this);
                }
            }
        }
        return null;
    }

    private final void updateParentOffset() {
        VirtualViewContainer virtualViewContainer = this.scrollView;
        if (virtualViewContainer == null) {
            return;
        }
        this.offsetX = 0;
        this.offsetY = 0;
        for (ViewParent parent = getParent(); parent != null && !m.b(parent, virtualViewContainer); parent = parent.getParent()) {
            if (parent instanceof View) {
                View view = (View) parent;
                this.offsetX += view.getLeft();
                this.offsetY += view.getTop();
            }
        }
        getContainerRelativeRect().set(getLeft() + this.offsetX, getTop() + this.offsetY, getRight() + this.offsetX, getBottom() + this.offsetY);
    }

    public final void debugLog$ReactAndroid_release(String subtag, InterfaceC1490a block) {
        m.f(subtag, "subtag");
        m.f(block, "block");
        if (ReactVirtualViewExperimentalKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("ReactVirtualViewExperimental:[" + getVirtualViewID() + "]:" + subtag, (String) block.invoke());
        }
    }

    public final void doAttachedToWindow$ReactAndroid_release() {
        this.scrollView = getScrollView();
        if (this.hadLayout) {
            updateParentOffset();
            reportRectChangeToContainer();
        }
        if (ReactVirtualViewExperimentalKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("ReactVirtualViewExperimental:[" + getVirtualViewID() + "]:doAttachedToWindow", PointerEventHelper.POINTER_TYPE_UNKNOWN);
        }
    }

    @Override // com.facebook.react.views.scroll.VirtualView
    public Rect getContainerRelativeRect() {
        return this.containerRelativeRect;
    }

    public final VirtualViewMode getMode$ReactAndroid_release() {
        return this.mode;
    }

    public final VirtualViewModeChangeEmitter getModeChangeEmitter$ReactAndroid_release() {
        return this.modeChangeEmitter;
    }

    public final String getNativeId$ReactAndroid_release() {
        Object tag = getTag(R.id.view_tag_native_id);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public final VirtualViewRenderState getRenderState$ReactAndroid_release() {
        return this.renderState;
    }

    @Override // com.facebook.react.views.scroll.VirtualView
    public String getVirtualViewID() {
        String nativeId$ReactAndroid_release = getNativeId$ReactAndroid_release();
        if (nativeId$ReactAndroid_release == null) {
            nativeId$ReactAndroid_release = "unknown";
        }
        return nativeId$ReactAndroid_release + ":::" + getId();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        doAttachedToWindow$ReactAndroid_release();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        recycleView$ReactAndroid_release();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        this.hadLayout = true;
        if (z6) {
            Rect containerRelativeRect = getContainerRelativeRect();
            int i10 = this.offsetX;
            int i11 = this.offsetY;
            containerRelativeRect.set(i6 + i10, i7 + i11, i8 + i10, i9 + i11);
            if (ReactVirtualViewExperimentalKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
                AbstractC1855a.b("ReactVirtualViewExperimental:[" + getVirtualViewID() + "]:onLayout", "containerRelativeRect=" + getContainerRelativeRect());
            }
            reportRectChangeToContainer();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        if (i10 == i6 && i11 == i7) {
            return;
        }
        updateParentOffset();
        if (ReactVirtualViewExperimentalKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("ReactVirtualViewExperimental:[" + getVirtualViewID() + "]:onLayoutChange", "containerRelativeRect=" + getContainerRelativeRect());
        }
        reportRectChangeToContainer();
    }

    @Override // com.facebook.react.views.scroll.VirtualView
    public void onModeChange(VirtualViewMode newMode, Rect thresholdRect) {
        VirtualViewModeChangeEmitter virtualViewModeChangeEmitter;
        VirtualViewModeChangeEmitter virtualViewModeChangeEmitter2;
        m.f(newMode, "newMode");
        m.f(thresholdRect, "thresholdRect");
        if (this.modeChangeEmitter == null || this.scrollView == null) {
            return;
        }
        VirtualViewMode virtualViewMode = VirtualViewMode.Visible;
        if (newMode == virtualViewMode) {
            updateClippingRect(null);
        }
        VirtualViewMode virtualViewMode2 = this.mode;
        if (newMode == virtualViewMode2) {
            if (ReactVirtualViewExperimentalKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
                AbstractC1855a.b("ReactVirtualViewExperimental:[" + getVirtualViewID() + "]:onModeChange", "no change " + newMode);
                return;
            }
            return;
        }
        this.mode = newMode;
        if (ReactVirtualViewExperimentalKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("ReactVirtualViewExperimental:[" + getVirtualViewID() + "]:onModeChange", virtualViewMode2 + "->" + newMode);
        }
        if (virtualViewMode2 == virtualViewMode) {
            updateClippingRect(null);
        }
        int i6 = WhenMappings.$EnumSwitchMapping$0[newMode.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                if (virtualViewMode2 == virtualViewMode || (virtualViewModeChangeEmitter2 = this.modeChangeEmitter) == null) {
                    return;
                }
                virtualViewModeChangeEmitter2.emitModeChange(VirtualViewMode.Prerender, getContainerRelativeRect(), thresholdRect, false);
                return;
            }
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            VirtualViewModeChangeEmitter virtualViewModeChangeEmitter3 = this.modeChangeEmitter;
            if (virtualViewModeChangeEmitter3 != null) {
                virtualViewModeChangeEmitter3.emitModeChange(VirtualViewMode.Hidden, getContainerRelativeRect(), thresholdRect, false);
                return;
            }
            return;
        }
        VirtualViewRenderState virtualViewRenderState = this.renderState;
        if (virtualViewRenderState == VirtualViewRenderState.Unknown) {
            VirtualViewModeChangeEmitter virtualViewModeChangeEmitter4 = this.modeChangeEmitter;
            if (virtualViewModeChangeEmitter4 != null) {
                virtualViewModeChangeEmitter4.emitModeChange(virtualViewMode, getContainerRelativeRect(), thresholdRect, true);
                return;
            }
            return;
        }
        if ((virtualViewMode2 == VirtualViewMode.Prerender && virtualViewRenderState == VirtualViewRenderState.Rendered) || (virtualViewModeChangeEmitter = this.modeChangeEmitter) == null) {
            return;
        }
        virtualViewModeChangeEmitter.emitModeChange(virtualViewMode, getContainerRelativeRect(), thresholdRect, true);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        getContainerRelativeRect().set(getLeft() + this.offsetX, getTop() + this.offsetY, getRight() + this.offsetX, getBottom() + this.offsetY);
        if (ReactVirtualViewExperimentalKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("ReactVirtualViewExperimental:[" + getVirtualViewID() + "]:onSizeChanged", "container=" + getContainerRelativeRect());
        }
        reportRectChangeToContainer();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup
    public void recycleView$ReactAndroid_release() {
        VirtualViewContainerState virtualViewContainerState;
        cleanupLayoutListeners();
        VirtualViewContainer virtualViewContainer = this.scrollView;
        if (virtualViewContainer != null && (virtualViewContainerState = virtualViewContainer.getVirtualViewContainerState()) != null) {
            virtualViewContainerState.remove(this);
        }
        this.scrollView = null;
        this.mode = null;
        this.modeChangeEmitter = null;
        this.hadLayout = false;
        this.lastContainerRelativeRect.setEmpty();
        this.lastClippingRect.setEmpty();
        getContainerRelativeRect().setEmpty();
    }

    public final void setMode$ReactAndroid_release(VirtualViewMode virtualViewMode) {
        this.mode = virtualViewMode;
    }

    public final void setModeChangeEmitter$ReactAndroid_release(VirtualViewModeChangeEmitter virtualViewModeChangeEmitter) {
        this.modeChangeEmitter = virtualViewModeChangeEmitter;
    }

    public final void setRenderState$ReactAndroid_release(VirtualViewRenderState virtualViewRenderState) {
        m.f(virtualViewRenderState, "<set-?>");
        this.renderState = virtualViewRenderState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.views.view.ReactViewGroup, com.facebook.react.uimanager.ReactClippingViewGroup
    public void updateClippingRect(Set<Integer> set) {
        if (get_removeClippedSubviews$ReactAndroid_release()) {
            if (this.scrollView == null) {
                super.updateClippingRect(set);
                return;
            }
            Rect clippingRect$ReactAndroid_release = getClippingRect$ReactAndroid_release();
            if (clippingRect$ReactAndroid_release == null) {
                throw new IllegalStateException("Required value was null.");
            }
            VirtualViewContainer virtualViewContainer = this.scrollView;
            if (virtualViewContainer == null) {
                throw new IllegalStateException("Required value was null.");
            }
            m.d(virtualViewContainer, "null cannot be cast to non-null type com.facebook.react.uimanager.ReactClippingViewGroup");
            ReactClippingViewGroup reactClippingViewGroup = (ReactClippingViewGroup) virtualViewContainer;
            if (ReactNativeFeatureFlags.enableVirtualViewClippingWithoutScrollViewClipping()) {
                if (reactClippingViewGroup.getRemoveClippedSubviews()) {
                    reactClippingViewGroup.getClippingRect(clippingRect$ReactAndroid_release);
                } else {
                    ((View) reactClippingViewGroup).getDrawingRect(clippingRect$ReactAndroid_release);
                }
            } else {
                if (!reactClippingViewGroup.getRemoveClippedSubviews()) {
                    super.updateClippingRect(set);
                    return;
                }
                reactClippingViewGroup.getClippingRect(clippingRect$ReactAndroid_release);
            }
            clippingRect$ReactAndroid_release.intersect(getContainerRelativeRect());
            clippingRect$ReactAndroid_release.offset(-getContainerRelativeRect().left, -getContainerRelativeRect().top);
            if (m.b(this.lastClippingRect, clippingRect$ReactAndroid_release)) {
                return;
            }
            updateClippingToRect$ReactAndroid_release(clippingRect$ReactAndroid_release, set);
            this.lastClippingRect.set(clippingRect$ReactAndroid_release);
        }
    }
}
