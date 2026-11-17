package com.facebook.react.devsupport.inspector;

import com.facebook.jni.HybridData;
import com.facebook.soloader.SoLoader;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class InspectorNetworkRequestListener {
    public static final Companion Companion = new Companion(null);

    @InterfaceC1858a
    private final HybridData mHybridData;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        SoLoader.t("reactnativejni");
    }

    public InspectorNetworkRequestListener(HybridData mHybridData) {
        m.f(mHybridData, "mHybridData");
        this.mHybridData = mHybridData;
    }

    public final native void onCompletion();

    public final native void onData(String str);

    public final native void onError(String str);

    public final native void onHeaders(int i6, Map<String, String> map);
}
