package com.facebook.react.fabric.mounting;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.touch.JSResponderHandler;
import com.facebook.react.uimanager.IViewGroupManager;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.ReactOverflowViewWithInset;
import com.facebook.react.uimanager.ReactRoot;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.ViewManagerRegistry;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import m.h;
import p1.AbstractC1798a;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class SurfaceMountingManager {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String PROP_OPACITY = "opacity";
    private static final String PROP_TRANSFORM = "transform";
    private static final boolean SHOW_CHANGED_VIEW_HIERARCHIES;
    public static final String TAG = "SurfaceMountingManager";
    private JSResponderHandler mJSResponderHandler;
    private MountingManager.MountItemExecutor mMountItemExecutor;
    private RootViewManager mRootViewManager;
    private final int mSurfaceId;
    private h mTagSetForStoppedSurface;
    private ThemedReactContext mThemedReactContext;
    private ViewManagerRegistry mViewManagerRegistry;
    private volatile boolean mIsStopped = false;
    private volatile boolean mRootViewAttached = false;
    private ConcurrentHashMap<Integer, ViewState> mTagToViewState = new ConcurrentHashMap<>();
    private final Queue<MountItem> mOnViewAttachMountItems = new ArrayDeque();
    private final Set<Integer> mErroneouslyReaddedReactTags = new HashSet();
    private final Set<Integer> mViewsWithActiveTouches = new HashSet();
    private final Set<Integer> mViewsToDeleteAfterTouchFinishes = new HashSet();
    private final h mTagToSynchronousMountProps = new h();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class PendingViewEvent {
        private final boolean mCanCoalesceEvent;
        private final int mEventCategory;
        private final String mEventName;
        private final WritableMap mParams;

        public PendingViewEvent(String str, WritableMap writableMap, int i6, boolean z6) {
            this.mEventName = str;
            this.mParams = writableMap;
            this.mEventCategory = i6;
            this.mCanCoalesceEvent = z6;
        }

        public void dispatch(EventEmitterWrapper eventEmitterWrapper) {
            if (this.mCanCoalesceEvent) {
                eventEmitterWrapper.dispatchUnique(this.mEventName, this.mParams);
            } else {
                eventEmitterWrapper.dispatch(this.mEventName, this.mParams, this.mEventCategory);
            }
        }
    }

    static {
        ReactBuildConfig reactBuildConfig = ReactBuildConfig.INSTANCE;
        SHOW_CHANGED_VIEW_HIERARCHIES = false;
    }

    public SurfaceMountingManager(int i6, JSResponderHandler jSResponderHandler, ViewManagerRegistry viewManagerRegistry, RootViewManager rootViewManager, MountingManager.MountItemExecutor mountItemExecutor, ThemedReactContext themedReactContext) {
        this.mSurfaceId = i6;
        this.mJSResponderHandler = jSResponderHandler;
        this.mViewManagerRegistry = viewManagerRegistry;
        this.mRootViewManager = rootViewManager;
        this.mMountItemExecutor = mountItemExecutor;
        this.mThemedReactContext = themedReactContext;
    }

    private void addRootView(final View view) {
        if (isStopped()) {
            return;
        }
        this.mTagToViewState.put(Integer.valueOf(this.mSurfaceId), new ViewState(this.mSurfaceId, view, this.mRootViewManager, true));
        GuardedRunnable guardedRunnable = new GuardedRunnable((ReactContext) AbstractC1798a.c(this.mThemedReactContext)) { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.1
            @Override // com.facebook.react.bridge.GuardedRunnable
            public void runGuarded() {
                if (SurfaceMountingManager.this.isStopped()) {
                    return;
                }
                if (view.getId() == SurfaceMountingManager.this.mSurfaceId) {
                    ReactSoftExceptionLogger.logSoftException(SurfaceMountingManager.TAG, new IllegalViewOperationException("Race condition in addRootView detected. Trying to set an id of [" + SurfaceMountingManager.this.mSurfaceId + "] on the RootView, but that id has already been set. "));
                } else if (view.getId() != -1) {
                    String str = SurfaceMountingManager.TAG;
                    AbstractC1855a.o(str, "Trying to add RootTag to RootView that already has a tag: existing tag: [%d] new tag: [%d]", Integer.valueOf(view.getId()), Integer.valueOf(SurfaceMountingManager.this.mSurfaceId));
                    ReactSoftExceptionLogger.logSoftException(str, new IllegalViewOperationException("Trying to add a root view with an explicit id already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView."));
                }
                view.setId(SurfaceMountingManager.this.mSurfaceId);
                KeyEvent.Callback callback = view;
                if (callback instanceof ReactRoot) {
                    ((ReactRoot) callback).setRootViewTag(SurfaceMountingManager.this.mSurfaceId);
                }
                SurfaceMountingManager.this.executeMountItemsOnViewAttach();
                SurfaceMountingManager.this.mRootViewAttached = true;
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            guardedRunnable.run();
        } else {
            UiThreadUtil.runOnUiThread(guardedRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeMountItemsOnViewAttach() {
        this.mMountItemExecutor.executeItems(this.mOnViewAttachMountItems);
    }

    private static Map<String, Object> getHashMapFromPropsReadableMap(ReadableMap readableMap) {
        ReadableArray array;
        HashMap map = new HashMap();
        if (readableMap.hasKey("transform") && readableMap.getType("transform") == ReadableType.Array && (array = readableMap.getArray("transform")) != null) {
            ArrayList arrayList = new ArrayList(array.size());
            for (int i6 = 0; i6 < array.size(); i6++) {
                ReadableMap map2 = array.getMap(i6);
                if (map2 != null) {
                    arrayList.add(map2.toHashMap());
                }
            }
            map.put("transform", arrayList);
        }
        if (readableMap.hasKey("opacity") && readableMap.getType("opacity") == ReadableType.Number) {
            map.put("opacity", Double.valueOf(readableMap.getDouble("opacity")));
        }
        return map;
    }

    private ViewState getNullableViewState(int i6) {
        ConcurrentHashMap<Integer, ViewState> concurrentHashMap = this.mTagToViewState;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get(Integer.valueOf(i6));
    }

    private static IViewGroupManager<ViewGroup> getViewGroupManager(ViewState viewState) {
        NativeModule nativeModule = viewState.mViewManager;
        if (nativeModule != null) {
            return (IViewGroupManager) nativeModule;
        }
        throw new IllegalStateException("Unable to find ViewManager for view: " + viewState);
    }

    private ViewState getViewState(int i6) {
        ViewState viewState = this.mTagToViewState.get(Integer.valueOf(i6));
        if (viewState != null) {
            return viewState;
        }
        throw new RetryableMountingLayerException("Unable to find viewState for tag " + i6 + ". Surface stopped: " + isStopped());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopSurface$0() {
        if (ReactNativeFeatureFlags.enableViewRecycling()) {
            this.mViewManagerRegistry.onSurfaceStopped(this.mSurfaceId);
        }
        this.mTagSetForStoppedSurface = new h();
        for (Map.Entry<Integer, ViewState> entry : this.mTagToViewState.entrySet()) {
            this.mTagSetForStoppedSurface.m(entry.getKey().intValue(), this);
            onViewStateDeleted(entry.getValue());
        }
        this.mTagToViewState = null;
        this.mJSResponderHandler = null;
        this.mRootViewManager = null;
        this.mMountItemExecutor = null;
        this.mThemedReactContext = null;
        this.mOnViewAttachMountItems.clear();
        AbstractC1855a.m(TAG, "Surface [" + this.mSurfaceId + "] was stopped on SurfaceMountingManager.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logViewHierarchy(ViewGroup viewGroup, boolean z6) {
        int id = viewGroup.getId();
        AbstractC1855a.m(TAG, "  <ViewGroup tag=" + id + " class=" + viewGroup.getClass().toString() + ">");
        for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
            AbstractC1855a.m(TAG, "     <View idx=" + i6 + " tag=" + viewGroup.getChildAt(i6).getId() + " class=" + viewGroup.getChildAt(i6).getClass().toString() + ">");
        }
        String str = TAG;
        AbstractC1855a.m(str, "  </ViewGroup tag=" + id + ">");
        if (z6) {
            AbstractC1855a.m(str, "Displaying Ancestors:");
            for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                int id2 = viewGroup2 == null ? -1 : viewGroup2.getId();
                AbstractC1855a.m(TAG, "<ViewParent tag=" + id2 + " class=" + parent.getClass().toString() + ">");
            }
        }
    }

    private void onViewStateDeleted(ViewState viewState) {
        StateWrapper stateWrapper = viewState.mStateWrapper;
        if (stateWrapper != null) {
            stateWrapper.destroyState();
            viewState.mStateWrapper = null;
        }
        EventEmitterWrapper eventEmitterWrapper = viewState.mEventEmitter;
        if (eventEmitterWrapper != null) {
            eventEmitterWrapper.destroy();
            viewState.mEventEmitter = null;
        }
        ViewManager viewManager = viewState.mViewManager;
        if (viewState.mIsRoot || viewManager == null) {
            return;
        }
        viewManager.onDropViewInstance(viewState.mView);
    }

    private static void overridePropsReadableMap(Map<String, Object> map, WritableMap writableMap) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            if (writableMap.hasKey(key)) {
                Object value = entry.getValue();
                if (key.equals("transform")) {
                    WritableNativeArray writableNativeArray = new WritableNativeArray();
                    ArrayList arrayList = (ArrayList) value;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        if (obj instanceof HashMap) {
                            WritableNativeMap writableNativeMap = new WritableNativeMap();
                            for (Map.Entry entry2 : ((HashMap) obj).entrySet()) {
                                if (entry2.getValue() instanceof String) {
                                    writableNativeMap.putString((String) entry2.getKey(), (String) entry2.getValue());
                                } else if (entry2.getValue() instanceof Number) {
                                    writableNativeMap.putDouble((String) entry2.getKey(), ((Number) entry2.getValue()).doubleValue());
                                }
                            }
                            writableNativeArray.pushMap(writableNativeMap);
                        }
                    }
                    writableMap.putArray(key, writableNativeArray);
                } else if (key.equals("opacity")) {
                    writableMap.putDouble(key, ((Number) value).doubleValue());
                }
            }
        }
    }

    public void addViewAt(final int i6, final int i7, final int i8) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i6);
        View view = viewState.mView;
        if (!(view instanceof ViewGroup)) {
            String str = "Unable to add a view into a view that is not a ViewGroup. ParentTag: " + i6 + " - Tag: " + i7 + " - Index: " + i8;
            AbstractC1855a.m(TAG, str);
            throw new IllegalStateException(str);
        }
        final ViewGroup viewGroup = (ViewGroup) view;
        ViewState viewState2 = getViewState(i7);
        View view2 = viewState2.mView;
        if (view2 == null) {
            throw new IllegalStateException("Unable to find view for viewState " + viewState2 + " and tag " + i7);
        }
        boolean z6 = SHOW_CHANGED_VIEW_HIERARCHIES;
        if (z6) {
            AbstractC1855a.m(TAG, "addViewAt: [" + i7 + "] -> [" + i6 + "] idx: " + i8 + " BEFORE");
            logViewHierarchy(viewGroup, false);
        }
        ViewParent parent = view2.getParent();
        if (parent != null) {
            boolean z7 = parent instanceof ViewGroup;
            int id = z7 ? ((ViewGroup) parent).getId() : -1;
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("addViewAt: cannot insert view [" + i7 + "] into parent [" + i6 + "]: View already has a parent: [" + id + "]  Parent: " + parent.getClass().getSimpleName() + " View: " + view2.getClass().getSimpleName()));
            if (z7) {
                ((ViewGroup) parent).removeView(view2);
            }
            this.mErroneouslyReaddedReactTags.add(Integer.valueOf(i7));
        }
        try {
            getViewGroupManager(viewState).addView(viewGroup, view2, i8);
            if (z6) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC1855a.m(SurfaceMountingManager.TAG, "addViewAt: [" + i7 + "] -> [" + i6 + "] idx: " + i8 + " AFTER");
                        SurfaceMountingManager.logViewHierarchy(viewGroup, false);
                    }
                });
            }
        } catch (IllegalStateException | IndexOutOfBoundsException e6) {
            throw new IllegalStateException("addViewAt: failed to insert view [" + i7 + "] into parent [" + i6 + "] at index " + i8, e6);
        }
    }

    public void attachRootView(View view, ThemedReactContext themedReactContext) {
        this.mThemedReactContext = themedReactContext;
        addRootView(view);
    }

    public void createView(String str, int i6, ReadableMap readableMap, StateWrapper stateWrapper, EventEmitterWrapper eventEmitterWrapper, boolean z6) {
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i6);
        if (nullableViewState == null || nullableViewState.mView == null) {
            createViewUnsafe(str, i6, readableMap, stateWrapper, eventEmitterWrapper, z6);
        }
    }

    public void createViewUnsafe(String str, int i6, ReadableMap readableMap, StateWrapper stateWrapper, EventEmitterWrapper eventEmitterWrapper, boolean z6) {
        C1.a.c(0L, "SurfaceMountingManager::createViewUnsafe(" + str + ")");
        try {
            ReactStylesDiffMap reactStylesDiffMap = new ReactStylesDiffMap(readableMap);
            ViewState viewState = new ViewState(i6);
            viewState.mCurrentProps = reactStylesDiffMap;
            viewState.mStateWrapper = stateWrapper;
            viewState.mEventEmitter = eventEmitterWrapper;
            this.mTagToViewState.put(Integer.valueOf(i6), viewState);
            if (z6) {
                ViewManager<?, ?> viewManager = this.mViewManagerRegistry.get(str);
                viewState.mView = viewManager.createView(i6, this.mThemedReactContext, reactStylesDiffMap, stateWrapper, this.mJSResponderHandler);
                viewState.mViewManager = viewManager;
            }
            C1.a.i(0L);
        } catch (Throwable th) {
            C1.a.i(0L);
            throw th;
        }
    }

    public void deleteView(int i6) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        if (ReactNativeFeatureFlags.overrideBySynchronousMountPropsAtMountingAndroid() && this.mTagToSynchronousMountProps.d(i6)) {
            this.mTagToSynchronousMountProps.n(i6);
        }
        ViewState nullableViewState = getNullableViewState(i6);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException("Unable to find viewState for tag: " + i6 + " for deleteView"));
            return;
        }
        if (this.mViewsWithActiveTouches.contains(Integer.valueOf(i6))) {
            this.mViewsToDeleteAfterTouchFinishes.add(Integer.valueOf(i6));
        } else {
            this.mTagToViewState.remove(Integer.valueOf(i6));
            onViewStateDeleted(nullableViewState);
        }
    }

    public void enqueuePendingEvent(int i6, String str, boolean z6, WritableMap writableMap, int i7) {
        final ViewState viewState;
        ConcurrentHashMap<Integer, ViewState> concurrentHashMap = this.mTagToViewState;
        if (concurrentHashMap == null || (viewState = concurrentHashMap.get(Integer.valueOf(i6))) == null) {
            return;
        }
        final PendingViewEvent pendingViewEvent = new PendingViewEvent(str, writableMap, i7, z6);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.4
            @Override // java.lang.Runnable
            public void run() {
                ViewState viewState2 = viewState;
                EventEmitterWrapper eventEmitterWrapper = viewState2.mEventEmitter;
                if (eventEmitterWrapper != null) {
                    pendingViewEvent.dispatch(eventEmitterWrapper);
                    return;
                }
                if (viewState2.mPendingEventQueue == null) {
                    viewState2.mPendingEventQueue = new LinkedList();
                }
                viewState.mPendingEventQueue.add(pendingViewEvent);
            }
        });
    }

    @SuppressLint({"FunctionName"})
    @UnstableReactNativeAPI
    public void experimental_prefetchResources(int i6, String str, MapBuffer mapBuffer) {
        if (isStopped()) {
            return;
        }
        this.mViewManagerRegistry.get(str).experimental_prefetchResources(i6, (ThemedReactContext) AbstractC1798a.c(this.mThemedReactContext), mapBuffer);
    }

    public ThemedReactContext getContext() {
        return this.mThemedReactContext;
    }

    public EventEmitterWrapper getEventEmitter(int i6) {
        ViewState nullableViewState = getNullableViewState(i6);
        if (nullableViewState == null) {
            return null;
        }
        return nullableViewState.mEventEmitter;
    }

    public int getSurfaceId() {
        return this.mSurfaceId;
    }

    public View getView(int i6) {
        ViewState nullableViewState = getNullableViewState(i6);
        View view = nullableViewState == null ? null : nullableViewState.mView;
        if (view != null) {
            return view;
        }
        throw new IllegalViewOperationException("Trying to resolve view with tag " + i6 + " which doesn't exist");
    }

    public boolean getViewExists(int i6) {
        h hVar = this.mTagSetForStoppedSurface;
        if (hVar != null && hVar.d(i6)) {
            return true;
        }
        ConcurrentHashMap<Integer, ViewState> concurrentHashMap = this.mTagToViewState;
        if (concurrentHashMap == null) {
            return false;
        }
        return concurrentHashMap.containsKey(Integer.valueOf(i6));
    }

    public boolean isRootViewAttached() {
        return this.mRootViewAttached;
    }

    public boolean isStopped() {
        return this.mIsStopped;
    }

    public void markActiveTouchForTag(int i6) {
        this.mViewsWithActiveTouches.add(Integer.valueOf(i6));
    }

    public void preallocateView(String str, int i6, ReadableMap readableMap, StateWrapper stateWrapper, boolean z6) {
        UiThreadUtil.assertOnUiThread();
        if (!isStopped() && getNullableViewState(i6) == null) {
            createViewUnsafe(str, i6, readableMap, stateWrapper, null, z6);
        }
    }

    public void printSurfaceState() {
        AbstractC1855a.o(TAG, "Views created for surface {%d}:", Integer.valueOf(getSurfaceId()));
        for (ViewState viewState : this.mTagToViewState.values()) {
            ViewManager viewManager = viewState.mViewManager;
            Integer numValueOf = null;
            String name = viewManager != null ? viewManager.getName() : null;
            View view = viewState.mView;
            View view2 = view != null ? (View) view.getParent() : null;
            if (view2 != null) {
                numValueOf = Integer.valueOf(view2.getId());
            }
            AbstractC1855a.o(TAG, "<%s id=%d parentTag=%s isRoot=%b />", name, Integer.valueOf(viewState.mReactTag), numValueOf, Boolean.valueOf(viewState.mIsRoot));
        }
    }

    @Deprecated
    public void receiveCommand(int i6, int i7, ReadableArray readableArray) {
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i6);
        if (nullableViewState == null) {
            throw new RetryableMountingLayerException("Unable to find viewState for tag: [" + i6 + "] for commandId: " + i7);
        }
        ViewManager viewManager = nullableViewState.mViewManager;
        if (viewManager == null) {
            throw new RetryableMountingLayerException("Unable to find viewManager for tag " + i6);
        }
        View view = nullableViewState.mView;
        if (view != null) {
            viewManager.receiveCommand((ViewManager) view, i7, readableArray);
            return;
        }
        throw new RetryableMountingLayerException("Unable to find viewState view for tag " + i6);
    }

    public void removeViewAt(final int i6, final int i7, int i8) {
        final int i9;
        if (isStopped()) {
            return;
        }
        if (this.mErroneouslyReaddedReactTags.contains(Integer.valueOf(i6))) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalViewOperationException("removeViewAt tried to remove a React View that was actually reused. This indicates a bug in the Differ (specifically instruction ordering). [" + i6 + "]"));
            return;
        }
        UiThreadUtil.assertOnUiThread();
        ViewState nullableViewState = getNullableViewState(i7);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new IllegalStateException("Unable to find viewState for tag: [" + i7 + "] for removeViewAt"));
            return;
        }
        View view = nullableViewState.mView;
        if (!(view instanceof ViewGroup)) {
            String str = "Unable to remove a view from a view that is not a ViewGroup. ParentTag: " + i7 + " - Tag: " + i6 + " - Index: " + i8;
            AbstractC1855a.m(TAG, str);
            throw new IllegalStateException(str);
        }
        final ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup == null) {
            throw new IllegalStateException("Unable to find view for tag [" + i7 + "]");
        }
        int i10 = 0;
        if (SHOW_CHANGED_VIEW_HIERARCHIES) {
            AbstractC1855a.m(TAG, "removeViewAt: [" + i6 + "] -> [" + i7 + "] idx: " + i8 + " BEFORE");
            logViewHierarchy(viewGroup, false);
        }
        IViewGroupManager<ViewGroup> viewGroupManager = getViewGroupManager(nullableViewState);
        View childAt = viewGroupManager.getChildAt(viewGroup, i8);
        int id = childAt != null ? childAt.getId() : -1;
        if (id != i6) {
            int childCount = viewGroup.getChildCount();
            while (true) {
                if (i10 >= childCount) {
                    i10 = -1;
                    break;
                } else if (viewGroup.getChildAt(i10).getId() == i6) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                AbstractC1855a.m(TAG, "removeViewAt: [" + i6 + "] -> [" + i7 + "] @" + i8 + ": view already removed from parent! Children in parent: " + childCount);
                return;
            }
            logViewHierarchy(viewGroup, true);
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Tried to remove view [" + i6 + "] of parent [" + i7 + "] at index " + i8 + ", but got view tag " + id + " - actual index of view: " + i10));
            i9 = i10;
        } else {
            i9 = i8;
        }
        try {
            viewGroupManager.removeViewAt(viewGroup, i9);
            if (SHOW_CHANGED_VIEW_HIERARCHIES) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.3
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC1855a.m(SurfaceMountingManager.TAG, "removeViewAt: [" + i6 + "] -> [" + i7 + "] idx: " + i9 + " AFTER");
                        SurfaceMountingManager.logViewHierarchy(viewGroup, false);
                    }
                });
            }
        } catch (RuntimeException e6) {
            int childCount2 = viewGroupManager.getChildCount(viewGroup);
            logViewHierarchy(viewGroup, true);
            throw new IllegalStateException("Cannot remove child at index " + i9 + " from parent ViewGroup [" + viewGroup.getId() + "], only " + childCount2 + " children in parent. Warning: childCount may be incorrect!", e6);
        }
    }

    public void scheduleMountItemOnViewAttach(MountItem mountItem) {
        this.mOnViewAttachMountItems.add(mountItem);
    }

    public void sendAccessibilityEvent(int i6, int i7) {
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i6);
        if (viewState.mViewManager == null) {
            throw new RetryableMountingLayerException("Unable to find viewState manager for tag " + i6);
        }
        View view = viewState.mView;
        if (view != null) {
            view.sendAccessibilityEvent(i7);
            return;
        }
        throw new RetryableMountingLayerException("Unable to find viewState view for tag " + i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void setJSResponder(int i6, int i7, boolean z6) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        if (!z6) {
            this.mJSResponderHandler.setJSResponder(i7, null);
            return;
        }
        ViewState viewState = getViewState(i6);
        View view = viewState.mView;
        if (i7 != i6 && (view instanceof ViewParent)) {
            this.mJSResponderHandler.setJSResponder(i7, (ViewParent) view);
            return;
        }
        if (view == 0) {
            SoftAssertions.assertUnreachable("Cannot find view for tag [" + i6 + "].");
            return;
        }
        if (viewState.mIsRoot) {
            SoftAssertions.assertUnreachable("Cannot block native responder on [" + i6 + "] that is a root view");
        }
        this.mJSResponderHandler.setJSResponder(i7, view.getParent());
    }

    public void stopSurface() {
        AbstractC1855a.m(TAG, "Stopping surface [" + this.mSurfaceId + "]");
        if (isStopped()) {
            return;
        }
        this.mIsStopped = true;
        for (ViewState viewState : this.mTagToViewState.values()) {
            StateWrapper stateWrapper = viewState.mStateWrapper;
            if (stateWrapper != null) {
                stateWrapper.destroyState();
                viewState.mStateWrapper = null;
            }
            EventEmitterWrapper eventEmitterWrapper = viewState.mEventEmitter;
            if (eventEmitterWrapper != null) {
                eventEmitterWrapper.destroy();
                viewState.mEventEmitter = null;
            }
        }
        Runnable runnable = new Runnable() { // from class: com.facebook.react.fabric.mounting.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f10774m.lambda$stopSurface$0();
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            runnable.run();
        } else {
            UiThreadUtil.runOnUiThread(runnable);
        }
    }

    public void storeSynchronousMountPropsOverride(int i6, ReadableMap readableMap) {
        if (ReactNativeFeatureFlags.overrideBySynchronousMountPropsAtMountingAndroid()) {
            Map<String, Object> hashMapFromPropsReadableMap = getHashMapFromPropsReadableMap(readableMap);
            if (!this.mTagToSynchronousMountProps.d(i6)) {
                this.mTagToSynchronousMountProps.m(i6, hashMapFromPropsReadableMap);
                return;
            }
            Map map = (Map) AbstractC1798a.c((Map) this.mTagToSynchronousMountProps.g(i6));
            map.putAll(hashMapFromPropsReadableMap);
            this.mTagToSynchronousMountProps.m(i6, map);
        }
    }

    public void sweepActiveTouchForTag(int i6) {
        this.mViewsWithActiveTouches.remove(Integer.valueOf(i6));
        if (this.mViewsToDeleteAfterTouchFinishes.contains(Integer.valueOf(i6))) {
            this.mViewsToDeleteAfterTouchFinishes.remove(Integer.valueOf(i6));
            deleteView(i6);
        }
    }

    public void updateEventEmitter(int i6, EventEmitterWrapper eventEmitterWrapper) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = this.mTagToViewState.get(Integer.valueOf(i6));
        if (viewState == null) {
            viewState = new ViewState(i6);
            this.mTagToViewState.put(Integer.valueOf(i6), viewState);
        }
        EventEmitterWrapper eventEmitterWrapper2 = viewState.mEventEmitter;
        viewState.mEventEmitter = eventEmitterWrapper;
        if (eventEmitterWrapper2 != eventEmitterWrapper && eventEmitterWrapper2 != null) {
            eventEmitterWrapper2.destroy();
        }
        Queue<PendingViewEvent> queue = viewState.mPendingEventQueue;
        if (queue != null) {
            Iterator<PendingViewEvent> it = queue.iterator();
            while (it.hasNext()) {
                it.next().dispatch(eventEmitterWrapper);
            }
            viewState.mPendingEventQueue = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateLayout(int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        /*
            r3 = this;
            boolean r0 = r3.isStopped()
            if (r0 == 0) goto L8
            goto L84
        L8:
            com.facebook.react.fabric.mounting.SurfaceMountingManager$ViewState r0 = r3.getViewState(r4)
            boolean r1 = r0.mIsRoot
            if (r1 == 0) goto L12
            goto L84
        L12:
            android.view.View r0 = r0.mView
            if (r0 == 0) goto L85
            r4 = 0
            r1 = 1
            if (r11 != r1) goto L1c
            r1 = r4
            goto L21
        L1c:
            r2 = 2
            if (r11 != r2) goto L20
            goto L21
        L20:
            r1 = r2
        L21:
            r0.setLayoutDirection(r1)
            r11 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r11)
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r11)
            r0.measure(r1, r11)
            android.view.ViewParent r11 = r0.getParent()
            boolean r1 = r11 instanceof com.facebook.react.uimanager.RootView
            if (r1 == 0) goto L3c
            r11.requestLayout()
        L3c:
            com.facebook.react.fabric.mounting.SurfaceMountingManager$ViewState r11 = r3.getNullableViewState(r5)
            if (r11 != 0) goto L63
            com.facebook.react.bridge.ReactNoCrashSoftException r11 = new com.facebook.react.bridge.ReactNoCrashSoftException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unable to find viewState for tag: "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = " for updateLayout"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r11.<init>(r5)
            java.lang.String r5 = "SurfaceMountingManager:MissingViewState"
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException(r5, r11)
            goto L6a
        L63:
            com.facebook.react.uimanager.ViewManager r5 = r11.mViewManager
            if (r5 == 0) goto L6a
            com.facebook.react.uimanager.IViewGroupManager r5 = (com.facebook.react.uimanager.IViewGroupManager) r5
            goto L6b
        L6a:
            r5 = 0
        L6b:
            if (r5 == 0) goto L73
            boolean r5 = r5.needsCustomLayoutForChildren()
            if (r5 != 0) goto L78
        L73:
            int r8 = r8 + r6
            int r9 = r9 + r7
            r0.layout(r6, r7, r8, r9)
        L78:
            if (r10 != 0) goto L7b
            r4 = 4
        L7b:
            int r5 = r0.getVisibility()
            if (r5 == r4) goto L84
            r0.setVisibility(r4)
        L84:
            return
        L85:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Unable to find View for tag: "
            r6.append(r7)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.fabric.mounting.SurfaceMountingManager.updateLayout(int, int, int, int, int, int, int, int):void");
    }

    public void updateOverflowInset(int i6, int i7, int i8, int i9, int i10) {
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i6);
        if (viewState.mIsRoot) {
            return;
        }
        KeyEvent.Callback callback = viewState.mView;
        if (callback != null) {
            if (callback instanceof ReactOverflowViewWithInset) {
                ((ReactOverflowViewWithInset) callback).setOverflowInset(i7, i8, i9, i10);
            }
        } else {
            throw new IllegalStateException("Unable to find View for tag: " + i6);
        }
    }

    public void updatePadding(int i6, int i7, int i8, int i9, int i10) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i6);
        if (viewState.mIsRoot) {
            return;
        }
        View view = viewState.mView;
        if (view == null) {
            throw new IllegalStateException("Unable to find View for tag: " + i6);
        }
        ViewManager viewManager = viewState.mViewManager;
        if (viewManager != null) {
            viewManager.setPadding(view, i7, i8, i9, i10);
            return;
        }
        throw new IllegalStateException("Unable to find ViewManager for view: " + viewState);
    }

    public void updateProps(int i6, ReadableMap readableMap) {
        updateProps(i6, readableMap, Boolean.FALSE);
    }

    public void updatePropsSynchronously(int i6, ReadableMap readableMap) {
        updateProps(i6, readableMap, Boolean.TRUE);
    }

    public void updateState(int i6, StateWrapper stateWrapper) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i6);
        StateWrapper stateWrapper2 = viewState.mStateWrapper;
        viewState.mStateWrapper = stateWrapper;
        ViewManager viewManager = viewState.mViewManager;
        if (viewManager == null) {
            throw new IllegalStateException("Unable to find ViewManager for tag: " + i6);
        }
        Object objUpdateState = viewManager.updateState(viewState.mView, viewState.mCurrentProps, stateWrapper);
        if (objUpdateState != null) {
            viewManager.updateExtraData(viewState.mView, objUpdateState);
        }
        if (stateWrapper2 != null) {
            stateWrapper2.destroyState();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class ViewState {
        ReactStylesDiffMap mCurrentProps;
        EventEmitterWrapper mEventEmitter;
        final boolean mIsRoot;
        Queue<PendingViewEvent> mPendingEventQueue;
        final int mReactTag;
        StateWrapper mStateWrapper;
        View mView;
        ViewManager mViewManager;

        public String toString() {
            return "ViewState [" + this.mReactTag + "] - isRoot: " + this.mIsRoot + " - props: " + this.mCurrentProps + " - viewManager: " + this.mViewManager + " - isLayoutOnly: " + (this.mViewManager == null);
        }

        private ViewState(int i6) {
            this(i6, null, null, false);
        }

        private ViewState(int i6, View view, ViewManager viewManager, boolean z6) {
            this.mCurrentProps = null;
            this.mStateWrapper = null;
            this.mEventEmitter = null;
            this.mPendingEventQueue = null;
            this.mReactTag = i6;
            this.mView = view;
            this.mIsRoot = z6;
            this.mViewManager = viewManager;
        }
    }

    private void updateProps(int i6, ReadableMap readableMap, Boolean bool) {
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i6);
        if (ReactNativeFeatureFlags.overrideBySynchronousMountPropsAtMountingAndroid() && !bool.booleanValue() && this.mTagToSynchronousMountProps.d(i6)) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.merge(readableMap);
            overridePropsReadableMap((Map) AbstractC1798a.c((Map) this.mTagToSynchronousMountProps.g(i6)), writableNativeMap);
            viewState.mCurrentProps = new ReactStylesDiffMap(writableNativeMap);
        } else {
            viewState.mCurrentProps = new ReactStylesDiffMap(readableMap);
        }
        View view = viewState.mView;
        if (view != null) {
            ((ViewManager) AbstractC1798a.c(viewState.mViewManager)).updateProperties(view, viewState.mCurrentProps);
            return;
        }
        throw new IllegalStateException("Unable to find view for tag [" + i6 + "]");
    }

    public void receiveCommand(int i6, String str, ReadableArray readableArray) {
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i6);
        if (nullableViewState != null) {
            ViewManager viewManager = nullableViewState.mViewManager;
            if (viewManager != null) {
                View view = nullableViewState.mView;
                if (view != null) {
                    viewManager.receiveCommand((ViewManager) view, str, readableArray);
                    return;
                }
                throw new RetryableMountingLayerException("Unable to find viewState view for tag " + i6);
            }
            throw new RetryableMountingLayerException("Unable to find viewState manager for tag " + i6);
        }
        throw new RetryableMountingLayerException("Unable to find viewState for tag: " + i6 + " for commandId: " + str);
    }
}
