package com.facebook.react.bridge;

import com.facebook.jni.HybridData;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public class CxxModuleWrapperBase implements NativeModule {
    private static final Companion Companion = new Companion(null);

    @InterfaceC1858a
    private HybridData mHybridData;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        ReactNativeJNISoLoader.staticInit();
        LegacyArchitectureLogger.assertLegacyArchitecture("CxxModuleWrapperBase", LegacyArchitectureLogLevel.WARNING);
    }

    protected CxxModuleWrapperBase(HybridData mHybridData) {
        kotlin.jvm.internal.m.f(mHybridData, "mHybridData");
        this.mHybridData = mHybridData;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public boolean canOverrideExistingModule() {
        return false;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public native String getName();

    @Override // com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.mHybridData.resetNative();
    }

    protected final void resetModule(HybridData hd) {
        kotlin.jvm.internal.m.f(hd, "hd");
        HybridData hybridData = this.mHybridData;
        if (hd != hybridData) {
            hybridData.resetNative();
            this.mHybridData = hd;
        }
    }

    @Override // com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
    }
}
