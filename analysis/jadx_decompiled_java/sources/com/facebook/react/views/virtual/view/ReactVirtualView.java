package com.facebook.react.views.virtual.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.R;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.ReactClippingViewGroup;
import com.facebook.react.uimanager.ReactRoot;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.scroll.ReactHorizontalScrollView;
import com.facebook.react.views.scroll.ReactScrollView;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.facebook.react.views.scroll.ScrollEventType;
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
public final class ReactVirtualView extends ReactViewGroup implements ReactScrollViewHelper.ScrollListener, ReactScrollViewHelper.LayoutChangeListener, View.OnLayoutChangeListener {
    private final boolean debugLogEnabled;
    private final double hysteresisRatio;
    private final Rect lastClippingRect;
    private final Rect lastRect;
    private VirtualViewMode mode;
    private VirtualViewModeChangeEmitter modeChangeEmitter;
    private boolean offsetChanged;
    private int offsetX;
    private int offsetY;
    private final ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener;
    private View parentScrollView;
    private double prerenderRatio;
    private VirtualViewRenderState renderState;
    private final Rect targetRect;
    private final Rect thresholdRect;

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
    public ReactVirtualView(Context context) {
        super(context);
        m.f(context, "context");
        this.renderState = VirtualViewRenderState.Unknown;
        this.prerenderRatio = ReactNativeFeatureFlags.virtualViewPrerenderRatio();
        this.debugLogEnabled = ReactNativeFeatureFlags.enableVirtualViewDebugFeatures();
        this.hysteresisRatio = ReactNativeFeatureFlags.virtualViewHysteresisRatio();
        this.onWindowFocusChangeListener = ReactNativeFeatureFlags.enableVirtualViewWindowFocusDetection() ? new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.facebook.react.views.virtual.view.a
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z6) {
                this.f11024a.dispatchOnModeChangeIfNeeded(false);
            }
        } : null;
        this.lastRect = new Rect();
        this.targetRect = new Rect();
        this.thresholdRect = new Rect();
        this.lastClippingRect = new Rect();
    }

    private final void cleanupLayoutListeners() {
        traverseParentStack(false);
    }

    public static /* synthetic */ void debugLog$ReactAndroid_release$default(ReactVirtualView reactVirtualView, String subtag, InterfaceC1490a block, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            block = new InterfaceC1490a() { // from class: com.facebook.react.views.virtual.view.ReactVirtualView$debugLog$1
                @Override // g5.InterfaceC1490a
                public final String invoke() {
                    return PointerEventHelper.POINTER_TYPE_UNKNOWN;
                }
            };
        }
        m.f(subtag, "subtag");
        m.f(block, "block");
        if (reactVirtualView.getDebugLogEnabled$ReactAndroid_release()) {
            if (ReactVirtualViewKt.IS_DEBUG_BUILD) {
                AbstractC1855a.b("ReactVirtualView:" + subtag, block.invoke() + " [" + reactVirtualView.getId() + "][" + reactVirtualView.getNativeId$ReactAndroid_release() + "]");
                return;
            }
            AbstractC1855a.I("ReactVirtualView:" + subtag, block.invoke() + " [" + reactVirtualView.getId() + "][" + reactVirtualView.getNativeId$ReactAndroid_release() + "]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchOnModeChangeIfNeeded(boolean r19) {
        /*
            Method dump skipped, instructions count: 937
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.virtual.view.ReactVirtualView.dispatchOnModeChangeIfNeeded(boolean):void");
    }

    private final void emitAsyncModeChange(VirtualViewMode virtualViewMode) {
        VirtualViewModeChangeEmitter virtualViewModeChangeEmitter = this.modeChangeEmitter;
        if (virtualViewModeChangeEmitter != null) {
            virtualViewModeChangeEmitter.emitModeChange(virtualViewMode, this.targetRect, this.thresholdRect, false);
        }
    }

    private final void emitSyncModeChange(VirtualViewMode virtualViewMode) {
        VirtualViewModeChangeEmitter virtualViewModeChangeEmitter = this.modeChangeEmitter;
        if (virtualViewModeChangeEmitter != null) {
            virtualViewModeChangeEmitter.emitModeChange(virtualViewMode, this.targetRect, this.thresholdRect, true);
        }
    }

    private final ViewGroup getParentScrollView() {
        return traverseParentStack(true);
    }

    private final void maybeEmitModeChanges(VirtualViewMode virtualViewMode, VirtualViewMode virtualViewMode2) {
        if (getDebugLogEnabled$ReactAndroid_release()) {
            if (ReactVirtualViewKt.IS_DEBUG_BUILD) {
                int id = getId();
                String nativeId$ReactAndroid_release = getNativeId$ReactAndroid_release();
                AbstractC1855a.b("ReactVirtualView:Mode change", ((Object) (virtualViewMode + "->" + virtualViewMode2)) + " [" + id + "][" + nativeId$ReactAndroid_release + "]");
            } else {
                int id2 = getId();
                String nativeId$ReactAndroid_release2 = getNativeId$ReactAndroid_release();
                AbstractC1855a.I("ReactVirtualView:Mode change", ((Object) (virtualViewMode + "->" + virtualViewMode2)) + " [" + id2 + "][" + nativeId$ReactAndroid_release2 + "]");
            }
        }
        C1.a.c(0L, "VirtualView::mode change " + virtualViewMode + " -> " + virtualViewMode2 + ", nativeID=" + getNativeId$ReactAndroid_release());
        int i6 = WhenMappings.$EnumSwitchMapping$0[virtualViewMode2.ordinal()];
        if (i6 == 1) {
            VirtualViewRenderState virtualViewRenderState = this.renderState;
            if (virtualViewRenderState == VirtualViewRenderState.Unknown || virtualViewMode != VirtualViewMode.Prerender || virtualViewRenderState != VirtualViewRenderState.Rendered) {
                emitSyncModeChange(VirtualViewMode.Visible);
            }
        } else if (i6 != 2) {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            emitAsyncModeChange(VirtualViewMode.Hidden);
        } else if (virtualViewMode != VirtualViewMode.Visible) {
            emitAsyncModeChange(VirtualViewMode.Prerender);
        }
        C1.a.i(0L);
    }

    private final boolean rectsOverlap(Rect rect, Rect rect2) {
        return rect.top < rect2.bottom && rect2.top < rect.bottom && rect.left < rect2.right && rect2.left < rect.right;
    }

    private final ViewGroup traverseParentStack(boolean z6) {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ReactScrollView) {
                return (ViewGroup) parent;
            }
            if (parent instanceof ReactHorizontalScrollView) {
                return (ViewGroup) parent;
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
        View view = this.parentScrollView;
        if (view == null) {
            return;
        }
        this.offsetX = 0;
        this.offsetY = 0;
        this.offsetChanged = false;
        for (ViewParent parent = getParent(); parent != null && !m.b(parent, view); parent = parent.getParent()) {
            if (parent instanceof View) {
                View view2 = (View) parent;
                this.offsetX += view2.getLeft();
                this.offsetY += view2.getTop();
            }
        }
    }

    public final void debugLog$ReactAndroid_release(String subtag, InterfaceC1490a block) {
        m.f(subtag, "subtag");
        m.f(block, "block");
        if (getDebugLogEnabled$ReactAndroid_release()) {
            if (ReactVirtualViewKt.IS_DEBUG_BUILD) {
                AbstractC1855a.b("ReactVirtualView:" + subtag, block.invoke() + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
                return;
            }
            AbstractC1855a.I("ReactVirtualView:" + subtag, block.invoke() + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
        }
    }

    public final void doAttachedToWindow$ReactAndroid_release() {
        ViewGroup parentScrollView = getParentScrollView();
        if (parentScrollView != null) {
            this.offsetChanged = true;
            ReactScrollViewHelper.addScrollListener(this);
            ReactScrollViewHelper.addLayoutChangeListener(this);
        } else {
            parentScrollView = null;
        }
        this.parentScrollView = parentScrollView;
        if (getDebugLogEnabled$ReactAndroid_release()) {
            if (ReactVirtualViewKt.IS_DEBUG_BUILD) {
                AbstractC1855a.b("ReactVirtualView:onAttachedToWindow", ((Object) PointerEventHelper.POINTER_TYPE_UNKNOWN) + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
            } else {
                AbstractC1855a.I("ReactVirtualView:onAttachedToWindow", ((Object) PointerEventHelper.POINTER_TYPE_UNKNOWN) + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
            }
        }
        if (this.onWindowFocusChangeListener != null) {
            getViewTreeObserver().addOnWindowFocusChangeListener(this.onWindowFocusChangeListener);
        }
        dispatchOnModeChangeIfNeeded(false);
    }

    public final boolean getDebugLogEnabled$ReactAndroid_release() {
        return this.debugLogEnabled;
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

    public final double getPrerenderRatio$ReactAndroid_release() {
        return this.prerenderRatio;
    }

    public final VirtualViewRenderState getRenderState$ReactAndroid_release() {
        return this.renderState;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        doAttachedToWindow$ReactAndroid_release();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ReactScrollViewHelper.removeScrollListener(this);
        ReactScrollViewHelper.removeLayoutChangeListener(this);
        if (this.onWindowFocusChangeListener != null) {
            getViewTreeObserver().removeOnWindowFocusChangeListener(this.onWindowFocusChangeListener);
        }
        cleanupLayoutListeners();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        if (z6) {
            this.offsetChanged = true;
            dispatchOnModeChangeIfNeeded(false);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.offsetChanged = (!this.offsetChanged && i10 == i6 && i11 == i7) ? false : true;
        dispatchOnModeChangeIfNeeded(true);
    }

    @Override // com.facebook.react.views.scroll.ReactScrollViewHelper.ScrollListener
    public void onScroll(ViewGroup viewGroup, ScrollEventType scrollEventType, float f6, float f7) {
        if (m.b(viewGroup, this.parentScrollView)) {
            dispatchOnModeChangeIfNeeded(false);
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        dispatchOnModeChangeIfNeeded(true);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup
    public void recycleView$ReactAndroid_release() {
        ReactScrollViewHelper.removeScrollListener(this);
        ReactScrollViewHelper.removeLayoutChangeListener(this);
        cleanupLayoutListeners();
        this.mode = null;
        this.modeChangeEmitter = null;
        this.lastRect.setEmpty();
        this.parentScrollView = null;
        this.offsetX = 0;
        this.offsetY = 0;
        this.offsetChanged = false;
        this.lastClippingRect.setEmpty();
    }

    public final void setMode$ReactAndroid_release(VirtualViewMode virtualViewMode) {
        this.mode = virtualViewMode;
    }

    public final void setModeChangeEmitter$ReactAndroid_release(VirtualViewModeChangeEmitter virtualViewModeChangeEmitter) {
        this.modeChangeEmitter = virtualViewModeChangeEmitter;
    }

    public final void setPrerenderRatio$ReactAndroid_release(double d6) {
        this.prerenderRatio = d6;
    }

    public final void setRenderState$ReactAndroid_release(VirtualViewRenderState virtualViewRenderState) {
        m.f(virtualViewRenderState, "<set-?>");
        this.renderState = virtualViewRenderState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.views.view.ReactViewGroup, com.facebook.react.uimanager.ReactClippingViewGroup
    public void updateClippingRect(Set<Integer> set) {
        if (get_removeClippedSubviews$ReactAndroid_release()) {
            if (this.parentScrollView == null) {
                super.updateClippingRect(set);
                return;
            }
            Rect clippingRect$ReactAndroid_release = getClippingRect$ReactAndroid_release();
            if (clippingRect$ReactAndroid_release == null) {
                throw new IllegalStateException("Required value was null.");
            }
            KeyEvent.Callback callback = this.parentScrollView;
            if (callback == null) {
                throw new IllegalStateException("Required value was null.");
            }
            m.d(callback, "null cannot be cast to non-null type com.facebook.react.uimanager.ReactClippingViewGroup");
            ReactClippingViewGroup reactClippingViewGroup = (ReactClippingViewGroup) callback;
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
            clippingRect$ReactAndroid_release.intersect(this.targetRect);
            Rect rect = this.targetRect;
            clippingRect$ReactAndroid_release.offset(-rect.left, -rect.top);
            if (m.b(this.lastClippingRect, clippingRect$ReactAndroid_release)) {
                return;
            }
            updateClippingToRect$ReactAndroid_release(clippingRect$ReactAndroid_release, set);
            this.lastClippingRect.set(clippingRect$ReactAndroid_release);
        }
    }

    @Override // com.facebook.react.views.scroll.ReactScrollViewHelper.LayoutChangeListener
    public void onLayoutChange(ViewGroup scrollView) {
        m.f(scrollView, "scrollView");
        if (m.b(scrollView, this.parentScrollView)) {
            this.offsetChanged = true;
            dispatchOnModeChangeIfNeeded(false);
        }
    }

    @Override // com.facebook.react.views.scroll.ReactScrollViewHelper.ScrollListener
    public void onLayout(ViewGroup viewGroup) {
        if (m.b(viewGroup, this.parentScrollView)) {
            dispatchOnModeChangeIfNeeded(false);
        }
    }
}
