package com.facebook.react.uimanager;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import com.facebook.react.uimanager.events.Event;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class OnLayoutEvent extends Event<OnLayoutEvent> {
    public static final Companion Companion = new Companion(null);
    private static final r.e EVENTS_POOL;
    private int height;
    private int width;

    /* renamed from: x, reason: collision with root package name */
    private int f10971x;

    /* renamed from: y, reason: collision with root package name */
    private int f10972y;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OnLayoutEvent obtain(int i6, int i7, int i8, int i9, int i10) {
            return obtain(-1, i6, i7, i8, i9, i10);
        }

        private Companion() {
        }

        public final OnLayoutEvent obtain(int i6, int i7, int i8, int i9, int i10, int i11) {
            OnLayoutEvent onLayoutEvent = (OnLayoutEvent) OnLayoutEvent.EVENTS_POOL.acquire();
            if (onLayoutEvent == null) {
                onLayoutEvent = new OnLayoutEvent(null);
            }
            OnLayoutEvent onLayoutEvent2 = onLayoutEvent;
            onLayoutEvent2.init(i6, i7, i8, i9, i10, i11);
            return onLayoutEvent2;
        }
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("OnLayoutEvent", LegacyArchitectureLogLevel.WARNING);
        EVENTS_POOL = new r.e(20);
    }

    public /* synthetic */ OnLayoutEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final OnLayoutEvent obtain(int i6, int i7, int i8, int i9, int i10) {
        return Companion.obtain(i6, i7, i8, i9, i10);
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("x", PixelUtil.toDIPFromPixel(this.f10971x));
        readableMapBuilder.put("y", PixelUtil.toDIPFromPixel(this.f10972y));
        readableMapBuilder.put("width", PixelUtil.toDIPFromPixel(this.width));
        readableMapBuilder.put("height", PixelUtil.toDIPFromPixel(this.height));
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("layout", writableMapCreateMap);
        writableMapCreateMap2.putInt("target", getViewTag());
        return writableMapCreateMap2;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "topLayout";
    }

    public final int getHeight$ReactAndroid_release() {
        return this.height;
    }

    public final int getWidth$ReactAndroid_release() {
        return this.width;
    }

    public final int getX$ReactAndroid_release() {
        return this.f10971x;
    }

    public final int getY$ReactAndroid_release() {
        return this.f10972y;
    }

    protected final void init(int i6, int i7, int i8, int i9, int i10, int i11) {
        super.init(i6, i7);
        this.f10971x = i8;
        this.f10972y = i9;
        this.width = i10;
        this.height = i11;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void onDispose() {
        EVENTS_POOL.release(this);
    }

    public final void setHeight$ReactAndroid_release(int i6) {
        this.height = i6;
    }

    public final void setWidth$ReactAndroid_release(int i6) {
        this.width = i6;
    }

    public final void setX$ReactAndroid_release(int i6) {
        this.f10971x = i6;
    }

    public final void setY$ReactAndroid_release(int i6) {
        this.f10972y = i6;
    }

    private OnLayoutEvent() {
    }

    public static final OnLayoutEvent obtain(int i6, int i7, int i8, int i9, int i10, int i11) {
        return Companion.obtain(i6, i7, i8, i9, i10, i11);
    }

    @VisibleForTesting
    public static /* synthetic */ void getHeight$ReactAndroid_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getWidth$ReactAndroid_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getX$ReactAndroid_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getY$ReactAndroid_release$annotations() {
    }
}
