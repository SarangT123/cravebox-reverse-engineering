package com.facebook.react;

import T4.AbstractC0390o;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface ReactPackage {
    default List<NativeModule> createNativeModules(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.m.f(reactContext, "reactContext");
        return AbstractC0390o.i();
    }

    List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext);

    default NativeModule getModule(String name, ReactApplicationContext reactContext) {
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(reactContext, "reactContext");
        return null;
    }
}
