package com.facebook.react.fabric.mounting.mountitems;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.StateWrapper;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class MountItemFactory {
    public static final MountItemFactory INSTANCE = new MountItemFactory();

    private MountItemFactory() {
    }

    public static final MountItem createDestroyViewMountItem(int i6, int i7) {
        return new DestroyUnmountedViewMountItem(i6, i7);
    }

    public static final DispatchCommandMountItem createDispatchCommandMountItem(int i6, int i7, int i8, ReadableArray commandArgs) {
        m.f(commandArgs, "commandArgs");
        return new DispatchIntCommandMountItem(i6, i7, i8, commandArgs);
    }

    public static final MountItem createIntBufferBatchMountItem(int i6, int[] intBuf, Object[] objBuf, int i7) {
        m.f(intBuf, "intBuf");
        m.f(objBuf, "objBuf");
        return new IntBufferBatchMountItem(i6, intBuf, objBuf, i7);
    }

    public static final MountItem createPreAllocateViewMountItem(int i6, int i7, String component, ReadableMap readableMap, StateWrapper stateWrapper, boolean z6) {
        m.f(component, "component");
        return new PreAllocateViewMountItem(i6, i7, component, readableMap, stateWrapper, z6);
    }

    public static final MountItem createSendAccessibilityEventMountItem(int i6, int i7, int i8) {
        return new SendAccessibilityEventMountItem(i6, i7, i8);
    }

    public static final DispatchCommandMountItem createDispatchCommandMountItem(int i6, int i7, String commandId, ReadableArray commandArgs) {
        m.f(commandId, "commandId");
        m.f(commandArgs, "commandArgs");
        return new DispatchStringCommandMountItem(i6, i7, commandId, commandArgs);
    }
}
