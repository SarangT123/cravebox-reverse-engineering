package com.facebook.react.uimanager;

import T4.AbstractC0390o;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.facebook.react.bridge.UiThreadUtil;
import g5.InterfaceC1490a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ViewManagerRegistry implements ComponentCallbacks2 {
    private final ViewManagerResolver viewManagerResolver;
    private final Map<String, ViewManager<?, ?>> viewManagersMap;

    public ViewManagerRegistry(ViewManagerResolver viewManagerResolver) {
        kotlin.jvm.internal.m.f(viewManagerResolver, "viewManagerResolver");
        this.viewManagersMap = new LinkedHashMap();
        this.viewManagerResolver = viewManagerResolver;
    }

    private final ViewManager<?, ?> getViewManagerFromResolver(String str) {
        ViewManagerResolver viewManagerResolver = this.viewManagerResolver;
        ViewManager<?, ?> viewManager = viewManagerResolver != null ? viewManagerResolver.getViewManager(str) : null;
        if (viewManager != null) {
            this.viewManagersMap.put(str, viewManager);
        }
        return viewManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v invalidate$lambda$9(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).invalidate();
        }
        return S4.v.f4429a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v onSurfaceStopped$lambda$6(List list, int i6) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).onSurfaceStopped(i6);
        }
        return S4.v.f4429a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v onTrimMemory$lambda$12(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).trimMemory();
        }
        return S4.v.f4429a;
    }

    public final synchronized ViewManager<?, ?> get(String className) {
        try {
            kotlin.jvm.internal.m.f(className, "className");
            ViewManager<?, ?> viewManager = this.viewManagersMap.get(className);
            if (viewManager != null) {
                return viewManager;
            }
            String str = "RCT" + className;
            ViewManager<?, ?> viewManager2 = this.viewManagersMap.get(str);
            if (viewManager2 != null) {
                return viewManager2;
            }
            if (this.viewManagerResolver == null) {
                throw new IllegalViewOperationException("No ViewManager found for class " + className);
            }
            ViewManager<?, ?> viewManagerFromResolver = getViewManagerFromResolver(className);
            if (viewManagerFromResolver != null) {
                return viewManagerFromResolver;
            }
            ViewManager<?, ?> viewManagerFromResolver2 = getViewManagerFromResolver(str);
            if (viewManagerFromResolver2 != null) {
                return viewManagerFromResolver2;
            }
            throw new IllegalViewOperationException("Can't find ViewManager '" + className + "' nor '" + str + "' in ViewManagerRegistry, existing names are: " + this.viewManagerResolver.getViewManagerNames());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ViewManager<?, ?> getViewManagerIfExists(String className) {
        kotlin.jvm.internal.m.f(className, "className");
        ViewManager<?, ?> viewManager = this.viewManagersMap.get(className);
        if (viewManager != null) {
            return viewManager;
        }
        return this.viewManagerResolver != null ? getViewManagerFromResolver(className) : null;
    }

    public final void invalidate() {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.viewManagersMap.values());
        }
        final InterfaceC1490a interfaceC1490a = new InterfaceC1490a() { // from class: com.facebook.react.uimanager.N
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return ViewManagerRegistry.invalidate$lambda$9(arrayList);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            interfaceC1490a.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.uimanager.O
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC1490a.invoke();
                }
            });
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.m.f(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(40);
    }

    public final void onSurfaceStopped(final int i6) {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.viewManagersMap.values());
        }
        final InterfaceC1490a interfaceC1490a = new InterfaceC1490a() { // from class: com.facebook.react.uimanager.S
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return ViewManagerRegistry.onSurfaceStopped$lambda$6(arrayList, i6);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            interfaceC1490a.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.uimanager.T
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC1490a.invoke();
                }
            });
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i6) {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.viewManagersMap.values());
        }
        final InterfaceC1490a interfaceC1490a = new InterfaceC1490a() { // from class: com.facebook.react.uimanager.P
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return ViewManagerRegistry.onTrimMemory$lambda$12(arrayList);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            interfaceC1490a.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.uimanager.Q
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC1490a.invoke();
                }
            });
        }
    }

    public ViewManagerRegistry(List<? extends ViewManager> viewManagerList) {
        kotlin.jvm.internal.m.f(viewManagerList, "viewManagerList");
        LinkedHashMap linkedHashMap = new LinkedHashMap(j5.d.c(T4.E.d(AbstractC0390o.q(viewManagerList, 10)), 16));
        for (Object obj : viewManagerList) {
            linkedHashMap.put(((ViewManager) obj).getName(), obj);
        }
        this.viewManagersMap = T4.E.t(linkedHashMap);
        this.viewManagerResolver = null;
    }

    public ViewManagerRegistry(Map<String, ? extends ViewManager<?, ?>> map) {
        Map<String, ViewManager<?, ?>> mapT;
        this.viewManagersMap = (map == null || (mapT = T4.E.t(map)) == null) ? new LinkedHashMap<>() : mapT;
        this.viewManagerResolver = null;
    }
}
