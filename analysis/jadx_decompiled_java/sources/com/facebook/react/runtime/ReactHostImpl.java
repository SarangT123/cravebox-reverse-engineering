package com.facebook.react.runtime;

import T4.AbstractC0390o;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.react.MemoryPressureRouter;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactInstanceEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.MemoryPressureListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.devsupport.DefaultDevSupportManagerFactory;
import com.facebook.react.devsupport.DevMenuConfiguration;
import com.facebook.react.devsupport.DevServerHelper;
import com.facebook.react.devsupport.DevSupportManagerBase;
import com.facebook.react.devsupport.DevSupportManagerFactory;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.InspectorNetworkHelper;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.devsupport.interfaces.BundleLoadCallback;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.devsupport.interfaces.PackagerStatusCallback;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.interfaces.TaskInterface;
import com.facebook.react.interfaces.fabric.ReactSurface;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import com.facebook.react.packagerconnection.PackagerConnectionSettings;
import com.facebook.react.runtime.BridgelessAtomicRef;
import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;
import com.facebook.react.runtime.internal.bolts.TaskCompletionSource;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.BlackHoleEventDispatcher;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import g5.InterfaceC1490a;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o5.AbstractC1767i;
import o5.Z;
import p1.AbstractC1798a;
import r0.AbstractC1855a;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class ReactHostImpl implements ReactHost {
    private static final int BRIDGELESS_MARKER_INSTANCE_KEY = 1;
    private static final String TAG = "ReactHost";
    private final AtomicReference<Activity> activity;
    private final boolean allowPackagerServerAccess;
    private final Set<ReactSurfaceImpl> attachedSurfaces;
    private final List<InterfaceC1490a> beforeDestroyListeners;
    private final Executor bgExecutor;
    private final BridgelessAtomicRef<BridgelessReactContext> bridgelessReactContextRef;
    private final ComponentFactory componentFactory;
    private final Context context;
    private final BridgelessAtomicRef<Task<ReactInstance>> createReactInstanceTaskRef;
    private DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler;
    private Task<Void> destroyTask;
    private final DevSupportManager devSupportManager;
    private volatile boolean hostInvalidated;
    private final int id;
    private final AtomicReference<WeakReference<Activity>> lastUsedActivityRef;
    private MemoryPressureListener memoryPressureListener;
    private final MemoryPressureRouter memoryPressureRouter;
    private final ReactHostDelegate reactHostDelegate;
    private final ReactHostImplDevHelper reactHostImplDevHelper;
    private ReactHostInspectorTarget reactHostInspectorTarget;
    private ReactInstance reactInstance;
    private final List<ReactInstanceEventListener> reactInstanceEventListeners;
    private final ReactLifecycleStateManager reactLifecycleStateManager;
    private Task<ReactInstance> reloadTask;
    private Task<Void> startTask;
    private final ReactHostStateTracker stateTracker;
    private final Executor uiExecutor;
    private final boolean useDevSupport;
    private static final Companion Companion = new Companion(null);
    private static final AtomicInteger counter = new AtomicInteger(0);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class CreationResult {
        private final ReactContext context;
        private final ReactInstance instance;
        private final boolean isReloading;

        public CreationResult(ReactInstance instance, ReactContext context, boolean z6) {
            kotlin.jvm.internal.m.f(instance, "instance");
            kotlin.jvm.internal.m.f(context, "context");
            this.instance = instance;
            this.context = context;
            this.isReloading = z6;
        }

        public final ReactContext getContext() {
            return this.context;
        }

        public final ReactInstance getInstance() {
            return this.instance;
        }

        public final boolean isReloading() {
            return this.isReloading;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    @kotlin.coroutines.jvm.internal.f(c = "com.facebook.react.runtime.ReactHostImpl$setBundleSource$1", f = "ReactHostImpl.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.facebook.react.runtime.ReactHostImpl$setBundleSource$1, reason: invalid class name and case insensitive filesystem */
    static final class C08561 extends kotlin.coroutines.jvm.internal.k implements Function2 {
        final /* synthetic */ String $debugServerHost;
        final /* synthetic */ String $moduleName;
        final /* synthetic */ Function1 $queryMapper;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08561(Function1 function1, String str, String str2, X4.e eVar) {
            super(2, eVar);
            this.$queryMapper = function1;
            this.$debugServerHost = str;
            this.$moduleName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return ReactHostImpl.this.new C08561(this.$queryMapper, this.$debugServerHost, this.$moduleName, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Y4.b.e();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S4.l.b(obj);
            DevSupportManager devSupportManager = ReactHostImpl.this.getDevSupportManager();
            kotlin.jvm.internal.m.d(devSupportManager, "null cannot be cast to non-null type com.facebook.react.devsupport.DevSupportManagerBase");
            ((DevSupportManagerBase) devSupportManager).getDevServerHelper().closePackagerConnection();
            PackagerConnectionSettings packagerConnectionSettings = ((DevSupportManagerBase) ReactHostImpl.this.getDevSupportManager()).getDevSettings().getPackagerConnectionSettings();
            packagerConnectionSettings.setPackagerOptionsUpdater(this.$queryMapper);
            packagerConnectionSettings.setDebugServerHost(this.$debugServerHost);
            ((DevSupportManagerBase) ReactHostImpl.this.getDevSupportManager()).setJsAppBundleName(this.$moduleName);
            ReactHostImpl.this.reload("Changed bundle source");
            return S4.v.f4429a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(o5.K k6, X4.e eVar) {
            return ((C08561) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    public ReactHostImpl(Context context, ReactHostDelegate reactHostDelegate, ComponentFactory componentFactory, Executor bgExecutor, Executor uiExecutor, boolean z6, boolean z7, DevSupportManagerFactory devSupportManagerFactory) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(reactHostDelegate, "reactHostDelegate");
        kotlin.jvm.internal.m.f(componentFactory, "componentFactory");
        kotlin.jvm.internal.m.f(bgExecutor, "bgExecutor");
        kotlin.jvm.internal.m.f(uiExecutor, "uiExecutor");
        this.context = context;
        this.reactHostDelegate = reactHostDelegate;
        this.componentFactory = componentFactory;
        this.bgExecutor = bgExecutor;
        this.uiExecutor = uiExecutor;
        this.allowPackagerServerAccess = z6;
        this.useDevSupport = z7;
        ReactHostImplDevHelper reactHostImplDevHelper = new ReactHostImplDevHelper(this);
        this.reactHostImplDevHelper = reactHostImplDevHelper;
        DevSupportManagerFactory defaultDevSupportManagerFactory = devSupportManagerFactory == null ? new DefaultDevSupportManagerFactory() : devSupportManagerFactory;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.m.e(applicationContext, "getApplicationContext(...)");
        DevSupportManager devSupportManagerCreate = defaultDevSupportManagerFactory.create(applicationContext, reactHostImplDevHelper, reactHostDelegate.getJsMainModulePath(), true, null, null, 2, null, null, null, null, z7);
        if (devSupportManagerCreate instanceof DevSupportManagerBase) {
            ((DevSupportManagerBase) devSupportManagerCreate).setTracingStateProvider$ReactAndroid_release(reactHostImplDevHelper);
        }
        this.devSupportManager = devSupportManagerCreate;
        this.memoryPressureRouter = new MemoryPressureRouter(context);
        this.attachedSurfaces = new HashSet();
        this.createReactInstanceTaskRef = new BridgelessAtomicRef<>(Task.Companion.forResult(null));
        this.bridgelessReactContextRef = new BridgelessAtomicRef<>(null, 1, null);
        int andIncrement = counter.getAndIncrement();
        this.id = andIncrement;
        this.activity = new AtomicReference<>();
        this.lastUsedActivityRef = new AtomicReference<>(new WeakReference(null));
        ReactHostStateTracker reactHostStateTracker = new ReactHostStateTracker(andIncrement);
        this.stateTracker = reactHostStateTracker;
        this.reactLifecycleStateManager = new ReactLifecycleStateManager(reactHostStateTracker);
        this.reactInstanceEventListeners = new CopyOnWriteArrayList();
        this.beforeDestroyListeners = new CopyOnWriteArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_defaultBackButtonHandler_$lambda$18(ReactHostImpl reactHostImpl) {
        UiThreadUtil.assertOnUiThread();
        DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler = reactHostImpl.defaultHardwareBackBtnHandler;
        if (defaultHardwareBackBtnHandler != null) {
            defaultHardwareBackBtnHandler.invokeDefaultOnBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_isMetroRunning_$lambda$46(ReactHostImpl reactHostImpl, String str, TaskCompletionSource taskCompletionSource, boolean z6) {
        reactHostImpl.stateTracker.enterState(str, "Async result = " + z6);
        taskCompletionSource.setResult(Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task _get_jsBundleLoader_$lambda$45(ReactHostImpl reactHostImpl, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        Object result = task.getResult();
        if (result != null) {
            return ((Boolean) result).booleanValue() ? reactHostImpl.loadJSBundleFromMetro() : Task.Companion.forResult(reactHostImpl.reactHostDelegate.getJsBundleLoader());
        }
        throw new IllegalStateException("Required value was null.");
    }

    private final Task<Void> callAfterGetOrCreateReactInstance(final String str, Executor executor, final Function1 function1) {
        return getOrCreateReactInstance().onSuccess(new Continuation() { // from class: com.facebook.react.runtime.N
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task) {
                return ReactHostImpl.callAfterGetOrCreateReactInstance$lambda$32(this.f10872m, str, function1, task);
            }
        }, executor);
    }

    static /* synthetic */ Task callAfterGetOrCreateReactInstance$default(ReactHostImpl reactHostImpl, String str, Executor executor, Function1 function1, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            executor = Task.IMMEDIATE_EXECUTOR;
        }
        return reactHostImpl.callAfterGetOrCreateReactInstance(str, executor, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void callAfterGetOrCreateReactInstance$lambda$32(ReactHostImpl reactHostImpl, String str, Function1 function1, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        ReactInstance reactInstance = (ReactInstance) task.getResult();
        if (reactInstance != null) {
            function1.d(reactInstance);
            return null;
        }
        raiseSoftException$default(reactHostImpl, "callAfterGetOrCreateReactInstance(" + str + ")", "Execute: reactInstance is null. Dropping work.", null, 4, null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v callFunctionOnModule$lambda$21(String str, String str2, NativeArray nativeArray, ReactInstance reactInstance) {
        kotlin.jvm.internal.m.f(reactInstance, "reactInstance");
        reactInstance.callFunctionOnModule(str, str2, nativeArray);
        return S4.v.f4429a;
    }

    private final Task<Boolean> callWithExistingReactInstance(final String str, Executor executor, final Function1 function1) {
        return this.createReactInstanceTaskRef.get().onSuccess(new Continuation() { // from class: com.facebook.react.runtime.F
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task) {
                return ReactHostImpl.callWithExistingReactInstance$lambda$31(this.f10851m, str, function1, task);
            }
        }, executor);
    }

    static /* synthetic */ Task callWithExistingReactInstance$default(ReactHostImpl reactHostImpl, String str, Executor executor, Function1 function1, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            executor = Task.IMMEDIATE_EXECUTOR;
        }
        return reactHostImpl.callWithExistingReactInstance(str, executor, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean callWithExistingReactInstance$lambda$31(ReactHostImpl reactHostImpl, String str, Function1 function1, Task task) {
        boolean z6;
        kotlin.jvm.internal.m.f(task, "task");
        ReactInstance reactInstance = (ReactInstance) task.getResult();
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, "callWithExistingReactInstance(" + str + ")", "Execute: reactInstance is null. Dropping work.", null, 4, null);
            z6 = false;
        } else {
            function1.d(reactInstance);
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    private final MemoryPressureListener createMemoryPressureListener(ReactInstance reactInstance) {
        final WeakReference weakReference = new WeakReference(reactInstance);
        return new MemoryPressureListener() { // from class: com.facebook.react.runtime.o
            @Override // com.facebook.react.bridge.MemoryPressureListener
            public final void handleMemoryPressure(int i6) {
                ReactHostImpl.createMemoryPressureListener$lambda$13(this.f10946a, weakReference, i6);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMemoryPressureListener$lambda$13(ReactHostImpl reactHostImpl, final WeakReference weakReference, final int i6) {
        reactHostImpl.bgExecutor.execute(new Runnable() { // from class: com.facebook.react.runtime.m
            @Override // java.lang.Runnable
            public final void run() {
                ReactHostImpl.createMemoryPressureListener$lambda$13$lambda$12(weakReference, i6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMemoryPressureListener$lambda$13$lambda$12(WeakReference weakReference, int i6) {
        ReactInstance reactInstance = (ReactInstance) weakReference.get();
        if (reactInstance != null) {
            reactInstance.handleMemoryPressure(i6);
        }
    }

    private final Function2 createReactInstanceUnwrapper(final String str, final String str2, final String str3) {
        return new Function2() { // from class: com.facebook.react.runtime.L
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ReactHostImpl.createReactInstanceUnwrapper$lambda$49(this.f10867m, str, str3, str2, (Task) obj, (String) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReactInstance createReactInstanceUnwrapper$lambda$49(ReactHostImpl reactHostImpl, String str, String str2, String str3, Task task, String stage) {
        kotlin.jvm.internal.m.f(task, "task");
        kotlin.jvm.internal.m.f(stage, "stage");
        ReactInstance reactInstance = (ReactInstance) task.getResult();
        ReactInstance reactInstance2 = reactHostImpl.reactInstance;
        String str4 = "Stage: " + stage;
        String str5 = str + " reason: " + str2;
        if (task.isFaulted()) {
            Exception error = task.getError();
            if (error == null) {
                throw new IllegalStateException("Required value was null.");
            }
            raiseSoftException$default(reactHostImpl, str3, str + ": ReactInstance task faulted. " + str4 + ". " + ("Fault reason: " + error.getMessage()) + ". " + str5, null, 4, null);
            return reactInstance2;
        }
        if (task.isCancelled()) {
            raiseSoftException$default(reactHostImpl, str3, str + ": ReactInstance task cancelled. " + str4 + ". " + str5, null, 4, null);
            return reactInstance2;
        }
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, str3, str + ": ReactInstance task returned null. " + str4 + ". " + str5, null, 4, null);
            return reactInstance2;
        }
        if (reactInstance2 != null && !kotlin.jvm.internal.m.b(reactInstance, reactInstance2)) {
            raiseSoftException$default(reactHostImpl, str3, str + ": Detected two different ReactInstances. Returning old. " + str4 + ". " + str5, null, 4, null);
        }
        return reactInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task destroy$lambda$11(final ReactHostImpl reactHostImpl, final String str, final Exception exc) {
        Task<ReactInstance> task = reactHostImpl.reloadTask;
        if (task == null) {
            return reactHostImpl.getOrCreateDestroyTask(str, exc);
        }
        reactHostImpl.stateTracker.enterState("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
        return task.continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.O
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.destroy$lambda$11$lambda$10(this.f10875m, str, exc, task2);
            }
        }, reactHostImpl.bgExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task destroy$lambda$11$lambda$10(ReactHostImpl reactHostImpl, String str, Exception exc, Task it) {
        kotlin.jvm.internal.m.f(it, "it");
        return reactHostImpl.getOrCreateDestroyTask(str, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void destroy$lambda$9(Function1 function1, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        function1.d(Boolean.valueOf(task.isCompleted() && !task.isFaulted()));
        return null;
    }

    @InterfaceC1858a
    private final Map<String, String> getHostMetadata() {
        return AndroidInfoHelpers.getInspectorHostMetadata(this.context);
    }

    private final Task<JSBundleLoader> getJsBundleLoader() {
        ReactHostStateTracker.enterState$default(this.stateTracker, "getJSBundleLoader()", null, 2, null);
        if (getDevSupportManager().getBundleFilePath() != null) {
            try {
                Task.Companion companion = Task.Companion;
                JSBundleLoader.Companion companion2 = JSBundleLoader.Companion;
                String bundleFilePath = getDevSupportManager().getBundleFilePath();
                if (bundleFilePath != null) {
                    return companion.forResult(companion2.createFileLoader(bundleFilePath));
                }
                throw new IllegalStateException("Required value was null.");
            } catch (Exception e6) {
                return Task.Companion.forError(e6);
            }
        }
        if (this.useDevSupport && this.allowPackagerServerAccess) {
            return isMetroRunning().onSuccessTask(new Continuation() { // from class: com.facebook.react.runtime.Q
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task) {
                    return ReactHostImpl._get_jsBundleLoader_$lambda$45(this.f10881m, task);
                }
            }, this.bgExecutor);
        }
        if (ReactBuildConfig.DEBUG) {
            AbstractC1855a.b(TAG, "Packager server access is disabled in this environment");
        }
        try {
            return Task.Companion.forResult(this.reactHostDelegate.getJsBundleLoader());
        } catch (Exception e7) {
            return Task.Companion.forError(e7);
        }
    }

    private final Task<Void> getOrCreateDestroyTask(final String str, Exception exc) {
        final String str2 = "getOrCreateDestroyTask()";
        ReactHostStateTracker.enterState$default(this.stateTracker, "getOrCreateDestroyTask()", null, 2, null);
        raiseSoftException("getOrCreateDestroyTask()", str, exc);
        Task<Void> task = this.destroyTask;
        if (task != null) {
            return task;
        }
        final Function2 function2CreateReactInstanceUnwrapper = createReactInstanceUnwrapper("Destroy", "getOrCreateDestroyTask()", str);
        this.stateTracker.enterState("getOrCreateDestroyTask()", "Resetting createReactInstance task ref");
        Task<Void> taskContinueWith$default = Task.continueWith$default(this.createReactInstanceTaskRef.getAndReset().continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.z
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateDestroyTask$lambda$60(this.f10961m, str2, function2CreateReactInstanceUnwrapper, str, task2);
            }
        }, this.uiExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.A
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateDestroyTask$lambda$62(function2CreateReactInstanceUnwrapper, this, str2, task2);
            }
        }, this.bgExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.B
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateDestroyTask$lambda$63(function2CreateReactInstanceUnwrapper, this, str2, str, task2);
            }
        }, this.uiExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.C
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateDestroyTask$lambda$64(function2CreateReactInstanceUnwrapper, this, str2, task2);
            }
        }, this.bgExecutor), new Continuation() { // from class: com.facebook.react.runtime.D
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateDestroyTask$lambda$65(this.f10845m, str2, str, task2);
            }
        }, null, 2, null);
        this.destroyTask = taskContinueWith$default;
        return taskContinueWith$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateDestroyTask$lambda$60(ReactHostImpl reactHostImpl, String str, Function2 function2, String str2, Task task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        kotlin.jvm.internal.m.f(task, "task");
        reactHostImpl.stateTracker.enterState(str, "Starting React Native destruction");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "1: Starting destroy");
        reactHostImpl.unregisterInstanceFromInspector$ReactAndroid_release(reactInstance);
        if (reactHostImpl.hostInvalidated) {
            ReactHostInspectorTarget reactHostInspectorTarget = reactHostImpl.reactHostInspectorTarget;
            if (reactHostInspectorTarget != null) {
                reactHostInspectorTarget.close();
            }
            reactHostImpl.reactHostInspectorTarget = null;
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.stateTracker.enterState(str, "DevSupportManager cleanup");
            reactHostImpl.getDevSupportManager().stopInspector();
        }
        BridgelessReactContext nullable = reactHostImpl.bridgelessReactContextRef.getNullable();
        if (nullable == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            raiseSoftException$default(reactHostImpl2, str3, "ReactContext is null. Destroy reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.stateTracker.enterState(str3, "Move ReactHost to onHostDestroy()");
        reactHostImpl2.reactLifecycleStateManager.moveToOnHostDestroy(nullable);
        return Task.Companion.forResult(reactInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateDestroyTask$lambda$62(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "2: Stopping surfaces");
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, str, "Skipping surface shutdown: ReactInstance null", null, 4, null);
            return task;
        }
        reactHostImpl.stopAttachedSurfaces(str, reactInstance);
        synchronized (reactHostImpl.attachedSurfaces) {
            reactHostImpl.attachedSurfaces.clear();
            S4.v vVar = S4.v.f4429a;
        }
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateDestroyTask$lambda$63(Function2 function2, ReactHostImpl reactHostImpl, String str, String str2, Task task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        kotlin.jvm.internal.m.f(task, "task");
        function2.invoke(task, "3: Destroying ReactContext");
        Iterator<InterfaceC1490a> it = reactHostImpl.beforeDestroyListeners.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        BridgelessReactContext nullable = reactHostImpl.bridgelessReactContextRef.getNullable();
        if (nullable == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            raiseSoftException$default(reactHostImpl2, str3, "ReactContext is null. Destroy reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.stateTracker.enterState(str3, "Destroying MemoryPressureRouter");
        reactHostImpl2.getMemoryPressureRouter().destroy(reactHostImpl2.context);
        if (nullable != null) {
            reactHostImpl2.stateTracker.enterState(str3, "Resetting ReactContext ref");
            reactHostImpl2.bridgelessReactContextRef.reset();
            reactHostImpl2.stateTracker.enterState(str3, "Destroying ReactContext");
            nullable.destroy();
        }
        reactHostImpl2.setCurrentActivity(null);
        ResourceDrawableIdHelper.clear();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateDestroyTask$lambda$64(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        ReactHostImpl reactHostImpl2;
        String str2;
        kotlin.jvm.internal.m.f(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "4: Destroying ReactInstance");
        if (reactInstance == null) {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            raiseSoftException$default(reactHostImpl2, str2, "Skipping ReactInstance.destroy(): ReactInstance null", null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            reactHostImpl2.stateTracker.enterState(str2, "Resetting ReactInstance ptr");
            reactHostImpl2.reactInstance = null;
            reactHostImpl2.stateTracker.enterState(str2, "Destroying ReactInstance");
            reactInstance.destroy();
        }
        reactHostImpl2.stateTracker.enterState(str2, "Resetting start/destroy task ref");
        reactHostImpl2.startTask = null;
        reactHostImpl2.destroyTask = null;
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void getOrCreateDestroyTask$lambda$65(ReactHostImpl reactHostImpl, String str, String str2, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        if (task.isFaulted()) {
            Exception error = task.getError();
            if (error == null) {
                throw new IllegalStateException("Required value was null.");
            }
            reactHostImpl.raiseSoftException(str, "React destruction failed. ReactInstance task faulted. Fault reason: " + error.getMessage() + ". Destroy reason: " + str2, task.getError());
        }
        if (!task.isCancelled()) {
            return null;
        }
        raiseSoftException$default(reactHostImpl, str, "React destruction failed. ReactInstance task cancelled. Destroy reason: " + str2, null, 4, null);
        return null;
    }

    private final Task<ReactInstance> getOrCreateReactInstance() {
        return Task.Companion.call(new Callable() { // from class: com.facebook.react.runtime.S
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f10882m.waitThenCallGetOrCreateReactInstanceTask();
            }
        }, this.bgExecutor);
    }

    private final Task<ReactInstance> getOrCreateReactInstanceTask() {
        final String str = "getOrCreateReactInstanceTask()";
        ReactHostStateTracker.enterState$default(this.stateTracker, "getOrCreateReactInstanceTask()", null, 2, null);
        return this.createReactInstanceTaskRef.getOrCreate(new BridgelessAtomicRef.Provider() { // from class: com.facebook.react.runtime.n
            @Override // com.facebook.react.runtime.BridgelessAtomicRef.Provider
            public final Object get() {
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$44(this.f10944a, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReactInstanceTask$lambda$44(final ReactHostImpl reactHostImpl, final String str) {
        reactHostImpl.stateTracker.enterState(str, "Start");
        AbstractC1798a.b(!reactHostImpl.hostInvalidated, "Cannot start a new ReactInstance on an invalidated ReactHost");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_START, 1);
        Task<TContinuationResult> taskOnSuccess = reactHostImpl.getJsBundleLoader().onSuccess(new Continuation() { // from class: com.facebook.react.runtime.v
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task) {
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$44$lambda$40(this.f10955m, str, task);
            }
        }, reactHostImpl.bgExecutor);
        taskOnSuccess.continueWith(new ReactHostImpl$sam$com_facebook_react_runtime_internal_bolts_Continuation$0(new Function1() { // from class: com.facebook.react.runtime.w
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$44$lambda$42(this.f10957m, str, (Task) obj);
            }
        }), reactHostImpl.uiExecutor);
        return Task.onSuccess$default(taskOnSuccess, new Continuation() { // from class: com.facebook.react.runtime.y
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task) {
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$44$lambda$43(task);
            }
        }, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreationResult getOrCreateReactInstanceTask$lambda$44$lambda$40(final ReactHostImpl reactHostImpl, final String str, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        Object result = task.getResult();
        if (result == null) {
            throw new IllegalStateException("Required value was null.");
        }
        BridgelessReactContext orCreate = reactHostImpl.bridgelessReactContextRef.getOrCreate(new BridgelessAtomicRef.Provider() { // from class: com.facebook.react.runtime.r
            @Override // com.facebook.react.runtime.BridgelessAtomicRef.Provider
            public final Object get() {
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$44$lambda$40$lambda$37(this.f10951a, str);
            }
        });
        orCreate.setJSExceptionHandler(reactHostImpl.getDevSupportManager());
        reactHostImpl.stateTracker.enterState(str, "Creating ReactInstance");
        ReactInstance reactInstance = new ReactInstance(orCreate, reactHostImpl.reactHostDelegate, reactHostImpl.componentFactory, reactHostImpl.getDevSupportManager(), new QueueThreadExceptionHandler() { // from class: com.facebook.react.runtime.s
            @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
            public final void handleException(Exception exc) {
                ReactHostImpl.getOrCreateReactInstanceTask$lambda$44$lambda$40$lambda$38(this.f10953a, exc);
            }
        }, reactHostImpl.useDevSupport, reactHostImpl.getOrCreateReactHostInspectorTarget$ReactAndroid_release());
        reactHostImpl.reactInstance = reactInstance;
        MemoryPressureListener memoryPressureListenerCreateMemoryPressureListener = reactHostImpl.createMemoryPressureListener(reactInstance);
        reactHostImpl.memoryPressureListener = memoryPressureListenerCreateMemoryPressureListener;
        reactHostImpl.getMemoryPressureRouter().addMemoryPressureListener(memoryPressureListenerCreateMemoryPressureListener);
        reactInstance.initializeEagerTurboModules();
        reactHostImpl.stateTracker.enterState(str, "Loading JS Bundle");
        reactInstance.loadJSBundle((JSBundleLoader) result);
        reactHostImpl.stateTracker.enterState(str, "DevSupportManager.onNewReactContextCreated()");
        reactHostImpl.getDevSupportManager().onNewReactContextCreated(orCreate);
        orCreate.runOnJSQueueThread(new Runnable() { // from class: com.facebook.react.runtime.t
            @Override // java.lang.Runnable
            public final void run() {
                ReactHostImpl.getOrCreateReactInstanceTask$lambda$44$lambda$40$lambda$39();
            }
        });
        return new CreationResult(reactInstance, orCreate, reactHostImpl.reloadTask != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BridgelessReactContext getOrCreateReactInstanceTask$lambda$44$lambda$40$lambda$37(ReactHostImpl reactHostImpl, String str) {
        reactHostImpl.stateTracker.enterState(str, "Creating BridgelessReactContext");
        return new BridgelessReactContext(reactHostImpl.context, reactHostImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getOrCreateReactInstanceTask$lambda$44$lambda$40$lambda$38(ReactHostImpl reactHostImpl, Exception e6) {
        kotlin.jvm.internal.m.f(e6, "e");
        reactHostImpl.handleHostException$ReactAndroid_release(e6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getOrCreateReactInstanceTask$lambda$44$lambda$40$lambda$39() {
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_END, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v getOrCreateReactInstanceTask$lambda$44$lambda$42(final ReactHostImpl reactHostImpl, String str, final Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        if (task.isFaulted()) {
            reactHostImpl.uiExecutor.execute(new Runnable() { // from class: com.facebook.react.runtime.b
                @Override // java.lang.Runnable
                public final void run() {
                    ReactHostImpl.getOrCreateReactInstanceTask$lambda$44$lambda$42$lambda$41(this.f10893m, task);
                }
            });
            return S4.v.f4429a;
        }
        Object result = task.getResult();
        if (result == null) {
            throw new IllegalStateException("Required value was null.");
        }
        CreationResult creationResult = (CreationResult) result;
        ReactContext context = creationResult.getContext();
        boolean zIsReloading = creationResult.isReloading();
        boolean z6 = reactHostImpl.reactLifecycleStateManager.getLifecycleState() == LifecycleState.RESUMED;
        if (!zIsReloading || z6) {
            reactHostImpl.reactLifecycleStateManager.resumeReactContextIfHostResumed(context, reactHostImpl.getCurrentActivity$ReactAndroid_release());
        } else {
            reactHostImpl.reactLifecycleStateManager.moveToOnHostResume(context, reactHostImpl.getCurrentActivity$ReactAndroid_release());
        }
        reactHostImpl.stateTracker.enterState(str, "Executing ReactInstanceEventListeners");
        Iterator<ReactInstanceEventListener> it = reactHostImpl.reactInstanceEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onReactContextInitialized(context);
        }
        return S4.v.f4429a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getOrCreateReactInstanceTask$lambda$44$lambda$42$lambda$41(ReactHostImpl reactHostImpl, Task task) {
        Exception error = task.getError();
        if (error == null) {
            throw new IllegalStateException("Required value was null.");
        }
        reactHostImpl.handleHostException$ReactAndroid_release(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReactInstance getOrCreateReactInstanceTask$lambda$44$lambda$43(Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        Object result = task.getResult();
        if (result != null) {
            return ((CreationResult) result).getInstance();
        }
        throw new IllegalStateException("Required value was null.");
    }

    private final Task<ReactInstance> getOrCreateReloadTask(final String str) {
        final String str2 = "getOrCreateReloadTask()";
        ReactHostStateTracker.enterState$default(this.stateTracker, "getOrCreateReloadTask()", null, 2, null);
        raiseSoftException$default(this, "getOrCreateReloadTask()", str, null, 4, null);
        Task<ReactInstance> task = this.reloadTask;
        if (task != null) {
            return task;
        }
        final Function2 function2CreateReactInstanceUnwrapper = createReactInstanceUnwrapper("Reload", "getOrCreateReloadTask()", str);
        this.stateTracker.enterState("getOrCreateReloadTask()", "Resetting createReactInstance task ref");
        Task<ReactInstance> taskContinueWithTask = this.createReactInstanceTaskRef.getAndReset().continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.d
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateReloadTask$lambda$51(this.f10896m, str2, function2CreateReactInstanceUnwrapper, str, task2);
            }
        }, this.uiExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.e
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateReloadTask$lambda$52(function2CreateReactInstanceUnwrapper, this, str2, task2);
            }
        }, this.bgExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.f
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateReloadTask$lambda$54(function2CreateReactInstanceUnwrapper, this, str2, task2);
            }
        }, this.uiExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.g
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateReloadTask$lambda$55(function2CreateReactInstanceUnwrapper, this, str2, task2);
            }
        }, this.bgExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.h
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateReloadTask$lambda$56(function2CreateReactInstanceUnwrapper, this, str2, task2);
            }
        }, this.bgExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.i
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateReloadTask$lambda$57(this.f10912m, str2, str, task2);
            }
        }, this.bgExecutor);
        this.reloadTask = taskContinueWithTask;
        return taskContinueWithTask;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$51(ReactHostImpl reactHostImpl, String str, Function2 function2, String str2, Task task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        kotlin.jvm.internal.m.f(task, "task");
        reactHostImpl.stateTracker.enterState(str, "Starting React Native reload");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "1: Starting reload");
        reactHostImpl.unregisterInstanceFromInspector$ReactAndroid_release(reactInstance);
        BridgelessReactContext nullable = reactHostImpl.bridgelessReactContextRef.getNullable();
        if (nullable == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            raiseSoftException$default(reactHostImpl2, str3, "ReactContext is null. Reload reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        if (nullable != null && reactHostImpl2.reactLifecycleStateManager.getLifecycleState() == LifecycleState.RESUMED) {
            reactHostImpl2.stateTracker.enterState(str3, "Calling ReactContext.onHostPause()");
            nullable.onHostPause();
        }
        return Task.Companion.forResult(reactInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$52(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "2: Surface shutdown");
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, str, "Skipping surface shutdown: ReactInstance null", null, 4, null);
            return task;
        }
        reactHostImpl.stopAttachedSurfaces(str, reactInstance);
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$54(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        function2.invoke(task, "3: Destroying ReactContext");
        Iterator<InterfaceC1490a> it = reactHostImpl.beforeDestroyListeners.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        MemoryPressureListener memoryPressureListener = reactHostImpl.memoryPressureListener;
        if (memoryPressureListener != null) {
            reactHostImpl.stateTracker.enterState(str, "Removing memory pressure listener");
            reactHostImpl.getMemoryPressureRouter().removeMemoryPressureListener(memoryPressureListener);
        }
        BridgelessReactContext nullable = reactHostImpl.bridgelessReactContextRef.getNullable();
        if (nullable != null) {
            reactHostImpl.stateTracker.enterState(str, "Resetting ReactContext ref");
            reactHostImpl.bridgelessReactContextRef.reset();
            reactHostImpl.stateTracker.enterState(str, "Destroying ReactContext");
            nullable.destroy();
        }
        if (reactHostImpl.useDevSupport && nullable != null) {
            reactHostImpl.stateTracker.enterState(str, "Calling DevSupportManager.onReactInstanceDestroyed(reactContext)");
            reactHostImpl.getDevSupportManager().onReactInstanceDestroyed(nullable);
        }
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$55(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        ReactHostImpl reactHostImpl2;
        String str2;
        kotlin.jvm.internal.m.f(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "4: Destroying ReactInstance");
        if (reactInstance == null) {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            raiseSoftException$default(reactHostImpl2, str2, "Skipping ReactInstance.destroy(): ReactInstance null", null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            reactHostImpl2.stateTracker.enterState(str2, "Resetting ReactInstance ptr");
            reactHostImpl2.reactInstance = null;
            reactHostImpl2.stateTracker.enterState(str2, "Destroying ReactInstance");
            reactInstance.destroy();
        }
        reactHostImpl2.stateTracker.enterState(str2, "Resetting start task ref");
        reactHostImpl2.startTask = null;
        return reactHostImpl2.getOrCreateReactInstanceTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$56(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "5: Restarting surfaces");
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, str, "Skipping surface restart: ReactInstance null", null, 4, null);
            return task;
        }
        reactHostImpl.startAttachedSurfaces(str, reactInstance);
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$57(ReactHostImpl reactHostImpl, String str, String str2, Task task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        kotlin.jvm.internal.m.f(task, "task");
        if (task.isFaulted()) {
            Exception error = task.getError();
            if (error == null) {
                throw new IllegalStateException("Required value was null.");
            }
            reactHostImpl.raiseSoftException(str, "Error during reload. ReactInstance task faulted. Fault reason: " + error.getMessage() + ". Reload reason: " + str2, task.getError());
        }
        if (task.isCancelled()) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            raiseSoftException$default(reactHostImpl2, str3, "Error during reload. ReactInstance task cancelled. Reload reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.stateTracker.enterState(str3, "Resetting reload task ref");
        reactHostImpl2.reloadTask = null;
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Task<Void> getOrCreateStartTask() {
        Task<Void> task = this.startTask;
        if (task != null) {
            return task;
        }
        this.stateTracker.enterState("getOrCreateStartTask()", "Schedule");
        if (ReactBuildConfig.DEBUG) {
            AbstractC1798a.b(ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture(), "enableBridgelessArchitecture FeatureFlag must be set to start ReactNative.");
            AbstractC1798a.b(ReactNativeNewArchitectureFeatureFlags.enableFabricRenderer(), "enableFabricRenderer FeatureFlag must be set to start ReactNative.");
            AbstractC1798a.b(ReactNativeNewArchitectureFeatureFlags.useTurboModules(), "useTurboModules FeatureFlag must be set to start ReactNative.");
        }
        if (ReactBuildConfig.UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE) {
            AbstractC1798a.b(!ReactNativeNewArchitectureFeatureFlags.useFabricInterop(), "useFabricInterop FeatureFlag must be false when UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE == true.");
            AbstractC1798a.b(!ReactNativeNewArchitectureFeatureFlags.useTurboModuleInterop(), "useTurboModuleInterop FeatureFlag must be false when UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE == true.");
        }
        Task taskContinueWithTask = waitThenCallGetOrCreateReactInstanceTask().continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.u
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateStartTask$lambda$29(this.f10954m, task2);
            }
        }, this.bgExecutor);
        this.startTask = taskContinueWithTask;
        return taskContinueWithTask;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateStartTask$lambda$29(ReactHostImpl reactHostImpl, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        if (!task.isFaulted()) {
            return task.makeVoid();
        }
        final Exception error = task.getError();
        if (error == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.getDevSupportManager().handleException(error);
        } else {
            reactHostImpl.reactHostDelegate.handleInstanceException(error);
        }
        return Task.continueWithTask$default(reactHostImpl.getOrCreateDestroyTask("getOrCreateStartTask() failure: " + error.getMessage(), error), new Continuation() { // from class: com.facebook.react.runtime.c
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateStartTask$lambda$29$lambda$28(error, task2);
            }
        }, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateStartTask$lambda$29$lambda$28(Exception exc, Task it) {
        kotlin.jvm.internal.m.f(it, "it");
        return Task.Companion.forError(exc);
    }

    private final Task<Boolean> isMetroRunning() {
        final String str = "isMetroRunning()";
        ReactHostStateTracker.enterState$default(this.stateTracker, "isMetroRunning()", null, 2, null);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        getDevSupportManager().isPackagerRunning(new PackagerStatusCallback() { // from class: com.facebook.react.runtime.H
            @Override // com.facebook.react.devsupport.interfaces.PackagerStatusCallback
            public final void onPackagerStatusFetched(boolean z6) {
                ReactHostImpl._get_isMetroRunning_$lambda$46(this.f10855a, str, taskCompletionSource, z6);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v loadBundle$lambda$19(ReactHostImpl reactHostImpl, String str, JSBundleLoader jSBundleLoader, ReactInstance reactInstance) {
        kotlin.jvm.internal.m.f(reactInstance, "reactInstance");
        reactHostImpl.stateTracker.enterState(str, "Execute");
        reactInstance.loadJSBundle(jSBundleLoader);
        return S4.v.f4429a;
    }

    private final Task<JSBundleLoader> loadJSBundleFromMetro() {
        final String str = "loadJSBundleFromMetro()";
        ReactHostStateTracker.enterState$default(this.stateTracker, "loadJSBundleFromMetro()", null, 2, null);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        DevSupportManager devSupportManager = getDevSupportManager();
        kotlin.jvm.internal.m.d(devSupportManager, "null cannot be cast to non-null type com.facebook.react.devsupport.DevSupportManagerBase");
        final DevSupportManagerBase devSupportManagerBase = (DevSupportManagerBase) devSupportManager;
        DevServerHelper devServerHelper = devSupportManagerBase.getDevServerHelper();
        String jSAppBundleName = devSupportManagerBase.getJSAppBundleName();
        if (jSAppBundleName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        final String devServerBundleURL = devServerHelper.getDevServerBundleURL(jSAppBundleName);
        devSupportManagerBase.reloadJSFromServer(devServerBundleURL, new BundleLoadCallback() { // from class: com.facebook.react.runtime.ReactHostImpl.loadJSBundleFromMetro.1
            @Override // com.facebook.react.devsupport.interfaces.BundleLoadCallback
            public void onError(Exception cause) {
                kotlin.jvm.internal.m.f(cause, "cause");
                taskCompletionSource.setError(cause);
            }

            @Override // com.facebook.react.devsupport.interfaces.BundleLoadCallback
            public void onSuccess() {
                ReactHostImpl.this.stateTracker.enterState(str, "Creating BundleLoader");
                taskCompletionSource.setResult(JSBundleLoader.Companion.createCachedBundleFromNetworkLoader(devServerBundleURL, devSupportManagerBase.getDownloadedJSBundleFile()));
            }
        });
        return taskCompletionSource.getTask();
    }

    @InterfaceC1858a
    private final void loadNetworkResource(String str, InspectorNetworkRequestListener inspectorNetworkRequestListener) {
        InspectorNetworkHelper.loadNetworkResource(str, inspectorNetworkRequestListener);
    }

    private final void maybeEnableDevSupport(boolean z6) {
        if (this.useDevSupport) {
            getDevSupportManager().setDevSupportEnabled(z6);
        }
    }

    private final void moveToHostDestroy(ReactContext reactContext) {
        this.reactLifecycleStateManager.moveToOnHostDestroy(reactContext);
        setCurrentActivity(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v prerenderSurface$lambda$2(ReactHostImpl reactHostImpl, String str, ReactSurfaceImpl reactSurfaceImpl, ReactInstance reactInstance) {
        kotlin.jvm.internal.m.f(reactInstance, "reactInstance");
        reactHostImpl.stateTracker.enterState(str, "Execute");
        reactInstance.prerenderSurface(reactSurfaceImpl);
        return S4.v.f4429a;
    }

    private final void raiseSoftException(String str, String str2, Throwable th) {
        String str3 = "raiseSoftException(" + str + ")";
        this.stateTracker.enterState(str3, str2);
        ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException(str3 + ": " + str2, th));
    }

    static /* synthetic */ void raiseSoftException$default(ReactHostImpl reactHostImpl, String str, String str2, Throwable th, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            th = null;
        }
        reactHostImpl.raiseSoftException(str, str2, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v registerSegment$lambda$20(ReactHostImpl reactHostImpl, String str, int i6, String str2, Callback callback, ReactInstance reactInstance) {
        kotlin.jvm.internal.m.f(reactInstance, "reactInstance");
        reactHostImpl.stateTracker.enterState(str, "Execute");
        reactInstance.registerSegment(i6, str2);
        if (callback == null) {
            throw new IllegalStateException("Required value was null.");
        }
        callback.invoke(new Object[0]);
        return S4.v.f4429a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.facebook.react.runtime.internal.bolts.Task reload$lambda$8(final com.facebook.react.runtime.ReactHostImpl r4, final java.lang.String r5) {
        /*
            com.facebook.react.runtime.internal.bolts.Task<java.lang.Void> r0 = r4.destroyTask
            if (r0 == 0) goto L1a
            com.facebook.react.runtime.ReactHostStateTracker r1 = r4.stateTracker
            java.lang.String r2 = "reload()"
            java.lang.String r3 = "Waiting for destroy to finish, before reloading React Native."
            r1.enterState(r2, r3)
            com.facebook.react.runtime.p r1 = new com.facebook.react.runtime.p
            r1.<init>()
            java.util.concurrent.Executor r2 = r4.bgExecutor
            com.facebook.react.runtime.internal.bolts.Task r0 = r0.continueWithTask(r1, r2)
            if (r0 != 0) goto L1e
        L1a:
            com.facebook.react.runtime.internal.bolts.Task r0 = r4.getOrCreateReloadTask(r5)
        L1e:
            com.facebook.react.runtime.internal.bolts.Task r5 = r0.makeVoid()
            com.facebook.react.runtime.q r0 = new com.facebook.react.runtime.q
            r0.<init>()
            java.util.concurrent.Executor r4 = r4.bgExecutor
            com.facebook.react.runtime.internal.bolts.Task r4 = r5.continueWithTask(r0, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.runtime.ReactHostImpl.reload$lambda$8(com.facebook.react.runtime.ReactHostImpl, java.lang.String):com.facebook.react.runtime.internal.bolts.Task");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task reload$lambda$8$lambda$6$lambda$5(ReactHostImpl reactHostImpl, String str, Task it) {
        kotlin.jvm.internal.m.f(it, "it");
        return reactHostImpl.getOrCreateReloadTask(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task reload$lambda$8$lambda$7(ReactHostImpl reactHostImpl, Task task) {
        kotlin.jvm.internal.m.f(task, "task");
        if (!task.isFaulted()) {
            return task;
        }
        Exception error = task.getError();
        if (error == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.getDevSupportManager().handleException(error);
        } else {
            reactHostImpl.reactHostDelegate.handleInstanceException(error);
        }
        return reactHostImpl.getOrCreateDestroyTask("Reload failed", error);
    }

    private final void setCurrentActivity(Activity activity) {
        this.activity.set(activity);
        if (activity != null) {
            this.lastUsedActivityRef.set(new WeakReference<>(activity));
        }
    }

    @InterfaceC1858a
    private final void setPausedInDebuggerMessage(String str) {
        if (str == null) {
            getDevSupportManager().hidePausedInDebuggerOverlay();
        } else {
            getDevSupportManager().showPausedInDebuggerOverlay(str, new DevSupportManager.PausedInDebuggerOverlayCommandListener() { // from class: com.facebook.react.runtime.ReactHostImpl.setPausedInDebuggerMessage.1
                @Override // com.facebook.react.devsupport.interfaces.DevSupportManager.PausedInDebuggerOverlayCommandListener
                public void onResume() {
                    UiThreadUtil.assertOnUiThread();
                    ReactHostInspectorTarget reactHostInspectorTarget$ReactAndroid_release = ReactHostImpl.this.getReactHostInspectorTarget$ReactAndroid_release();
                    if (reactHostInspectorTarget$ReactAndroid_release != null) {
                        reactHostInspectorTarget$ReactAndroid_release.sendDebuggerResumeCommand();
                    }
                }
            });
        }
    }

    private final void startAttachedSurfaces(String str, ReactInstance reactInstance) {
        this.stateTracker.enterState(str, "Restarting previously running React Native Surfaces");
        synchronized (this.attachedSurfaces) {
            try {
                Iterator<ReactSurfaceImpl> it = this.attachedSurfaces.iterator();
                while (it.hasNext()) {
                    reactInstance.startSurface(it.next());
                }
                S4.v vVar = S4.v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v startSurface$lambda$3(ReactHostImpl reactHostImpl, String str, ReactSurfaceImpl reactSurfaceImpl, ReactInstance reactInstance) {
        kotlin.jvm.internal.m.f(reactInstance, "reactInstance");
        reactHostImpl.stateTracker.enterState(str, "Execute");
        reactInstance.startSurface(reactSurfaceImpl);
        return S4.v.f4429a;
    }

    private final void stopAttachedSurfaces(String str, ReactInstance reactInstance) {
        this.stateTracker.enterState(str, "Stopping all React Native surfaces");
        synchronized (this.attachedSurfaces) {
            try {
                for (ReactSurfaceImpl reactSurfaceImpl : this.attachedSurfaces) {
                    reactInstance.stopSurface(reactSurfaceImpl);
                    reactSurfaceImpl.clear();
                }
                S4.v vVar = S4.v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v stopSurface$lambda$4(ReactHostImpl reactHostImpl, String str, ReactSurfaceImpl reactSurfaceImpl, ReactInstance reactInstance) {
        kotlin.jvm.internal.m.f(reactInstance, "reactInstance");
        reactHostImpl.stateTracker.enterState(str, "Execute");
        reactInstance.stopSurface(reactSurfaceImpl);
        return S4.v.f4429a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Task<ReactInstance> waitThenCallGetOrCreateReactInstanceTask() {
        return waitThenCallGetOrCreateReactInstanceTaskWithRetries(0, 4);
    }

    private final Task<ReactInstance> waitThenCallGetOrCreateReactInstanceTaskWithRetries(final int i6, final int i7) {
        Task<ReactInstance> task = this.reloadTask;
        if (task != null) {
            this.stateTracker.enterState("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is reloading. Return reload task.");
            return task;
        }
        Task<Void> task2 = this.destroyTask;
        if (task2 != null) {
            if (i6 < i7) {
                this.stateTracker.enterState("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down.Wait for teardown to finish, before trying again (try count = " + i6 + ").");
                return task2.onSuccessTask(new Continuation() { // from class: com.facebook.react.runtime.T
                    @Override // com.facebook.react.runtime.internal.bolts.Continuation
                    public final Object then(Task task3) {
                        return ReactHostImpl.waitThenCallGetOrCreateReactInstanceTaskWithRetries$lambda$36$lambda$35(this.f10883m, i6, i7, task3);
                    }
                }, this.bgExecutor);
            }
            raiseSoftException$default(this, "waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.", null, 4, null);
        }
        return getOrCreateReactInstanceTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task waitThenCallGetOrCreateReactInstanceTaskWithRetries$lambda$36$lambda$35(ReactHostImpl reactHostImpl, int i6, int i7, Task it) {
        kotlin.jvm.internal.m.f(it, "it");
        return reactHostImpl.waitThenCallGetOrCreateReactInstanceTaskWithRetries(i6 + 1, i7);
    }

    @Override // com.facebook.react.ReactHost
    public void addBeforeDestroyListener(InterfaceC1490a onBeforeDestroy) {
        kotlin.jvm.internal.m.f(onBeforeDestroy, "onBeforeDestroy");
        this.beforeDestroyListeners.add(onBeforeDestroy);
    }

    @Override // com.facebook.react.ReactHost
    public void addReactInstanceEventListener(ReactInstanceEventListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        this.reactInstanceEventListeners.add(listener);
    }

    public final void attachSurface$ReactAndroid_release(ReactSurfaceImpl surface) {
        kotlin.jvm.internal.m.f(surface, "surface");
        ReactHostStateTracker.enterState$default(this.stateTracker, "attachSurface(surfaceId = " + surface.getSurfaceID() + ")", null, 2, null);
        synchronized (this.attachedSurfaces) {
            this.attachedSurfaces.add(surface);
        }
    }

    public final Task<Boolean> callFunctionOnModule$ReactAndroid_release(final String moduleName, final String methodName, final NativeArray args) {
        kotlin.jvm.internal.m.f(moduleName, "moduleName");
        kotlin.jvm.internal.m.f(methodName, "methodName");
        kotlin.jvm.internal.m.f(args, "args");
        return callWithExistingReactInstance$default(this, "callFunctionOnModule(\"" + moduleName + "\", \"" + methodName + "\")", null, new Function1() { // from class: com.facebook.react.runtime.P
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return ReactHostImpl.callFunctionOnModule$lambda$21(moduleName, methodName, args, (ReactInstance) obj);
            }
        }, 2, null);
    }

    @Override // com.facebook.react.ReactHost
    public ReactSurface createSurface(Context context, String moduleName, Bundle bundle) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(moduleName, "moduleName");
        ReactSurfaceImpl reactSurfaceImpl = new ReactSurfaceImpl(context, moduleName, bundle);
        ReactSurfaceView reactSurfaceView = new ReactSurfaceView(context, reactSurfaceImpl);
        reactSurfaceView.setShouldLogContentAppeared(true);
        reactSurfaceImpl.attachView(reactSurfaceView);
        reactSurfaceImpl.attach(this);
        return reactSurfaceImpl;
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> destroy(String reason, Exception exc, final Function1 onDestroyFinished) {
        kotlin.jvm.internal.m.f(reason, "reason");
        kotlin.jvm.internal.m.f(onDestroyFinished, "onDestroyFinished");
        TaskInterface<Void> taskInterfaceDestroy = destroy(reason, exc);
        kotlin.jvm.internal.m.d(taskInterfaceDestroy, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<java.lang.Void>");
        return Task.continueWith$default((Task) taskInterfaceDestroy, new Continuation() { // from class: com.facebook.react.runtime.k
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task) {
                return ReactHostImpl.destroy$lambda$9(onDestroyFinished, task);
            }
        }, null, 2, null);
    }

    public final void detachSurface$ReactAndroid_release(ReactSurfaceImpl surface) {
        kotlin.jvm.internal.m.f(surface, "surface");
        ReactHostStateTracker.enterState$default(this.stateTracker, "detachSurface(surfaceId = " + surface.getSurfaceID() + ")", null, 2, null);
        synchronized (this.attachedSurfaces) {
            this.attachedSurfaces.remove(surface);
        }
    }

    public final Activity getCurrentActivity$ReactAndroid_release() {
        return this.activity.get();
    }

    @Override // com.facebook.react.ReactHost
    public ReactContext getCurrentReactContext() {
        return this.bridgelessReactContextRef.getNullable();
    }

    public final DefaultHardwareBackBtnHandler getDefaultBackButtonHandler$ReactAndroid_release() {
        return new DefaultHardwareBackBtnHandler() { // from class: com.facebook.react.runtime.G
            @Override // com.facebook.react.modules.core.DefaultHardwareBackBtnHandler
            public final void invokeDefaultOnBackPressed() {
                ReactHostImpl._get_defaultBackButtonHandler_$lambda$18(this.f10854m);
            }
        };
    }

    @Override // com.facebook.react.ReactHost
    public DevSupportManager getDevSupportManager() {
        return this.devSupportManager;
    }

    public final EventDispatcher getEventDispatcher$ReactAndroid_release() {
        EventDispatcher eventDispatcher;
        ReactInstance reactInstance = this.reactInstance;
        return (reactInstance == null || (eventDispatcher = reactInstance.getEventDispatcher()) == null) ? BlackHoleEventDispatcher.INSTANCE : eventDispatcher;
    }

    public final JavaScriptContextHolder getJavaScriptContextHolder$ReactAndroid_release() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getJavaScriptContextHolder();
        }
        return null;
    }

    public final CallInvokerHolder getJsCallInvokerHolder$ReactAndroid_release() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getJSCallInvokerHolder();
        }
        raiseSoftException$default(this, "getJSCallInvokerHolder()", "Tried to get JSCallInvokerHolder while instance is not ready", null, 4, null);
        return null;
    }

    public final Activity getLastUsedActivity$ReactAndroid_release() {
        WeakReference<Activity> weakReference = this.lastUsedActivityRef.get();
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.facebook.react.ReactHost
    public LifecycleState getLifecycleState() {
        return this.reactLifecycleStateManager.getLifecycleState();
    }

    @Override // com.facebook.react.ReactHost
    public MemoryPressureRouter getMemoryPressureRouter() {
        return this.memoryPressureRouter;
    }

    public final <T extends NativeModule> T getNativeModule$ReactAndroid_release(Class<T> nativeModuleInterface) {
        kotlin.jvm.internal.m.f(nativeModuleInterface, "nativeModuleInterface");
        if (!ReactBuildConfig.UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE && kotlin.jvm.internal.m.b(nativeModuleInterface, UIManagerModule.class)) {
            ReactSoftExceptionLogger.logSoftExceptionVerbose(TAG, new ReactNoCrashSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return (T) reactInstance.getNativeModule(nativeModuleInterface);
        }
        return null;
    }

    public final Collection<NativeModule> getNativeModules$ReactAndroid_release() {
        Collection<NativeModule> nativeModules;
        ReactInstance reactInstance = this.reactInstance;
        return (reactInstance == null || (nativeModules = reactInstance.getNativeModules()) == null) ? AbstractC0390o.i() : nativeModules;
    }

    public final ReactHostInspectorTarget getOrCreateReactHostInspectorTarget$ReactAndroid_release() {
        if (this.reactHostInspectorTarget == null && InspectorFlags.getFuseboxEnabled()) {
            this.reactHostInspectorTarget = new ReactHostInspectorTarget(this);
        }
        return this.reactHostInspectorTarget;
    }

    public final ReactHostInspectorTarget getReactHostInspectorTarget$ReactAndroid_release() {
        return this.reactHostInspectorTarget;
    }

    @Override // com.facebook.react.ReactHost
    public ReactQueueConfiguration getReactQueueConfiguration() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getReactQueueConfiguration();
        }
        return null;
    }

    public final RuntimeExecutor getRuntimeExecutor$ReactAndroid_release() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getBufferedRuntimeExecutor();
        }
        raiseSoftException$default(this, "getRuntimeExecutor()", "Tried to get runtime executor while instance is not ready", null, 4, null);
        return null;
    }

    public final FabricUIManager getUiManager$ReactAndroid_release() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getFabricUIManager();
        }
        return null;
    }

    public final void handleHostException$ReactAndroid_release(Exception e6) {
        kotlin.jvm.internal.m.f(e6, "e");
        String str = "handleHostException(message = \"" + e6.getMessage() + "\")";
        ReactHostStateTracker.enterState$default(this.stateTracker, str, null, 2, null);
        if (this.useDevSupport) {
            getDevSupportManager().handleException(e6);
        } else {
            this.reactHostDelegate.handleInstanceException(e6);
        }
        destroy(str, e6);
    }

    public final <T extends NativeModule> boolean hasNativeModule$ReactAndroid_release(Class<T> nativeModuleInterface) {
        kotlin.jvm.internal.m.f(nativeModuleInterface, "nativeModuleInterface");
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.hasNativeModule(nativeModuleInterface);
        }
        return false;
    }

    @Override // com.facebook.react.ReactHost
    public void invalidate() {
        AbstractC1855a.b(TAG, "ReactHostImpl.invalidate()");
        this.hostInvalidated = true;
        destroy("ReactHostImpl.invalidate()", null);
    }

    public final boolean isInstanceInitialized$ReactAndroid_release() {
        return this.reactInstance != null;
    }

    public final boolean isSurfaceAttached$ReactAndroid_release(ReactSurfaceImpl surface) {
        boolean zContains;
        kotlin.jvm.internal.m.f(surface, "surface");
        synchronized (this.attachedSurfaces) {
            zContains = this.attachedSurfaces.contains(surface);
        }
        return zContains;
    }

    public final boolean isSurfaceWithModuleNameAttached$ReactAndroid_release(String moduleName) {
        boolean z6;
        kotlin.jvm.internal.m.f(moduleName, "moduleName");
        synchronized (this.attachedSurfaces) {
            try {
                Set<ReactSurfaceImpl> set = this.attachedSurfaces;
                z6 = false;
                if (set == null || !set.isEmpty()) {
                    Iterator<T> it = set.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (kotlin.jvm.internal.m.b(((ReactSurfaceImpl) it.next()).getModuleName(), moduleName)) {
                            z6 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    public final Task<Boolean> loadBundle$ReactAndroid_release(final JSBundleLoader bundleLoader) {
        kotlin.jvm.internal.m.f(bundleLoader, "bundleLoader");
        final String str = "loadBundle()";
        this.stateTracker.enterState("loadBundle()", "Schedule");
        return callWithExistingReactInstance$default(this, "loadBundle()", null, new Function1() { // from class: com.facebook.react.runtime.J
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return ReactHostImpl.loadBundle$lambda$19(this.f10861m, str, bundleLoader, (ReactInstance) obj);
            }
        }, 2, null);
    }

    @Override // com.facebook.react.ReactHost
    public void onActivityResult(Activity activity, int i6, int i7, Intent intent) {
        kotlin.jvm.internal.m.f(activity, "activity");
        String str = "onActivityResult(activity = \"" + activity + "\", requestCode = \"" + i6 + "\", resultCode = \"" + i7 + "\", data = \"" + intent + "\")";
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            currentReactContext.onActivityResult(activity, i6, i7, intent);
        } else {
            raiseSoftException$default(this, str, "Tried to access onActivityResult while context is not ready", null, 4, null);
        }
    }

    @Override // com.facebook.react.ReactHost
    public boolean onBackPressed() {
        DeviceEventManagerModule deviceEventManagerModule;
        UiThreadUtil.assertOnUiThread();
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance == null || (deviceEventManagerModule = (DeviceEventManagerModule) reactInstance.getNativeModule(DeviceEventManagerModule.class)) == null) {
            return false;
        }
        deviceEventManagerModule.emitHardwareBackPressed();
        return true;
    }

    @Override // com.facebook.react.ReactHost
    public void onConfigurationChanged(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            if (ReactNativeFeatureFlags.enableFontScaleChangesUpdatingLayout()) {
                float pixelFromSP = PixelUtil.toPixelFromSP(1.0d);
                DisplayMetricsHolder.initDisplayMetrics(currentReactContext);
                if (pixelFromSP != PixelUtil.toPixelFromSP(1.0d)) {
                    synchronized (this.attachedSurfaces) {
                        try {
                            Iterator<T> it = this.attachedSurfaces.iterator();
                            while (it.hasNext()) {
                                ReactSurfaceView view = ((ReactSurfaceImpl) it.next()).getView();
                                if (view != null) {
                                    view.requestLayout();
                                }
                            }
                            S4.v vVar = S4.v.f4429a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            AppearanceModule appearanceModule = (AppearanceModule) currentReactContext.getNativeModule(AppearanceModule.class);
            if (appearanceModule != null) {
                appearanceModule.onConfigurationChanged(context);
            }
        }
    }

    @Override // com.facebook.react.ReactHost
    public void onHostDestroy() {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onHostDestroy()", null, 2, null);
        maybeEnableDevSupport(false);
        moveToHostDestroy(getCurrentReactContext());
    }

    @Override // com.facebook.react.ReactHost
    public void onHostLeaveHint(Activity activity) {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onUserLeaveHint(activity)", null, 2, null);
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            currentReactContext.onUserLeaveHint(activity);
        }
    }

    @Override // com.facebook.react.ReactHost
    public void onHostPause(Activity activity) {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onHostPause(activity)", null, 2, null);
        Activity currentActivity$ReactAndroid_release = getCurrentActivity$ReactAndroid_release();
        if (currentActivity$ReactAndroid_release != null) {
            boolean z6 = activity == currentActivity$ReactAndroid_release;
            if (!z6) {
                String str = "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + currentActivity$ReactAndroid_release.getClass().getSimpleName() + " Paused activity: " + (activity == null ? "null" : activity.getClass().getSimpleName());
                if (ReactNativeFeatureFlags.skipActivityIdentityAssertionOnHostPause()) {
                    AbstractC1855a.K(TAG, "onHostPause(activity)", str);
                } else {
                    AbstractC1798a.b(z6, str);
                }
            }
        }
        maybeEnableDevSupport(false);
        this.defaultHardwareBackBtnHandler = null;
        this.reactLifecycleStateManager.moveToOnHostPause(getCurrentReactContext(), currentActivity$ReactAndroid_release);
    }

    @Override // com.facebook.react.ReactHost
    public void onHostResume(Activity activity, DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler) {
        this.defaultHardwareBackBtnHandler = defaultHardwareBackBtnHandler;
        onHostResume(activity);
    }

    @Override // com.facebook.react.ReactHost
    public void onNewIntent(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        kotlin.jvm.internal.m.f(intent, "intent");
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext == null) {
            raiseSoftException$default(this, "onNewIntent(intent = \"" + intent + "\")", "Tried to access onNewIntent while context is not ready", null, 4, null);
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && ((kotlin.jvm.internal.m.b("android.intent.action.VIEW", action) || kotlin.jvm.internal.m.b("android.nfc.action.NDEF_DISCOVERED", action)) && (deviceEventManagerModule = (DeviceEventManagerModule) currentReactContext.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        currentReactContext.onNewIntent(getCurrentActivity$ReactAndroid_release(), intent);
    }

    @Override // com.facebook.react.ReactHost
    public void onWindowFocusChange(boolean z6) {
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            currentReactContext.onWindowFocusChange(z6);
            return;
        }
        raiseSoftException$default(this, "onWindowFocusChange(hasFocus = \"" + z6 + "\")", "Tried to access onWindowFocusChange while context is not ready", null, 4, null);
    }

    public final TaskInterface<Void> prerenderSurface$ReactAndroid_release(final ReactSurfaceImpl surface) {
        kotlin.jvm.internal.m.f(surface, "surface");
        final String str = "prerenderSurface(surfaceId = " + surface.getSurfaceID() + ")";
        this.stateTracker.enterState(str, "Schedule");
        attachSurface$ReactAndroid_release(surface);
        return callAfterGetOrCreateReactInstance(str, this.bgExecutor, new Function1() { // from class: com.facebook.react.runtime.l
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return ReactHostImpl.prerenderSurface$lambda$2(this.f10939m, str, surface, (ReactInstance) obj);
            }
        });
    }

    public final Task<Boolean> registerSegment$ReactAndroid_release(final int i6, final String path, final Callback callback) {
        kotlin.jvm.internal.m.f(path, "path");
        final String str = "registerSegment(segmentId = \"" + i6 + "\", path = \"" + path + "\")";
        this.stateTracker.enterState(str, "Schedule");
        return callWithExistingReactInstance$default(this, str, null, new Function1() { // from class: com.facebook.react.runtime.j
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return ReactHostImpl.registerSegment$lambda$20(this.f10933m, str, i6, path, callback, (ReactInstance) obj);
            }
        }, 2, null);
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> reload(final String reason) {
        kotlin.jvm.internal.m.f(reason, "reason");
        return Task.Companion.call(new Callable() { // from class: com.facebook.react.runtime.x
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.reload$lambda$8(this.f10959m, reason);
            }
        }, this.bgExecutor);
    }

    @Override // com.facebook.react.ReactHost
    public void removeBeforeDestroyListener(InterfaceC1490a onBeforeDestroy) {
        kotlin.jvm.internal.m.f(onBeforeDestroy, "onBeforeDestroy");
        this.beforeDestroyListeners.remove(onBeforeDestroy);
    }

    @Override // com.facebook.react.ReactHost
    public void removeReactInstanceEventListener(ReactInstanceEventListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        this.reactInstanceEventListeners.remove(listener);
    }

    @Override // com.facebook.react.ReactHost
    public void setBundleSource(String filePath) {
        kotlin.jvm.internal.m.f(filePath, "filePath");
        getDevSupportManager().setBundleFilePath(filePath);
        reload("Change bundle source");
    }

    @Override // com.facebook.react.ReactHost
    public void setDevMenuConfiguration(DevMenuConfiguration config) {
        kotlin.jvm.internal.m.f(config, "config");
        getDevSupportManager().setDevMenuEnabled(config.getDevMenuEnabled());
        getDevSupportManager().setShakeGestureEnabled(config.getShakeGestureEnabled());
        getDevSupportManager().setKeyboardShortcutsEnabled(config.getKeyboardShortcutsEnabled());
    }

    public final void setReactHostInspectorTarget$ReactAndroid_release(ReactHostInspectorTarget reactHostInspectorTarget) {
        this.reactHostInspectorTarget = reactHostInspectorTarget;
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> start() {
        return Task.Companion.call(new Callable() { // from class: com.facebook.react.runtime.M
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f10871m.getOrCreateStartTask();
            }
        }, this.bgExecutor);
    }

    public final TaskInterface<Void> startSurface$ReactAndroid_release(final ReactSurfaceImpl surface) {
        kotlin.jvm.internal.m.f(surface, "surface");
        final String str = "startSurface(surfaceId = " + surface.getSurfaceID() + ")";
        this.stateTracker.enterState(str, "Schedule");
        attachSurface$ReactAndroid_release(surface);
        return callAfterGetOrCreateReactInstance(str, this.bgExecutor, new Function1() { // from class: com.facebook.react.runtime.I
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return ReactHostImpl.startSurface$lambda$3(this.f10858m, str, surface, (ReactInstance) obj);
            }
        });
    }

    public final TaskInterface<Void> stopSurface$ReactAndroid_release(final ReactSurfaceImpl surface) {
        kotlin.jvm.internal.m.f(surface, "surface");
        final String str = "stopSurface(surfaceId = " + surface.getSurfaceID() + ")";
        this.stateTracker.enterState(str, "Schedule");
        detachSurface$ReactAndroid_release(surface);
        return callWithExistingReactInstance(str, this.bgExecutor, new Function1() { // from class: com.facebook.react.runtime.E
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return ReactHostImpl.stopSurface$lambda$4(this.f10848m, str, surface, (ReactInstance) obj);
            }
        }).makeVoid();
    }

    public final void unregisterInstanceFromInspector$ReactAndroid_release(ReactInstance reactInstance) {
        if (reactInstance != null) {
            if (InspectorFlags.getFuseboxEnabled()) {
                ReactHostInspectorTarget reactHostInspectorTarget = this.reactHostInspectorTarget;
                boolean z6 = false;
                if (reactHostInspectorTarget != null && reactHostInspectorTarget.isValid()) {
                    z6 = true;
                }
                AbstractC1798a.b(z6, "Host inspector target destroyed before instance was unregistered");
            }
            reactInstance.unregisterFromInspector();
        }
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> destroy(final String reason, final Exception exc) {
        kotlin.jvm.internal.m.f(reason, "reason");
        return Task.Companion.call(new Callable() { // from class: com.facebook.react.runtime.K
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.destroy$lambda$11(this.f10864m, reason, exc);
            }
        }, this.bgExecutor);
    }

    @Override // com.facebook.react.ReactHost
    public void onHostResume(Activity activity) {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onHostResume(activity)", null, 2, null);
        setCurrentActivity(activity);
        maybeEnableDevSupport(true);
        this.reactLifecycleStateManager.moveToOnHostResume(getCurrentReactContext(), activity);
    }

    @Override // com.facebook.react.ReactHost
    public void setBundleSource(String debugServerHost, String moduleName, Function1 queryMapper) {
        kotlin.jvm.internal.m.f(debugServerHost, "debugServerHost");
        kotlin.jvm.internal.m.f(moduleName, "moduleName");
        kotlin.jvm.internal.m.f(queryMapper, "queryMapper");
        AbstractC1767i.d(o5.L.a(Z.a()), null, null, new C08561(queryMapper, debugServerHost, moduleName, null), 3, null);
    }

    @Override // com.facebook.react.ReactHost
    public void onHostDestroy(Activity activity) {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onHostDestroy(activity)", null, 2, null);
        if (getCurrentActivity$ReactAndroid_release() == activity) {
            maybeEnableDevSupport(false);
            moveToHostDestroy(getCurrentReactContext());
        }
    }

    public final NativeModule getNativeModule$ReactAndroid_release(String nativeModuleName) {
        kotlin.jvm.internal.m.f(nativeModuleName, "nativeModuleName");
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getNativeModule(nativeModuleName);
        }
        return null;
    }

    @Override // com.facebook.react.ReactHost
    public void onHostPause() {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onHostPause()", null, 2, null);
        maybeEnableDevSupport(false);
        this.defaultHardwareBackBtnHandler = null;
        this.reactLifecycleStateManager.moveToOnHostPause(getCurrentReactContext(), getCurrentActivity$ReactAndroid_release());
    }

    public /* synthetic */ ReactHostImpl(Context context, ReactHostDelegate reactHostDelegate, ComponentFactory componentFactory, Executor executor, Executor executor2, boolean z6, boolean z7, DevSupportManagerFactory devSupportManagerFactory, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, reactHostDelegate, componentFactory, (i6 & 8) != 0 ? Executors.newSingleThreadExecutor() : executor, (i6 & 16) != 0 ? Task.UI_THREAD_EXECUTOR : executor2, z6, z7, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? null : devSupportManagerFactory);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReactHostImpl(Context context, ReactHostDelegate delegate, ComponentFactory componentFactory, boolean z6, boolean z7) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(delegate, "delegate");
        kotlin.jvm.internal.m.f(componentFactory, "componentFactory");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.m.e(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this(context, delegate, componentFactory, executorServiceNewSingleThreadExecutor, Task.UI_THREAD_EXECUTOR, z6, z7, null, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, null);
    }
}
