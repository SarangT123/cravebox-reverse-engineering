package com.facebook.react;

import T4.E;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.ViewProps;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactAndroidHWInputDeviceHelper {
    private static final Companion Companion = new Companion(null);
    private static final Map<Integer, String> KEY_EVENTS_ACTIONS = E.j(S4.o.a(23, "select"), S4.o.a(66, "select"), S4.o.a(62, "select"), S4.o.a(85, "playPause"), S4.o.a(89, "rewind"), S4.o.a(90, "fastForward"), S4.o.a(86, "stop"), S4.o.a(87, "next"), S4.o.a(88, "previous"), S4.o.a(19, "up"), S4.o.a(22, ViewProps.RIGHT), S4.o.a(20, "down"), S4.o.a(21, ViewProps.LEFT), S4.o.a(165, "info"), S4.o.a(82, "menu"), S4.o.a(166, "channelUp"), S4.o.a(167, "channelDown"));
    private int lastFocusedViewId = -1;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void dispatchEvent(ReactContext reactContext, String str, int i6, int i7) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("eventType", str);
        writableNativeMap.putInt("eventKeyAction", i7);
        if (i6 != -1) {
            writableNativeMap.putInt("tag", i6);
        }
        reactContext.emitDeviceEvent("onHWKeyEvent", writableNativeMap);
    }

    static /* synthetic */ void dispatchEvent$default(ReactAndroidHWInputDeviceHelper reactAndroidHWInputDeviceHelper, ReactContext reactContext, String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 8) != 0) {
            i7 = -1;
        }
        reactAndroidHWInputDeviceHelper.dispatchEvent(reactContext, str, i6, i7);
    }

    public final void clearFocus(ReactContext context) {
        ReactAndroidHWInputDeviceHelper reactAndroidHWInputDeviceHelper;
        kotlin.jvm.internal.m.f(context, "context");
        int i6 = this.lastFocusedViewId;
        if (i6 != -1) {
            reactAndroidHWInputDeviceHelper = this;
            dispatchEvent$default(reactAndroidHWInputDeviceHelper, context, "blur", i6, 0, 8, null);
        } else {
            reactAndroidHWInputDeviceHelper = this;
        }
        reactAndroidHWInputDeviceHelper.lastFocusedViewId = -1;
    }

    public final void handleKeyEvent(KeyEvent ev, ReactContext context) {
        kotlin.jvm.internal.m.f(ev, "ev");
        kotlin.jvm.internal.m.f(context, "context");
        int keyCode = ev.getKeyCode();
        int action = ev.getAction();
        if (action == 1 || action == 0) {
            Map<Integer, String> map = KEY_EVENTS_ACTIONS;
            if (map.containsKey(Integer.valueOf(keyCode))) {
                dispatchEvent(context, map.get(Integer.valueOf(keyCode)), this.lastFocusedViewId, action);
            }
        }
    }

    public final void onFocusChanged(View newFocusedView, ReactContext context) {
        kotlin.jvm.internal.m.f(newFocusedView, "newFocusedView");
        kotlin.jvm.internal.m.f(context, "context");
        if (this.lastFocusedViewId == newFocusedView.getId()) {
            return;
        }
        int i6 = this.lastFocusedViewId;
        if (i6 != -1) {
            dispatchEvent$default(this, context, "blur", i6, 0, 8, null);
        }
        this.lastFocusedViewId = newFocusedView.getId();
        dispatchEvent$default(this, context, "focus", newFocusedView.getId(), 0, 8, null);
    }
}
