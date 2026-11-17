package com.facebook.react.uimanager;

import android.os.SystemClock;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.uimanager.debug.NotThreadSafeViewHierarchyUpdateDebugListener;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p1.AbstractC1798a;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Deprecated(since = "This class is part of Legacy Architecture and will be removed in a future release")
/* loaded from: classes.dex */
public class UIImplementation {
    protected final EventDispatcher mEventDispatcher;
    private long mLastCalculateLayoutTime;
    protected LayoutUpdateListener mLayoutUpdateListener;
    private final int[] mMeasureBuffer;
    private final NativeViewHierarchyOptimizer mNativeViewHierarchyOptimizer;
    private final UIViewOperationQueue mOperationsQueue;
    protected final ReactApplicationContext mReactContext;
    protected final ShadowNodeRegistry mShadowNodeRegistry;
    private final ViewManagerRegistry mViewManagers;
    private volatile boolean mViewOperationsEnabled;
    protected Object uiImplementationThreadLock;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface LayoutUpdateListener {
        void onLayoutUpdated(ReactShadowNode reactShadowNode);
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("UIImplementation", LegacyArchitectureLogLevel.ERROR);
    }

    UIImplementation(ReactApplicationContext reactApplicationContext, ViewManagerRegistry viewManagerRegistry, EventDispatcher eventDispatcher, int i6) {
        this(reactApplicationContext, viewManagerRegistry, new UIViewOperationQueue(reactApplicationContext, new NativeViewHierarchyManager(viewManagerRegistry), i6), eventDispatcher);
    }

    private void assertNodeDoesNotNeedCustomLayoutForChildren(ReactShadowNode reactShadowNode) {
        NativeModule nativeModule = (ViewManager) AbstractC1798a.c(this.mViewManagers.get(reactShadowNode.getViewClass()));
        if (!(nativeModule instanceof IViewManagerWithChildren)) {
            throw new IllegalViewOperationException("Trying to use view " + reactShadowNode.getViewClass() + " as a parent, but its Manager doesn't extends ViewGroupManager");
        }
        IViewManagerWithChildren iViewManagerWithChildren = (IViewManagerWithChildren) nativeModule;
        if (iViewManagerWithChildren == null || !iViewManagerWithChildren.needsCustomLayoutForChildren()) {
            return;
        }
        throw new IllegalViewOperationException("Trying to measure a view using measureLayout/measureLayoutRelativeToParent relative to an ancestor that requires custom layout for it's children (" + reactShadowNode.getViewClass() + "). Use measure instead.");
    }

    private boolean checkOrAssertViewExists(int i6, String str) {
        if (this.mShadowNodeRegistry.getNode(i6) != null) {
            return true;
        }
        String str2 = "Unable to execute operation " + str + " on view with tag: " + i6 + ", since the view does not exist";
        if (ReactBuildConfig.DEBUG) {
            throw new IllegalViewOperationException(str2);
        }
        AbstractC1855a.I("ReactNative", str2);
        return false;
    }

    private void dispatchViewUpdatesIfNeeded() {
        if (this.mOperationsQueue.isEmpty()) {
            dispatchViewUpdates(-1);
        }
    }

    private void measureLayoutRelativeToVerifiedAncestor(ReactShadowNode reactShadowNode, ReactShadowNode reactShadowNode2, int[] iArr) {
        int iRound;
        int iRound2;
        if (reactShadowNode == reactShadowNode2 || reactShadowNode.isVirtual()) {
            iRound = 0;
            iRound2 = 0;
        } else {
            iRound = Math.round(reactShadowNode.getLayoutX());
            iRound2 = Math.round(reactShadowNode.getLayoutY());
            for (ReactShadowNode parent = reactShadowNode.getParent(); parent != reactShadowNode2; parent = parent.getParent()) {
                AbstractC1798a.c(parent);
                assertNodeDoesNotNeedCustomLayoutForChildren(parent);
                iRound += Math.round(parent.getLayoutX());
                iRound2 += Math.round(parent.getLayoutY());
            }
            assertNodeDoesNotNeedCustomLayoutForChildren(reactShadowNode2);
        }
        iArr[0] = iRound;
        iArr[1] = iRound2;
        iArr[2] = reactShadowNode.getScreenWidth();
        iArr[3] = reactShadowNode.getScreenHeight();
    }

    private void notifyOnBeforeLayoutRecursive(ReactShadowNode reactShadowNode) {
        if (reactShadowNode.hasUpdates()) {
            for (int i6 = 0; i6 < reactShadowNode.getChildCount(); i6++) {
                notifyOnBeforeLayoutRecursive(reactShadowNode.getChildAt(i6));
            }
            reactShadowNode.onBeforeLayout(this.mNativeViewHierarchyOptimizer);
        }
    }

    private void removeShadowNodeRecursive(ReactShadowNode reactShadowNode) {
        NativeViewHierarchyOptimizer.handleRemoveNode(reactShadowNode);
        this.mShadowNodeRegistry.removeNode(reactShadowNode.getReactTag());
        for (int childCount = reactShadowNode.getChildCount() - 1; childCount >= 0; childCount--) {
            removeShadowNodeRecursive(reactShadowNode.getChildAt(childCount));
        }
        reactShadowNode.removeAndDisposeAllChildren();
    }

    public void addUIBlock(UIBlock uIBlock) {
        this.mOperationsQueue.enqueueUIBlock(uIBlock);
    }

    protected void applyUpdatesRecursive(ReactShadowNode reactShadowNode, float f6, float f7, List<ReactShadowNode> list) {
        if (reactShadowNode.hasUpdates()) {
            if (reactShadowNode.dispatchUpdatesWillChangeLayout(f6, f7) && reactShadowNode.shouldNotifyOnLayout() && !this.mShadowNodeRegistry.isRootNode(reactShadowNode.getReactTag())) {
                list.add(reactShadowNode);
            }
            Iterable<? extends ReactShadowNode> iterableCalculateLayoutOnChildren = reactShadowNode.calculateLayoutOnChildren();
            if (iterableCalculateLayoutOnChildren != null) {
                Iterator<? extends ReactShadowNode> it = iterableCalculateLayoutOnChildren.iterator();
                while (it.hasNext()) {
                    applyUpdatesRecursive(it.next(), reactShadowNode.getLayoutX() + f6, reactShadowNode.getLayoutY() + f7, list);
                }
            }
            reactShadowNode.dispatchUpdates(f6, f7, this.mOperationsQueue, this.mNativeViewHierarchyOptimizer);
            reactShadowNode.markUpdateSeen();
            this.mNativeViewHierarchyOptimizer.onViewUpdatesCompleted(reactShadowNode);
        }
    }

    protected void calculateRootLayout(ReactShadowNode reactShadowNode) {
        C1.b.a(0L, "cssRoot.calculateLayout").a("rootTag", reactShadowNode.getReactTag()).c();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            reactShadowNode.calculateLayout(View.MeasureSpec.getMode(reactShadowNode.getWidthMeasureSpec().intValue()) == 0 ? com.facebook.yoga.g.f11147b : View.MeasureSpec.getSize(r0), View.MeasureSpec.getMode(reactShadowNode.getHeightMeasureSpec().intValue()) == 0 ? com.facebook.yoga.g.f11147b : View.MeasureSpec.getSize(r5));
            C1.a.i(0L);
            this.mLastCalculateLayoutTime = SystemClock.uptimeMillis() - jUptimeMillis;
        } catch (Throwable th) {
            C1.a.i(0L);
            this.mLastCalculateLayoutTime = SystemClock.uptimeMillis() - jUptimeMillis;
            throw th;
        }
    }

    public void clearJSResponder() {
        this.mOperationsQueue.enqueueClearJSResponder();
    }

    public void configureNextLayoutAnimation(ReadableMap readableMap, Callback callback) {
        this.mOperationsQueue.enqueueConfigureLayoutAnimation(readableMap, callback);
    }

    protected ReactShadowNode createRootShadowNode() {
        ReactShadowNodeImpl reactShadowNodeImpl = new ReactShadowNodeImpl();
        if (I18nUtil.getInstance().isRTL(this.mReactContext)) {
            reactShadowNodeImpl.setLayoutDirection(com.facebook.yoga.h.RTL);
        }
        reactShadowNodeImpl.setViewClassName("Root");
        return reactShadowNodeImpl;
    }

    protected ReactShadowNode createShadowNode(String str) {
        return this.mViewManagers.get(str).createShadowNodeInstance(this.mReactContext);
    }

    public void createView(int i6, String str, int i7, ReadableMap readableMap) {
        ReactStylesDiffMap reactStylesDiffMap;
        if (this.mViewOperationsEnabled) {
            synchronized (this.uiImplementationThreadLock) {
                try {
                    ReactShadowNode<?> reactShadowNodeCreateShadowNode = createShadowNode(str);
                    ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i7);
                    AbstractC1798a.d(node, "Root node with tag " + i7 + " doesn't exist");
                    reactShadowNodeCreateShadowNode.setReactTag(i6);
                    reactShadowNodeCreateShadowNode.setViewClassName(str);
                    reactShadowNodeCreateShadowNode.setRootTag(node.getReactTag());
                    reactShadowNodeCreateShadowNode.setThemedContext(node.getThemedContext());
                    this.mShadowNodeRegistry.addNode(reactShadowNodeCreateShadowNode);
                    if (readableMap != null) {
                        reactStylesDiffMap = new ReactStylesDiffMap(readableMap);
                        reactShadowNodeCreateShadowNode.updateProperties(reactStylesDiffMap);
                    } else {
                        reactStylesDiffMap = null;
                    }
                    handleCreateView(reactShadowNodeCreateShadowNode, i7, reactStylesDiffMap);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Deprecated
    public void dispatchViewManagerCommand(int i6, int i7, ReadableArray readableArray) {
        if (checkOrAssertViewExists(i6, "dispatchViewManagerCommand: " + i7)) {
            this.mOperationsQueue.enqueueDispatchCommand(i6, i7, readableArray);
        }
    }

    public void dispatchViewUpdates(int i6) {
        C1.b.a(0L, "UIImplementation.dispatchViewUpdates").a("batchId", i6).c();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            updateViewHierarchy();
            this.mNativeViewHierarchyOptimizer.onBatchComplete();
            this.mOperationsQueue.dispatchViewUpdates(i6, jUptimeMillis, this.mLastCalculateLayoutTime);
        } finally {
            C1.a.i(0L);
        }
    }

    public void findSubviewIn(int i6, float f6, float f7, Callback callback) {
        this.mOperationsQueue.enqueueFindTargetForTouch(i6, f6, f7, callback);
    }

    public Map<String, Long> getProfiledBatchPerfCounters() {
        return this.mOperationsQueue.getProfiledBatchPerfCounters();
    }

    public int getRootViewNum() {
        return this.mOperationsQueue.getNativeViewHierarchyManager().getRootViewNum();
    }

    UIViewOperationQueue getUIViewOperationQueue() {
        return this.mOperationsQueue;
    }

    protected void handleCreateView(ReactShadowNode reactShadowNode, int i6, ReactStylesDiffMap reactStylesDiffMap) {
        if (reactShadowNode.isVirtual()) {
            return;
        }
        this.mNativeViewHierarchyOptimizer.handleCreateView(reactShadowNode, reactShadowNode.getThemedContext(), reactStylesDiffMap);
    }

    protected void handleUpdateView(ReactShadowNode reactShadowNode, String str, ReactStylesDiffMap reactStylesDiffMap) {
        if (reactShadowNode.isVirtual()) {
            return;
        }
        this.mNativeViewHierarchyOptimizer.handleUpdateView(reactShadowNode, str, reactStylesDiffMap);
    }

    public void manageChildren(int i6, ReadableArray readableArray, ReadableArray readableArray2, ReadableArray readableArray3, ReadableArray readableArray4, ReadableArray readableArray5) {
        int[] iArr;
        ReadableArray readableArray6 = readableArray;
        if (this.mViewOperationsEnabled) {
            synchronized (this.uiImplementationThreadLock) {
                try {
                    ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
                    int size = readableArray6 == null ? 0 : readableArray6.size();
                    int size2 = readableArray3 == null ? 0 : readableArray3.size();
                    int size3 = readableArray5 == null ? 0 : readableArray5.size();
                    if (size != 0 && (readableArray2 == null || size != readableArray2.size())) {
                        throw new IllegalViewOperationException("Size of moveFrom != size of moveTo!");
                    }
                    if (size2 != 0 && (readableArray4 == null || size2 != readableArray4.size())) {
                        throw new IllegalViewOperationException("Size of addChildTags != size of addAtIndices!");
                    }
                    int i7 = size + size2;
                    ViewAtIndex[] viewAtIndexArr = new ViewAtIndex[i7];
                    int i8 = size + size3;
                    int[] iArr2 = new int[i8];
                    int[] iArr3 = new int[i8];
                    int[] iArr4 = new int[size3];
                    if (size > 0) {
                        AbstractC1798a.c(readableArray6);
                        AbstractC1798a.c(readableArray2);
                        iArr = iArr4;
                        int i9 = 0;
                        while (i9 < size) {
                            int i10 = size;
                            int i11 = readableArray6.getInt(i9);
                            int reactTag = node.getChildAt(i11).getReactTag();
                            viewAtIndexArr[i9] = new ViewAtIndex(reactTag, readableArray2.getInt(i9));
                            iArr2[i9] = i11;
                            iArr3[i9] = reactTag;
                            i9++;
                            readableArray6 = readableArray;
                            size = i10;
                            i8 = i8;
                        }
                    } else {
                        iArr = iArr4;
                    }
                    int i12 = size;
                    int i13 = i8;
                    if (size2 > 0) {
                        AbstractC1798a.c(readableArray3);
                        AbstractC1798a.c(readableArray4);
                        for (int i14 = 0; i14 < size2; i14++) {
                            viewAtIndexArr[i12 + i14] = new ViewAtIndex(readableArray3.getInt(i14), readableArray4.getInt(i14));
                        }
                    }
                    if (size3 > 0) {
                        AbstractC1798a.c(readableArray5);
                        for (int i15 = 0; i15 < size3; i15++) {
                            int i16 = readableArray5.getInt(i15);
                            int reactTag2 = node.getChildAt(i16).getReactTag();
                            int i17 = i12 + i15;
                            iArr2[i17] = i16;
                            iArr3[i17] = reactTag2;
                            iArr[i15] = reactTag2;
                        }
                    }
                    Arrays.sort(viewAtIndexArr, ViewAtIndex.COMPARATOR);
                    Arrays.sort(iArr2);
                    int i18 = -1;
                    for (int i19 = i13 - 1; i19 >= 0; i19--) {
                        int i20 = iArr2[i19];
                        if (i20 == i18) {
                            throw new IllegalViewOperationException("Repeated indices in Removal list for view tag: " + i6);
                        }
                        node.removeChildAt(i20);
                        i18 = iArr2[i19];
                    }
                    for (int i21 = 0; i21 < i7; i21++) {
                        ViewAtIndex viewAtIndex = viewAtIndexArr[i21];
                        ReactShadowNode<?> node2 = this.mShadowNodeRegistry.getNode(viewAtIndex.mTag);
                        if (node2 == null) {
                            throw new IllegalViewOperationException("Trying to add unknown view tag: " + viewAtIndex.mTag);
                        }
                        node.addChildAt(node2, viewAtIndex.mIndex);
                    }
                    int[] iArr5 = iArr;
                    this.mNativeViewHierarchyOptimizer.handleManageChildren(node, iArr2, iArr3, viewAtIndexArr, iArr5);
                    for (int i22 = 0; i22 < size3; i22++) {
                        removeShadowNode(this.mShadowNodeRegistry.getNode(iArr5[i22]));
                    }
                } finally {
                }
            }
        }
    }

    public void measure(int i6, Callback callback) {
        if (this.mViewOperationsEnabled) {
            this.mOperationsQueue.enqueueMeasure(i6, callback);
        }
    }

    public void measureInWindow(int i6, Callback callback) {
        if (this.mViewOperationsEnabled) {
            this.mOperationsQueue.enqueueMeasureInWindow(i6, callback);
        }
    }

    public void measureLayout(int i6, int i7, Callback callback, Callback callback2) {
        if (this.mViewOperationsEnabled) {
            try {
                measureLayout(i6, i7, this.mMeasureBuffer);
                callback2.invoke(Float.valueOf(PixelUtil.toDIPFromPixel(this.mMeasureBuffer[0])), Float.valueOf(PixelUtil.toDIPFromPixel(this.mMeasureBuffer[1])), Float.valueOf(PixelUtil.toDIPFromPixel(this.mMeasureBuffer[2])), Float.valueOf(PixelUtil.toDIPFromPixel(this.mMeasureBuffer[3])));
            } catch (IllegalViewOperationException e6) {
                callback.invoke(e6.getMessage());
            }
        }
    }

    public void measureLayoutRelativeToParent(int i6, Callback callback, Callback callback2) {
        if (this.mViewOperationsEnabled) {
            try {
                measureLayoutRelativeToParent(i6, this.mMeasureBuffer);
                callback2.invoke(Float.valueOf(PixelUtil.toDIPFromPixel(this.mMeasureBuffer[0])), Float.valueOf(PixelUtil.toDIPFromPixel(this.mMeasureBuffer[1])), Float.valueOf(PixelUtil.toDIPFromPixel(this.mMeasureBuffer[2])), Float.valueOf(PixelUtil.toDIPFromPixel(this.mMeasureBuffer[3])));
            } catch (IllegalViewOperationException e6) {
                callback.invoke(e6.getMessage());
            }
        }
    }

    public void onCatalystInstanceDestroyed() {
        this.mViewOperationsEnabled = false;
        this.mViewManagers.invalidate();
    }

    public void onHostPause() {
        this.mOperationsQueue.pauseFrameCallback();
    }

    public void onHostResume() {
        this.mOperationsQueue.resumeFrameCallback();
    }

    public void prependUIBlock(UIBlock uIBlock) {
        this.mOperationsQueue.prependUIBlock(uIBlock);
    }

    public void profileNextBatch() {
        this.mOperationsQueue.profileNextBatch();
    }

    public <T extends View> void registerRootView(T t6, int i6, ThemedReactContext themedReactContext) {
        synchronized (this.uiImplementationThreadLock) {
            final ReactShadowNode reactShadowNodeCreateRootShadowNode = createRootShadowNode();
            reactShadowNodeCreateRootShadowNode.setReactTag(i6);
            reactShadowNodeCreateRootShadowNode.setThemedContext(themedReactContext);
            themedReactContext.runOnNativeModulesQueueThread(new Runnable() { // from class: com.facebook.react.uimanager.UIImplementation.1
                @Override // java.lang.Runnable
                public void run() {
                    UIImplementation.this.mShadowNodeRegistry.addRootNode(reactShadowNodeCreateRootShadowNode);
                }
            });
            this.mOperationsQueue.addRootView(i6, t6);
        }
    }

    public void removeLayoutUpdateListener() {
        this.mLayoutUpdateListener = null;
    }

    public void removeRootShadowNode(int i6) {
        synchronized (this.uiImplementationThreadLock) {
            this.mShadowNodeRegistry.removeRootNode(i6);
        }
    }

    public void removeRootView(int i6) {
        removeRootShadowNode(i6);
        this.mOperationsQueue.enqueueRemoveRootView(i6);
    }

    protected final void removeShadowNode(ReactShadowNode reactShadowNode) {
        removeShadowNodeRecursive(reactShadowNode);
        reactShadowNode.dispose();
    }

    public void replaceExistingNonRootView(int i6, int i7) {
        if (this.mShadowNodeRegistry.isRootNode(i6) || this.mShadowNodeRegistry.isRootNode(i7)) {
            throw new IllegalViewOperationException("Trying to add or replace a root tag!");
        }
        ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
        if (node == null) {
            throw new IllegalViewOperationException("Trying to replace unknown view tag: " + i6);
        }
        ReactShadowNode parent = node.getParent();
        if (parent == null) {
            throw new IllegalViewOperationException("Node is not attached to a parent: " + i6);
        }
        int iIndexOf = parent.indexOf(node);
        if (iIndexOf < 0) {
            throw new IllegalStateException("Didn't find child tag in parent");
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        writableArrayCreateArray.pushInt(i7);
        WritableArray writableArrayCreateArray2 = Arguments.createArray();
        writableArrayCreateArray2.pushInt(iIndexOf);
        WritableArray writableArrayCreateArray3 = Arguments.createArray();
        writableArrayCreateArray3.pushInt(iIndexOf);
        manageChildren(parent.getReactTag(), null, null, writableArrayCreateArray, writableArrayCreateArray2, writableArrayCreateArray3);
    }

    public int resolveRootTagFromReactTag(int i6) {
        if (this.mShadowNodeRegistry.isRootNode(i6)) {
            return i6;
        }
        ReactShadowNode reactShadowNodeResolveShadowNode = resolveShadowNode(i6);
        if (reactShadowNodeResolveShadowNode != null) {
            return reactShadowNodeResolveShadowNode.getRootTag();
        }
        AbstractC1855a.I("ReactNative", "Warning : attempted to resolve a non-existent react shadow node. reactTag=" + i6);
        return 0;
    }

    public final ReactShadowNode resolveShadowNode(int i6) {
        return this.mShadowNodeRegistry.getNode(i6);
    }

    protected final ViewManager resolveViewManager(String str) {
        return this.mViewManagers.getViewManagerIfExists(str);
    }

    public void sendAccessibilityEvent(int i6, int i7) {
        this.mOperationsQueue.enqueueSendAccessibilityEvent(i6, i7);
    }

    public void setChildren(int i6, ReadableArray readableArray) {
        if (this.mViewOperationsEnabled) {
            synchronized (this.uiImplementationThreadLock) {
                try {
                    ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
                    for (int i7 = 0; i7 < readableArray.size(); i7++) {
                        ReactShadowNode<?> node2 = this.mShadowNodeRegistry.getNode(readableArray.getInt(i7));
                        if (node2 == null) {
                            throw new IllegalViewOperationException("Trying to add unknown view tag: " + readableArray.getInt(i7));
                        }
                        node.addChildAt(node2, i7);
                    }
                    this.mNativeViewHierarchyOptimizer.handleSetChildren(node, readableArray);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void setJSResponder(int i6, boolean z6) {
        ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
        if (node == null) {
            return;
        }
        while (node.getNativeKind() == NativeKind.NONE) {
            node = node.getParent();
        }
        this.mOperationsQueue.enqueueSetJSResponder(node.getReactTag(), i6, z6);
    }

    public void setLayoutAnimationEnabledExperimental(boolean z6) {
        this.mOperationsQueue.enqueueSetLayoutAnimationEnabled(z6);
    }

    public void setLayoutUpdateListener(LayoutUpdateListener layoutUpdateListener) {
        this.mLayoutUpdateListener = layoutUpdateListener;
    }

    public void setViewHierarchyUpdateDebugListener(NotThreadSafeViewHierarchyUpdateDebugListener notThreadSafeViewHierarchyUpdateDebugListener) {
        this.mOperationsQueue.setViewHierarchyUpdateDebugListener(notThreadSafeViewHierarchyUpdateDebugListener);
    }

    public void setViewLocalData(int i6, Object obj) {
        ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
        if (node != null) {
            node.setLocalData(obj);
            dispatchViewUpdatesIfNeeded();
        } else {
            AbstractC1855a.I("ReactNative", "Attempt to set local data for view with unknown tag: " + i6);
        }
    }

    public void synchronouslyUpdateViewOnUIThread(int i6, ReactStylesDiffMap reactStylesDiffMap) {
        UiThreadUtil.assertOnUiThread();
        this.mOperationsQueue.getNativeViewHierarchyManager().updateProperties(i6, reactStylesDiffMap);
    }

    public void updateInsetsPadding(int i6, int i7, int i8, int i9, int i10) {
        ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
        if (node == null) {
            AbstractC1855a.I("ReactNative", "Tried to update size of non-existent tag: " + i6);
            return;
        }
        node.setPadding(4, i8);
        node.setPadding(1, i7);
        node.setPadding(5, i10);
        node.setPadding(3, i9);
        dispatchViewUpdatesIfNeeded();
    }

    public void updateNodeSize(int i6, int i7, int i8) {
        ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
        if (node != null) {
            node.setStyleWidth(i7);
            node.setStyleHeight(i8);
            dispatchViewUpdatesIfNeeded();
        } else {
            AbstractC1855a.I("ReactNative", "Tried to update size of non-existent tag: " + i6);
        }
    }

    public void updateRootView(int i6, int i7, int i8) {
        ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
        if (node != null) {
            updateRootView(node, i7, i8);
            return;
        }
        AbstractC1855a.I("ReactNative", "Tried to update non-existent root tag: " + i6);
    }

    public void updateView(int i6, String str, ReadableMap readableMap) {
        if (this.mViewOperationsEnabled) {
            if (this.mViewManagers.get(str) == null) {
                throw new IllegalViewOperationException("Got unknown view type: " + str);
            }
            ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
            if (node == null) {
                throw new IllegalViewOperationException("Trying to update non-existent view with tag " + i6);
            }
            if (readableMap != null) {
                ReactStylesDiffMap reactStylesDiffMap = new ReactStylesDiffMap(readableMap);
                node.updateProperties(reactStylesDiffMap);
                handleUpdateView(node, str, reactStylesDiffMap);
            }
        }
    }

    protected void updateViewHierarchy() {
        C1.a.c(0L, "UIImplementation.updateViewHierarchy");
        for (int i6 = 0; i6 < this.mShadowNodeRegistry.getRootNodeCount(); i6++) {
            try {
                ReactShadowNode node = this.mShadowNodeRegistry.getNode(this.mShadowNodeRegistry.getRootTag(i6));
                if (node.getWidthMeasureSpec() != null && node.getHeightMeasureSpec() != null) {
                    C1.b.a(0L, "UIImplementation.notifyOnBeforeLayoutRecursive").a("rootTag", node.getReactTag()).c();
                    try {
                        notifyOnBeforeLayoutRecursive(node);
                        C1.a.i(0L);
                        calculateRootLayout(node);
                        C1.b.a(0L, "UIImplementation.applyUpdatesRecursive").a("rootTag", node.getReactTag()).c();
                        try {
                            ArrayList arrayList = new ArrayList();
                            applyUpdatesRecursive(node, 0.0f, 0.0f, arrayList);
                            int size = arrayList.size();
                            int i7 = 0;
                            while (i7 < size) {
                                Object obj = arrayList.get(i7);
                                i7++;
                                ReactShadowNode reactShadowNode = (ReactShadowNode) obj;
                                this.mEventDispatcher.dispatchEvent(OnLayoutEvent.obtain(-1, reactShadowNode.getReactTag(), reactShadowNode.getScreenX(), reactShadowNode.getScreenY(), reactShadowNode.getScreenWidth(), reactShadowNode.getScreenHeight()));
                            }
                            C1.a.i(0L);
                            LayoutUpdateListener layoutUpdateListener = this.mLayoutUpdateListener;
                            if (layoutUpdateListener != null) {
                                this.mOperationsQueue.enqueueLayoutUpdateFinished(node, layoutUpdateListener);
                            }
                        } finally {
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public void viewIsDescendantOf(int i6, int i7, Callback callback) {
        ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
        ReactShadowNode<?> node2 = this.mShadowNodeRegistry.getNode(i7);
        if (node == null || node2 == null) {
            callback.invoke(Boolean.FALSE);
        } else {
            callback.invoke(Boolean.valueOf(node.isDescendantOf(node2)));
        }
    }

    protected UIImplementation(ReactApplicationContext reactApplicationContext, ViewManagerRegistry viewManagerRegistry, UIViewOperationQueue uIViewOperationQueue, EventDispatcher eventDispatcher) {
        this.uiImplementationThreadLock = new Object();
        ShadowNodeRegistry shadowNodeRegistry = new ShadowNodeRegistry();
        this.mShadowNodeRegistry = shadowNodeRegistry;
        this.mMeasureBuffer = new int[4];
        this.mLastCalculateLayoutTime = 0L;
        this.mViewOperationsEnabled = true;
        this.mReactContext = reactApplicationContext;
        this.mViewManagers = viewManagerRegistry;
        this.mOperationsQueue = uIViewOperationQueue;
        this.mNativeViewHierarchyOptimizer = new NativeViewHierarchyOptimizer(uIViewOperationQueue, shadowNodeRegistry);
        this.mEventDispatcher = eventDispatcher;
    }

    public void dispatchViewManagerCommand(int i6, String str, ReadableArray readableArray) {
        if (checkOrAssertViewExists(i6, "dispatchViewManagerCommand: " + str)) {
            this.mOperationsQueue.enqueueDispatchCommand(i6, str, readableArray);
        }
    }

    public void updateRootView(ReactShadowNode reactShadowNode, int i6, int i7) {
        reactShadowNode.setMeasureSpecs(i6, i7);
    }

    private void measureLayout(int i6, int i7, int[] iArr) {
        ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
        ReactShadowNode<?> node2 = this.mShadowNodeRegistry.getNode(i7);
        if (node == null || node2 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Tag ");
            if (node != null) {
                i6 = i7;
            }
            sb.append(i6);
            sb.append(" does not exist");
            throw new IllegalViewOperationException(sb.toString());
        }
        if (node != node2) {
            for (ReactShadowNode<?> parent = node.getParent(); parent != node2; parent = parent.getParent()) {
                if (parent == null) {
                    throw new IllegalViewOperationException("Tag " + i7 + " is not an ancestor of tag " + i6);
                }
            }
        }
        measureLayoutRelativeToVerifiedAncestor(node, node2, iArr);
    }

    private void measureLayoutRelativeToParent(int i6, int[] iArr) {
        ReactShadowNode<?> node = this.mShadowNodeRegistry.getNode(i6);
        if (node != null) {
            ReactShadowNode parent = node.getParent();
            if (parent != null) {
                measureLayoutRelativeToVerifiedAncestor(node, parent, iArr);
                return;
            }
            throw new IllegalViewOperationException("View with tag " + i6 + " doesn't have a parent!");
        }
        throw new IllegalViewOperationException("No native view for tag " + i6 + " exists!");
    }

    public void onHostDestroy() {
    }
}
