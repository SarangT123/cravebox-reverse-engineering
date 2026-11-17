package com.facebook.react.uimanager;

import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.TouchEvent;
import com.facebook.react.uimanager.events.TouchEventCoalescingKeyHelper;
import com.facebook.react.uimanager.events.TouchEventType;
import p1.AbstractC1798a;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class JSTouchDispatcher {
    private boolean childIsHandlingNativeGesture;
    private long gestureStartTime;
    private final float[] targetCoordinates;
    private int targetTag;
    private final TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper;
    private final ViewGroup viewGroup;

    public JSTouchDispatcher(ViewGroup viewGroup) {
        kotlin.jvm.internal.m.f(viewGroup, "viewGroup");
        this.viewGroup = viewGroup;
        this.targetTag = -1;
        this.targetCoordinates = new float[2];
        this.gestureStartTime = Long.MIN_VALUE;
        this.touchEventCoalescingKeyHelper = new TouchEventCoalescingKeyHelper();
    }

    private final void dispatchCancelEvent(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.targetTag == -1) {
            AbstractC1855a.I("ReactNative", "Can't cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?");
            return;
        }
        AbstractC1798a.b(!this.childIsHandlingNativeGesture, "Expected to not have already sent a cancel for this gesture");
        EventDispatcher eventDispatcher2 = (EventDispatcher) AbstractC1798a.c(eventDispatcher);
        TouchEvent.Companion companion = TouchEvent.Companion;
        int surfaceId = UIManagerHelper.getSurfaceId(this.viewGroup);
        int i6 = this.targetTag;
        TouchEventType touchEventType = TouchEventType.CANCEL;
        long j6 = this.gestureStartTime;
        float[] fArr = this.targetCoordinates;
        eventDispatcher2.dispatchEvent(companion.obtain(surfaceId, i6, touchEventType, motionEvent, j6, fArr[0], fArr[1], this.touchEventCoalescingKeyHelper));
    }

    private final int findTargetTagAndSetCoordinates(MotionEvent motionEvent) {
        return TouchTargetHelper.findTargetTagAndCoordinatesForTouch(motionEvent.getX(), motionEvent.getY(), this.viewGroup, this.targetCoordinates, null);
    }

    private final void markActiveTouchForTag(int i6, int i7, ReactContext reactContext) {
        UIManager uIManager;
        if (reactContext == null || (uIManager = UIManagerHelper.getUIManager(reactContext, 2)) == null) {
            return;
        }
        uIManager.markActiveTouchForTag(i6, i7);
    }

    private final void sweepActiveTouchForTag(int i6, int i7, ReactContext reactContext) {
        UIManager uIManager;
        if (reactContext == null || (uIManager = UIManagerHelper.getUIManager(reactContext, 2)) == null) {
            return;
        }
        uIManager.sweepActiveTouchForTag(i6, i7);
    }

    public final void handleTouchEvent(MotionEvent ev, EventDispatcher eventDispatcher) {
        kotlin.jvm.internal.m.f(ev, "ev");
        kotlin.jvm.internal.m.f(eventDispatcher, "eventDispatcher");
        handleTouchEvent(ev, eventDispatcher, null);
    }

    public final void onChildEndedNativeGesture(MotionEvent androidEvent, EventDispatcher eventDispatcher) {
        kotlin.jvm.internal.m.f(androidEvent, "androidEvent");
        kotlin.jvm.internal.m.f(eventDispatcher, "eventDispatcher");
        this.childIsHandlingNativeGesture = false;
    }

    public final void onChildStartedNativeGesture(MotionEvent androidEvent, EventDispatcher eventDispatcher) {
        kotlin.jvm.internal.m.f(androidEvent, "androidEvent");
        kotlin.jvm.internal.m.f(eventDispatcher, "eventDispatcher");
        onChildStartedNativeGesture(androidEvent, eventDispatcher, null);
    }

    public final void handleTouchEvent(MotionEvent ev, EventDispatcher eventDispatcher, ReactContext reactContext) {
        kotlin.jvm.internal.m.f(ev, "ev");
        kotlin.jvm.internal.m.f(eventDispatcher, "eventDispatcher");
        int action = ev.getAction() & 255;
        if (action == 0) {
            if (this.targetTag != -1) {
                AbstractC1855a.m("ReactNative", "Got DOWN touch before receiving UP or CANCEL from last gesture");
            }
            this.childIsHandlingNativeGesture = false;
            this.gestureStartTime = ev.getEventTime();
            this.targetTag = findTargetTagAndSetCoordinates(ev);
            markActiveTouchForTag(UIManagerHelper.getSurfaceId(this.viewGroup), this.targetTag, reactContext);
            TouchEvent.Companion companion = TouchEvent.Companion;
            int surfaceId = UIManagerHelper.getSurfaceId(this.viewGroup);
            int i6 = this.targetTag;
            TouchEventType touchEventType = TouchEventType.START;
            long j6 = this.gestureStartTime;
            float[] fArr = this.targetCoordinates;
            eventDispatcher.dispatchEvent(companion.obtain(surfaceId, i6, touchEventType, ev, j6, fArr[0], fArr[1], this.touchEventCoalescingKeyHelper));
            return;
        }
        if (this.childIsHandlingNativeGesture) {
            return;
        }
        int i7 = this.targetTag;
        if (i7 == -1) {
            AbstractC1855a.m("ReactNative", "Unexpected state: received touch event but didn't get starting ACTION_DOWN for this gesture before");
            return;
        }
        if (action == 1) {
            findTargetTagAndSetCoordinates(ev);
            int surfaceId2 = UIManagerHelper.getSurfaceId(this.viewGroup);
            TouchEvent.Companion companion2 = TouchEvent.Companion;
            int i8 = this.targetTag;
            TouchEventType touchEventType2 = TouchEventType.END;
            long j7 = this.gestureStartTime;
            float[] fArr2 = this.targetCoordinates;
            eventDispatcher.dispatchEvent(companion2.obtain(surfaceId2, i8, touchEventType2, ev, j7, fArr2[0], fArr2[1], this.touchEventCoalescingKeyHelper));
            sweepActiveTouchForTag(surfaceId2, this.targetTag, reactContext);
            this.targetTag = -1;
            this.gestureStartTime = Long.MIN_VALUE;
            return;
        }
        if (action == 2) {
            findTargetTagAndSetCoordinates(ev);
            TouchEvent.Companion companion3 = TouchEvent.Companion;
            int surfaceId3 = UIManagerHelper.getSurfaceId(this.viewGroup);
            int i9 = this.targetTag;
            TouchEventType touchEventType3 = TouchEventType.MOVE;
            long j8 = this.gestureStartTime;
            float[] fArr3 = this.targetCoordinates;
            eventDispatcher.dispatchEvent(companion3.obtain(surfaceId3, i9, touchEventType3, ev, j8, fArr3[0], fArr3[1], this.touchEventCoalescingKeyHelper));
            return;
        }
        if (action == 5) {
            TouchEvent.Companion companion4 = TouchEvent.Companion;
            int surfaceId4 = UIManagerHelper.getSurfaceId(this.viewGroup);
            int i10 = this.targetTag;
            TouchEventType touchEventType4 = TouchEventType.START;
            long j9 = this.gestureStartTime;
            float[] fArr4 = this.targetCoordinates;
            eventDispatcher.dispatchEvent(companion4.obtain(surfaceId4, i10, touchEventType4, ev, j9, fArr4[0], fArr4[1], this.touchEventCoalescingKeyHelper));
            return;
        }
        if (action == 6) {
            TouchEvent.Companion companion5 = TouchEvent.Companion;
            int surfaceId5 = UIManagerHelper.getSurfaceId(this.viewGroup);
            int i11 = this.targetTag;
            TouchEventType touchEventType5 = TouchEventType.END;
            long j10 = this.gestureStartTime;
            float[] fArr5 = this.targetCoordinates;
            eventDispatcher.dispatchEvent(companion5.obtain(surfaceId5, i11, touchEventType5, ev, j10, fArr5[0], fArr5[1], this.touchEventCoalescingKeyHelper));
            return;
        }
        if (action == 3) {
            if (this.touchEventCoalescingKeyHelper.hasCoalescingKey(ev.getDownTime())) {
                dispatchCancelEvent(ev, eventDispatcher);
            } else {
                AbstractC1855a.m("ReactNative", "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN");
            }
            sweepActiveTouchForTag(UIManagerHelper.getSurfaceId(this.viewGroup), this.targetTag, reactContext);
            this.targetTag = -1;
            this.gestureStartTime = Long.MIN_VALUE;
            return;
        }
        AbstractC1855a.I("ReactNative", "Warning : touch event was ignored. Action=" + action + " Target=" + i7);
    }

    @UnstableReactNativeAPI
    public final void onChildStartedNativeGesture(MotionEvent androidEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        kotlin.jvm.internal.m.f(androidEvent, "androidEvent");
        kotlin.jvm.internal.m.f(eventDispatcher, "eventDispatcher");
        if (this.childIsHandlingNativeGesture) {
            return;
        }
        dispatchCancelEvent(androidEvent, eventDispatcher);
        this.childIsHandlingNativeGesture = true;
        if (this.targetTag != -1 && ReactNativeFeatureFlags.sweepActiveTouchOnChildNativeGesturesAndroid()) {
            sweepActiveTouchForTag(UIManagerHelper.getSurfaceId(this.viewGroup), this.targetTag, reactContext);
        }
        this.targetTag = -1;
    }
}
