package com.facebook.react;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.jstasks.HeadlessJsTaskConfig;
import com.facebook.react.jstasks.HeadlessJsTaskContext;
import com.facebook.react.jstasks.HeadlessJsTaskEventListener;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class HeadlessJsTaskService extends Service implements HeadlessJsTaskEventListener {
    public static final Companion Companion = new Companion(null);
    private static PowerManager.WakeLock wakeLock;
    private final Set<Integer> activeTasks = new CopyOnWriteArraySet();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"WakelockTimeout"})
        public final void acquireWakeLockNow(Context context) {
            PowerManager.WakeLock wakeLock;
            kotlin.jvm.internal.m.f(context, "context");
            if (HeadlessJsTaskService.wakeLock == null || !((wakeLock = HeadlessJsTaskService.wakeLock) == null || wakeLock.isHeld())) {
                Object systemService = context.getSystemService("power");
                kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, HeadlessJsTaskService.class.getCanonicalName());
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire();
                HeadlessJsTaskService.wakeLock = wakeLockNewWakeLock;
            }
        }

        private Companion() {
        }
    }

    @SuppressLint({"WakelockTimeout"})
    public static final void acquireWakeLockNow(Context context) {
        Companion.acquireWakeLockNow(context);
    }

    private final void createReactContextAndScheduleTask(final HeadlessJsTaskConfig headlessJsTaskConfig) {
        if (!ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            final ReactInstanceManager reactInstanceManager = getReactNativeHost().getReactInstanceManager();
            kotlin.jvm.internal.m.e(reactInstanceManager, "getReactInstanceManager(...)");
            reactInstanceManager.addReactInstanceEventListener(new ReactInstanceEventListener() { // from class: com.facebook.react.HeadlessJsTaskService.createReactContextAndScheduleTask.2
                @Override // com.facebook.react.ReactInstanceEventListener
                public void onReactContextInitialized(ReactContext context) {
                    kotlin.jvm.internal.m.f(context, "context");
                    HeadlessJsTaskService.this.invokeStartTask(context, headlessJsTaskConfig);
                    reactInstanceManager.removeReactInstanceEventListener(this);
                }
            });
            reactInstanceManager.createReactContextInBackground();
            return;
        }
        final ReactHost reactHost = getReactHost();
        if (reactHost == null) {
            throw new IllegalStateException("Required value was null.");
        }
        reactHost.addReactInstanceEventListener(new ReactInstanceEventListener() { // from class: com.facebook.react.HeadlessJsTaskService.createReactContextAndScheduleTask.1
            @Override // com.facebook.react.ReactInstanceEventListener
            public void onReactContextInitialized(ReactContext context) {
                kotlin.jvm.internal.m.f(context, "context");
                HeadlessJsTaskService.this.invokeStartTask(context, headlessJsTaskConfig);
                reactHost.removeReactInstanceEventListener(this);
            }
        });
        reactHost.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeStartTask(ReactContext reactContext, final HeadlessJsTaskConfig headlessJsTaskConfig) {
        final HeadlessJsTaskContext companion = HeadlessJsTaskContext.Companion.getInstance(reactContext);
        companion.addTaskEventListener(this);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.d
            @Override // java.lang.Runnable
            public final void run() {
                HeadlessJsTaskService.invokeStartTask$lambda$0(companion, headlessJsTaskConfig, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeStartTask$lambda$0(HeadlessJsTaskContext headlessJsTaskContext, HeadlessJsTaskConfig headlessJsTaskConfig, HeadlessJsTaskService headlessJsTaskService) {
        headlessJsTaskService.activeTasks.add(Integer.valueOf(headlessJsTaskContext.startTask(headlessJsTaskConfig)));
    }

    protected final ReactContext getReactContext() {
        if (!ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            ReactInstanceManager reactInstanceManager = getReactNativeHost().getReactInstanceManager();
            kotlin.jvm.internal.m.e(reactInstanceManager, "getReactInstanceManager(...)");
            return reactInstanceManager.getCurrentReactContext();
        }
        ReactHost reactHost = getReactHost();
        if (reactHost != null) {
            return reactHost.getCurrentReactContext();
        }
        throw new IllegalStateException("ReactHost is not initialized in New Architecture");
    }

    protected ReactHost getReactHost() {
        ComponentCallbacks2 application = getApplication();
        kotlin.jvm.internal.m.d(application, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
        return ((ReactApplication) application).getReactHost();
    }

    protected ReactNativeHost getReactNativeHost() {
        ComponentCallbacks2 application = getApplication();
        kotlin.jvm.internal.m.d(application, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
        return ((ReactApplication) application).getReactNativeHost();
    }

    protected HeadlessJsTaskConfig getTaskConfig(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        kotlin.jvm.internal.m.f(intent, "intent");
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ReactContext reactContext = getReactContext();
        if (reactContext != null) {
            HeadlessJsTaskContext.Companion.getInstance(reactContext).removeTaskEventListener(this);
        }
        PowerManager.WakeLock wakeLock2 = wakeLock;
        if (wakeLock2 != null) {
            wakeLock2.release();
        }
    }

    @Override // com.facebook.react.jstasks.HeadlessJsTaskEventListener
    public void onHeadlessJsTaskFinish(int i6) {
        this.activeTasks.remove(Integer.valueOf(i6));
        if (this.activeTasks.isEmpty()) {
            stopSelf();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        HeadlessJsTaskConfig taskConfig = getTaskConfig(intent);
        if (taskConfig == null) {
            return 2;
        }
        startTask(taskConfig);
        return 3;
    }

    protected final void startTask(HeadlessJsTaskConfig taskConfig) {
        kotlin.jvm.internal.m.f(taskConfig, "taskConfig");
        UiThreadUtil.assertOnUiThread();
        Companion.acquireWakeLockNow(this);
        ReactContext reactContext = getReactContext();
        if (reactContext == null) {
            createReactContextAndScheduleTask(taskConfig);
        } else {
            invokeStartTask(reactContext, taskConfig);
        }
    }

    protected static /* synthetic */ void getReactNativeHost$annotations() {
    }

    @Override // com.facebook.react.jstasks.HeadlessJsTaskEventListener
    public void onHeadlessJsTaskStart(int i6) {
    }
}
