package com.facebook.react;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.module.model.ReactModuleInfo;
import h5.InterfaceC1569a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class LazyReactPackage$getNativeModuleIterator$1$iterator$1 implements Iterator<ModuleHolder>, InterfaceC1569a {
    final /* synthetic */ List<ModuleSpec> $nativeModules;
    final /* synthetic */ kotlin.jvm.internal.y $position;
    final /* synthetic */ Map<String, ReactModuleInfo> $reactModuleInfoMap;

    LazyReactPackage$getNativeModuleIterator$1$iterator$1(kotlin.jvm.internal.y yVar, List<ModuleSpec> list, Map<String, ReactModuleInfo> map) {
        this.$position = yVar;
        this.$nativeModules = list;
        this.$reactModuleInfoMap = map;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.$position.f16179m < this.$nativeModules.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public ModuleHolder next() {
        List<ModuleSpec> list = this.$nativeModules;
        kotlin.jvm.internal.y yVar = this.$position;
        int i6 = yVar.f16179m;
        yVar.f16179m = i6 + 1;
        ModuleSpec moduleSpec = list.get(i6);
        String strModuleName = moduleSpec.moduleName();
        ReactModuleInfo reactModuleInfo = this.$reactModuleInfoMap.get(strModuleName);
        if (reactModuleInfo != null) {
            return new ModuleHolder(reactModuleInfo, moduleSpec.provider());
        }
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_START, strModuleName);
        try {
            Object obj = moduleSpec.provider().get();
            kotlin.jvm.internal.m.e(obj, "get(...)");
            NativeModule nativeModule = (NativeModule) obj;
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END);
            return new ModuleHolder(nativeModule);
        } catch (Throwable th) {
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END);
            throw th;
        }
    }
}
