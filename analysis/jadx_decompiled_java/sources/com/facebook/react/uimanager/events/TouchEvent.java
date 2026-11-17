package com.facebook.react.uimanager.events;

import android.view.MotionEvent;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.uimanager.common.ViewUtil;
import com.facebook.react.uimanager.events.TouchEventType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import p1.AbstractC1798a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TouchEvent extends Event<TouchEvent> {
    private static final int TOUCH_EVENTS_POOL_SIZE = 3;
    public static final long UNSET = Long.MIN_VALUE;
    private short coalescingKey;
    private MotionEvent motionEvent;
    private TouchEventType touchEventType;
    private float viewX;
    private float viewY;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = TouchEvent.class.getSimpleName();
    private static final r.e EVENTS_POOL = new r.e(3);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TouchEvent obtain(int i6, TouchEventType touchEventType, MotionEvent motionEvent, long j6, float f6, float f7, TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper) {
            m.f(touchEventCoalescingKeyHelper, "touchEventCoalescingKeyHelper");
            return obtain(-1, i6, touchEventType, (MotionEvent) AbstractC1798a.c(motionEvent), j6, f6, f7, touchEventCoalescingKeyHelper);
        }

        private Companion() {
        }

        public final TouchEvent obtain(int i6, int i7, TouchEventType touchEventType, MotionEvent motionEvent, long j6, float f6, float f7, TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper) {
            m.f(touchEventCoalescingKeyHelper, "touchEventCoalescingKeyHelper");
            TouchEvent touchEvent = (TouchEvent) TouchEvent.EVENTS_POOL.acquire();
            if (touchEvent == null) {
                touchEvent = new TouchEvent(null);
            }
            TouchEvent touchEvent2 = touchEvent;
            Object objC = AbstractC1798a.c(motionEvent);
            m.e(objC, "assertNotNull(...)");
            touchEvent2.init(i6, i7, touchEventType, (MotionEvent) objC, j6, f6, f7, touchEventCoalescingKeyHelper);
            return touchEvent2;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TouchEventType.values().length];
            try {
                iArr[TouchEventType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TouchEventType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TouchEventType.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TouchEventType.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ TouchEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void init(int i6, int i7, TouchEventType touchEventType, MotionEvent motionEvent, long j6, float f6, float f7, TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper) {
        super.init(i6, i7, motionEvent.getEventTime());
        short coalescingKey = 0;
        SoftAssertions.assertCondition(j6 != Long.MIN_VALUE, "Gesture start time must be initialized");
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            touchEventCoalescingKeyHelper.addCoalescingKey(j6);
        } else if (action == 1) {
            touchEventCoalescingKeyHelper.removeCoalescingKey(j6);
        } else if (action == 2) {
            coalescingKey = touchEventCoalescingKeyHelper.getCoalescingKey(j6);
        } else if (action == 3) {
            touchEventCoalescingKeyHelper.removeCoalescingKey(j6);
        } else if (action == 5 || action == 6) {
            touchEventCoalescingKeyHelper.incrementCoalescingKey(j6);
        }
        this.motionEvent = MotionEvent.obtain(motionEvent);
        this.touchEventType = touchEventType;
        this.coalescingKey = coalescingKey;
        this.viewX = f6;
        this.viewY = f7;
    }

    public static final TouchEvent obtain(int i6, int i7, TouchEventType touchEventType, MotionEvent motionEvent, long j6, float f6, float f7, TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper) {
        return Companion.obtain(i6, i7, touchEventType, motionEvent, j6, f6, f7, touchEventCoalescingKeyHelper);
    }

    private final boolean verifyMotionEvent() {
        if (this.motionEvent != null) {
            return true;
        }
        String TAG2 = TAG;
        m.e(TAG2, "TAG");
        ReactSoftExceptionLogger.logSoftException(TAG2, new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
        return false;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public boolean canCoalesce() {
        TouchEventType touchEventType = (TouchEventType) AbstractC1798a.c(this.touchEventType);
        int i6 = touchEventType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[touchEventType.ordinal()];
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            return false;
        }
        if (i6 == 4) {
            return true;
        }
        throw new RuntimeException("Unknown touch event type: " + this.touchEventType);
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void dispatch(RCTEventEmitter rctEventEmitter) {
        m.f(rctEventEmitter, "rctEventEmitter");
        if (verifyMotionEvent()) {
            TouchesHelper.sendTouchesLegacy(rctEventEmitter, this);
        }
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void dispatchModern(RCTModernEventEmitter rctEventEmitter) {
        m.f(rctEventEmitter, "rctEventEmitter");
        if (verifyMotionEvent()) {
            int uIManagerType = ViewUtil.getUIManagerType(getViewTag(), getSurfaceId());
            if (uIManagerType == 1) {
                TouchesHelper.sendTouchesLegacy(rctEventEmitter, this);
            } else {
                if (uIManagerType != 2) {
                    return;
                }
                TouchesHelper.sendTouchEvent(rctEventEmitter, this);
            }
        }
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return this.coalescingKey;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public int getEventCategory() {
        TouchEventType touchEventType = this.touchEventType;
        if (touchEventType == null) {
            return 2;
        }
        int i6 = WhenMappings.$EnumSwitchMapping$0[touchEventType.ordinal()];
        if (i6 == 1) {
            return 0;
        }
        if (i6 == 2 || i6 == 3) {
            return 1;
        }
        if (i6 == 4) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        TouchEventType.Companion companion = TouchEventType.Companion;
        Object objC = AbstractC1798a.c(this.touchEventType);
        m.e(objC, "assertNotNull(...)");
        return companion.getJSEventName((TouchEventType) objC);
    }

    public final MotionEvent getMotionEvent() {
        Object objC = AbstractC1798a.c(this.motionEvent);
        m.e(objC, "assertNotNull(...)");
        return (MotionEvent) objC;
    }

    public final TouchEventType getTouchEventType() {
        Object objC = AbstractC1798a.c(this.touchEventType);
        m.e(objC, "assertNotNull(...)");
        return (TouchEventType) objC;
    }

    public final float getViewX() {
        return this.viewX;
    }

    public final float getViewY() {
        return this.viewY;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void onDispose() {
        MotionEvent motionEvent = this.motionEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.motionEvent = null;
        try {
            EVENTS_POOL.release(this);
        } catch (IllegalStateException e6) {
            String TAG2 = TAG;
            m.e(TAG2, "TAG");
            ReactSoftExceptionLogger.logSoftException(TAG2, e6);
        }
    }

    private TouchEvent() {
    }

    public static final TouchEvent obtain(int i6, TouchEventType touchEventType, MotionEvent motionEvent, long j6, float f6, float f7, TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper) {
        return Companion.obtain(i6, touchEventType, motionEvent, j6, f6, f7, touchEventCoalescingKeyHelper);
    }
}
