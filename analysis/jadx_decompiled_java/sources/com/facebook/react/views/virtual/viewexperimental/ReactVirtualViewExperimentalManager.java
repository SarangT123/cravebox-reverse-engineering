package com.facebook.react.views.virtual.viewexperimental;

import android.view.View;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.viewmanagers.VirtualViewExperimentalManagerDelegate;
import com.facebook.react.viewmanagers.VirtualViewExperimentalManagerInterface;
import com.facebook.react.views.view.ReactClippingViewManager;
import com.facebook.react.views.virtual.VirtualViewMode;
import com.facebook.react.views.virtual.VirtualViewRenderState;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = ReactVirtualViewExperimentalManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ReactVirtualViewExperimentalManager extends ReactClippingViewManager<ReactVirtualViewExperimental> implements VirtualViewExperimentalManagerInterface<ReactVirtualViewExperimental> {
    public static final Companion Companion = new Companion(null);
    public static final String REACT_CLASS = "VirtualViewExperimental";
    private final VirtualViewExperimentalManagerDelegate<ReactVirtualViewExperimental, ReactVirtualViewExperimentalManager> _delegate = new VirtualViewExperimentalManagerDelegate<>(this);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<ReactVirtualViewExperimental> getDelegate() {
        return this._delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.viewmanagers.VirtualViewExperimentalManagerInterface
    public /* bridge */ /* synthetic */ void setRemoveClippedSubviews(View view, boolean z6) {
        setRemoveClippedSubviews((ReactVirtualViewExperimentalManager) view, z6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(ThemedReactContext reactContext, ReactVirtualViewExperimental view) {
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
    public ReactVirtualViewExperimental createViewInstance(ThemedReactContext reactContext) {
        m.f(reactContext, "reactContext");
        return new ReactVirtualViewExperimental(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public ReactVirtualViewExperimental prepareToRecycleView(ThemedReactContext reactContext, ReactVirtualViewExperimental view) {
        m.f(reactContext, "reactContext");
        m.f(view, "view");
        view.recycleView$ReactAndroid_release();
        return (ReactVirtualViewExperimental) super.prepareToRecycleView(reactContext, (ThemedReactContext) view);
    }

    @Override // com.facebook.react.viewmanagers.VirtualViewExperimentalManagerInterface
    @ReactProp(name = "initialHidden")
    public void setInitialHidden(ReactVirtualViewExperimental view, boolean z6) {
        m.f(view, "view");
        if (view.getMode$ReactAndroid_release() == null) {
            view.setMode$ReactAndroid_release(z6 ? VirtualViewMode.Hidden : VirtualViewMode.Visible);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setNativeId(ReactVirtualViewExperimental view, String str) {
        m.f(view, "view");
        super.setNativeId((ReactVirtualViewExperimentalManager) view, str);
    }

    @Override // com.facebook.react.viewmanagers.VirtualViewExperimentalManagerInterface
    @ReactProp(name = "renderState")
    public void setRenderState(ReactVirtualViewExperimental view, int i6) {
        m.f(view, "view");
        if (ReactNativeFeatureFlags.enableVirtualViewRenderState()) {
            view.setRenderState$ReactAndroid_release(i6 != 1 ? i6 != 2 ? VirtualViewRenderState.Unknown : VirtualViewRenderState.None : VirtualViewRenderState.Rendered);
        }
    }
}
