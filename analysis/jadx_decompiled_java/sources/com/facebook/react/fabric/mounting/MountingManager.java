package com.facebook.react.fabric.mounting;

import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.touch.JSResponderHandler;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManagerRegistry;
import com.facebook.yoga.p;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class MountingManager {
    public static final Companion Companion = new Companion(null);
    private static final int MAX_STOPPED_SURFACE_IDS_LENGTH = 15;
    private static final String TAG;
    private final JSResponderHandler jsResponderHandler;
    private SurfaceMountingManager lastQueriedSurfaceMountingManager;
    private SurfaceMountingManager mostRecentSurfaceMountingManager;
    private final MountItemExecutor mountItemExecutor;
    private final RootViewManager rootViewManager;
    private final CopyOnWriteArrayList<Integer> stoppedSurfaceIds;
    private final ConcurrentHashMap<Integer, SurfaceMountingManager> surfaceIdToManager;
    private final ViewManagerRegistry viewManagerRegistry;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return MountingManager.TAG;
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface MountItemExecutor {
        void executeItems(Queue<MountItem> queue);
    }

    static {
        String simpleName = MountingManager.class.getSimpleName();
        m.e(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    public MountingManager(ViewManagerRegistry viewManagerRegistry, MountItemExecutor mountItemExecutor) {
        m.f(viewManagerRegistry, "viewManagerRegistry");
        m.f(mountItemExecutor, "mountItemExecutor");
        this.viewManagerRegistry = viewManagerRegistry;
        this.mountItemExecutor = mountItemExecutor;
        this.surfaceIdToManager = new ConcurrentHashMap<>();
        this.stoppedSurfaceIds = new CopyOnWriteArrayList<>();
        this.jsResponderHandler = new JSResponderHandler();
        this.rootViewManager = new RootViewManager();
    }

    private final SurfaceMountingManager getSurfaceMountingManager(int i6, int i7) {
        return i6 == -1 ? getSurfaceManagerForView(i7) : getSurfaceManager(i6);
    }

    public final void attachRootView(int i6, View view, ThemedReactContext themedReactContext) {
        SurfaceMountingManager surfaceManagerEnforced = getSurfaceManagerEnforced(i6, "attachView");
        if (surfaceManagerEnforced.isStopped()) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Trying to attach a view to a stopped surface"));
        } else {
            surfaceManagerEnforced.attachRootView(view, themedReactContext);
        }
    }

    public final void clearJSResponder() {
        this.jsResponderHandler.clearJSResponder();
    }

    public final void enqueuePendingEvent(int i6, int i7, String str, boolean z6, WritableMap writableMap, int i8) {
        SurfaceMountingManager surfaceMountingManager = getSurfaceMountingManager(i6, i7);
        if (surfaceMountingManager == null) {
            AbstractC1855a.d(TAG, "Cannot queue event without valid surface mounting manager for tag: %d, surfaceId: %d", Integer.valueOf(i7), Integer.valueOf(i6));
        } else {
            surfaceMountingManager.enqueuePendingEvent(i7, str, z6, writableMap, i8);
        }
    }

    public final EventEmitterWrapper getEventEmitter(int i6, int i7) {
        SurfaceMountingManager surfaceMountingManager = getSurfaceMountingManager(i6, i7);
        if (surfaceMountingManager != null) {
            return surfaceMountingManager.getEventEmitter(i7);
        }
        return null;
    }

    public final SurfaceMountingManager getSurfaceManager(int i6) {
        SurfaceMountingManager surfaceMountingManager = this.lastQueriedSurfaceMountingManager;
        if (surfaceMountingManager != null && surfaceMountingManager.getSurfaceId() == i6) {
            return this.lastQueriedSurfaceMountingManager;
        }
        SurfaceMountingManager surfaceMountingManager2 = this.mostRecentSurfaceMountingManager;
        if (surfaceMountingManager2 != null && surfaceMountingManager2.getSurfaceId() == i6) {
            return this.mostRecentSurfaceMountingManager;
        }
        SurfaceMountingManager surfaceMountingManager3 = this.surfaceIdToManager.get(Integer.valueOf(i6));
        this.lastQueriedSurfaceMountingManager = surfaceMountingManager3;
        return surfaceMountingManager3;
    }

    public final SurfaceMountingManager getSurfaceManagerEnforced(int i6, String context) {
        m.f(context, "context");
        SurfaceMountingManager surfaceManager = getSurfaceManager(i6);
        if (surfaceManager != null) {
            return surfaceManager;
        }
        throw new RetryableMountingLayerException("Unable to find SurfaceMountingManager for surfaceId: [" + i6 + "]. Context: " + context);
    }

    public final SurfaceMountingManager getSurfaceManagerForView(int i6) {
        SurfaceMountingManager surfaceMountingManager = this.mostRecentSurfaceMountingManager;
        if (surfaceMountingManager != null && surfaceMountingManager.getViewExists(i6)) {
            return this.mostRecentSurfaceMountingManager;
        }
        Iterator<Map.Entry<Integer, SurfaceMountingManager>> it = this.surfaceIdToManager.entrySet().iterator();
        while (it.hasNext()) {
            SurfaceMountingManager value = it.next().getValue();
            if (value != this.mostRecentSurfaceMountingManager && value.getViewExists(i6)) {
                if (this.mostRecentSurfaceMountingManager == null) {
                    this.mostRecentSurfaceMountingManager = value;
                }
                return value;
            }
        }
        return null;
    }

    public final SurfaceMountingManager getSurfaceManagerForViewEnforced(int i6) {
        SurfaceMountingManager surfaceManagerForView = getSurfaceManagerForView(i6);
        if (surfaceManagerForView != null) {
            return surfaceManagerForView;
        }
        throw new RetryableMountingLayerException("Unable to find SurfaceMountingManager for tag: [" + i6 + "]");
    }

    public final boolean getViewExists(int i6) {
        return getSurfaceManagerForView(i6) != null;
    }

    public final boolean isWaitingForViewAttach(int i6) {
        SurfaceMountingManager surfaceManager = getSurfaceManager(i6);
        if (surfaceManager == null || surfaceManager.isStopped()) {
            return false;
        }
        return !surfaceManager.isRootViewAttached();
    }

    public final long measure(ReactContext reactContext, String str, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f6, p pVar, float f7, p pVar2, float[] fArr) {
        ViewManagerRegistry viewManagerRegistry = this.viewManagerRegistry;
        if (str != null) {
            return viewManagerRegistry.get(str).measure(reactContext, readableMap, readableMap2, readableMap3, f6, pVar, f7, pVar2, fArr);
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void receiveCommand(int i6, int i7, int i8, ReadableArray commandArgs) {
        m.f(commandArgs, "commandArgs");
        UiThreadUtil.assertOnUiThread();
        getSurfaceManagerEnforced(i6, "receiveCommand:int").receiveCommand(i7, i8, commandArgs);
    }

    public final void sendAccessibilityEvent(int i6, int i7, int i8) {
        UiThreadUtil.assertOnUiThread();
        if (i6 == -1) {
            getSurfaceManagerForViewEnforced(i7).sendAccessibilityEvent(i7, i8);
        } else {
            getSurfaceManagerEnforced(i6, "sendAccessibilityEvent").sendAccessibilityEvent(i7, i8);
        }
    }

    public final SurfaceMountingManager startSurface(int i6, ThemedReactContext themedReactContext, View view) {
        JSResponderHandler jSResponderHandler = this.jsResponderHandler;
        ViewManagerRegistry viewManagerRegistry = this.viewManagerRegistry;
        RootViewManager rootViewManager = this.rootViewManager;
        MountItemExecutor mountItemExecutor = this.mountItemExecutor;
        if (themedReactContext == null) {
            throw new IllegalStateException("Required value was null.");
        }
        SurfaceMountingManager surfaceMountingManager = new SurfaceMountingManager(i6, jSResponderHandler, viewManagerRegistry, rootViewManager, mountItemExecutor, themedReactContext);
        this.surfaceIdToManager.putIfAbsent(Integer.valueOf(i6), surfaceMountingManager);
        if (this.surfaceIdToManager.get(Integer.valueOf(i6)) != surfaceMountingManager) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Called startSurface more than once for the SurfaceId [" + i6 + "]"));
        }
        this.mostRecentSurfaceMountingManager = this.surfaceIdToManager.get(Integer.valueOf(i6));
        if (view != null) {
            surfaceMountingManager.attachRootView(view, themedReactContext);
        }
        return surfaceMountingManager;
    }

    public final void stopSurface(int i6) {
        SurfaceMountingManager surfaceMountingManager = this.surfaceIdToManager.get(Integer.valueOf(i6));
        if (surfaceMountingManager == null) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Cannot call stopSurface on non-existent surface: [" + i6 + "]"));
            return;
        }
        while (this.stoppedSurfaceIds.size() >= 15) {
            Integer num = this.stoppedSurfaceIds.get(0);
            if (num == null) {
                throw new IllegalStateException("Required value was null.");
            }
            this.surfaceIdToManager.remove(num);
            this.stoppedSurfaceIds.remove(num);
            AbstractC1855a.c(TAG, "Removing stale SurfaceMountingManager: [%d]", num);
        }
        this.stoppedSurfaceIds.add(Integer.valueOf(i6));
        surfaceMountingManager.stopSurface();
        if (this.mostRecentSurfaceMountingManager == surfaceMountingManager) {
            this.mostRecentSurfaceMountingManager = null;
        }
        if (this.lastQueriedSurfaceMountingManager == surfaceMountingManager) {
            this.lastQueriedSurfaceMountingManager = null;
        }
    }

    public final void storeSynchronousMountPropsOverride(int i6, ReadableMap readableMap) {
        UiThreadUtil.assertOnUiThread();
        if (readableMap == null) {
            return;
        }
        getSurfaceManagerForViewEnforced(i6).storeSynchronousMountPropsOverride(i6, readableMap);
    }

    public final boolean surfaceIsStopped(int i6) {
        if (this.stoppedSurfaceIds.contains(Integer.valueOf(i6))) {
            return true;
        }
        SurfaceMountingManager surfaceManager = getSurfaceManager(i6);
        return surfaceManager != null && surfaceManager.isStopped();
    }

    public final void updatePropsSynchronously(int i6, ReadableMap readableMap) {
        UiThreadUtil.assertOnUiThread();
        if (readableMap == null) {
            return;
        }
        getSurfaceManagerForViewEnforced(i6).updatePropsSynchronously(i6, readableMap);
    }

    public final void receiveCommand(int i6, int i7, String str, ReadableArray commandArgs) {
        m.f(commandArgs, "commandArgs");
        UiThreadUtil.assertOnUiThread();
        SurfaceMountingManager surfaceManagerEnforced = getSurfaceManagerEnforced(i6, "receiveCommand:string");
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        surfaceManagerEnforced.receiveCommand(i7, str, commandArgs);
    }
}
