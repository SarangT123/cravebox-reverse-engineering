package com.facebook.react.views.view;

import S4.o;
import T4.E;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactAxOrderHelper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.annotations.ReactPropGroup;
import com.facebook.react.uimanager.common.ViewUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.style.BackgroundImageLayer;
import com.facebook.react.uimanager.style.BackgroundPosition;
import com.facebook.react.uimanager.style.BackgroundRepeat;
import com.facebook.react.uimanager.style.BackgroundSize;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = "RCTView")
/* loaded from: classes.dex */
public class ReactViewManager extends ReactClippingViewManager<ReactViewGroup> {
    private static final int CMD_HOTSPOT_UPDATE = 1;
    private static final int CMD_SET_PRESSED = 2;
    private static final String HOTSPOT_UPDATE_KEY = "hotspotUpdate";
    public static final String REACT_CLASS = "RCTView";
    public static final Companion Companion = new Companion(null);
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5, 9, 10, 11};

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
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
                iArr[ReadableType.Map.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReadableType.Null.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ReactViewManager() {
        if (ReactNativeFeatureFlags.enableViewRecyclingForView() && m.b(getClass(), ReactViewManager.class)) {
            setupViewRecycling();
        }
    }

    private final void handleBlur(ReactViewGroup reactViewGroup) {
        if (ReactNativeFeatureFlags.enableImperativeFocus()) {
            reactViewGroup.clearFocusFromJS$ReactAndroid_release();
        }
    }

    private final void handleFocus(ReactViewGroup reactViewGroup) {
        if (ReactNativeFeatureFlags.enableImperativeFocus()) {
            reactViewGroup.requestFocusFromJS$ReactAndroid_release();
        }
    }

    private final void handleHotspotUpdate(ReactViewGroup reactViewGroup, ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() != 2) {
            throw new JSApplicationIllegalArgumentException("Illegal number of arguments for 'updateHotspot' command");
        }
        PixelUtil pixelUtil = PixelUtil.INSTANCE;
        reactViewGroup.drawableHotspotChanged(pixelUtil.dpToPx(readableArray.getDouble(0)), pixelUtil.dpToPx(readableArray.getDouble(1)));
    }

    private final void handleSetPressed(ReactViewGroup reactViewGroup, ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() != 1) {
            throw new JSApplicationIllegalArgumentException("Illegal number of arguments for 'setPressed' command");
        }
        reactViewGroup.setPressed(readableArray.getBoolean(0));
    }

    private final int px(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return (int) PixelUtil.INSTANCE.dpToPx(readableMap.getDouble(str));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFocusable$lambda$2(ReactViewGroup reactViewGroup, View view) {
        Context context = reactViewGroup.getContext();
        m.d(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, reactViewGroup.getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new ViewGroupClickEvent(UIManagerHelper.getSurfaceId(reactViewGroup.getContext()), reactViewGroup.getId()));
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return E.k(o.a(HOTSPOT_UPDATE_KEY, 1), o.a("setPressed", 2));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTView";
    }

    @ReactProp(defaultInt = -1, name = "nextFocusDown")
    public void nextFocusDown(ReactViewGroup view, int i6) {
        m.f(view, "view");
        view.setNextFocusDownId(i6);
    }

    @ReactProp(defaultInt = -1, name = "nextFocusForward")
    public void nextFocusForward(ReactViewGroup view, int i6) {
        m.f(view, "view");
        view.setNextFocusForwardId(i6);
    }

    @ReactProp(defaultInt = -1, name = "nextFocusLeft")
    public void nextFocusLeft(ReactViewGroup view, int i6) {
        m.f(view, "view");
        view.setNextFocusLeftId(i6);
    }

    @ReactProp(defaultInt = -1, name = "nextFocusRight")
    public void nextFocusRight(ReactViewGroup view, int i6) {
        m.f(view, "view");
        view.setNextFocusRightId(i6);
    }

    @ReactProp(defaultInt = -1, name = "nextFocusUp")
    public void nextFocusUp(ReactViewGroup view, int i6) {
        m.f(view, "view");
        view.setNextFocusUpId(i6);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_ORDER)
    public void setAccessibilityOrder(ReactViewGroup view, ReadableArray readableArray) {
        m.f(view, "view");
        if (ReactNativeFeatureFlags.enableAccessibilityOrder()) {
            int childCount = view.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = view.getChildAt(i6);
                m.e(childAt, "getChildAt(...)");
                ReactAxOrderHelper.cleanUpAxOrder(childAt);
            }
            if (readableArray == null) {
                view.setAxOrderList(null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size = readableArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                String string = readableArray.getString(i7);
                if (string != null) {
                    arrayList.add(string);
                }
            }
            view.setAxOrderList(arrayList);
        }
    }

    @ReactProp(name = "accessible")
    public void setAccessible(ReactViewGroup view, boolean z6) {
        m.f(view, "view");
        view.setFocusable(z6);
    }

    @ReactProp(name = "backfaceVisibility")
    public void setBackfaceVisibility(ReactViewGroup view, String backfaceVisibility) {
        m.f(view, "view");
        m.f(backfaceVisibility, "backfaceVisibility");
        view.setBackfaceVisibility(backfaceVisibility);
    }

    @ReactProp(customType = "BackgroundImage", name = ViewProps.BACKGROUND_IMAGE)
    public void setBackgroundImage(ReactViewGroup view, ReadableArray readableArray) {
        m.f(view, "view");
        if (ViewUtil.getUIManagerType(view) == 2) {
            if (readableArray == null || readableArray.size() <= 0) {
                BackgroundStyleApplicator.setBackgroundImage(view, null);
                return;
            }
            ArrayList arrayList = new ArrayList(readableArray.size());
            int size = readableArray.size();
            for (int i6 = 0; i6 < size; i6++) {
                ReadableMap map = readableArray.getMap(i6);
                BackgroundImageLayer.Companion companion = BackgroundImageLayer.Companion;
                Context context = view.getContext();
                m.e(context, "getContext(...)");
                BackgroundImageLayer backgroundImageLayer = companion.parse(map, context);
                if (backgroundImageLayer != null) {
                    arrayList.add(backgroundImageLayer);
                }
            }
            BackgroundStyleApplicator.setBackgroundImage(view, arrayList);
        }
    }

    @ReactProp(customType = "BackgroundPosition", name = ViewProps.BACKGROUND_POSITION)
    public void setBackgroundPosition(ReactViewGroup view, ReadableArray readableArray) throws NumberFormatException {
        m.f(view, "view");
        if (ViewUtil.getUIManagerType(view) == 2) {
            if (readableArray == null || readableArray.size() <= 0) {
                BackgroundStyleApplicator.setBackgroundPosition$ReactAndroid_release(view, null);
                return;
            }
            ArrayList arrayList = new ArrayList(readableArray.size());
            int size = readableArray.size();
            for (int i6 = 0; i6 < size; i6++) {
                BackgroundPosition backgroundPosition = BackgroundPosition.Companion.parse(readableArray.getMap(i6));
                if (backgroundPosition != null) {
                    arrayList.add(backgroundPosition);
                }
            }
            BackgroundStyleApplicator.setBackgroundPosition$ReactAndroid_release(view, arrayList);
        }
    }

    @ReactProp(customType = "BackgroundRepeat", name = ViewProps.BACKGROUND_REPEAT)
    public void setBackgroundRepeat(ReactViewGroup view, ReadableArray readableArray) {
        m.f(view, "view");
        if (ViewUtil.getUIManagerType(view) == 2) {
            if (readableArray == null || readableArray.size() <= 0) {
                BackgroundStyleApplicator.setBackgroundRepeat$ReactAndroid_release(view, null);
                return;
            }
            ArrayList arrayList = new ArrayList(readableArray.size());
            int size = readableArray.size();
            for (int i6 = 0; i6 < size; i6++) {
                BackgroundRepeat backgroundRepeat = BackgroundRepeat.Companion.parse(readableArray.getMap(i6));
                if (backgroundRepeat != null) {
                    arrayList.add(backgroundRepeat);
                }
            }
            BackgroundStyleApplicator.setBackgroundRepeat$ReactAndroid_release(view, arrayList);
        }
    }

    @ReactProp(customType = "BackgroundSize", name = ViewProps.BACKGROUND_SIZE)
    public void setBackgroundSize(ReactViewGroup view, ReadableArray readableArray) {
        m.f(view, "view");
        if (ViewUtil.getUIManagerType(view) != 2) {
            BackgroundStyleApplicator.setBackgroundSize$ReactAndroid_release(view, null);
            return;
        }
        if (readableArray == null || readableArray.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(readableArray.size());
        int size = readableArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            BackgroundSize backgroundSize = BackgroundSize.Companion.parse(readableArray.getDynamic(i6));
            if (backgroundSize != null) {
                arrayList.add(backgroundSize);
            }
        }
        BackgroundStyleApplicator.setBackgroundSize$ReactAndroid_release(view, arrayList);
    }

    @ReactPropGroup(customType = "Color", names = {ViewProps.BORDER_COLOR, ViewProps.BORDER_LEFT_COLOR, ViewProps.BORDER_RIGHT_COLOR, ViewProps.BORDER_TOP_COLOR, ViewProps.BORDER_BOTTOM_COLOR, ViewProps.BORDER_START_COLOR, ViewProps.BORDER_END_COLOR, ViewProps.BORDER_BLOCK_COLOR, ViewProps.BORDER_BLOCK_END_COLOR, ViewProps.BORDER_BLOCK_START_COLOR})
    public void setBorderColor(ReactViewGroup view, int i6, Integer num) {
        m.f(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.Companion.fromSpacingType(SPACING_TYPES[i6]), num);
    }

    @ReactPropGroup(names = {ViewProps.BORDER_RADIUS, ViewProps.BORDER_TOP_LEFT_RADIUS, ViewProps.BORDER_TOP_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_LEFT_RADIUS, ViewProps.BORDER_TOP_START_RADIUS, ViewProps.BORDER_TOP_END_RADIUS, ViewProps.BORDER_BOTTOM_START_RADIUS, ViewProps.BORDER_BOTTOM_END_RADIUS, ViewProps.BORDER_END_END_RADIUS, ViewProps.BORDER_END_START_RADIUS, ViewProps.BORDER_START_END_RADIUS, ViewProps.BORDER_START_START_RADIUS})
    public void setBorderRadius(ReactViewGroup view, int i6, Dynamic rawBorderRadius) {
        m.f(view, "view");
        m.f(rawBorderRadius, "rawBorderRadius");
        LengthPercentage fromDynamic$default = LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.Companion, rawBorderRadius, false, 2, null);
        BackgroundStyleApplicator.setBorderRadius(view, BorderRadiusProp.values()[i6], (ViewUtil.getUIManagerType(view) == 2 || fromDynamic$default == null || fromDynamic$default.getType() != LengthPercentageType.PERCENT) ? fromDynamic$default : null);
    }

    @ReactProp(name = "borderStyle")
    public void setBorderStyle(ReactViewGroup view, String str) {
        m.f(view, "view");
        BackgroundStyleApplicator.setBorderStyle(view, str == null ? null : BorderStyle.Companion.fromString(str));
    }

    @ReactPropGroup(defaultFloat = Float.NaN, names = {ViewProps.BORDER_WIDTH, ViewProps.BORDER_LEFT_WIDTH, ViewProps.BORDER_RIGHT_WIDTH, ViewProps.BORDER_TOP_WIDTH, ViewProps.BORDER_BOTTOM_WIDTH, ViewProps.BORDER_START_WIDTH, ViewProps.BORDER_END_WIDTH})
    public void setBorderWidth(ReactViewGroup view, int i6, float f6) {
        m.f(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, LogicalEdge.values()[i6], Float.valueOf(f6));
    }

    @ReactProp(name = ViewProps.COLLAPSABLE)
    public void setCollapsable(ReactViewGroup view, boolean z6) {
        m.f(view, "view");
    }

    @ReactProp(name = ViewProps.COLLAPSABLE_CHILDREN)
    public void setCollapsableChildren(ReactViewGroup view, boolean z6) {
        m.f(view, "view");
    }

    @ReactProp(name = "focusable")
    public void setFocusable(final ReactViewGroup view, boolean z6) {
        m.f(view, "view");
        if (z6) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.views.view.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ReactViewManager.setFocusable$lambda$2(view, view2);
                }
            });
            view.setFocusable(true);
        } else {
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }

    @ReactProp(name = "hitSlop")
    public void setHitSlop(ReactViewGroup view, Dynamic hitSlop) {
        m.f(view, "view");
        m.f(hitSlop, "hitSlop");
        int i6 = WhenMappings.$EnumSwitchMapping$0[hitSlop.getType().ordinal()];
        if (i6 == 1) {
            ReadableMap readableMapAsMap = hitSlop.asMap();
            if (readableMapAsMap == null) {
                view.setHitSlopRect(null);
                return;
            } else {
                view.setHitSlopRect(new Rect(px(readableMapAsMap, ViewProps.LEFT), px(readableMapAsMap, ViewProps.TOP), px(readableMapAsMap, ViewProps.RIGHT), px(readableMapAsMap, ViewProps.BOTTOM)));
                return;
            }
        }
        if (i6 == 2) {
            int iDpToPx = (int) PixelUtil.INSTANCE.dpToPx(hitSlop.asDouble());
            view.setHitSlopRect(new Rect(iDpToPx, iDpToPx, iDpToPx, iDpToPx));
        } else {
            if (i6 == 3) {
                view.setHitSlopRect(null);
                return;
            }
            AbstractC1855a.I("ReactNative", "Invalid type for 'hitSlop' value " + hitSlop.getType());
            view.setHitSlopRect(null);
        }
    }

    @ReactProp(name = "nativeBackgroundAndroid")
    public void setNativeBackground(ReactViewGroup view, ReadableMap readableMap) {
        Drawable drawableCreateDrawableFromJSDescription;
        m.f(view, "view");
        if (readableMap != null) {
            Context context = view.getContext();
            m.e(context, "getContext(...)");
            drawableCreateDrawableFromJSDescription = ReactDrawableHelper.createDrawableFromJSDescription(context, readableMap);
        } else {
            drawableCreateDrawableFromJSDescription = null;
        }
        BackgroundStyleApplicator.setFeedbackUnderlay(view, drawableCreateDrawableFromJSDescription);
    }

    @ReactProp(name = "nativeForegroundAndroid")
    public void setNativeForeground(ReactViewGroup view, ReadableMap readableMap) {
        Drawable drawableCreateDrawableFromJSDescription;
        m.f(view, "view");
        if (readableMap != null) {
            Context context = view.getContext();
            m.e(context, "getContext(...)");
            drawableCreateDrawableFromJSDescription = ReactDrawableHelper.createDrawableFromJSDescription(context, readableMap);
        } else {
            drawableCreateDrawableFromJSDescription = null;
        }
        view.setForeground(drawableCreateDrawableFromJSDescription);
    }

    @ReactProp(name = ViewProps.NEEDS_OFFSCREEN_ALPHA_COMPOSITING)
    public void setNeedsOffscreenAlphaCompositing(ReactViewGroup view, boolean z6) {
        m.f(view, "view");
        view.setNeedsOffscreenAlphaCompositing(z6);
    }

    @ReactProp(name = ViewProps.OVERFLOW)
    public void setOverflow(ReactViewGroup view, String str) {
        m.f(view, "view");
        view.setOverflow(str);
    }

    @ReactProp(name = ViewProps.POINTER_EVENTS)
    public void setPointerEvents(ReactViewGroup view, String str) {
        m.f(view, "view");
        view.setPointerEvents(PointerEvents.Companion.parsePointerEvents(str));
    }

    @ReactProp(name = "hasTVPreferredFocus")
    public void setTVPreferredFocus(ReactViewGroup view, boolean z6) {
        m.f(view, "view");
        if (z6) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ReactViewGroup createViewInstance(ThemedReactContext context) {
        m.f(context, "context");
        return new ReactViewGroup(context);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(ReactViewGroup view) {
        m.f(view, "view");
        super.onDropViewInstance((ReactViewManager) view);
        view.cleanUpAxOrderListener();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public ReactViewGroup prepareToRecycleView(ThemedReactContext reactContext, ReactViewGroup view) {
        m.f(reactContext, "reactContext");
        m.f(view, "view");
        view.setRemoveClippedSubviews(false);
        ReactViewGroup reactViewGroup = (ReactViewGroup) super.prepareToRecycleView(reactContext, (ThemedReactContext) view);
        if (reactViewGroup != null) {
            reactViewGroup.recycleView$ReactAndroid_release();
        }
        return reactViewGroup;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setOpacity(ReactViewGroup view, float f6) {
        m.f(view, "view");
        view.setOpacityIfPossible(f6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTransformProperty(ReactViewGroup view, ReadableArray readableArray, ReadableArray readableArray2) {
        m.f(view, "view");
        super.setTransformProperty((ReactViewManager) view, readableArray, readableArray2);
        view.setBackfaceVisibilityDependantOpacity();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ReactViewGroup root, int i6, ReadableArray readableArray) {
        m.f(root, "root");
        if (i6 == 1) {
            handleHotspotUpdate(root, readableArray);
        } else {
            if (i6 != 2) {
                return;
            }
            handleSetPressed(root, readableArray);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ReactViewGroup root, String commandId, ReadableArray readableArray) {
        m.f(root, "root");
        m.f(commandId, "commandId");
        switch (commandId.hashCode()) {
            case -1639565984:
                if (commandId.equals("setPressed")) {
                    handleSetPressed(root, readableArray);
                    break;
                }
                break;
            case -399823752:
                if (commandId.equals(HOTSPOT_UPDATE_KEY)) {
                    handleHotspotUpdate(root, readableArray);
                    break;
                }
                break;
            case 3027047:
                if (commandId.equals("blur")) {
                    handleBlur(root);
                    break;
                }
                break;
            case 97604824:
                if (commandId.equals("focus")) {
                    handleFocus(root);
                    break;
                }
                break;
        }
    }

    public void setBorderRadius(ReactViewGroup view, int i6, float f6) {
        m.f(view, "view");
        setBorderRadius(view, i6, new DynamicFromObject(Float.valueOf(f6)));
    }
}
