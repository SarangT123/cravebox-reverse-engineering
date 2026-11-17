package com.facebook.react.devsupport.perfmonitor;

import com.facebook.react.devsupport.interfaces.TracingState;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface PerfMonitorInspectorTargetBinding {
    TracingState getTracingState();

    boolean pauseAndAnalyzeBackgroundTrace();

    void resumeBackgroundTrace();

    void stopBackgroundTrace();
}
