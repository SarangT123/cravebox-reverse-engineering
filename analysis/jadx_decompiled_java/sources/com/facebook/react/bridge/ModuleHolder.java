package com.facebook.react.bridge;

import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.module.model.ReactModuleInfo;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Provider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class ModuleHolder {
    private static final Companion Companion = new Companion(null);
    private static final AtomicInteger instanceKeyCounter = new AtomicInteger(1);
    private boolean initializable;
    private final int instanceKey;
    private NativeModule internalModule;
    private boolean isCreating;
    private boolean isInitializing;
    private final String name;
    private Provider provider;
    private final ReactModuleInfo reactModuleInfo;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ModuleHolder(ReactModuleInfo moduleInfo, Provider provider) {
        kotlin.jvm.internal.m.f(moduleInfo, "moduleInfo");
        kotlin.jvm.internal.m.f(provider, "provider");
        this.instanceKey = instanceKeyCounter.getAndIncrement();
        this.name = moduleInfo.name();
        this.provider = provider;
        this.reactModuleInfo = moduleInfo;
        if (moduleInfo.needsEagerInit()) {
            this.internalModule = create();
        }
    }

    private final NativeModule create() {
        boolean z6 = false;
        SoftAssertions.assertCondition(this.internalModule == null, "Creating an already created module.");
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_START, this.name, this.instanceKey);
        C1.b.a(0L, "ModuleHolder.createModule").b(StackTraceHelper.NAME_KEY, this.name).c();
        C0.c.a().b(D0.a.f297f, "NativeModule init: %s", this.name);
        try {
            Provider provider = this.provider;
            if (provider == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Object obj = provider.get();
            kotlin.jvm.internal.m.e(obj, "get(...)");
            NativeModule nativeModule = (NativeModule) obj;
            this.provider = null;
            synchronized (this) {
                try {
                    this.internalModule = nativeModule;
                    if (this.initializable && !this.isInitializing) {
                        z6 = true;
                    }
                    S4.v vVar = S4.v.f4429a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z6) {
                doInitialize(nativeModule);
            }
            return nativeModule;
        } finally {
        }
    }

    private final void doInitialize(NativeModule nativeModule) {
        boolean z6;
        C1.b.a(0L, "ModuleHolder.initialize").b(StackTraceHelper.NAME_KEY, this.name).c();
        ReactMarker.logMarker(ReactMarkerConstants.INITIALIZE_MODULE_START, this.name, this.instanceKey);
        try {
            synchronized (this) {
                try {
                    if (!this.initializable || this.isInitializing) {
                        z6 = false;
                    } else {
                        z6 = true;
                        this.isInitializing = true;
                    }
                    S4.v vVar = S4.v.f4429a;
                } finally {
                }
            }
            if (z6) {
                if (nativeModule != null) {
                    nativeModule.initialize();
                }
                synchronized (this) {
                    this.isInitializing = false;
                }
            }
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.INITIALIZE_MODULE_END, this.name, this.instanceKey);
            C1.b.b(0L).c();
        }
    }

    public final synchronized void destroy() {
        NativeModule nativeModule = this.internalModule;
        if (nativeModule != null) {
            nativeModule.invalidate();
        }
    }

    public final boolean getCanOverrideExistingModule() {
        return this.reactModuleInfo.canOverrideExistingModule();
    }

    public final String getClassName() {
        return this.reactModuleInfo.className();
    }

    @InterfaceC1858a
    public final NativeModule getModule() {
        boolean z6;
        NativeModule nativeModule;
        synchronized (this) {
            try {
                NativeModule nativeModule2 = this.internalModule;
                if (nativeModule2 != null) {
                    return nativeModule2;
                }
                if (this.isCreating) {
                    z6 = false;
                } else {
                    z6 = true;
                    this.isCreating = true;
                }
                S4.v vVar = S4.v.f4429a;
                if (z6) {
                    NativeModule nativeModuleCreate = create();
                    synchronized (this) {
                        this.isCreating = false;
                        kotlin.jvm.internal.m.d(this, "null cannot be cast to non-null type java.lang.Object");
                        notifyAll();
                    }
                    return nativeModuleCreate;
                }
                synchronized (this) {
                    while (true) {
                        nativeModule = this.internalModule;
                        if (nativeModule != null || !this.isCreating) {
                            break;
                        }
                        try {
                            kotlin.jvm.internal.m.d(this, "null cannot be cast to non-null type java.lang.Object");
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                    if (nativeModule == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                }
                return nativeModule;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC1858a
    public final String getName() {
        return this.name;
    }

    public final synchronized boolean hasInstance$ReactAndroid_release() {
        return this.internalModule != null;
    }

    public final boolean isCxxModule() {
        return this.reactModuleInfo.isCxxModule();
    }

    public final boolean isTurboModule() {
        return this.reactModuleInfo.isTurboModule();
    }

    public final void markInitializable$ReactAndroid_release() {
        boolean z6;
        NativeModule nativeModule;
        synchronized (this) {
            z6 = true;
            try {
                this.initializable = true;
                nativeModule = this.internalModule;
                if (nativeModule == null) {
                    z6 = false;
                    nativeModule = null;
                } else if (this.isInitializing) {
                    throw new IllegalStateException("Check failed.");
                }
                S4.v vVar = S4.v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            if (nativeModule == null) {
                throw new IllegalStateException("Required value was null.");
            }
            doInitialize(nativeModule);
        }
    }

    public ModuleHolder(NativeModule nativeModule) {
        kotlin.jvm.internal.m.f(nativeModule, "nativeModule");
        this.instanceKey = instanceKeyCounter.getAndIncrement();
        String name = nativeModule.getName();
        kotlin.jvm.internal.m.e(name, "getName(...)");
        this.name = name;
        String name2 = nativeModule.getName();
        kotlin.jvm.internal.m.e(name2, "getName(...)");
        String simpleName = nativeModule.getClass().getSimpleName();
        kotlin.jvm.internal.m.e(simpleName, "getSimpleName(...)");
        this.reactModuleInfo = new ReactModuleInfo(name2, simpleName, nativeModule.canOverrideExistingModule(), true, CxxModuleWrapper.class.isAssignableFrom(nativeModule.getClass()), ReactModuleInfo.Companion.classIsTurboModule(nativeModule.getClass()));
        this.internalModule = nativeModule;
        C0.c.a().b(D0.a.f297f, "NativeModule init: %s", name);
    }
}
