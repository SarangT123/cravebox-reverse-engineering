package com.facebook.react.uimanager;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ThemedReactContext extends ReactContext {
    private final String moduleName;
    private final ReactApplicationContext reactApplicationContext;
    private final int surfaceId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedReactContext(ReactApplicationContext reactApplicationContext, Context base, String str, int i6) {
        super(base);
        kotlin.jvm.internal.m.f(reactApplicationContext, "reactApplicationContext");
        kotlin.jvm.internal.m.f(base, "base");
        this.reactApplicationContext = reactApplicationContext;
        this.moduleName = str;
        this.surfaceId = i6;
        initializeFromOther(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void addLifecycleEventListener(LifecycleEventListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        this.reactApplicationContext.addLifecycleEventListener(listener);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void destroy() {
        this.reactApplicationContext.destroy();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public CatalystInstance getCatalystInstance() {
        return this.reactApplicationContext.getCatalystInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public Activity getCurrentActivity() {
        return this.reactApplicationContext.getCurrentActivity();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public UIManager getFabricUIManager() {
        return this.reactApplicationContext.getFabricUIManager();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public CallInvokerHolder getJSCallInvokerHolder() {
        return this.reactApplicationContext.getJSCallInvokerHolder();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public <T extends JavaScriptModule> T getJSModule(Class<T> jsInterface) {
        kotlin.jvm.internal.m.f(jsInterface, "jsInterface");
        T t6 = (T) this.reactApplicationContext.getJSModule(jsInterface);
        kotlin.jvm.internal.m.e(t6, "getJSModule(...)");
        return t6;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public JavaScriptContextHolder getJavaScriptContextHolder() {
        return this.reactApplicationContext.getJavaScriptContextHolder();
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public <T extends NativeModule> T getNativeModule(Class<T> nativeModuleInterface) {
        kotlin.jvm.internal.m.f(nativeModuleInterface, "nativeModuleInterface");
        return (T) this.reactApplicationContext.getNativeModule(nativeModuleInterface);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public Collection<NativeModule> getNativeModules() {
        return this.reactApplicationContext.getNativeModules();
    }

    public final ReactApplicationContext getReactApplicationContext() {
        return this.reactApplicationContext;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public String getSourceURL() {
        return this.reactApplicationContext.getSourceURL();
    }

    public final String getSurfaceID() {
        return this.moduleName;
    }

    public final int getSurfaceId() {
        return this.surfaceId;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void handleException(Exception exc) {
        this.reactApplicationContext.handleException(exc);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasActiveCatalystInstance() {
        return this.reactApplicationContext.hasActiveCatalystInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasActiveReactInstance() {
        return this.reactApplicationContext.hasActiveCatalystInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasCatalystInstance() {
        return this.reactApplicationContext.hasCatalystInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasCurrentActivity() {
        return this.reactApplicationContext.hasCurrentActivity();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public <T extends NativeModule> boolean hasNativeModule(Class<T> nativeModuleInterface) {
        kotlin.jvm.internal.m.f(nativeModuleInterface, "nativeModuleInterface");
        return this.reactApplicationContext.hasNativeModule(nativeModuleInterface);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasReactInstance() {
        return this.reactApplicationContext.hasReactInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean isBridgeless() {
        return this.reactApplicationContext.isBridgeless();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void registerSegment(int i6, String str, Callback callback) {
        this.reactApplicationContext.registerSegment(i6, str, callback);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void removeLifecycleEventListener(LifecycleEventListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        this.reactApplicationContext.removeLifecycleEventListener(listener);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public NativeModule getNativeModule(String moduleName) {
        kotlin.jvm.internal.m.f(moduleName, "moduleName");
        return this.reactApplicationContext.getNativeModule(moduleName);
    }

    public /* synthetic */ ThemedReactContext(ReactApplicationContext reactApplicationContext, Context context, String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, context, (i6 & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemedReactContext(ReactApplicationContext reactApplicationContext, Context base, String str) {
        this(reactApplicationContext, base, str, -1);
        kotlin.jvm.internal.m.f(reactApplicationContext, "reactApplicationContext");
        kotlin.jvm.internal.m.f(base, "base");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemedReactContext(ReactApplicationContext reactApplicationContext, Context base) {
        this(reactApplicationContext, base, null, -1);
        kotlin.jvm.internal.m.f(reactApplicationContext, "reactApplicationContext");
        kotlin.jvm.internal.m.f(base, "base");
    }
}
