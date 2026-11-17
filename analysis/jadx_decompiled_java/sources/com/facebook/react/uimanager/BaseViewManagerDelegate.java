package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class BaseViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode>> implements ViewManagerDelegate<T> {
    protected final U mViewManager;

    public BaseViewManagerDelegate(U mViewManager) {
        kotlin.jvm.internal.m.f(mViewManager, "mViewManager");
        this.mViewManager = mViewManager;
    }

    @Override // com.facebook.react.uimanager.ViewManagerDelegate
    /* renamed from: receiveCommand */
    public void kotlinCompat$receiveCommand(T view, String commandName, ReadableArray args) {
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(commandName, "commandName");
        kotlin.jvm.internal.m.f(args, "args");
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
    @Override // com.facebook.react.uimanager.ViewManagerDelegate
    /* renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object obj) {
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(propName, "propName");
        switch (propName.hashCode()) {
            case -2018402664:
                if (propName.equals(ViewProps.MIX_BLEND_MODE)) {
                    this.mViewManager.setMixBlendMode(view, (String) obj);
                    break;
                }
                break;
            case -1898517556:
                if (propName.equals(ViewProps.ON_POINTER_ENTER_CAPTURE)) {
                    Boolean bool = (Boolean) obj;
                    this.mViewManager.setPointerEnterCapture(view, bool != null ? bool.booleanValue() : false);
                    break;
                }
                break;
            case -1721943862:
                if (propName.equals(ViewProps.TRANSLATE_X)) {
                    Double d6 = (Double) obj;
                    this.mViewManager.setTranslateX(view, d6 != null ? (float) d6.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -1721943861:
                if (propName.equals(ViewProps.TRANSLATE_Y)) {
                    Double d7 = (Double) obj;
                    this.mViewManager.setTranslateY(view, d7 != null ? (float) d7.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -1589741021:
                if (propName.equals(ViewProps.SHADOW_COLOR)) {
                    U u6 = this.mViewManager;
                    Context context = view.getContext();
                    kotlin.jvm.internal.m.e(context, "getContext(...)");
                    u6.setShadowColor(view, ColorPropConverter.getColor(obj, context, 0));
                    break;
                }
                break;
            case -1489432511:
                if (propName.equals(ViewProps.OUTLINE_COLOR)) {
                    this.mViewManager.setOutlineColor(view, (Integer) obj);
                    break;
                }
                break;
            case -1474494833:
                if (propName.equals(ViewProps.OUTLINE_STYLE)) {
                    this.mViewManager.setOutlineStyle(view, (String) obj);
                    break;
                }
                break;
            case -1471148380:
                if (propName.equals(ViewProps.OUTLINE_WIDTH)) {
                    Double d8 = (Double) obj;
                    this.mViewManager.setOutlineWidth(view, d8 != null ? (float) d8.doubleValue() : com.facebook.yoga.g.f11147b);
                    break;
                }
                break;
            case -1351902487:
                if (propName.equals(ViewProps.ON_CLICK)) {
                    Boolean bool2 = (Boolean) obj;
                    this.mViewManager.setClick(view, bool2 != null ? bool2.booleanValue() : false);
                    break;
                }
                break;
            case -1274492040:
                if (propName.equals(ViewProps.FILTER)) {
                    this.mViewManager.setFilter(view, (ReadableArray) obj);
                    break;
                }
                break;
            case -1267206133:
                if (propName.equals(ViewProps.OPACITY)) {
                    Double d9 = (Double) obj;
                    this.mViewManager.setOpacity(view, d9 != null ? (float) d9.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -1247970794:
                if (propName.equals(ViewProps.ON_POINTER_OUT_CAPTURE)) {
                    Boolean bool3 = (Boolean) obj;
                    this.mViewManager.setPointerOutCapture(view, bool3 != null ? bool3.booleanValue() : false);
                    break;
                }
                break;
            case -1228066334:
                if (propName.equals(ViewProps.BORDER_TOP_LEFT_RADIUS)) {
                    Double d10 = (Double) obj;
                    this.mViewManager.setBorderTopLeftRadius(view, d10 != null ? (float) d10.doubleValue() : com.facebook.yoga.g.f11147b);
                    break;
                }
                break;
            case -1219666915:
                if (propName.equals(ViewProps.ON_CLICK_CAPTURE)) {
                    Boolean bool4 = (Boolean) obj;
                    this.mViewManager.setClickCapture(view, bool4 != null ? bool4.booleanValue() : false);
                    break;
                }
                break;
            case -1036769289:
                if (propName.equals(ViewProps.ON_POINTER_MOVE_CAPTURE)) {
                    Boolean bool5 = (Boolean) obj;
                    this.mViewManager.setPointerMoveCapture(view, bool5 != null ? bool5.booleanValue() : false);
                    break;
                }
                break;
            case -994557277:
                if (propName.equals(ViewProps.SCREEN_READER_FOCUSABLE)) {
                    Boolean bool6 = (Boolean) obj;
                    this.mViewManager.setScreenReaderFocusable(view, bool6 != null ? bool6.booleanValue() : false);
                    break;
                }
                break;
            case -908189618:
                if (propName.equals(ViewProps.SCALE_X)) {
                    Double d11 = (Double) obj;
                    this.mViewManager.setScaleX(view, d11 != null ? (float) d11.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -908189617:
                if (propName.equals(ViewProps.SCALE_Y)) {
                    Double d12 = (Double) obj;
                    this.mViewManager.setScaleY(view, d12 != null ? (float) d12.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -877170387:
                if (propName.equals(ViewProps.TEST_ID)) {
                    this.mViewManager.setTestId(view, (String) obj);
                    break;
                }
                break;
            case -781597262:
                if (propName.equals(ViewProps.TRANSFORM_ORIGIN)) {
                    this.mViewManager.setTransformOrigin(view, (ReadableArray) obj);
                    break;
                }
                break;
            case -731417480:
                if (propName.equals(ViewProps.Z_INDEX)) {
                    Double d13 = (Double) obj;
                    this.mViewManager.setZIndex(view, d13 != null ? (float) d13.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -112141555:
                if (propName.equals(ViewProps.ON_POINTER_LEAVE_CAPTURE)) {
                    Boolean bool7 = (Boolean) obj;
                    this.mViewManager.setPointerLeaveCapture(view, bool7 != null ? bool7.booleanValue() : false);
                    break;
                }
                break;
            case -101663499:
                if (propName.equals(ViewProps.ACCESSIBILITY_HINT)) {
                    this.mViewManager.setAccessibilityHint(view, (String) obj);
                    break;
                }
                break;
            case -101359900:
                if (propName.equals(ViewProps.ACCESSIBILITY_ROLE)) {
                    this.mViewManager.setAccessibilityRole(view, (String) obj);
                    break;
                }
                break;
            case -80891667:
                if (propName.equals(ViewProps.RENDER_TO_HARDWARE_TEXTURE)) {
                    Boolean bool8 = (Boolean) obj;
                    this.mViewManager.setRenderToHardwareTexture(view, bool8 != null ? bool8.booleanValue() : false);
                    break;
                }
                break;
            case -40300674:
                if (propName.equals(ViewProps.ROTATION)) {
                    Double d14 = (Double) obj;
                    this.mViewManager.setRotation(view, d14 != null ? (float) d14.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -4379043:
                if (propName.equals(ViewProps.ELEVATION)) {
                    Double d15 = (Double) obj;
                    this.mViewManager.setElevation(view, d15 != null ? (float) d15.doubleValue() : 0.0f);
                    break;
                }
                break;
            case 3506294:
                if (propName.equals(ViewProps.ROLE)) {
                    this.mViewManager.setRole(view, (String) obj);
                    break;
                }
                break;
            case 17941018:
                if (propName.equals(ViewProps.ON_POINTER_ENTER)) {
                    Boolean bool9 = (Boolean) obj;
                    this.mViewManager.setPointerEnter(view, bool9 != null ? bool9.booleanValue() : false);
                    break;
                }
                break;
            case 24119801:
                if (propName.equals(ViewProps.ON_POINTER_LEAVE)) {
                    Boolean bool10 = (Boolean) obj;
                    this.mViewManager.setPointerLeave(view, bool10 != null ? bool10.booleanValue() : false);
                    break;
                }
                break;
            case 36255470:
                if (propName.equals(ViewProps.ACCESSIBILITY_LIVE_REGION)) {
                    this.mViewManager.setAccessibilityLiveRegion(view, (String) obj);
                    break;
                }
                break;
            case 132353428:
                if (propName.equals(ViewProps.ON_POINTER_OVER_CAPTURE)) {
                    Boolean bool11 = (Boolean) obj;
                    this.mViewManager.setPointerOverCapture(view, bool11 != null ? bool11.booleanValue() : false);
                    break;
                }
                break;
            case 317346576:
                if (propName.equals(ViewProps.ON_POINTER_OUT)) {
                    Boolean bool12 = (Boolean) obj;
                    this.mViewManager.setPointerOut(view, bool12 != null ? bool12.booleanValue() : false);
                    break;
                }
                break;
            case 333432965:
                if (propName.equals(ViewProps.BORDER_TOP_RIGHT_RADIUS)) {
                    Double d16 = (Double) obj;
                    this.mViewManager.setBorderTopRightRadius(view, d16 != null ? (float) d16.doubleValue() : com.facebook.yoga.g.f11147b);
                    break;
                }
                break;
            case 581268560:
                if (propName.equals(ViewProps.BORDER_BOTTOM_LEFT_RADIUS)) {
                    Double d17 = (Double) obj;
                    this.mViewManager.setBorderBottomLeftRadius(view, d17 != null ? (float) d17.doubleValue() : com.facebook.yoga.g.f11147b);
                    break;
                }
                break;
            case 588239831:
                if (propName.equals(ViewProps.BORDER_BOTTOM_RIGHT_RADIUS)) {
                    Double d18 = (Double) obj;
                    this.mViewManager.setBorderBottomRightRadius(view, d18 != null ? (float) d18.doubleValue() : com.facebook.yoga.g.f11147b);
                    break;
                }
                break;
            case 743055051:
                if (propName.equals(ViewProps.BOX_SHADOW)) {
                    this.mViewManager.setBoxShadow(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 746986311:
                if (propName.equals(ViewProps.IMPORTANT_FOR_ACCESSIBILITY)) {
                    this.mViewManager.setImportantForAccessibility(view, (String) obj);
                    break;
                }
                break;
            case 1052666732:
                if (propName.equals(ViewProps.TRANSFORM)) {
                    this.mViewManager.setTransform(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 1146842694:
                if (propName.equals(ViewProps.ACCESSIBILITY_LABEL)) {
                    this.mViewManager.setAccessibilityLabel(view, (String) obj);
                    break;
                }
                break;
            case 1153872867:
                if (propName.equals(ViewProps.ACCESSIBILITY_STATE)) {
                    this.mViewManager.setViewState(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1156088003:
                if (propName.equals(ViewProps.ACCESSIBILITY_VALUE)) {
                    this.mViewManager.setAccessibilityValue(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1247744079:
                if (propName.equals(ViewProps.ON_POINTER_MOVE)) {
                    Boolean bool13 = (Boolean) obj;
                    this.mViewManager.setPointerMove(view, bool13 != null ? bool13.booleanValue() : false);
                    break;
                }
                break;
            case 1247809874:
                if (propName.equals(ViewProps.ON_POINTER_OVER)) {
                    Boolean bool14 = (Boolean) obj;
                    this.mViewManager.setPointerOver(view, bool14 != null ? bool14.booleanValue() : false);
                    break;
                }
                break;
            case 1287124693:
                if (propName.equals(ViewProps.BACKGROUND_COLOR)) {
                    U u7 = this.mViewManager;
                    Context context2 = view.getContext();
                    kotlin.jvm.internal.m.e(context2, "getContext(...)");
                    u7.setBackgroundColor(view, ColorPropConverter.getColor(obj, context2, 0));
                    break;
                }
                break;
            case 1349188574:
                if (propName.equals(ViewProps.BORDER_RADIUS)) {
                    Double d19 = (Double) obj;
                    this.mViewManager.setBorderRadius(view, d19 != null ? (float) d19.doubleValue() : com.facebook.yoga.g.f11147b);
                    break;
                }
                break;
            case 1407295349:
                if (propName.equals(ViewProps.OUTLINE_OFFSET)) {
                    Double d20 = (Double) obj;
                    this.mViewManager.setOutlineOffset(view, d20 != null ? (float) d20.doubleValue() : com.facebook.yoga.g.f11147b);
                    break;
                }
                break;
            case 1505602511:
                if (propName.equals(ViewProps.ACCESSIBILITY_ACTIONS)) {
                    this.mViewManager.setAccessibilityActions(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 1761903244:
                if (propName.equals(ViewProps.ACCESSIBILITY_COLLECTION)) {
                    this.mViewManager.setAccessibilityCollection(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1865277756:
                if (propName.equals(ViewProps.ACCESSIBILITY_LABELLED_BY)) {
                    this.mViewManager.setAccessibilityLabelledBy(view, new DynamicFromObject(obj));
                    break;
                }
                break;
            case 1993034687:
                if (propName.equals(ViewProps.ACCESSIBILITY_COLLECTION_ITEM)) {
                    this.mViewManager.setAccessibilityCollectionItem(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 2045685618:
                if (propName.equals(ViewProps.NATIVE_ID)) {
                    this.mViewManager.setNativeId(view, (String) obj);
                    break;
                }
                break;
        }
    }
}
