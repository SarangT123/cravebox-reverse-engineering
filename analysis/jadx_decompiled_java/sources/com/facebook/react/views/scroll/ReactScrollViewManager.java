package com.facebook.react.views.scroll;

import S4.o;
import T4.E;
import android.view.View;
import androidx.core.view.X;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactClippingViewGroupHelper;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.annotations.ReactPropGroup;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.views.scroll.MaintainVisibleScrollPositionHelper;
import com.facebook.react.views.scroll.ReactScrollViewCommandHelper;
import com.facebook.react.views.scroll.ScrollEventType;
import com.microsoft.codepush.react.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = ReactScrollViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public class ReactScrollViewManager extends ViewGroupManager<ReactScrollView> implements ReactScrollViewCommandHelper.ScrollCommandHandler<ReactScrollView> {
    public static final Companion Companion = new Companion(null);
    public static final String REACT_CLASS = "RCTScrollView";
    private final FpsListener fpsListener;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map<String, Object> createExportedCustomDirectEventTypeConstants() {
            ScrollEventType.Companion companion = ScrollEventType.Companion;
            return E.j(o.a(companion.getJSEventName(ScrollEventType.SCROLL), E.e(o.a("registrationName", "onScroll"))), o.a(companion.getJSEventName(ScrollEventType.BEGIN_DRAG), E.e(o.a("registrationName", "onScrollBeginDrag"))), o.a(companion.getJSEventName(ScrollEventType.END_DRAG), E.e(o.a("registrationName", "onScrollEndDrag"))), o.a(companion.getJSEventName(ScrollEventType.MOMENTUM_BEGIN), E.e(o.a("registrationName", "onMomentumScrollBegin"))), o.a(companion.getJSEventName(ScrollEventType.MOMENTUM_END), E.e(o.a("registrationName", "onMomentumScrollEnd"))));
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReactScrollViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return ReactScrollViewCommandHelper.Companion.getCommandsMap();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(Companion.createExportedCustomDirectEventTypeConstants());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactPropGroup(customType = "Color", names = {ViewProps.BORDER_COLOR, ViewProps.BORDER_LEFT_COLOR, ViewProps.BORDER_RIGHT_COLOR, ViewProps.BORDER_TOP_COLOR, ViewProps.BORDER_BOTTOM_COLOR})
    public final void setBorderColor(ReactScrollView reactScrollView, int i6, Integer num) {
        if (reactScrollView != null) {
            BackgroundStyleApplicator.setBorderColor(reactScrollView, LogicalEdge.ALL, num);
        }
    }

    @ReactPropGroup(defaultFloat = Float.NaN, names = {ViewProps.BORDER_RADIUS, ViewProps.BORDER_TOP_LEFT_RADIUS, ViewProps.BORDER_TOP_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(ReactScrollView reactScrollView, int i6, float f6) {
        if (reactScrollView != null) {
            BackgroundStyleApplicator.setBorderRadius(reactScrollView, (BorderRadiusProp) BorderRadiusProp.getEntries().get(i6), Float.isNaN(f6) ? null : new LengthPercentage(f6, LengthPercentageType.POINT));
        }
    }

    @ReactProp(name = "borderStyle")
    public final void setBorderStyle(ReactScrollView reactScrollView, String str) {
        if (reactScrollView != null) {
            BackgroundStyleApplicator.setBorderStyle(reactScrollView, str == null ? null : BorderStyle.Companion.fromString(str));
        }
    }

    @ReactPropGroup(defaultFloat = Float.NaN, names = {ViewProps.BORDER_WIDTH, ViewProps.BORDER_LEFT_WIDTH, ViewProps.BORDER_RIGHT_WIDTH, ViewProps.BORDER_TOP_WIDTH, ViewProps.BORDER_BOTTOM_WIDTH})
    public final void setBorderWidth(ReactScrollView reactScrollView, int i6, float f6) {
        if (reactScrollView != null) {
            BackgroundStyleApplicator.setBorderWidth(reactScrollView, (LogicalEdge) LogicalEdge.getEntries().get(i6), Float.valueOf(f6));
        }
    }

    @ReactProp(customType = "Color", defaultInt = 0, name = "endFillColor")
    public final void setBottomFillColor(ReactScrollView view, int i6) {
        m.f(view, "view");
        view.setEndFillColor(i6);
    }

    @ReactProp(customType = "Point", name = "contentOffset")
    public final void setContentOffset(ReactScrollView view, ReadableMap readableMap) {
        m.f(view, "view");
        view.setContentOffset(readableMap);
    }

    @ReactProp(name = "decelerationRate")
    public final void setDecelerationRate(ReactScrollView view, float f6) {
        m.f(view, "view");
        view.setDecelerationRate(f6);
    }

    @ReactProp(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(ReactScrollView view, boolean z6) {
        m.f(view, "view");
        view.setDisableIntervalMomentum(z6);
    }

    @ReactProp(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(ReactScrollView view, Dynamic value) {
        ReadableMap readableMapAsMap;
        m.f(view, "view");
        m.f(value, "value");
        int i6 = WhenMappings.$EnumSwitchMapping$0[value.getType().ordinal()];
        if (i6 == 1) {
            view.setFadingEdgeLengthStart(value.asInt());
            view.setFadingEdgeLengthEnd(value.asInt());
        } else if (i6 == 2 && (readableMapAsMap = value.asMap()) != null) {
            int i7 = (!readableMapAsMap.hasKey(ViewProps.START) || readableMapAsMap.getInt(ViewProps.START) <= 0) ? 0 : readableMapAsMap.getInt(ViewProps.START);
            int i8 = (!readableMapAsMap.hasKey(ViewProps.END) || readableMapAsMap.getInt(ViewProps.END) <= 0) ? 0 : readableMapAsMap.getInt(ViewProps.END);
            view.setFadingEdgeLengthStart(i7);
            view.setFadingEdgeLengthEnd(i8);
        }
        if (view.getFadingEdgeLengthStart() > 0 || view.getFadingEdgeLengthEnd() > 0) {
            view.setVerticalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(PixelUtil.INSTANCE.dpToPx(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setVerticalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @ReactProp(name = "isInvertedVirtualizedList")
    public final void setIsInvertedVirtualizedList(ReactScrollView view, boolean z6) {
        m.f(view, "view");
        if (z6) {
            view.setVerticalScrollbarPosition(1);
        } else {
            view.setVerticalScrollbarPosition(0);
        }
    }

    @ReactProp(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(ReactScrollView view, ReadableMap readableMap) {
        m.f(view, "view");
        if (readableMap != null) {
            view.setMaintainVisibleContentPosition(MaintainVisibleScrollPositionHelper.Config.Companion.fromReadableMap(readableMap));
        } else {
            view.setMaintainVisibleContentPosition(null);
        }
    }

    @ReactProp(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(ReactScrollView reactScrollView, boolean z6) {
        if (reactScrollView != null) {
            X.g0(reactScrollView, z6);
        }
    }

    @ReactProp(name = "overScrollMode")
    public void setOverScrollMode(ReactScrollView view, String str) {
        m.f(view, "view");
        view.setOverScrollMode(ReactScrollViewHelper.parseOverScrollMode(str));
    }

    @ReactProp(name = ViewProps.OVERFLOW)
    public final void setOverflow(ReactScrollView view, String str) {
        m.f(view, "view");
        view.setOverflow(str);
    }

    @ReactProp(name = "pagingEnabled")
    public final void setPagingEnabled(ReactScrollView view, boolean z6) {
        m.f(view, "view");
        view.setPagingEnabled(z6);
    }

    @ReactProp(name = "persistentScrollbar")
    public final void setPersistentScrollbar(ReactScrollView view, boolean z6) {
        m.f(view, "view");
        view.setScrollbarFadingEnabled(!z6);
    }

    @ReactProp(name = ViewProps.POINTER_EVENTS)
    public final void setPointerEvents(ReactScrollView view, String str) {
        m.f(view, "view");
        view.setPointerEvents(PointerEvents.Companion.parsePointerEvents(str));
    }

    @ReactProp(name = ReactClippingViewGroupHelper.PROP_REMOVE_CLIPPED_SUBVIEWS)
    public final void setRemoveClippedSubviews(ReactScrollView view, boolean z6) {
        m.f(view, "view");
        view.setRemoveClippedSubviews(z6);
    }

    @ReactProp(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "scrollEnabled")
    public final void setScrollEnabled(ReactScrollView view, boolean z6) {
        m.f(view, "view");
        view.setScrollEnabled(z6);
        view.setFocusable(z6);
    }

    @ReactProp(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(ReactScrollView view, int i6) {
        m.f(view, "view");
        view.setScrollEventThrottle(i6);
    }

    @ReactProp(name = "scrollPerfTag")
    public final void setScrollPerfTag(ReactScrollView view, String str) {
        m.f(view, "view");
        view.setScrollPerfTag(str);
    }

    @ReactProp(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(ReactScrollView view, boolean z6) {
        m.f(view, "view");
        view.setSendMomentumEvents(z6);
    }

    @ReactProp(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "showsVerticalScrollIndicator")
    public final void setShowsVerticalScrollIndicator(ReactScrollView view, boolean z6) {
        m.f(view, "view");
        view.setVerticalScrollBarEnabled(z6);
    }

    @ReactProp(name = "snapToAlignment")
    public final void setSnapToAlignment(ReactScrollView view, String str) {
        m.f(view, "view");
        view.setSnapToAlignment(ReactScrollViewHelper.parseSnapToAlignment(str));
    }

    @ReactProp(name = "snapToEnd")
    public final void setSnapToEnd(ReactScrollView view, boolean z6) {
        m.f(view, "view");
        view.setSnapToEnd(z6);
    }

    @ReactProp(name = "snapToInterval")
    public final void setSnapToInterval(ReactScrollView view, float f6) {
        m.f(view, "view");
        view.setSnapInterval((int) (f6 * PixelUtil.getDisplayMetricDensity()));
    }

    @ReactProp(name = "snapToOffsets")
    public final void setSnapToOffsets(ReactScrollView view, ReadableArray readableArray) {
        m.f(view, "view");
        if (readableArray == null || readableArray.size() == 0) {
            view.setSnapOffsets(null);
            return;
        }
        float displayMetricDensity = PixelUtil.getDisplayMetricDensity();
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(Integer.valueOf((int) (readableArray.getDouble(i6) * displayMetricDensity)));
        }
        view.setSnapOffsets(arrayList);
    }

    @ReactProp(name = "snapToStart")
    public final void setSnapToStart(ReactScrollView view, boolean z6) {
        m.f(view, "view");
        view.setSnapToStart(z6);
    }

    public /* synthetic */ ReactScrollViewManager(FpsListener fpsListener, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : fpsListener);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ReactScrollView createViewInstance(ThemedReactContext context) {
        m.f(context, "context");
        return new ReactScrollView(context, this.fpsListener);
    }

    @Override // com.facebook.react.views.scroll.ReactScrollViewCommandHelper.ScrollCommandHandler
    public void flashScrollIndicators(ReactScrollView scrollView) {
        m.f(scrollView, "scrollView");
        scrollView.flashScrollIndicators();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public ReactScrollView prepareToRecycleView(ThemedReactContext reactContext, ReactScrollView view) {
        m.f(reactContext, "reactContext");
        m.f(view, "view");
        ReactScrollView reactScrollView = (ReactScrollView) super.prepareToRecycleView(reactContext, (ThemedReactContext) view);
        if (reactScrollView != null) {
            reactScrollView.recycleView();
        }
        return reactScrollView;
    }

    @Override // com.facebook.react.views.scroll.ReactScrollViewCommandHelper.ScrollCommandHandler
    public void scrollTo(ReactScrollView scrollView, ReactScrollViewCommandHelper.ScrollToCommandData data) {
        m.f(scrollView, "scrollView");
        m.f(data, "data");
        scrollView.abortAnimation();
        if (data.mAnimated) {
            scrollView.reactSmoothScrollTo(data.mDestX, data.mDestY);
        } else {
            scrollView.scrollTo(data.mDestX, data.mDestY);
        }
    }

    @Override // com.facebook.react.views.scroll.ReactScrollViewCommandHelper.ScrollCommandHandler
    public void scrollToEnd(ReactScrollView scrollView, ReactScrollViewCommandHelper.ScrollToEndCommandData data) {
        m.f(scrollView, "scrollView");
        m.f(data, "data");
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on ScrollView without child");
        }
        int height = childAt.getHeight() + scrollView.getPaddingBottom();
        scrollView.abortAnimation();
        if (data.mAnimated) {
            scrollView.reactSmoothScrollTo(scrollView.getScrollX(), height);
        } else {
            scrollView.scrollTo(scrollView.getScrollX(), height);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ReactScrollView view, ReactStylesDiffMap props, StateWrapper stateWrapper) {
        m.f(view, "view");
        m.f(props, "props");
        m.f(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        if (!ReactNativeFeatureFlags.enableViewCulling() && !ReactNativeFeatureFlags.useTraitHiddenOnAndroid()) {
            return null;
        }
        ReactScrollViewHelper.loadFabricScrollState$ReactAndroid_release(view, stateWrapper);
        return null;
    }

    public ReactScrollViewManager(FpsListener fpsListener) {
        super(null, 1, null);
        this.fpsListener = fpsListener;
        if (ReactNativeFeatureFlags.enableViewRecyclingForScrollView()) {
            setupViewRecycling();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ReactScrollView scrollView, int i6, ReadableArray readableArray) {
        m.f(scrollView, "scrollView");
        ReactScrollViewCommandHelper.Companion.receiveCommand((ReactScrollViewCommandHelper.ScrollCommandHandler<ReactScrollViewManager>) this, (ReactScrollViewManager) scrollView, i6, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ReactScrollView scrollView, String commandId, ReadableArray readableArray) {
        m.f(scrollView, "scrollView");
        m.f(commandId, "commandId");
        ReactScrollViewCommandHelper.Companion.receiveCommand((ReactScrollViewCommandHelper.ScrollCommandHandler<ReactScrollViewManager>) this, (ReactScrollViewManager) scrollView, commandId, readableArray);
    }

    @ReactProp(name = "horizontal")
    public final void setHorizontal(ReactScrollView reactScrollView, boolean z6) {
    }
}
