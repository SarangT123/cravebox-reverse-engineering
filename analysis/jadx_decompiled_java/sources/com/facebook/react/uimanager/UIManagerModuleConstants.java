package com.facebook.react.uimanager;

import android.widget.ImageView;
import com.facebook.react.uimanager.events.TouchEventType;
import com.facebook.react.views.textinput.ReactContentSizeChangedEvent;
import com.facebook.react.views.textinput.ReactTextChangedEvent;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class UIManagerModuleConstants {
    public static final UIManagerModuleConstants INSTANCE = new UIManagerModuleConstants();
    public static final Map<String, Object> bubblingEventTypeConstants;
    public static final Map<String, Object> constants;
    public static final Map<String, Object> directEventTypeConstants;

    static {
        S4.j jVarA = S4.o.a(ReactTextChangedEvent.EVENT_NAME, T4.E.e(S4.o.a("phasedRegistrationNames", T4.E.j(S4.o.a("bubbled", "onChange"), S4.o.a("captured", "onChangeCapture")))));
        S4.j jVarA2 = S4.o.a("topSelect", T4.E.e(S4.o.a("phasedRegistrationNames", T4.E.j(S4.o.a("bubbled", "onSelect"), S4.o.a("captured", "onSelectCapture")))));
        TouchEventType.Companion companion = TouchEventType.Companion;
        bubblingEventTypeConstants = T4.E.j(jVarA, jVarA2, S4.o.a(companion.getJSEventName(TouchEventType.START), T4.E.e(S4.o.a("phasedRegistrationNames", T4.E.j(S4.o.a("bubbled", "onTouchStart"), S4.o.a("captured", "onTouchStartCapture"))))), S4.o.a(companion.getJSEventName(TouchEventType.MOVE), T4.E.e(S4.o.a("phasedRegistrationNames", T4.E.j(S4.o.a("bubbled", "onTouchMove"), S4.o.a("captured", "onTouchMoveCapture"))))), S4.o.a(companion.getJSEventName(TouchEventType.END), T4.E.e(S4.o.a("phasedRegistrationNames", T4.E.j(S4.o.a("bubbled", "onTouchEnd"), S4.o.a("captured", "onTouchEndCapture"))))), S4.o.a(companion.getJSEventName(TouchEventType.CANCEL), T4.E.e(S4.o.a("phasedRegistrationNames", T4.E.j(S4.o.a("bubbled", "onTouchCancel"), S4.o.a("captured", "onTouchCancelCapture"))))));
        directEventTypeConstants = T4.E.j(S4.o.a(ReactContentSizeChangedEvent.EVENT_NAME, T4.E.e(S4.o.a("registrationName", "onContentSizeChange"))), S4.o.a("topLayout", T4.E.e(S4.o.a("registrationName", "onLayout"))), S4.o.a("topLoadingError", T4.E.e(S4.o.a("registrationName", "onLoadingError"))), S4.o.a("topLoadingFinish", T4.E.e(S4.o.a("registrationName", "onLoadingFinish"))), S4.o.a("topLoadingStart", T4.E.e(S4.o.a("registrationName", "onLoadingStart"))), S4.o.a("topSelectionChange", T4.E.e(S4.o.a("registrationName", "onSelectionChange"))), S4.o.a("topMessage", T4.E.e(S4.o.a("registrationName", "onMessage"))), S4.o.a("topScrollBeginDrag", T4.E.e(S4.o.a("registrationName", "onScrollBeginDrag"))), S4.o.a("topScrollEndDrag", T4.E.e(S4.o.a("registrationName", "onScrollEndDrag"))), S4.o.a("topScroll", T4.E.e(S4.o.a("registrationName", "onScroll"))), S4.o.a("topMomentumScrollBegin", T4.E.e(S4.o.a("registrationName", "onMomentumScrollBegin"))), S4.o.a("topMomentumScrollEnd", T4.E.e(S4.o.a("registrationName", "onMomentumScrollEnd"))));
        constants = T4.E.j(S4.o.a("UIView", T4.E.e(S4.o.a("ContentMode", T4.E.j(S4.o.a("ScaleAspectFit", Integer.valueOf(ImageView.ScaleType.FIT_CENTER.ordinal())), S4.o.a("ScaleAspectFill", Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal())), S4.o.a("ScaleAspectCenter", Integer.valueOf(ImageView.ScaleType.CENTER_INSIDE.ordinal())))))), S4.o.a("StyleConstants", T4.E.e(S4.o.a("PointerEventsValues", T4.E.j(S4.o.a(ViewProps.NONE, Integer.valueOf(PointerEvents.NONE.ordinal())), S4.o.a("boxNone", Integer.valueOf(PointerEvents.BOX_NONE.ordinal())), S4.o.a("boxOnly", Integer.valueOf(PointerEvents.BOX_ONLY.ordinal())), S4.o.a("unspecified", Integer.valueOf(PointerEvents.AUTO.ordinal())))))), S4.o.a("AccessibilityEventTypes", T4.E.j(S4.o.a("typeWindowStateChanged", 32), S4.o.a("typeViewFocused", 8), S4.o.a("typeViewClicked", 1))));
    }

    private UIManagerModuleConstants() {
    }
}
