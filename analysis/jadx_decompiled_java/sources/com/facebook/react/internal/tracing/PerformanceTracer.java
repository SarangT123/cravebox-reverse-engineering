package com.facebook.react.internal.tracing;

import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.soloader.SoLoader;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class PerformanceTracer {
    public static final PerformanceTracer INSTANCE = new PerformanceTracer();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    @InterfaceC1858a
    public interface TracingStateCallback {
        @InterfaceC1858a
        void onTracingStateChanged(boolean z6);
    }

    static {
        SoLoader.t("react_performancetracerjni");
    }

    private PerformanceTracer() {
    }

    @InterfaceC1858a
    public static final native boolean isTracing();

    @InterfaceC1858a
    public static final native void reportMark(String str, long j6, ReadableNativeMap readableNativeMap);

    @InterfaceC1858a
    public static final native void reportMeasure(String str, long j6, long j7, ReadableNativeMap readableNativeMap);

    @InterfaceC1858a
    public static final native void reportTimeStamp(String str, long j6, long j7, String str2, String str3, String str4);

    @InterfaceC1858a
    public static final native int subscribeToTracingStateChanges(TracingStateCallback tracingStateCallback);

    @InterfaceC1858a
    public static final native void unsubscribeFromTracingStateChanges(int i6);
}
