package com.facebook.react.uimanager;

import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.X;
import com.facebook.react.R;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.MatrixMathHelper;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.common.ViewUtil;
import com.facebook.react.uimanager.events.BlurEvent;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.FocusEvent;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.uimanager.style.OutlineStyle;
import com.facebook.react.uimanager.util.ReactFindViewUtil;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class BaseViewManager<T extends View, C extends LayoutShadowNode> extends ViewManager<T, C> implements View.OnLayoutChangeListener {
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private static final String STATE_BUSY = "busy";
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_EXPANDED = "expanded";
    private static final String STATE_MIXED = "mixed";
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);
    private static final MatrixMathHelper.MatrixDecompositionContext sMatrixDecompositionContext = new MatrixMathHelper.MatrixDecompositionContext();
    private static final double[] sTransformDecompositionArray = new double[16];

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class BaseVMFocusChangeListener<V extends View> implements View.OnFocusChangeListener {
        private View.OnFocusChangeListener mOriginalFocusChangeListener;

        public BaseVMFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
            this.mOriginalFocusChangeListener = onFocusChangeListener;
        }

        public void attach(T t6) {
            t6.setOnFocusChangeListener(this);
        }

        public void detach(T t6) {
            t6.setOnFocusChangeListener(this.mOriginalFocusChangeListener);
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z6) {
            EventDispatcher eventDispatcherForReactTag;
            View.OnFocusChangeListener onFocusChangeListener = this.mOriginalFocusChangeListener;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(view, z6);
            }
            int surfaceId = UIManagerHelper.getSurfaceId(view.getContext());
            if (surfaceId == -1 || !(view.getContext() instanceof ThemedReactContext) || (eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) view.getContext(), view.getId())) == null) {
                return;
            }
            if (z6) {
                eventDispatcherForReactTag.dispatchEvent(new FocusEvent(surfaceId, view.getId()));
            } else {
                eventDispatcherForReactTag.dispatchEvent(new BlurEvent(surfaceId, view.getId()));
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class LayerEffectsHelper {
        private LayerEffectsHelper() {
        }

        public static void apply(View view, ReadableArray readableArray, Boolean bool) {
            Paint paint;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 31) {
                view.setRenderEffect(null);
            }
            if (readableArray == null) {
                paint = null;
            } else if (FilterHelper.isOnlyColorMatrixFilters(readableArray)) {
                paint = new Paint();
                paint.setColorFilter(FilterHelper.parseColorMatrixFilters(readableArray));
            } else {
                if (i6 >= 31) {
                    view.setRenderEffect(FilterHelper.parseFilters(readableArray));
                }
                paint = null;
            }
            if (paint == null) {
                view.setLayerType((bool == null || !bool.booleanValue()) ? 0 : 2, null);
            } else {
                view.setLayerType(2, paint);
            }
        }
    }

    public BaseViewManager() {
        super(null);
    }

    private void logUnsupportedPropertyWarning(String str) {
        AbstractC1855a.K("ReactNative", "%s doesn't support property '%s'", getName(), str);
    }

    private static float sanitizeFloatPropertyValue(float f6) {
        if (f6 >= -3.4028235E38f && f6 <= Float.MAX_VALUE) {
            return f6;
        }
        if (f6 < -3.4028235E38f || f6 == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f6 > Float.MAX_VALUE || f6 == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f6)) {
            return 0.0f;
        }
        throw new IllegalStateException("Invalid float property value: " + f6);
    }

    private static void setPointerEventsFlag(View view, PointerEventHelper.EVENT event, boolean z6) {
        Integer num = (Integer) view.getTag(R.id.pointer_events);
        int iIntValue = num != null ? num.intValue() : 0;
        int iOrdinal = 1 << event.ordinal();
        view.setTag(R.id.pointer_events, Integer.valueOf(z6 ? iOrdinal | iIntValue : (~iOrdinal) & iIntValue));
    }

    private void updateViewContentDescription(T t6) {
        Dynamic dynamic;
        String str = (String) t6.getTag(R.id.accessibility_label);
        ReadableMap readableMap = (ReadableMap) t6.getTag(R.id.accessibility_state);
        ArrayList arrayList = new ArrayList();
        ReadableMap readableMap2 = (ReadableMap) t6.getTag(R.id.accessibility_value);
        if (str != null) {
            arrayList.add(str);
        }
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic2 = readableMap.getDynamic(strNextKey);
                if (strNextKey.equals(STATE_CHECKED) && dynamic2.getType() == ReadableType.String && dynamic2.asString().equals(STATE_MIXED)) {
                    arrayList.add(t6.getContext().getString(R.string.state_mixed_description));
                } else if (strNextKey.equals(STATE_BUSY) && dynamic2.getType() == ReadableType.Boolean && dynamic2.asBoolean()) {
                    arrayList.add(t6.getContext().getString(R.string.state_busy_description));
                }
            }
        }
        if (readableMap2 != null && readableMap2.hasKey(ReactTextInputShadowNode.PROP_TEXT) && (dynamic = readableMap2.getDynamic(ReactTextInputShadowNode.PROP_TEXT)) != null && dynamic.getType() == ReadableType.String) {
            arrayList.add(dynamic.asString());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        t6.setContentDescription(TextUtils.join(", ", arrayList));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected void addEventEmitters(ThemedReactContext themedReactContext, T t6) {
        super.addEventEmitters(themedReactContext, t6);
        new BaseVMFocusChangeListener(t6.getOnFocusChangeListener()).attach(t6);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        MapBuilder.Builder builderPut = MapBuilder.builder().put(PointerEventHelper.POINTER_CANCEL, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onPointerCancel", "captured", "onPointerCancelCapture"))).put(PointerEventHelper.POINTER_DOWN, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onPointerDown", "captured", "onPointerDownCapture")));
        Boolean bool = Boolean.TRUE;
        exportedCustomDirectEventTypeConstants.putAll(builderPut.put(PointerEventHelper.POINTER_ENTER, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_POINTER_ENTER, "captured", ViewProps.ON_POINTER_ENTER_CAPTURE, "skipBubbling", bool))).put(PointerEventHelper.POINTER_LEAVE, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_POINTER_LEAVE, "captured", ViewProps.ON_POINTER_LEAVE_CAPTURE, "skipBubbling", bool))).put(PointerEventHelper.POINTER_MOVE, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_POINTER_MOVE, "captured", ViewProps.ON_POINTER_MOVE_CAPTURE))).put(PointerEventHelper.POINTER_UP, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onPointerUp", "captured", "onPointerUpCapture"))).put(PointerEventHelper.POINTER_OUT, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_POINTER_OUT, "captured", ViewProps.ON_POINTER_OUT_CAPTURE))).put(PointerEventHelper.POINTER_OVER, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_POINTER_OVER, "captured", ViewProps.ON_POINTER_OVER_CAPTURE))).put(PointerEventHelper.CLICK, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_CLICK, "captured", ViewProps.ON_CLICK_CAPTURE))).put(BlurEvent.EVENT_NAME, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onBlur", "captured", "onBlurCapture"))).put(FocusEvent.EVENT_NAME, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onFocus", "captured", "onFocusCapture"))).build());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(MapBuilder.builder().put(ReactAccessibilityDelegate.TOP_ACCESSIBILITY_ACTION_EVENT, MapBuilder.of("registrationName", "onAccessibilityAction")).build());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected void onAfterUpdateTransaction(T t6) {
        super.onAfterUpdateTransaction(t6);
        updateViewAccessibility(t6);
        Boolean bool = (Boolean) t6.getTag(R.id.invalidate_transform);
        if (bool != null && bool.booleanValue()) {
            t6.addOnLayoutChangeListener(this);
            setTransformProperty(t6, (ReadableArray) t6.getTag(R.id.transform), (ReadableArray) t6.getTag(R.id.transform_origin));
            t6.setTag(R.id.invalidate_transform, Boolean.FALSE);
        }
        LayerEffectsHelper.apply(t6, (ReadableArray) t6.getTag(R.id.filter), (Boolean) t6.getTag(R.id.use_hardware_layer));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(T t6) {
        super.onDropViewInstance(t6);
        View.OnFocusChangeListener onFocusChangeListener = t6.getOnFocusChangeListener();
        if (onFocusChangeListener instanceof BaseVMFocusChangeListener) {
            ((BaseVMFocusChangeListener) onFocusChangeListener).detach(t6);
        }
        if (t6 instanceof ViewGroup) {
            ((ViewGroup) t6).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        int i14 = i12 - i10;
        int i15 = i8 - i6;
        if (i9 - i7 == i13 - i11 && i15 == i14) {
            return;
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(R.id.transform_origin);
        ReadableArray readableArray2 = (ReadableArray) view.getTag(R.id.transform);
        if (readableArray2 == null && readableArray == null) {
            return;
        }
        setTransformProperty(view, readableArray2, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected T prepareToRecycleView(ThemedReactContext themedReactContext, T t6) {
        t6.setTag(null);
        t6.setTag(R.id.pointer_events, null);
        t6.setTag(R.id.react_test_id, null);
        t6.setTag(R.id.view_tag_native_id, null);
        t6.setTag(R.id.labelled_by, null);
        t6.setTag(R.id.accessibility_label, null);
        t6.setTag(R.id.accessibility_hint, null);
        t6.setTag(R.id.accessibility_role, null);
        t6.setTag(R.id.accessibility_state, null);
        t6.setTag(R.id.accessibility_actions, null);
        t6.setTag(R.id.accessibility_value, null);
        t6.setTag(R.id.accessibility_state_expanded, null);
        t6.setTag(R.id.view_clipped, null);
        setTransformProperty(t6, null, null);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 28) {
            return null;
        }
        t6.resetPivot();
        t6.setTop(0);
        t6.setBottom(0);
        t6.setLeft(0);
        t6.setRight(0);
        t6.setElevation(0.0f);
        if (i6 >= 29) {
            t6.setAnimationMatrix(null);
        }
        t6.setTag(R.id.transform, null);
        t6.setTag(R.id.transform_origin, null);
        t6.setTag(R.id.invalidate_transform, null);
        t6.removeOnLayoutChangeListener(this);
        t6.setTag(R.id.use_hardware_layer, null);
        t6.setTag(R.id.filter, null);
        t6.setTag(R.id.mix_blend_mode, null);
        LayerEffectsHelper.apply(t6, null, null);
        if (i6 >= 28) {
            t6.setOutlineAmbientShadowColor(-16777216);
            t6.setOutlineSpotShadowColor(-16777216);
        }
        t6.setNextFocusDownId(-1);
        t6.setNextFocusForwardId(-1);
        t6.setNextFocusRightId(-1);
        t6.setNextFocusUpId(-1);
        t6.setFocusable(false);
        t6.setFocusableInTouchMode(false);
        t6.setElevation(0.0f);
        t6.setAlpha(1.0f);
        setPadding(t6, 0, 0, 0, 0);
        t6.setForeground(null);
        return t6;
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_ACTIONS)
    public void setAccessibilityActions(T t6, ReadableArray readableArray) {
        if (readableArray == null) {
            return;
        }
        t6.setTag(R.id.accessibility_actions, readableArray);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_COLLECTION)
    public void setAccessibilityCollection(T t6, ReadableMap readableMap) {
        t6.setTag(R.id.accessibility_collection, readableMap);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_COLLECTION_ITEM)
    public void setAccessibilityCollectionItem(T t6, ReadableMap readableMap) {
        t6.setTag(R.id.accessibility_collection_item, readableMap);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_HINT)
    public void setAccessibilityHint(T t6, String str) {
        t6.setTag(R.id.accessibility_hint, str);
        updateViewContentDescription(t6);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_LABEL)
    public void setAccessibilityLabel(T t6, String str) {
        t6.setTag(R.id.accessibility_label, str);
        updateViewContentDescription(t6);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_LABELLED_BY)
    public void setAccessibilityLabelledBy(T t6, Dynamic dynamic) {
        if (dynamic.isNull()) {
            return;
        }
        if (dynamic.getType() == ReadableType.String) {
            t6.setTag(R.id.labelled_by, dynamic.asString());
        } else if (dynamic.getType() == ReadableType.Array) {
            t6.setTag(R.id.labelled_by, dynamic.asArray().getString(0));
        }
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_LIVE_REGION)
    public void setAccessibilityLiveRegion(T t6, String str) {
        if (str == null || str.equals(ViewProps.NONE)) {
            X.Y(t6, 0);
        } else if (str.equals("polite")) {
            X.Y(t6, 1);
        } else if (str.equals("assertive")) {
            X.Y(t6, 2);
        }
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_ROLE)
    public void setAccessibilityRole(T t6, String str) {
        if (str == null) {
            t6.setTag(R.id.accessibility_role, null);
        } else {
            t6.setTag(R.id.accessibility_role, ReactAccessibilityDelegate.AccessibilityRole.fromValue(str));
        }
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_VALUE)
    public void setAccessibilityValue(T t6, ReadableMap readableMap) {
        if (readableMap == null) {
            t6.setTag(R.id.accessibility_value, null);
            t6.setContentDescription(null);
        } else {
            t6.setTag(R.id.accessibility_value, readableMap);
            if (readableMap.hasKey(ReactTextInputShadowNode.PROP_TEXT)) {
                updateViewContentDescription(t6);
            }
        }
    }

    @ReactProp(customType = "Color", defaultInt = 0, name = ViewProps.BACKGROUND_COLOR)
    public void setBackgroundColor(T t6, int i6) {
        BackgroundStyleApplicator.setBackgroundColor(t6, Integer.valueOf(i6));
    }

    public void setBorderBottomLeftRadius(T t6, float f6) {
        logUnsupportedPropertyWarning(ViewProps.BORDER_BOTTOM_LEFT_RADIUS);
    }

    public void setBorderBottomRightRadius(T t6, float f6) {
        logUnsupportedPropertyWarning(ViewProps.BORDER_BOTTOM_RIGHT_RADIUS);
    }

    public void setBorderRadius(T t6, float f6) {
        logUnsupportedPropertyWarning(ViewProps.BORDER_RADIUS);
    }

    public void setBorderTopLeftRadius(T t6, float f6) {
        logUnsupportedPropertyWarning(ViewProps.BORDER_TOP_LEFT_RADIUS);
    }

    public void setBorderTopRightRadius(T t6, float f6) {
        logUnsupportedPropertyWarning(ViewProps.BORDER_TOP_RIGHT_RADIUS);
    }

    @ReactProp(customType = "BoxShadow", name = ViewProps.BOX_SHADOW)
    public void setBoxShadow(T t6, ReadableArray readableArray) {
        BackgroundStyleApplicator.setBoxShadow(t6, readableArray);
    }

    @ReactProp(name = ViewProps.ON_CLICK)
    public void setClick(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.CLICK, z6);
    }

    @ReactProp(name = ViewProps.ON_CLICK_CAPTURE)
    public void setClickCapture(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.CLICK_CAPTURE, z6);
    }

    @ReactProp(name = ViewProps.ELEVATION)
    public void setElevation(T t6, float f6) {
        X.d0(t6, PixelUtil.toPixelFromDIP(f6));
    }

    @ReactProp(customType = "Filter", name = ViewProps.FILTER)
    public void setFilter(T t6, ReadableArray readableArray) {
        if (ViewUtil.getUIManagerType(t6) == 2) {
            t6.setTag(R.id.filter, readableArray);
        }
    }

    @ReactProp(name = ViewProps.IMPORTANT_FOR_ACCESSIBILITY)
    public void setImportantForAccessibility(T t6, String str) {
        if (str == null || str.equals("auto")) {
            X.e0(t6, 0);
            return;
        }
        if (str.equals("yes")) {
            X.e0(t6, 1);
        } else if (str.equals("no")) {
            X.e0(t6, 2);
        } else if (str.equals("no-hide-descendants")) {
            X.e0(t6, 4);
        }
    }

    @ReactProp(name = ViewProps.MIX_BLEND_MODE)
    public void setMixBlendMode(T t6, String str) {
        if (ViewUtil.getUIManagerType(t6) == 2) {
            t6.setTag(R.id.mix_blend_mode, BlendModeHelper.parseMixBlendMode(str));
            if (t6.getParent() instanceof View) {
                ((View) t6.getParent()).invalidate();
            }
        }
    }

    @ReactProp(name = ViewProps.NATIVE_ID)
    public void setNativeId(T t6, String str) {
        t6.setTag(R.id.view_tag_native_id, str);
        ReactFindViewUtil.notifyViewRendered(t6);
    }

    @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
    public void setOpacity(T t6, float f6) {
        t6.setAlpha(f6);
    }

    @ReactProp(customType = "Color", name = ViewProps.OUTLINE_COLOR)
    public void setOutlineColor(T t6, Integer num) {
        BackgroundStyleApplicator.setOutlineColor(t6, num);
    }

    @ReactProp(name = ViewProps.OUTLINE_OFFSET)
    public void setOutlineOffset(T t6, float f6) {
        BackgroundStyleApplicator.setOutlineOffset(t6, f6);
    }

    @ReactProp(name = ViewProps.OUTLINE_STYLE)
    public void setOutlineStyle(T t6, String str) {
        BackgroundStyleApplicator.setOutlineStyle(t6, str == null ? null : OutlineStyle.fromString(str));
    }

    @ReactProp(name = ViewProps.OUTLINE_WIDTH)
    public void setOutlineWidth(T t6, float f6) {
        BackgroundStyleApplicator.setOutlineWidth(t6, f6);
    }

    @ReactProp(name = ViewProps.ON_POINTER_ENTER)
    public void setPointerEnter(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.ENTER, z6);
    }

    @ReactProp(name = ViewProps.ON_POINTER_ENTER_CAPTURE)
    public void setPointerEnterCapture(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.ENTER_CAPTURE, z6);
    }

    @ReactProp(name = ViewProps.ON_POINTER_LEAVE)
    public void setPointerLeave(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.LEAVE, z6);
    }

    @ReactProp(name = ViewProps.ON_POINTER_LEAVE_CAPTURE)
    public void setPointerLeaveCapture(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.LEAVE_CAPTURE, z6);
    }

    @ReactProp(name = ViewProps.ON_POINTER_MOVE)
    public void setPointerMove(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.MOVE, z6);
    }

    @ReactProp(name = ViewProps.ON_POINTER_MOVE_CAPTURE)
    public void setPointerMoveCapture(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.MOVE_CAPTURE, z6);
    }

    @ReactProp(name = ViewProps.ON_POINTER_OUT)
    public void setPointerOut(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.OUT, z6);
    }

    @ReactProp(name = ViewProps.ON_POINTER_OUT_CAPTURE)
    public void setPointerOutCapture(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.OUT_CAPTURE, z6);
    }

    @ReactProp(name = ViewProps.ON_POINTER_OVER)
    public void setPointerOver(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.OVER, z6);
    }

    @ReactProp(name = ViewProps.ON_POINTER_OVER_CAPTURE)
    public void setPointerOverCapture(T t6, boolean z6) {
        setPointerEventsFlag(t6, PointerEventHelper.EVENT.OVER_CAPTURE, z6);
    }

    @ReactProp(name = ViewProps.RENDER_TO_HARDWARE_TEXTURE)
    public void setRenderToHardwareTexture(T t6, boolean z6) {
        t6.setTag(R.id.use_hardware_layer, Boolean.valueOf(z6));
    }

    @ReactProp(name = ViewProps.ROLE)
    public void setRole(T t6, String str) {
        if (str == null) {
            t6.setTag(R.id.role, null);
        } else {
            t6.setTag(R.id.role, ReactAccessibilityDelegate.Role.fromValue(str));
        }
    }

    @ReactProp(name = ViewProps.ROTATION)
    @Deprecated
    public void setRotation(T t6, float f6) {
        t6.setRotation(f6);
    }

    @ReactProp(defaultFloat = 1.0f, name = ViewProps.SCALE_X)
    @Deprecated
    public void setScaleX(T t6, float f6) {
        t6.setScaleX(f6);
    }

    @ReactProp(defaultFloat = 1.0f, name = ViewProps.SCALE_Y)
    @Deprecated
    public void setScaleY(T t6, float f6) {
        t6.setScaleY(f6);
    }

    @ReactProp(name = ViewProps.SCREEN_READER_FOCUSABLE)
    public void setScreenReaderFocusable(T t6, boolean z6) {
        if (Build.VERSION.SDK_INT >= 28) {
            t6.setScreenReaderFocusable(z6);
        }
    }

    @ReactProp(customType = "Color", defaultInt = -16777216, name = ViewProps.SHADOW_COLOR)
    public void setShadowColor(T t6, int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            t6.setOutlineAmbientShadowColor(i6);
            t6.setOutlineSpotShadowColor(i6);
        }
    }

    @ReactProp(name = ViewProps.TEST_ID)
    public void setTestId(T t6, String str) {
        t6.setTag(R.id.react_test_id, str);
        t6.setTag(str);
    }

    @ReactProp(name = ViewProps.TRANSFORM)
    public void setTransform(T t6, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t6.getTag(R.id.transform), readableArray)) {
            return;
        }
        t6.setTag(R.id.transform, readableArray);
        t6.setTag(R.id.invalidate_transform, Boolean.TRUE);
    }

    @ReactProp(name = ViewProps.TRANSFORM_ORIGIN)
    public void setTransformOrigin(T t6, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t6.getTag(R.id.transform_origin), readableArray)) {
            return;
        }
        t6.setTag(R.id.transform_origin, readableArray);
        t6.setTag(R.id.invalidate_transform, Boolean.TRUE);
    }

    protected void setTransformProperty(T t6, ReadableArray readableArray, ReadableArray readableArray2) {
        if (readableArray == null) {
            t6.setTranslationX(PixelUtil.toPixelFromDIP(0.0f));
            t6.setTranslationY(PixelUtil.toPixelFromDIP(0.0f));
            t6.setRotation(0.0f);
            t6.setRotationX(0.0f);
            t6.setRotationY(0.0f);
            t6.setScaleX(1.0f);
            t6.setScaleY(1.0f);
            t6.setCameraDistance(0.0f);
            return;
        }
        boolean z6 = ViewUtil.getUIManagerType(t6) == 2;
        MatrixMathHelper.MatrixDecompositionContext matrixDecompositionContext = sMatrixDecompositionContext;
        matrixDecompositionContext.reset();
        double[] dArr = sTransformDecompositionArray;
        TransformHelper.processTransform(readableArray, dArr, PixelUtil.toDIPFromPixel(t6.getWidth()), PixelUtil.toDIPFromPixel(t6.getHeight()), readableArray2, z6);
        MatrixMathHelper.decomposeMatrix(dArr, matrixDecompositionContext);
        t6.setTranslationX(PixelUtil.toPixelFromDIP(sanitizeFloatPropertyValue((float) matrixDecompositionContext.translation[0])));
        t6.setTranslationY(PixelUtil.toPixelFromDIP(sanitizeFloatPropertyValue((float) matrixDecompositionContext.translation[1])));
        t6.setRotation(sanitizeFloatPropertyValue((float) matrixDecompositionContext.rotationDegrees[2]));
        t6.setRotationX(sanitizeFloatPropertyValue((float) matrixDecompositionContext.rotationDegrees[0]));
        t6.setRotationY(sanitizeFloatPropertyValue((float) matrixDecompositionContext.rotationDegrees[1]));
        t6.setScaleX(sanitizeFloatPropertyValue((float) matrixDecompositionContext.scale[0]));
        t6.setScaleY(sanitizeFloatPropertyValue((float) matrixDecompositionContext.scale[1]));
        double[] dArr2 = matrixDecompositionContext.perspective;
        if (dArr2.length > 2) {
            float f6 = (float) dArr2[2];
            if (f6 == 0.0f) {
                f6 = 7.8125E-4f;
            }
            float f7 = (-1.0f) / f6;
            float f8 = DisplayMetricsHolder.getScreenDisplayMetrics().density;
            t6.setCameraDistance(sanitizeFloatPropertyValue(f8 * f8 * f7 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER));
        }
    }

    @ReactProp(defaultFloat = 0.0f, name = ViewProps.TRANSLATE_X)
    @Deprecated
    public void setTranslateX(T t6, float f6) {
        t6.setTranslationX(PixelUtil.toPixelFromDIP(f6));
    }

    @ReactProp(defaultFloat = 0.0f, name = ViewProps.TRANSLATE_Y)
    @Deprecated
    public void setTranslateY(T t6, float f6) {
        t6.setTranslationY(PixelUtil.toPixelFromDIP(f6));
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_STATE)
    public void setViewState(T t6, ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        if (readableMap.hasKey(STATE_EXPANDED)) {
            t6.setTag(R.id.accessibility_state_expanded, Boolean.valueOf(readableMap.getBoolean(STATE_EXPANDED)));
        }
        if (readableMap.hasKey("selected")) {
            boolean zIsSelected = t6.isSelected();
            boolean z6 = readableMap.getBoolean("selected");
            t6.setSelected(z6);
            if (t6.isAccessibilityFocused() && zIsSelected && !z6) {
                t6.announceForAccessibility(t6.getContext().getString(R.string.state_unselected_description));
            }
        } else {
            t6.setSelected(false);
        }
        t6.setTag(R.id.accessibility_state, readableMap);
        if (readableMap.hasKey("disabled") && !readableMap.getBoolean("disabled")) {
            t6.setEnabled(true);
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (strNextKey.equals(STATE_BUSY) || strNextKey.equals(STATE_EXPANDED) || (strNextKey.equals(STATE_CHECKED) && readableMap.getType(STATE_CHECKED) == ReadableType.String)) {
                updateViewContentDescription(t6);
                return;
            } else if (t6.isAccessibilityFocused()) {
                t6.sendAccessibilityEvent(1);
            }
        }
    }

    @ReactProp(name = ViewProps.Z_INDEX)
    public void setZIndex(T t6, float f6) {
        ViewGroupManager.setViewZIndex(t6, Math.round(f6));
        ViewParent parent = t6.getParent();
        if (parent instanceof ReactZIndexedViewGroup) {
            ((ReactZIndexedViewGroup) parent).updateDrawingOrder();
        }
    }

    protected void updateViewAccessibility(T t6) {
        ReactAccessibilityDelegate.setDelegate(t6, t6.isFocusable(), t6.getImportantForAccessibility());
    }

    public BaseViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactProp(name = "onMoveShouldSetResponder")
    public void setMoveShouldSetResponder(T t6, boolean z6) {
    }

    @ReactProp(name = "onMoveShouldSetResponderCapture")
    public void setMoveShouldSetResponderCapture(T t6, boolean z6) {
    }

    @ReactProp(name = "onResponderEnd")
    public void setResponderEnd(T t6, boolean z6) {
    }

    @ReactProp(name = "onResponderGrant")
    public void setResponderGrant(T t6, boolean z6) {
    }

    @ReactProp(name = "onResponderMove")
    public void setResponderMove(T t6, boolean z6) {
    }

    @ReactProp(name = "onResponderReject")
    public void setResponderReject(T t6, boolean z6) {
    }

    @ReactProp(name = "onResponderRelease")
    public void setResponderRelease(T t6, boolean z6) {
    }

    @ReactProp(name = "onResponderStart")
    public void setResponderStart(T t6, boolean z6) {
    }

    @ReactProp(name = "onResponderTerminate")
    public void setResponderTerminate(T t6, boolean z6) {
    }

    @ReactProp(name = "onResponderTerminationRequest")
    public void setResponderTerminationRequest(T t6, boolean z6) {
    }

    @ReactProp(name = "onShouldBlockNativeResponder")
    public void setShouldBlockNativeResponder(T t6, boolean z6) {
    }

    @ReactProp(name = "onStartShouldSetResponder")
    public void setStartShouldSetResponder(T t6, boolean z6) {
    }

    @ReactProp(name = "onStartShouldSetResponderCapture")
    public void setStartShouldSetResponderCapture(T t6, boolean z6) {
    }

    @ReactProp(name = "onTouchCancel")
    public void setTouchCancel(T t6, boolean z6) {
    }

    @ReactProp(name = "onTouchEnd")
    public void setTouchEnd(T t6, boolean z6) {
    }

    @ReactProp(name = "onTouchMove")
    public void setTouchMove(T t6, boolean z6) {
    }

    @ReactProp(name = "onTouchStart")
    public void setTouchStart(T t6, boolean z6) {
    }
}
