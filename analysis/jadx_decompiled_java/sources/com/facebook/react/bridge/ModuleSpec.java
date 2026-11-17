package com.facebook.react.bridge;

import com.facebook.react.module.annotations.ReactModule;
import javax.inject.Provider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ModuleSpec {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ModuleSpec";
    private final String name;
    private final Provider provider;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ModuleSpec nativeModuleSpec(Class<? extends NativeModule> type, Provider provider) {
            kotlin.jvm.internal.m.f(type, "type");
            kotlin.jvm.internal.m.f(provider, "provider");
            ReactModule reactModule = (ReactModule) type.getAnnotation(ReactModule.class);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (reactModule != null) {
                return new ModuleSpec(provider, reactModule.name(), defaultConstructorMarker);
            }
            AbstractC1855a.I(ModuleSpec.TAG, "Could not find @ReactModule annotation on " + type.getName() + ". Creating the module eagerly to get the name. Consider adding the annotation.");
            Object obj = provider.get();
            kotlin.jvm.internal.m.e(obj, "get(...)");
            return new ModuleSpec(provider, ((NativeModule) obj).getName(), defaultConstructorMarker);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ModuleSpec viewManagerSpec(Provider provider) {
            kotlin.jvm.internal.m.f(provider, "provider");
            return new ModuleSpec(provider, null, 2, 0 == true ? 1 : 0);
        }

        private Companion() {
        }

        public final ModuleSpec nativeModuleSpec(String className, Provider provider) {
            kotlin.jvm.internal.m.f(className, "className");
            kotlin.jvm.internal.m.f(provider, "provider");
            return new ModuleSpec(provider, className, null);
        }
    }

    public /* synthetic */ ModuleSpec(Provider provider, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(provider, str);
    }

    public static final ModuleSpec nativeModuleSpec(Class<? extends NativeModule> cls, Provider provider) {
        return Companion.nativeModuleSpec(cls, provider);
    }

    public static final ModuleSpec viewManagerSpec(Provider provider) {
        return Companion.viewManagerSpec(provider);
    }

    public final String getName() {
        return this.name;
    }

    public final Provider getProvider() {
        return this.provider;
    }

    public final String moduleName() {
        return this.name;
    }

    public final Provider provider() {
        return this.provider;
    }

    private ModuleSpec(Provider provider, String str) {
        this.provider = provider;
        this.name = str;
    }

    public static final ModuleSpec nativeModuleSpec(String str, Provider provider) {
        return Companion.nativeModuleSpec(str, provider);
    }

    /* synthetic */ ModuleSpec(Provider provider, String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(provider, (i6 & 2) != 0 ? null : str);
    }
}
