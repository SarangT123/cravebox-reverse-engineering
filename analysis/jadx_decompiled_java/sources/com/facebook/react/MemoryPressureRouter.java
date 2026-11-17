package com.facebook.react;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.facebook.react.bridge.MemoryPressureListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class MemoryPressureRouter implements ComponentCallbacks2 {
    private final CopyOnWriteArrayList<MemoryPressureListener> listeners;

    public MemoryPressureRouter(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.listeners = new CopyOnWriteArrayList<>();
        context.getApplicationContext().registerComponentCallbacks(this);
    }

    private final void dispatchMemoryPressure(int i6) {
        Iterator<MemoryPressureListener> it = this.listeners.iterator();
        kotlin.jvm.internal.m.e(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().handleMemoryPressure(i6);
        }
    }

    public final void addMemoryPressureListener(MemoryPressureListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        if (this.listeners.contains(listener)) {
            return;
        }
        this.listeners.add(listener);
    }

    public final void destroy(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        context.getApplicationContext().unregisterComponentCallbacks(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.m.f(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i6) {
        dispatchMemoryPressure(i6);
    }

    public final void removeMemoryPressureListener(MemoryPressureListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        this.listeners.remove(listener);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }
}
