package com.facebook.react.views.virtual.viewexperimental;

import android.graphics.Rect;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.virtual.VirtualViewMode;
import com.facebook.react.views.virtual.VirtualViewModeChangeEmitter;
import com.facebook.react.views.virtual.VirtualViewModeChangeEvent;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class VirtualViewEventEmitter implements VirtualViewModeChangeEmitter {
    private final EventDispatcher dispatcher;
    private final int surfaceId;
    private final int viewId;

    public VirtualViewEventEmitter(int i6, int i7, EventDispatcher dispatcher) {
        m.f(dispatcher, "dispatcher");
        this.viewId = i6;
        this.surfaceId = i7;
        this.dispatcher = dispatcher;
    }

    @Override // com.facebook.react.views.virtual.VirtualViewModeChangeEmitter
    public void emitModeChange(VirtualViewMode mode, Rect targetRect, Rect thresholdRect, boolean z6) {
        m.f(mode, "mode");
        m.f(targetRect, "targetRect");
        m.f(thresholdRect, "thresholdRect");
        this.dispatcher.dispatchEvent(new VirtualViewModeChangeEvent(this.surfaceId, this.viewId, mode, targetRect, thresholdRect, z6));
    }
}
