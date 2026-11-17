package com.facebook.react;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.DoubleTapReloadRecognizer;
import com.facebook.react.devsupport.ReleaseDevSupportManager;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.interfaces.fabric.ReactSurface;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ReactDelegate {
    private final Activity activity;
    private DoubleTapReloadRecognizer doubleTapReloadRecognizer;
    private ReactRootView internalReactRootView;
    private boolean isFabricEnabled;
    private Bundle launchOptions;
    private final String mainComponentName;
    private ReactHost reactHost;
    private ReactNativeHost reactNativeHost;
    private ReactSurface reactSurface;

    public ReactDelegate(Activity activity, ReactNativeHost reactNativeHost, String str, Bundle bundle) {
        kotlin.jvm.internal.m.f(activity, "activity");
        this.isFabricEnabled = ReactNativeNewArchitectureFeatureFlags.enableFabricRenderer();
        this.activity = activity;
        this.mainComponentName = str;
        this.launchOptions = bundle;
        this.doubleTapReloadRecognizer = new DoubleTapReloadRecognizer();
        this.reactNativeHost = reactNativeHost;
    }

    private final DevSupportManager getDevSupportManager() {
        ReactNativeHost reactNativeHost;
        ReactInstanceManager reactInstanceManager;
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            ReactHost reactHost = this.reactHost;
            if ((reactHost != null ? reactHost.getDevSupportManager() : null) != null) {
                ReactHost reactHost2 = this.reactHost;
                if (reactHost2 != null) {
                    return reactHost2.getDevSupportManager();
                }
                return null;
            }
        }
        ReactNativeHost reactNativeHost2 = this.reactNativeHost;
        if (reactNativeHost2 != null && reactNativeHost2.hasInstance()) {
            ReactNativeHost reactNativeHost3 = this.reactNativeHost;
            if ((reactNativeHost3 != null ? reactNativeHost3.getReactInstanceManager() : null) != null && (reactNativeHost = this.reactNativeHost) != null && (reactInstanceManager = reactNativeHost.getReactInstanceManager()) != null) {
                return reactInstanceManager.getDevSupportManager();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reload$lambda$0(ReactDelegate reactDelegate) {
        ReactNativeHost reactNativeHost;
        ReactInstanceManager reactInstanceManager;
        ReactNativeHost reactNativeHost2 = reactDelegate.reactNativeHost;
        if (reactNativeHost2 == null || !reactNativeHost2.hasInstance()) {
            return;
        }
        ReactNativeHost reactNativeHost3 = reactDelegate.reactNativeHost;
        if ((reactNativeHost3 != null ? reactNativeHost3.getReactInstanceManager() : null) == null || (reactNativeHost = reactDelegate.reactNativeHost) == null || (reactInstanceManager = reactNativeHost.getReactInstanceManager()) == null) {
            return;
        }
        reactInstanceManager.recreateReactContextInBackground();
    }

    protected ReactRootView createRootView() {
        ReactRootView reactRootView = new ReactRootView(this.activity);
        reactRootView.setIsFabric(this.isFabricEnabled);
        return reactRootView;
    }

    public final ReactContext getCurrentReactContext() {
        if (!ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            return getReactInstanceManager().getCurrentReactContext();
        }
        ReactHost reactHost = this.reactHost;
        if (reactHost == null || reactHost == null) {
            return null;
        }
        return reactHost.getCurrentReactContext();
    }

    public final ReactHost getReactHost() {
        return this.reactHost;
    }

    public final ReactInstanceManager getReactInstanceManager() {
        ReactNativeHost reactNativeHost = this.reactNativeHost;
        if (reactNativeHost == null) {
            throw new IllegalStateException("Cannot get ReactInstanceManager without a ReactNativeHost.");
        }
        ReactInstanceManager reactInstanceManager = reactNativeHost.getReactInstanceManager();
        kotlin.jvm.internal.m.e(reactInstanceManager, "getReactInstanceManager(...)");
        return reactInstanceManager;
    }

    public final ReactRootView getReactRootView() {
        if (!ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            return this.internalReactRootView;
        }
        ReactSurface reactSurface = this.reactSurface;
        if (reactSurface != null) {
            return (ReactRootView) (reactSurface != null ? reactSurface.getView() : null);
        }
        return null;
    }

    protected final boolean isFabricEnabled() {
        return this.isFabricEnabled;
    }

    public final void loadApp() {
        String str = this.mainComponentName;
        if (str == null) {
            throw new IllegalArgumentException("Cannot loadApp without a main component name.");
        }
        loadApp(str);
    }

    public final void onActivityResult(int i6, int i7, Intent intent, boolean z6) {
        ReactNativeHost reactNativeHost;
        ReactInstanceManager reactInstanceManager;
        ReactHost reactHost;
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && (reactHost = this.reactHost) != null && z6) {
            if (reactHost != null) {
                reactHost.onActivityResult(this.activity, i6, i7, intent);
                return;
            }
            return;
        }
        ReactNativeHost reactNativeHost2 = this.reactNativeHost;
        if (reactNativeHost2 == null || !reactNativeHost2.hasInstance() || !z6 || (reactNativeHost = this.reactNativeHost) == null || (reactInstanceManager = reactNativeHost.getReactInstanceManager()) == null) {
            return;
        }
        reactInstanceManager.onActivityResult(this.activity, i6, i7, intent);
    }

    public final boolean onBackPressed() {
        ReactInstanceManager reactInstanceManager;
        ReactHost reactHost;
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && (reactHost = this.reactHost) != null) {
            if (reactHost != null) {
                reactHost.onBackPressed();
            }
            return true;
        }
        ReactNativeHost reactNativeHost = this.reactNativeHost;
        if (reactNativeHost == null || !reactNativeHost.hasInstance()) {
            return false;
        }
        ReactNativeHost reactNativeHost2 = this.reactNativeHost;
        if (reactNativeHost2 != null && (reactInstanceManager = reactNativeHost2.getReactInstanceManager()) != null) {
            reactInstanceManager.onBackPressed();
        }
        return true;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        ReactHost reactHost;
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && (reactHost = this.reactHost) != null) {
            if (reactHost != null) {
                Activity activity = this.activity;
                if (activity == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                reactHost.onConfigurationChanged(activity);
                return;
            }
            return;
        }
        ReactNativeHost reactNativeHost = this.reactNativeHost;
        if (reactNativeHost == null || !reactNativeHost.hasInstance()) {
            return;
        }
        ReactInstanceManager reactInstanceManager = getReactInstanceManager();
        Activity activity2 = this.activity;
        if (activity2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        reactInstanceManager.onConfigurationChanged(activity2, configuration);
    }

    public final void onHostDestroy() {
        ReactNativeHost reactNativeHost;
        ReactInstanceManager reactInstanceManager;
        ReactHost reactHost;
        unloadApp();
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && (reactHost = this.reactHost) != null) {
            if (reactHost != null) {
                reactHost.onHostDestroy(this.activity);
                return;
            }
            return;
        }
        ReactNativeHost reactNativeHost2 = this.reactNativeHost;
        if (reactNativeHost2 == null || !reactNativeHost2.hasInstance() || (reactNativeHost = this.reactNativeHost) == null || (reactInstanceManager = reactNativeHost.getReactInstanceManager()) == null) {
            return;
        }
        reactInstanceManager.onHostDestroy(this.activity);
    }

    public final void onHostPause() {
        ReactNativeHost reactNativeHost;
        ReactInstanceManager reactInstanceManager;
        ReactHost reactHost;
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && (reactHost = this.reactHost) != null) {
            if (reactHost != null) {
                reactHost.onHostPause(this.activity);
                return;
            }
            return;
        }
        ReactNativeHost reactNativeHost2 = this.reactNativeHost;
        if (reactNativeHost2 == null || !reactNativeHost2.hasInstance() || (reactNativeHost = this.reactNativeHost) == null || (reactInstanceManager = reactNativeHost.getReactInstanceManager()) == null) {
            return;
        }
        reactInstanceManager.onHostPause(this.activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onHostResume() {
        ReactNativeHost reactNativeHost;
        ReactInstanceManager reactInstanceManager;
        ReactHost reactHost;
        if (!(this.activity instanceof DefaultHardwareBackBtnHandler)) {
            throw new ClassCastException("Host Activity `" + this.activity.getClass().getSimpleName() + "` does not implement DefaultHardwareBackBtnHandler");
        }
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && (reactHost = this.reactHost) != null) {
            if (reactHost != null) {
                Activity activity = this.activity;
                kotlin.jvm.internal.m.d(activity, "null cannot be cast to non-null type com.facebook.react.modules.core.DefaultHardwareBackBtnHandler");
                reactHost.onHostResume(activity, (DefaultHardwareBackBtnHandler) activity);
                return;
            }
            return;
        }
        ReactNativeHost reactNativeHost2 = this.reactNativeHost;
        if (reactNativeHost2 == null || !reactNativeHost2.hasInstance() || (reactNativeHost = this.reactNativeHost) == null || (reactInstanceManager = reactNativeHost.getReactInstanceManager()) == null) {
            return;
        }
        Activity activity2 = this.activity;
        kotlin.jvm.internal.m.d(activity2, "null cannot be cast to non-null type com.facebook.react.modules.core.DefaultHardwareBackBtnHandler");
        reactInstanceManager.onHostResume(activity2, (DefaultHardwareBackBtnHandler) activity2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onKeyDown(int r2, android.view.KeyEvent r3) {
        /*
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.m.f(r3, r0)
            r0 = 90
            if (r2 != r0) goto L34
            boolean r2 = com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()
            r0 = 1
            if (r2 == 0) goto L1c
            com.facebook.react.ReactHost r2 = r1.reactHost
            if (r2 == 0) goto L19
            com.facebook.react.devsupport.interfaces.DevSupportManager r2 = r2.getDevSupportManager()
            goto L1a
        L19:
            r2 = 0
        L1a:
            if (r2 != 0) goto L30
        L1c:
            com.facebook.react.ReactNativeHost r2 = r1.reactNativeHost
            if (r2 == 0) goto L34
            boolean r2 = r2.hasInstance()
            if (r2 != r0) goto L34
            com.facebook.react.ReactNativeHost r2 = r1.reactNativeHost
            if (r2 == 0) goto L34
            boolean r2 = r2.getUseDeveloperSupport()
            if (r2 != r0) goto L34
        L30:
            r3.startTracking()
            return r0
        L34:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.ReactDelegate.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    public final boolean onKeyLongPress(int i6) {
        ReactNativeHost reactNativeHost;
        ReactInstanceManager reactInstanceManager;
        ReactHost reactHost;
        if (i6 != 4 && i6 != 90) {
            return false;
        }
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && (reactHost = this.reactHost) != null) {
            DevSupportManager devSupportManager = reactHost != null ? reactHost.getDevSupportManager() : null;
            if (devSupportManager == null || (devSupportManager instanceof ReleaseDevSupportManager)) {
                return false;
            }
            devSupportManager.showDevOptionsDialog();
            return true;
        }
        ReactNativeHost reactNativeHost2 = this.reactNativeHost;
        if (reactNativeHost2 == null || !reactNativeHost2.hasInstance() || (reactNativeHost = this.reactNativeHost) == null || !reactNativeHost.getUseDeveloperSupport()) {
            return false;
        }
        ReactNativeHost reactNativeHost3 = this.reactNativeHost;
        if (reactNativeHost3 != null && (reactInstanceManager = reactNativeHost3.getReactInstanceManager()) != null) {
            reactInstanceManager.showDevOptionsDialog();
        }
        return true;
    }

    public final boolean onNewIntent(Intent intent) {
        ReactInstanceManager reactInstanceManager;
        ReactHost reactHost;
        kotlin.jvm.internal.m.f(intent, "intent");
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && (reactHost = this.reactHost) != null) {
            if (reactHost != null) {
                reactHost.onNewIntent(intent);
            }
            return true;
        }
        ReactNativeHost reactNativeHost = this.reactNativeHost;
        if (reactNativeHost == null || !reactNativeHost.hasInstance()) {
            return false;
        }
        ReactNativeHost reactNativeHost2 = this.reactNativeHost;
        if (reactNativeHost2 != null && (reactInstanceManager = reactNativeHost2.getReactInstanceManager()) != null) {
            reactInstanceManager.onNewIntent(intent);
        }
        return true;
    }

    public final void onUserLeaveHint() {
        ReactNativeHost reactNativeHost;
        ReactInstanceManager reactInstanceManager;
        ReactHost reactHost;
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && (reactHost = this.reactHost) != null) {
            if (reactHost != null) {
                reactHost.onHostLeaveHint(this.activity);
                return;
            }
            return;
        }
        ReactNativeHost reactNativeHost2 = this.reactNativeHost;
        if (reactNativeHost2 == null || !reactNativeHost2.hasInstance() || (reactNativeHost = this.reactNativeHost) == null || (reactInstanceManager = reactNativeHost.getReactInstanceManager()) == null) {
            return;
        }
        reactInstanceManager.onUserLeaveHint(this.activity);
    }

    public final void onWindowFocusChanged(boolean z6) {
        ReactNativeHost reactNativeHost;
        ReactInstanceManager reactInstanceManager;
        ReactHost reactHost;
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && (reactHost = this.reactHost) != null) {
            if (reactHost != null) {
                reactHost.onWindowFocusChange(z6);
                return;
            }
            return;
        }
        ReactNativeHost reactNativeHost2 = this.reactNativeHost;
        if (reactNativeHost2 == null || !reactNativeHost2.hasInstance() || (reactNativeHost = this.reactNativeHost) == null || (reactInstanceManager = reactNativeHost.getReactInstanceManager()) == null) {
            return;
        }
        reactInstanceManager.onWindowFocusChange(z6);
    }

    public final void reload() {
        DevSupportManager devSupportManager = getDevSupportManager();
        if (devSupportManager == null) {
            return;
        }
        if (!(devSupportManager instanceof ReleaseDevSupportManager)) {
            devSupportManager.handleReloadJS();
            return;
        }
        if (!ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.h
                @Override // java.lang.Runnable
                public final void run() {
                    ReactDelegate.reload$lambda$0(this.f10779m);
                }
            });
            return;
        }
        ReactHost reactHost = this.reactHost;
        if (reactHost != null) {
            reactHost.reload("ReactDelegate.reload()");
        }
    }

    public final void setReactRootView(ReactRootView reactRootView) {
        this.internalReactRootView = reactRootView;
    }

    public final void setReactSurface(ReactSurface reactSurface) {
        this.reactSurface = reactSurface;
    }

    public final boolean shouldShowDevMenuOrReload(int i6, KeyEvent keyEvent) {
        DevSupportManager devSupportManager = getDevSupportManager();
        if (devSupportManager != null && devSupportManager.getKeyboardShortcutsEnabled() && !(devSupportManager instanceof ReleaseDevSupportManager)) {
            if (i6 == 82) {
                devSupportManager.showDevOptionsDialog();
                return true;
            }
            DoubleTapReloadRecognizer doubleTapReloadRecognizer = this.doubleTapReloadRecognizer;
            if (kotlin.jvm.internal.m.b(doubleTapReloadRecognizer != null ? Boolean.valueOf(doubleTapReloadRecognizer.didDoubleTapR(i6, this.activity.getCurrentFocus())) : null, Boolean.TRUE)) {
                devSupportManager.handleReloadJS();
                return true;
            }
        }
        return false;
    }

    public final void unloadApp() {
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            ReactSurface reactSurface = this.reactSurface;
            if (reactSurface != null) {
                reactSurface.stop();
            }
            this.reactSurface = null;
            return;
        }
        ReactRootView reactRootView = this.internalReactRootView;
        if (reactRootView != null) {
            if (reactRootView != null) {
                reactRootView.unmountReactApplication();
            }
            this.internalReactRootView = null;
        }
    }

    public final void loadApp(String appKey) {
        kotlin.jvm.internal.m.f(appKey, "appKey");
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            ReactHost reactHost = this.reactHost;
            if (this.reactSurface == null && reactHost != null) {
                this.reactSurface = reactHost.createSurface(this.activity, appKey, this.launchOptions);
            }
            ReactSurface reactSurface = this.reactSurface;
            if (reactSurface != null) {
                reactSurface.start();
                return;
            }
            return;
        }
        if (this.internalReactRootView == null) {
            ReactRootView reactRootViewCreateRootView = createRootView();
            this.internalReactRootView = reactRootViewCreateRootView;
            ReactNativeHost reactNativeHost = this.reactNativeHost;
            if (reactNativeHost == null || reactRootViewCreateRootView == null) {
                return;
            }
            reactRootViewCreateRootView.startReactApplication(reactNativeHost != null ? reactNativeHost.getReactInstanceManager() : null, appKey, this.launchOptions);
            return;
        }
        throw new IllegalStateException("Cannot loadApp while app is already running.");
    }

    public ReactDelegate(Activity activity, ReactHost reactHost, String str, Bundle bundle) {
        kotlin.jvm.internal.m.f(activity, "activity");
        this.isFabricEnabled = ReactNativeNewArchitectureFeatureFlags.enableFabricRenderer();
        this.activity = activity;
        this.mainComponentName = str;
        this.launchOptions = bundle;
        this.doubleTapReloadRecognizer = new DoubleTapReloadRecognizer();
        this.reactHost = reactHost;
    }

    public ReactDelegate(Activity activity, ReactNativeHost reactNativeHost, String str, Bundle bundle, boolean z6) {
        kotlin.jvm.internal.m.f(activity, "activity");
        ReactNativeNewArchitectureFeatureFlags.enableFabricRenderer();
        this.isFabricEnabled = z6;
        this.activity = activity;
        this.mainComponentName = str;
        this.launchOptions = bundle;
        this.doubleTapReloadRecognizer = new DoubleTapReloadRecognizer();
        this.reactNativeHost = reactNativeHost;
    }

    private static /* synthetic */ void getReactNativeHost$annotations() {
    }
}
