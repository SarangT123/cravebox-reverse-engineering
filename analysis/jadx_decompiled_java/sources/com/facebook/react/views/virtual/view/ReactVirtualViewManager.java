package com.facebook.react.views.virtual.view;

import android.view.View;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.viewmanagers.VirtualViewManagerDelegate;
import com.facebook.react.viewmanagers.VirtualViewManagerInterface;
import com.facebook.react.views.view.ReactClippingViewManager;
import com.facebook.react.views.virtual.VirtualViewMode;
import com.facebook.react.views.virtual.VirtualViewRenderState;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = ReactVirtualViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ReactVirtualViewManager extends ReactClippingViewManager<ReactVirtualView> implements VirtualViewManagerInterface<ReactVirtualView> {
    public static final Companion Companion = new Companion(null);
    public static final String REACT_CLASS = "VirtualView";
    private final VirtualViewManagerDelegate<ReactVirtualView, ReactVirtualViewManager> _delegate = new VirtualViewManagerDelegate<>(this);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<ReactVirtualView> getDelegate() {
        return this._delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.viewmanagers.VirtualViewManagerInterface
    public /* bridge */ /* synthetic */ void setRemoveClippedSubviews(View view, boolean z6) {
        setRemoveClippedSubviews((ReactVirtualViewManager) view, z6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(ThemedReactContext reactContext, ReactVirtualView view) {
        m.f(reactContext, "reactContext");
        m.f(view, "view");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, view.getId());
        if (eventDispatcherForReactTag == null) {
            return;
        }
        view.setModeChangeEmitter$ReactAndroid_release(new VirtualViewEventEmitter(view.getId(), UIManagerHelper.getSurfaceId(reactContext), eventDispatcherForReactTag));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public ReactVirtualView createViewInstance(ThemedReactContext reactContext) {
        m.f(reactContext, "reactContext");
        return new ReactVirtualView(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public ReactVirtualView prepareToRecycleView(ThemedReactContext reactContext, ReactVirtualView view) {
        m.f(reactContext, "reactContext");
        m.f(view, "view");
        view.recycleView$ReactAndroid_release();
        return (ReactVirtualView) super.prepareToRecycleView(reactContext, (ThemedReactContext) view);
    }

    @Override // com.facebook.react.viewmanagers.VirtualViewManagerInterface
    @ReactProp(name = "initialHidden")
    public void setInitialHidden(ReactVirtualView view, boolean z6) {
        m.f(view, "view");
        if (view.getMode$ReactAndroid_release() == null) {
            view.setMode$ReactAndroid_release(z6 ? VirtualViewMode.Hidden : VirtualViewMode.Visible);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setNativeId(ReactVirtualView view, String str) {
        m.f(view, "view");
        super.setNativeId((ReactVirtualViewManager) view, str);
        if (view.getDebugLogEnabled$ReactAndroid_release()) {
            if (ReactVirtualViewKt.IS_DEBUG_BUILD) {
                String strValueOf = String.valueOf(view.getId());
                AbstractC1855a.b("ReactVirtualView:setNativeId", ((Object) strValueOf) + " [" + view.getId() + "][" + view.getNativeId$ReactAndroid_release() + "]");
                return;
            }
            String strValueOf2 = String.valueOf(view.getId());
            AbstractC1855a.I("ReactVirtualView:setNativeId", ((Object) strValueOf2) + " [" + view.getId() + "][" + view.getNativeId$ReactAndroid_release() + "]");
        }
    }

    @Override // com.facebook.react.viewmanagers.VirtualViewManagerInterface
    @ReactProp(name = "renderState")
    public void setRenderState(ReactVirtualView view, int i6) {
        m.f(view, "view");
        if (ReactNativeFeatureFlags.enableVirtualViewRenderState()) {
            view.setRenderState$ReactAndroid_release(i6 != 1 ? i6 != 2 ? VirtualViewRenderState.Unknown : VirtualViewRenderState.None : VirtualViewRenderState.Rendered);
        }
    }
}
