package com.facebook.react.module.model;

import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactModuleInfo {
    public static final Companion Companion = new Companion(null);
    private final boolean canOverrideExistingModule;
    private final String className;
    private final boolean isCxxModule;
    private final boolean isTurboModule;
    private final String name;
    private final boolean needsEagerInit;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean classIsTurboModule(Class<?> clazz) {
            m.f(clazz, "clazz");
            return TurboModule.class.isAssignableFrom(clazz);
        }

        private Companion() {
        }
    }

    public ReactModuleInfo(String name, String className, boolean z6, boolean z7, boolean z8, boolean z9) {
        m.f(name, "name");
        m.f(className, "className");
        this.name = name;
        this.className = className;
        this.canOverrideExistingModule = z6;
        this.needsEagerInit = z7;
        this.isCxxModule = z8;
        this.isTurboModule = z9;
    }

    public static final boolean classIsTurboModule(Class<?> cls) {
        return Companion.classIsTurboModule(cls);
    }

    public final boolean canOverrideExistingModule() {
        return this.canOverrideExistingModule;
    }

    public final String className() {
        return this.className;
    }

    public final boolean isCxxModule() {
        return this.isCxxModule;
    }

    public final boolean isTurboModule() {
        return this.isTurboModule;
    }

    public final String name() {
        return this.name;
    }

    public final boolean needsEagerInit() {
        return this.needsEagerInit;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReactModuleInfo(String name, String className, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this(name, className, z6, z7, z9, z10);
        m.f(name, "name");
        m.f(className, "className");
    }
}
