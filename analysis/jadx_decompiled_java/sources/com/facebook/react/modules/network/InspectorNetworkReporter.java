package com.facebook.react.modules.network;

import com.facebook.soloader.SoLoader;
import java.util.Map;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class InspectorNetworkReporter {
    public static final InspectorNetworkReporter INSTANCE = new InspectorNetworkReporter();

    static {
        SoLoader.t("react_devsupportjni");
    }

    private InspectorNetworkReporter() {
    }

    public static final native boolean isDebuggingEnabled();

    public static final void maybeStoreResponseBody(String requestId, String body, boolean z6) {
        m.f(requestId, "requestId");
        m.f(body, "body");
        if (isDebuggingEnabled()) {
            maybeStoreResponseBodyImpl(requestId, body, z6);
        }
    }

    public static final native void maybeStoreResponseBodyImpl(String str, String str2, boolean z6);

    public static final void maybeStoreResponseBodyIncremental(String requestId, String data) {
        m.f(requestId, "requestId");
        m.f(data, "data");
        if (isDebuggingEnabled()) {
            maybeStoreResponseBodyIncrementalImpl(requestId, data);
        }
    }

    public static final native void maybeStoreResponseBodyIncrementalImpl(String str, String str2);

    public static final native void reportConnectionTiming(String str, Map<String, String> map);

    public static final void reportDataReceived(String requestId, String data) {
        m.f(requestId, "requestId");
        m.f(data, "data");
        if (isDebuggingEnabled()) {
            reportDataReceivedImpl(requestId, AbstractC1715h.t(data).length);
        }
    }

    public static final native void reportDataReceivedImpl(String str, int i6);

    public static final native void reportRequestFailed(String str, boolean z6);

    public static final native void reportRequestStart(String str, String str2, String str3, Map<String, String> map, String str4, long j6);

    public static final native void reportResponseEnd(String str, long j6);

    public static final native void reportResponseStart(String str, String str2, int i6, Map<String, String> map, long j6);
}
