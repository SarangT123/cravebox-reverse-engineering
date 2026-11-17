package com.facebook.react.devsupport.interfaces;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.common.SurfaceDelegate;
import com.facebook.react.modules.debug.interfaces.DeveloperSettings;
import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface DevSupportManager extends JSExceptionHandler {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface PackagerLocationCustomizer {
        void run(Runnable runnable);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface PausedInDebuggerOverlayCommandListener {
        void onResume();
    }

    static /* synthetic */ void openDebugger$default(DevSupportManager devSupportManager, String str, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openDebugger");
        }
        if ((i6 & 1) != 0) {
            str = null;
        }
        devSupportManager.openDebugger(str);
    }

    void addCustomDevOption(String str, DevOptionHandler devOptionHandler);

    View createRootView(String str);

    SurfaceDelegate createSurfaceDelegate(String str);

    void destroyRootView(View view);

    File downloadBundleResourceFromUrlSync(String str, File file);

    default String getBundleFilePath() {
        return null;
    }

    Activity getCurrentActivity();

    ReactContext getCurrentReactContext();

    default boolean getDevMenuEnabled() {
        return true;
    }

    DeveloperSettings getDevSettings();

    boolean getDevSupportEnabled();

    String getDownloadedJSBundleFile();

    default boolean getKeyboardShortcutsEnabled() {
        return true;
    }

    int getLastErrorCookie();

    StackFrame[] getLastErrorStack();

    String getLastErrorTitle();

    ErrorType getLastErrorType();

    RedBoxHandler getRedBoxHandler();

    default boolean getShakeGestureEnabled() {
        return true;
    }

    String getSourceMapUrl();

    String getSourceUrl();

    void handleReloadJS();

    boolean hasUpToDateJSBundleInCache();

    void hidePausedInDebuggerOverlay();

    void hideRedboxDialog();

    void isPackagerRunning(PackagerStatusCallback packagerStatusCallback);

    void onNewReactContextCreated(ReactContext reactContext);

    void onReactInstanceDestroyed(ReactContext reactContext);

    void openDebugger(String str);

    Pair<String, StackFrame[]> processErrorCustomizers(Pair<String, StackFrame[]> pair);

    void registerErrorCustomizer(ErrorCustomizer errorCustomizer);

    void reloadJSFromServer(String str, BundleLoadCallback bundleLoadCallback);

    void reloadSettings();

    void setAdditionalOptionForPackager(String str, String str2);

    void setDevSupportEnabled(boolean z6);

    void setFpsDebugEnabled(boolean z6);

    void setHotModuleReplacementEnabled(boolean z6);

    void setPackagerLocationCustomizer(PackagerLocationCustomizer packagerLocationCustomizer);

    void showDevOptionsDialog();

    void showNewJSError(String str, ReadableArray readableArray, int i6);

    void showNewJavaError(String str, Throwable th);

    void showPausedInDebuggerOverlay(String str, PausedInDebuggerOverlayCommandListener pausedInDebuggerOverlayCommandListener);

    void startInspector();

    void stopInspector();

    void toggleElementInspector();

    default void setBundleFilePath(String str) {
    }

    default void setDevMenuEnabled(boolean z6) {
    }

    default void setKeyboardShortcutsEnabled(boolean z6) {
    }

    default void setShakeGestureEnabled(boolean z6) {
    }
}
