package com.facebook.react.bridge;

import com.facebook.jni.HybridClassBase;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public abstract class NativeMap extends HybridClassBase {
    private static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        ReactNativeJniCommonSoLoader.staticInit();
    }

    public native String toString();
}
