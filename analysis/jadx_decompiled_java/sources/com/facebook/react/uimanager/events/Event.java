package com.facebook.react.uimanager.events;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.SystemClock;
import com.facebook.react.uimanager.events.Event;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class Event<T extends Event<T>> {
    private static final Companion Companion = new Companion(null);
    private static int uniqueIdCounter;
    private EventAnimationDriverMatchSpec eventAnimationDriverMatchSpecCached;
    private boolean isInitialized;
    private int surfaceId;
    private long timestampMs;
    private final int uniqueID;
    private int viewTag;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface EventAnimationDriverMatchSpec {
        boolean match(int i6, String str);
    }

    protected Event() {
        int i6 = uniqueIdCounter;
        uniqueIdCounter = i6 + 1;
        this.uniqueID = i6;
    }

    public boolean canCoalesce() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Event<?> coalesce(Event<?> event) {
        return this.timestampMs >= (event != null ? event.timestampMs : 0L) ? this : event;
    }

    public void dispatch(RCTEventEmitter rctEventEmitter) {
        m.f(rctEventEmitter, "rctEventEmitter");
        rctEventEmitter.receiveEvent(this.viewTag, internal_getEventNameCompat(), getEventData());
    }

    public void dispatchModern(RCTModernEventEmitter rctEventEmitter) {
        m.f(rctEventEmitter, "rctEventEmitter");
        int i6 = this.surfaceId;
        if (i6 != -1) {
            rctEventEmitter.receiveEvent(i6, this.viewTag, internal_getEventNameCompat(), canCoalesce(), getCoalescingKey(), getEventData(), getEventCategory());
        } else {
            dispatch(rctEventEmitter);
        }
    }

    public final void dispose() {
        this.isInitialized = false;
        onDispose();
    }

    protected boolean experimental_isSynchronous() {
        return false;
    }

    public short getCoalescingKey() {
        return (short) 0;
    }

    public EventAnimationDriverMatchSpec getEventAnimationDriverMatchSpec() {
        if (this.eventAnimationDriverMatchSpecCached == null) {
            this.eventAnimationDriverMatchSpecCached = new EventAnimationDriverMatchSpec(this) { // from class: com.facebook.react.uimanager.events.Event$eventAnimationDriverMatchSpec$1
                final /* synthetic */ Event<T> this$0;

                {
                    this.this$0 = this;
                }

                @Override // com.facebook.react.uimanager.events.Event.EventAnimationDriverMatchSpec
                public boolean match(int i6, String eventNameRhs) {
                    m.f(eventNameRhs, "eventNameRhs");
                    return this.this$0.getViewTag() == i6 && m.b(this.this$0.internal_getEventNameCompat(), eventNameRhs);
                }
            };
        }
        return this.eventAnimationDriverMatchSpecCached;
    }

    protected int getEventCategory() {
        return 2;
    }

    protected WritableMap getEventData() {
        return null;
    }

    public abstract String getEventName();

    public final int getSurfaceId() {
        return this.surfaceId;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public final int getUniqueID() {
        return this.uniqueID;
    }

    public final int getViewTag() {
        return this.viewTag;
    }

    protected final void init(int i6) {
        init(-1, i6);
    }

    public final boolean internal_experimental_isSynchronous$ReactAndroid_release() {
        return experimental_isSynchronous();
    }

    public final int internal_getEventCategory$ReactAndroid_release() {
        return getEventCategory();
    }

    public final WritableMap internal_getEventData$ReactAndroid_release() {
        return getEventData();
    }

    public final String internal_getEventNameCompat() {
        return getEventName();
    }

    public final boolean isInitialized() {
        return this.isInitialized;
    }

    protected final void init(int i6, int i7, long j6) {
        this.surfaceId = i6;
        this.viewTag = i7;
        this.timestampMs = j6;
        this.isInitialized = true;
    }

    protected Event(int i6) {
        int i7 = uniqueIdCounter;
        uniqueIdCounter = i7 + 1;
        this.uniqueID = i7;
        init(i6);
    }

    protected Event(int i6, int i7) {
        int i8 = uniqueIdCounter;
        uniqueIdCounter = i8 + 1;
        this.uniqueID = i8;
        init(i6, i7);
    }

    protected final void init(int i6, int i7) {
        init(i6, i7, SystemClock.uptimeMillis());
    }

    public void onDispose() {
    }
}
