package com.facebook.react.fabric;

import com.facebook.jni.HybridClassBase;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.fabric.mounting.LayoutMetricsConversions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class SurfaceHandlerBinding extends HybridClassBase {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int DISPLAY_MODE_HIDDEN = 2;

    @Deprecated
    public static final int DISPLAY_MODE_SUSPENDED = 1;

    @Deprecated
    public static final int DISPLAY_MODE_VISIBLE = 0;
    private static final int NO_SURFACE_ID = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        FabricSoLoader.staticInit();
    }

    public SurfaceHandlerBinding(String moduleName) {
        m.f(moduleName, "moduleName");
        initHybrid(0, moduleName);
    }

    private final native String _getModuleName();

    private final native int _getSurfaceId();

    private final native boolean _isRunning();

    private final native void initHybrid(int i6, String str);

    private final native void setDisplayMode(int i6);

    private final native void setLayoutConstraintsNative(float f6, float f7, float f8, float f9, float f10, float f11, boolean z6, boolean z7, float f12, float f13);

    public final String getModuleName() {
        return _getModuleName();
    }

    public final int getSurfaceId() {
        return _getSurfaceId();
    }

    public final boolean isRunning() {
        return _isRunning();
    }

    public final void setLayoutConstraints(int i6, int i7, int i8, int i9, boolean z6, boolean z7, float f6, float f7) {
        LayoutMetricsConversions.Companion companion = LayoutMetricsConversions.Companion;
        setLayoutConstraintsNative(companion.getMinSize(i6) / f6, companion.getMaxSize(i6) / f6, companion.getMinSize(i7) / f6, companion.getMaxSize(i7) / f6, i8 / f6, i9 / f6, z6, z7, f6, f7);
    }

    public final void setMountable(boolean z6) {
        setDisplayMode(!z6 ? 1 : 0);
    }

    public final native void setProps(NativeMap nativeMap);
}
