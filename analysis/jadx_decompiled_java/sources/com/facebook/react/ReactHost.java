package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.DevMenuConfiguration;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.interfaces.TaskInterface;
import com.facebook.react.interfaces.fabric.ReactSurface;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import g5.InterfaceC1490a;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface ReactHost {
    static /* synthetic */ TaskInterface destroy$default(ReactHost reactHost, String str, Exception exc, Function1 function1, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroy");
        }
        if ((i6 & 4) != 0) {
            function1 = new Function1() { // from class: com.facebook.react.i
                @Override // kotlin.jvm.functions.Function1
                public final Object d(Object obj2) {
                    return ReactHost.destroy$lambda$0(((Boolean) obj2).booleanValue());
                }
            };
        }
        return reactHost.destroy(str, exc, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static S4.v destroy$lambda$0(boolean z6) {
        return S4.v.f4429a;
    }

    static /* synthetic */ void setBundleSource$default(ReactHost reactHost, String str, String str2, Function1 function1, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBundleSource");
        }
        if ((i6 & 4) != 0) {
            function1 = new Function1() { // from class: com.facebook.react.j
                @Override // kotlin.jvm.functions.Function1
                public final Object d(Object obj2) {
                    return ReactHost.setBundleSource$lambda$1((Map) obj2);
                }
            };
        }
        reactHost.setBundleSource(str, str2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Map setBundleSource$lambda$1(Map it) {
        kotlin.jvm.internal.m.f(it, "it");
        return it;
    }

    void addBeforeDestroyListener(InterfaceC1490a interfaceC1490a);

    void addReactInstanceEventListener(ReactInstanceEventListener reactInstanceEventListener);

    ReactSurface createSurface(Context context, String str, Bundle bundle);

    TaskInterface<Void> destroy(String str, Exception exc);

    TaskInterface<Void> destroy(String str, Exception exc, Function1 function1);

    ReactContext getCurrentReactContext();

    DevSupportManager getDevSupportManager();

    LifecycleState getLifecycleState();

    MemoryPressureRouter getMemoryPressureRouter();

    ReactQueueConfiguration getReactQueueConfiguration();

    void invalidate();

    void onActivityResult(Activity activity, int i6, int i7, Intent intent);

    boolean onBackPressed();

    void onConfigurationChanged(Context context);

    void onHostDestroy();

    void onHostDestroy(Activity activity);

    void onHostLeaveHint(Activity activity);

    void onHostPause();

    void onHostPause(Activity activity);

    void onHostResume(Activity activity);

    void onHostResume(Activity activity, DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler);

    void onNewIntent(Intent intent);

    void onWindowFocusChange(boolean z6);

    TaskInterface<Void> reload(String str);

    void removeBeforeDestroyListener(InterfaceC1490a interfaceC1490a);

    void removeReactInstanceEventListener(ReactInstanceEventListener reactInstanceEventListener);

    default void setBundleSource(String filePath) {
        kotlin.jvm.internal.m.f(filePath, "filePath");
    }

    default void setDevMenuConfiguration(DevMenuConfiguration config) {
        kotlin.jvm.internal.m.f(config, "config");
    }

    TaskInterface<Void> start();

    default void setBundleSource(String debugServerHost, String moduleName, Function1 queryMapper) {
        kotlin.jvm.internal.m.f(debugServerHost, "debugServerHost");
        kotlin.jvm.internal.m.f(moduleName, "moduleName");
        kotlin.jvm.internal.m.f(queryMapper, "queryMapper");
    }
}
