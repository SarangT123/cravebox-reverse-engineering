package com.facebook.react.fabric;

import android.annotation.SuppressLint;
import com.facebook.jni.HybridClassBase;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.RuntimeScheduler;
import com.facebook.react.fabric.events.EventBeatManager;
import com.facebook.react.uimanager.PixelUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@SuppressLint({"MissingNativeLoadLibrary"})
@InterfaceC1858a
/* loaded from: classes.dex */
public final class FabricUIManagerBinding extends HybridClassBase {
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
        FabricSoLoader.staticInit();
    }

    public FabricUIManagerBinding() {
        initHybrid();
    }

    private final native void initHybrid();

    private final native void installFabricUIManager(RuntimeExecutor runtimeExecutor, RuntimeScheduler runtimeScheduler, FabricUIManager fabricUIManager, EventBeatManager eventBeatManager, ComponentFactory componentFactory);

    private final native void uninstallFabricUIManager();

    public final native void drainPreallocateViewsQueue();

    public final native void driveCxxAnimations();

    public final native int findNextFocusableElement(int i6, int i7, int i8);

    public final native int[] getRelativeAncestorList(int i6, int i7);

    public final void register(RuntimeExecutor runtimeExecutor, RuntimeScheduler runtimeScheduler, FabricUIManager fabricUIManager, EventBeatManager eventBeatManager, ComponentFactory componentFactory) {
        m.f(runtimeExecutor, "runtimeExecutor");
        m.f(runtimeScheduler, "runtimeScheduler");
        m.f(fabricUIManager, "fabricUIManager");
        m.f(eventBeatManager, "eventBeatManager");
        m.f(componentFactory, "componentFactory");
        fabricUIManager.setBinding(this);
        installFabricUIManager(runtimeExecutor, runtimeScheduler, fabricUIManager, eventBeatManager, componentFactory);
        setPixelDensity(PixelUtil.getDisplayMetricDensity());
    }

    public final native void reportMount(int i6);

    public final native void setConstraints(int i6, float f6, float f7, float f8, float f9, float f10, float f11, boolean z6, boolean z7);

    public final native void setPixelDensity(float f6);

    public final native void startSurface(int i6, String str, NativeMap nativeMap);

    public final native void startSurfaceWithConstraints(int i6, String str, NativeMap nativeMap, float f6, float f7, float f8, float f9, float f10, float f11, boolean z6, boolean z7);

    public final native void startSurfaceWithSurfaceHandler(int i6, SurfaceHandlerBinding surfaceHandlerBinding, boolean z6);

    public final native void stopSurface(int i6);

    public final native void stopSurfaceWithSurfaceHandler(SurfaceHandlerBinding surfaceHandlerBinding);

    public final void unregister() {
        uninstallFabricUIManager();
    }
}
