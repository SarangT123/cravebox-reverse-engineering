package com.facebook.react;

import T4.AbstractC0390o;
import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.facebook.react.uimanager.ViewManager;
import h5.InterfaceC1569a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class LazyReactPackage implements ReactPackage {
    private static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.react.LazyReactPackage$getNativeModuleIterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterable<ModuleHolder>, InterfaceC1569a {
        final /* synthetic */ List<ModuleSpec> $nativeModules;
        final /* synthetic */ Map<String, ReactModuleInfo> $reactModuleInfoMap;

        AnonymousClass1(List<ModuleSpec> list, Map<String, ReactModuleInfo> map) {
            this.$nativeModules = list;
            this.$reactModuleInfoMap = map;
        }

        @Override // java.lang.Iterable
        public Iterator<ModuleHolder> iterator() {
            return new LazyReactPackage$getNativeModuleIterator$1$iterator$1(new kotlin.jvm.internal.y(), this.$nativeModules, this.$reactModuleInfoMap);
        }
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("LazyReactPackage", LegacyArchitectureLogLevel.ERROR);
    }

    @Override // com.facebook.react.ReactPackage
    public List<NativeModule> createNativeModules(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.m.f(reactContext, "reactContext");
        List listC = AbstractC0390o.c();
        for (ModuleSpec moduleSpec : getNativeModules(reactContext)) {
            C1.b.a(0L, "createNativeModule").c();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_START, moduleSpec.moduleName());
            try {
                Object obj = moduleSpec.provider().get();
                kotlin.jvm.internal.m.e(obj, "get(...)");
                NativeModule nativeModule = (NativeModule) obj;
                ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END);
                C1.b.b(0L).c();
                listC.add(nativeModule);
            } catch (Throwable th) {
                ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END);
                C1.b.b(0L).c();
                throw th;
            }
        }
        return AbstractC0390o.a(listC);
    }

    @Override // com.facebook.react.ReactPackage
    public List<ViewManager> createViewManagers(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.m.f(reactContext, "reactContext");
        List<ModuleSpec> viewManagers = getViewManagers(reactContext);
        if (viewManagers.isEmpty()) {
            return AbstractC0390o.i();
        }
        List listC = AbstractC0390o.c();
        Iterator<ModuleSpec> it = viewManagers.iterator();
        while (it.hasNext()) {
            Object obj = it.next().provider().get();
            kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type com.facebook.react.uimanager.ViewManager<in kotlin.Nothing, in kotlin.Nothing>");
            listC.add((ViewManager) obj);
        }
        return AbstractC0390o.a(listC);
    }

    public final Iterable<ModuleHolder> getNativeModuleIterator(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.m.f(reactContext, "reactContext");
        return new AnonymousClass1(getNativeModules(reactContext), getReactModuleInfoProvider().getReactModuleInfos());
    }

    protected abstract List<ModuleSpec> getNativeModules(ReactApplicationContext reactApplicationContext);

    public abstract ReactModuleInfoProvider getReactModuleInfoProvider();

    public List<ModuleSpec> getViewManagers(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.m.f(reactContext, "reactContext");
        return AbstractC0390o.i();
    }

    public final List<ModuleSpec> internal_getNativeModules$ReactAndroid_release(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.m.f(reactContext, "reactContext");
        return getNativeModules(reactContext);
    }
}
