package com.facebook.react.views.virtual;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class VirtualViewModeChangeEvent extends Event<VirtualViewModeChangeEvent> {
    private final VirtualViewMode mode;
    private final boolean synchronous;
    private final ReadableMap targetRectAsMap;
    private final ReadableMap thresholdRectAsMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualViewModeChangeEvent(int i6, int i7, VirtualViewMode mode, Rect targetRect, Rect thresholdRect, boolean z6) {
        super(i6, i7);
        m.f(mode, "mode");
        m.f(targetRect, "targetRect");
        m.f(thresholdRect, "thresholdRect");
        this.mode = mode;
        this.synchronous = z6;
        this.targetRectAsMap = VirtualViewModeChangeEventKt.toReadableMap(targetRect);
        this.thresholdRectAsMap = VirtualViewModeChangeEventKt.toReadableMap(thresholdRect);
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected boolean experimental_isSynchronous() {
        return this.synchronous;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("mode", this.mode.getValue());
        writableMapCreateMap.putMap("targetRect", this.targetRectAsMap);
        writableMapCreateMap.putMap("thresholdRect", this.thresholdRectAsMap);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "modeChange";
    }
}
