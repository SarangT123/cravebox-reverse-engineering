package com.facebook.react;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.facebook.hermes.reactexecutor.HermesExecutor;
import com.facebook.react.ReactPackageTurboModuleManagerDelegate;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.common.SurfaceDelegateFactory;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import com.facebook.react.devsupport.DefaultDevSupportManagerFactory;
import com.facebook.react.devsupport.DevSupportManagerFactory;
import com.facebook.react.devsupport.interfaces.DevBundleDownloadListener;
import com.facebook.react.devsupport.interfaces.DevLoadingViewManager;
import com.facebook.react.devsupport.interfaces.PausedInDebuggerOverlayManager;
import com.facebook.react.devsupport.interfaces.RedBoxHandler;
import com.facebook.react.internal.ChoreographerProvider;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import com.facebook.react.packagerconnection.RequestHandler;
import com.microsoft.codepush.react.CodePushConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactInstanceManagerBuilder {
    private static final Companion Companion = new Companion(null);
    private static final String TAG;
    private Application application;
    private NotThreadSafeBridgeIdleDebugListener bridgeIdleDebugListener;
    private ChoreographerProvider choreographerProvider;
    private Activity currentActivity;
    private Map<String, ? extends RequestHandler> customPackagerCommandHandlers;
    private DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler;
    private DevBundleDownloadListener devBundleDownloadListener;
    private DevLoadingViewManager devLoadingViewManager;
    private DevSupportManagerFactory devSupportManagerFactory;
    private LifecycleState initialLifecycleState;
    private JavaScriptExecutorFactory javaScriptExecutorFactory;
    private String jsBundleAssetUrl;
    private JSBundleLoader jsBundleLoader;
    private JSExceptionHandler jsExceptionHandler;
    private String jsMainModulePath;
    private boolean keepActivity;
    private boolean lazyViewManagersEnabled;
    private PausedInDebuggerOverlayManager pausedInDebuggerOverlayManager;
    private RedBoxHandler redBoxHandler;
    private boolean requireActivity;
    private SurfaceDelegateFactory surfaceDelegateFactory;
    private ReactPackageTurboModuleManagerDelegate.Builder tmmDelegateBuilder;
    private UIManagerProvider uiManagerProvider;
    private boolean useDeveloperSupport;
    private final List<ReactPackage> packages = new ArrayList();
    private int minNumShakes = 1;
    private int minTimeLeftInFrameForNonBatchedOperationMs = -1;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("ReactInstanceManagerBuilder", LegacyArchitectureLogLevel.ERROR);
        String simpleName = ReactInstanceManagerBuilder.class.getSimpleName();
        kotlin.jvm.internal.m.e(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    private final JavaScriptExecutorFactory getDefaultJSExecutorFactory(String str, String str2, Context context) {
        ReactInstanceManager.initializeSoLoaderIfNecessary(context);
        try {
            HermesExecutor.f10234a.b();
            return new T0.a();
        } catch (UnsatisfiedLinkError unused) {
            AbstractC1855a.m(TAG, "Unable to load Hermes. Your application is not built correctly and will fail to execute");
            return null;
        }
    }

    public final ReactInstanceManagerBuilder addPackage(ReactPackage reactPackage) {
        kotlin.jvm.internal.m.f(reactPackage, "reactPackage");
        this.packages.add(reactPackage);
        return this;
    }

    public final ReactInstanceManagerBuilder addPackages(List<? extends ReactPackage> reactPackages) {
        kotlin.jvm.internal.m.f(reactPackages, "reactPackages");
        this.packages.addAll(reactPackages);
        return this;
    }

    public final ReactInstanceManager build() {
        Application application = this.application;
        if (application == null) {
            throw new IllegalStateException("Application property has not been set with this builder");
        }
        if (this.initialLifecycleState == LifecycleState.RESUMED && this.currentActivity == null) {
            throw new IllegalStateException("Activity needs to be set if initial lifecycle state is resumed");
        }
        if (!this.useDeveloperSupport && this.jsBundleAssetUrl == null && this.jsBundleLoader == null) {
            throw new IllegalStateException("JS Bundle File or Asset URL has to be provided when dev support is disabled");
        }
        if (this.jsMainModulePath == null && this.jsBundleAssetUrl == null && this.jsBundleLoader == null) {
            throw new IllegalStateException("Either MainModulePath or JS Bundle File needs to be provided");
        }
        String packageName = application.getPackageName();
        String friendlyDeviceName = AndroidInfoHelpers.getFriendlyDeviceName();
        String str = this.jsBundleAssetUrl;
        Activity activity = this.currentActivity;
        DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler = this.defaultHardwareBackBtnHandler;
        JavaScriptExecutorFactory defaultJSExecutorFactory = this.javaScriptExecutorFactory;
        if (defaultJSExecutorFactory == null) {
            kotlin.jvm.internal.m.c(packageName);
            Context applicationContext = application.getApplicationContext();
            kotlin.jvm.internal.m.e(applicationContext, "getApplicationContext(...)");
            defaultJSExecutorFactory = getDefaultJSExecutorFactory(packageName, friendlyDeviceName, applicationContext);
        }
        JSBundleLoader jSBundleLoaderCreateAssetLoader = this.jsBundleLoader;
        if (jSBundleLoaderCreateAssetLoader == null && str != null) {
            jSBundleLoaderCreateAssetLoader = JSBundleLoader.Companion.createAssetLoader(application, str, false);
        }
        JavaScriptExecutorFactory javaScriptExecutorFactory = defaultJSExecutorFactory;
        String str2 = this.jsMainModulePath;
        List<ReactPackage> list = this.packages;
        boolean z6 = this.useDeveloperSupport;
        DevSupportManagerFactory defaultDevSupportManagerFactory = this.devSupportManagerFactory;
        if (defaultDevSupportManagerFactory == null) {
            defaultDevSupportManagerFactory = new DefaultDevSupportManagerFactory();
        }
        DevSupportManagerFactory devSupportManagerFactory = defaultDevSupportManagerFactory;
        boolean z7 = this.requireActivity;
        boolean z8 = this.keepActivity;
        NotThreadSafeBridgeIdleDebugListener notThreadSafeBridgeIdleDebugListener = this.bridgeIdleDebugListener;
        LifecycleState lifecycleState = this.initialLifecycleState;
        if (lifecycleState == null) {
            throw new IllegalStateException("Initial lifecycle state was not set");
        }
        return new ReactInstanceManager(application, activity, defaultHardwareBackBtnHandler, javaScriptExecutorFactory, jSBundleLoaderCreateAssetLoader, str2, list, z6, devSupportManagerFactory, z7, z8, notThreadSafeBridgeIdleDebugListener, lifecycleState, this.jsExceptionHandler, this.redBoxHandler, this.lazyViewManagersEnabled, this.devBundleDownloadListener, this.minNumShakes, this.minTimeLeftInFrameForNonBatchedOperationMs, this.uiManagerProvider, this.customPackagerCommandHandlers, this.tmmDelegateBuilder, this.surfaceDelegateFactory, this.devLoadingViewManager, this.choreographerProvider, this.pausedInDebuggerOverlayManager);
    }

    public final ReactInstanceManagerBuilder setApplication(Application application) {
        kotlin.jvm.internal.m.f(application, "application");
        this.application = application;
        return this;
    }

    public final ReactInstanceManagerBuilder setBridgeIdleDebugListener(NotThreadSafeBridgeIdleDebugListener bridgeIdleDebugListener) {
        kotlin.jvm.internal.m.f(bridgeIdleDebugListener, "bridgeIdleDebugListener");
        this.bridgeIdleDebugListener = bridgeIdleDebugListener;
        return this;
    }

    public final ReactInstanceManagerBuilder setBundleAssetName(String str) {
        String str2;
        if (str == null) {
            str2 = null;
        } else {
            str2 = CodePushConstants.ASSETS_BUNDLE_PREFIX + str;
        }
        this.jsBundleAssetUrl = str2;
        this.jsBundleLoader = null;
        return this;
    }

    public final ReactInstanceManagerBuilder setChoreographerProvider(ChoreographerProvider choreographerProvider) {
        this.choreographerProvider = choreographerProvider;
        return this;
    }

    public final ReactInstanceManagerBuilder setCurrentActivity(Activity activity) {
        kotlin.jvm.internal.m.f(activity, "activity");
        this.currentActivity = activity;
        return this;
    }

    public final ReactInstanceManagerBuilder setCustomPackagerCommandHandlers(Map<String, ? extends RequestHandler> map) {
        this.customPackagerCommandHandlers = map;
        return this;
    }

    public final ReactInstanceManagerBuilder setDefaultHardwareBackBtnHandler(DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler) {
        kotlin.jvm.internal.m.f(defaultHardwareBackBtnHandler, "defaultHardwareBackBtnHandler");
        this.defaultHardwareBackBtnHandler = defaultHardwareBackBtnHandler;
        return this;
    }

    public final ReactInstanceManagerBuilder setDevBundleDownloadListener(DevBundleDownloadListener devBundleDownloadListener) {
        this.devBundleDownloadListener = devBundleDownloadListener;
        return this;
    }

    public final ReactInstanceManagerBuilder setDevLoadingViewManager(DevLoadingViewManager devLoadingViewManager) {
        this.devLoadingViewManager = devLoadingViewManager;
        return this;
    }

    public final ReactInstanceManagerBuilder setDevSupportManagerFactory(DevSupportManagerFactory devSupportManagerFactory) {
        this.devSupportManagerFactory = devSupportManagerFactory;
        return this;
    }

    public final ReactInstanceManagerBuilder setInitialLifecycleState(LifecycleState initialLifecycleState) {
        kotlin.jvm.internal.m.f(initialLifecycleState, "initialLifecycleState");
        this.initialLifecycleState = initialLifecycleState;
        return this;
    }

    public final ReactInstanceManagerBuilder setJSBundleFile(String jsBundleFile) {
        kotlin.jvm.internal.m.f(jsBundleFile, "jsBundleFile");
        if (!AbstractC1715h.H(jsBundleFile, CodePushConstants.ASSETS_BUNDLE_PREFIX, false, 2, null)) {
            return setJSBundleLoader(JSBundleLoader.Companion.createFileLoader(jsBundleFile));
        }
        this.jsBundleAssetUrl = jsBundleFile;
        this.jsBundleLoader = null;
        return this;
    }

    public final ReactInstanceManagerBuilder setJSBundleLoader(JSBundleLoader jsBundleLoader) {
        kotlin.jvm.internal.m.f(jsBundleLoader, "jsBundleLoader");
        this.jsBundleLoader = jsBundleLoader;
        this.jsBundleAssetUrl = null;
        return this;
    }

    public final ReactInstanceManagerBuilder setJSExceptionHandler(JSExceptionHandler jSExceptionHandler) {
        this.jsExceptionHandler = jSExceptionHandler;
        return this;
    }

    public final ReactInstanceManagerBuilder setJSMainModulePath(String jsMainModulePath) {
        kotlin.jvm.internal.m.f(jsMainModulePath, "jsMainModulePath");
        this.jsMainModulePath = jsMainModulePath;
        return this;
    }

    public final ReactInstanceManagerBuilder setJavaScriptExecutorFactory(JavaScriptExecutorFactory javaScriptExecutorFactory) {
        this.javaScriptExecutorFactory = javaScriptExecutorFactory;
        return this;
    }

    public final ReactInstanceManagerBuilder setKeepActivity(boolean z6) {
        this.keepActivity = z6;
        return this;
    }

    public final ReactInstanceManagerBuilder setLazyViewManagersEnabled(boolean z6) {
        this.lazyViewManagersEnabled = z6;
        return this;
    }

    public final ReactInstanceManagerBuilder setMinNumShakes(int i6) {
        this.minNumShakes = i6;
        return this;
    }

    public final ReactInstanceManagerBuilder setMinTimeLeftInFrameForNonBatchedOperationMs(int i6) {
        this.minTimeLeftInFrameForNonBatchedOperationMs = i6;
        return this;
    }

    public final ReactInstanceManagerBuilder setPausedInDebuggerOverlayManager(PausedInDebuggerOverlayManager pausedInDebuggerOverlayManager) {
        this.pausedInDebuggerOverlayManager = pausedInDebuggerOverlayManager;
        return this;
    }

    public final ReactInstanceManagerBuilder setReactPackageTurboModuleManagerDelegateBuilder(ReactPackageTurboModuleManagerDelegate.Builder builder) {
        this.tmmDelegateBuilder = builder;
        return this;
    }

    public final ReactInstanceManagerBuilder setRedBoxHandler(RedBoxHandler redBoxHandler) {
        this.redBoxHandler = redBoxHandler;
        return this;
    }

    public final ReactInstanceManagerBuilder setRequireActivity(boolean z6) {
        this.requireActivity = z6;
        return this;
    }

    public final ReactInstanceManagerBuilder setSurfaceDelegateFactory(SurfaceDelegateFactory surfaceDelegateFactory) {
        this.surfaceDelegateFactory = surfaceDelegateFactory;
        return this;
    }

    public final ReactInstanceManagerBuilder setUIManagerProvider(UIManagerProvider uIManagerProvider) {
        this.uiManagerProvider = uIManagerProvider;
        return this;
    }

    public final ReactInstanceManagerBuilder setUseDeveloperSupport(boolean z6) {
        this.useDeveloperSupport = z6;
        return this;
    }
}
