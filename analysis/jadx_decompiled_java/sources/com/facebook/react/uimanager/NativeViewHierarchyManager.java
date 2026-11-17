package com.facebook.react.uimanager;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.R;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.touch.JSResponderHandler;
import com.facebook.react.uimanager.layoutanimation.LayoutAnimationController;
import com.facebook.react.uimanager.layoutanimation.LayoutAnimationListener;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Deprecated(since = "This class is part of Legacy Architecture and will be removed in a future release")
/* loaded from: classes.dex */
public class NativeViewHierarchyManager {
    private static final String TAG;
    private final boolean DEBUG_MODE;
    private final RectF mBoundingBox;
    private final JSResponderHandler mJSResponderHandler;
    private volatile boolean mLayoutAnimationEnabled;
    private final LayoutAnimationController mLayoutAnimator;
    private HashMap<Integer, Set<Integer>> mPendingDeletionsForTag;
    private final SparseBooleanArray mRootTags;
    private final RootViewManager mRootViewManager;
    private final SparseArray<ViewManager> mTagsToViewManagers;
    private final SparseArray<View> mTagsToViews;
    private final ViewManagerRegistry mViewManagers;

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("NativeViewHierarchyManager", LegacyArchitectureLogLevel.ERROR);
        TAG = NativeViewHierarchyManager.class.getSimpleName();
    }

    public NativeViewHierarchyManager(ViewManagerRegistry viewManagerRegistry) {
        this(viewManagerRegistry, new RootViewManager());
    }

    private boolean arrayContains(int[] iArr, int i6) {
        if (iArr == null) {
            return false;
        }
        for (int i7 : iArr) {
            if (i7 == i6) {
                return true;
            }
        }
        return false;
    }

    private void computeBoundingBox(View view, int[] iArr) {
        this.mBoundingBox.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        mapRectFromViewToWindowCoords(view, this.mBoundingBox);
        iArr[0] = Math.round(this.mBoundingBox.left);
        iArr[1] = Math.round(this.mBoundingBox.top);
        RectF rectF = this.mBoundingBox;
        iArr[2] = Math.round(rectF.right - rectF.left);
        RectF rectF2 = this.mBoundingBox;
        iArr[3] = Math.round(rectF2.bottom - rectF2.top);
    }

    private static String constructManageChildrenErrorMessage(ViewGroup viewGroup, ViewGroupManager viewGroupManager, int[] iArr, ViewAtIndex[] viewAtIndexArr, int[] iArr2) {
        StringBuilder sb = new StringBuilder();
        if (viewGroup != null) {
            sb.append("View tag:" + viewGroup.getId() + " View Type:" + viewGroup.getClass().toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  children(");
            sb2.append(viewGroupManager.getChildCount((ViewGroupManager) viewGroup));
            sb2.append("): [\n");
            sb.append(sb2.toString());
            for (int i6 = 0; viewGroupManager.getChildAt((ViewGroupManager) viewGroup, i6) != null; i6 += 16) {
                int i7 = 0;
                while (true) {
                    int i8 = i6 + i7;
                    if (viewGroupManager.getChildAt((ViewGroupManager) viewGroup, i8) == null || i7 >= 16) {
                        break;
                    }
                    sb.append(viewGroupManager.getChildAt((ViewGroupManager) viewGroup, i8).getId() + ",");
                    i7++;
                }
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb.append(" ],\n");
        }
        if (iArr != null) {
            sb.append("  indicesToRemove(" + iArr.length + "): [\n");
            for (int i9 = 0; i9 < iArr.length; i9 += 16) {
                int i10 = 0;
                while (true) {
                    int i11 = i9 + i10;
                    if (i11 >= iArr.length || i10 >= 16) {
                        break;
                    }
                    sb.append(iArr[i11] + ",");
                    i10++;
                }
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb.append(" ],\n");
        }
        if (viewAtIndexArr != null) {
            sb.append("  viewsToAdd(" + viewAtIndexArr.length + "): [\n");
            for (int i12 = 0; i12 < viewAtIndexArr.length; i12 += 16) {
                int i13 = 0;
                while (true) {
                    int i14 = i12 + i13;
                    if (i14 >= viewAtIndexArr.length || i13 >= 16) {
                        break;
                    }
                    sb.append("[" + viewAtIndexArr[i14].mIndex + "," + viewAtIndexArr[i14].mTag + "],");
                    i13++;
                }
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb.append(" ],\n");
        }
        if (iArr2 != null) {
            sb.append("  tagsToDelete(" + iArr2.length + "): [\n");
            for (int i15 = 0; i15 < iArr2.length; i15 += 16) {
                int i16 = 0;
                while (true) {
                    int i17 = i15 + i16;
                    if (i17 >= iArr2.length || i16 >= 16) {
                        break;
                    }
                    sb.append(iArr2[i17] + ",");
                    i16++;
                }
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb.append(" ]\n");
        }
        return sb.toString();
    }

    private static String constructSetChildrenErrorMessage(ViewGroup viewGroup, ViewGroupManager viewGroupManager, ReadableArray readableArray) {
        ViewAtIndex[] viewAtIndexArr = new ViewAtIndex[readableArray.size()];
        for (int i6 = 0; i6 < readableArray.size(); i6++) {
            viewAtIndexArr[i6] = new ViewAtIndex(readableArray.getInt(i6), i6);
        }
        return constructManageChildrenErrorMessage(viewGroup, viewGroupManager, null, viewAtIndexArr, null);
    }

    private Set<Integer> getPendingDeletionsForTag(int i6) {
        if (this.mPendingDeletionsForTag == null) {
            this.mPendingDeletionsForTag = new HashMap<>();
        }
        if (!this.mPendingDeletionsForTag.containsKey(Integer.valueOf(i6))) {
            this.mPendingDeletionsForTag.put(Integer.valueOf(i6), new HashSet());
        }
        return this.mPendingDeletionsForTag.get(Integer.valueOf(i6));
    }

    private ThemedReactContext getReactContextForView(int i6) {
        View view = this.mTagsToViews.get(i6);
        if (view != null) {
            return (ThemedReactContext) view.getContext();
        }
        throw new JSApplicationIllegalArgumentException("Could not find view with tag " + i6);
    }

    private void mapRectFromViewToWindowCoords(View view, RectF rectF) {
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.mapRect(rectF);
        }
        rectF.offset(view.getLeft(), view.getTop());
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            rectF.offset(-view2.getScrollX(), -view2.getScrollY());
            Matrix matrix2 = view2.getMatrix();
            if (!matrix2.isIdentity()) {
                matrix2.mapRect(rectF);
            }
            rectF.offset(view2.getLeft(), view2.getTop());
            parent = view2.getParent();
        }
    }

    public synchronized void addRootView(int i6, View view) {
        addRootViewGroup(i6, view);
    }

    protected final synchronized void addRootViewGroup(int i6, View view) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.d(TAG, "addRootViewGroup[%d]: %s", Integer.valueOf(i6), view != null ? view.toString() : "<null>");
            }
            if (view.getId() != -1) {
                AbstractC1855a.m(TAG, "Trying to add a root view with an explicit id (" + view.getId() + ") already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView.");
            }
            this.mTagsToViews.put(i6, view);
            this.mTagsToViewManagers.put(i6, this.mRootViewManager);
            this.mRootTags.put(i6, true);
            view.setId(i6);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void clearJSResponder() {
        this.mJSResponderHandler.clearJSResponder();
    }

    synchronized void clearLayoutAnimation() {
        this.mLayoutAnimator.reset();
    }

    synchronized void configureLayoutAnimation(ReadableMap readableMap, Callback callback) {
        this.mLayoutAnimator.initializeFromConfig(readableMap, callback);
    }

    public synchronized void createView(ThemedReactContext themedReactContext, int i6, String str, ReactStylesDiffMap reactStylesDiffMap) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.e(TAG, "createView[%d]: %s %s", Integer.valueOf(i6), str, reactStylesDiffMap != null ? reactStylesDiffMap.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            C1.b.a(0L, "NativeViewHierarchyManager_createView").a("tag", i6).b("className", str).c();
            try {
                ViewManager<?, ?> viewManager = this.mViewManagers.get(str);
                this.mTagsToViews.put(i6, viewManager.createView(i6, themedReactContext, reactStylesDiffMap, null, this.mJSResponderHandler));
                this.mTagsToViewManagers.put(i6, viewManager);
                C1.a.i(0L);
            } catch (Throwable th) {
                C1.a.i(0L);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Deprecated
    public synchronized void dispatchCommand(int i6, int i7, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.e(TAG, "dispatchCommand[%d]: %d %s", Integer.valueOf(i6), Integer.valueOf(i7), readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i6);
            if (view == null) {
                throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i6 + "] and command " + i7);
            }
            resolveViewManager(i6).receiveCommand((ViewManager) view, i7, readableArray);
        } catch (Throwable th) {
            throw th;
        }
    }

    protected synchronized void dropView(View view) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.c(TAG, "dropView[%d]", Integer.valueOf(view != null ? view.getId() : -1));
            }
            UiThreadUtil.assertOnUiThread();
            if (view == null) {
                return;
            }
            if (this.mTagsToViewManagers.get(view.getId()) == null) {
                return;
            }
            if (!this.mRootTags.get(view.getId())) {
                resolveViewManager(view.getId()).onDropViewInstance(view);
            }
            ViewManager viewManager = this.mTagsToViewManagers.get(view.getId());
            if ((view instanceof ViewGroup) && (viewManager instanceof ViewGroupManager)) {
                ViewGroup viewGroup = (ViewGroup) view;
                ViewGroupManager viewGroupManager = (ViewGroupManager) viewManager;
                for (int childCount = viewGroupManager.getChildCount((ViewGroupManager) viewGroup) - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroupManager.getChildAt((ViewGroupManager) viewGroup, childCount);
                    if (childAt == null) {
                        AbstractC1855a.m(TAG, "Unable to drop null child view");
                    } else if (this.mTagsToViews.get(childAt.getId()) != null) {
                        dropView(childAt);
                    }
                }
                viewGroupManager.removeAllViews(viewGroup);
            }
            this.mTagsToViews.remove(view.getId());
            this.mTagsToViewManagers.remove(view.getId());
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int findTargetTagForTouch(int i6, float f6, float f7) {
        View view;
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.e(TAG, "findTargetTagForTouch[%d]: %f %f", Integer.valueOf(i6), Float.valueOf(f6), Float.valueOf(f7));
            }
            UiThreadUtil.assertOnUiThread();
            view = this.mTagsToViews.get(i6);
            if (view == null) {
                throw new JSApplicationIllegalArgumentException("Could not find view with tag " + i6);
            }
        } catch (Throwable th) {
            throw th;
        }
        return TouchTargetHelper.findTargetTagForTouch(f6, f7, (ViewGroup) view);
    }

    public synchronized long getInstanceHandle(int i6) {
        Long l6;
        View view = this.mTagsToViews.get(i6);
        if (view == null) {
            throw new IllegalViewOperationException("Unable to find view for tag: " + i6);
        }
        l6 = (Long) view.getTag(R.id.view_tag_instance_handle);
        if (l6 == null) {
            throw new IllegalViewOperationException("Unable to find instanceHandle for tag: " + i6);
        }
        return l6.longValue();
    }

    public synchronized int getRootViewNum() {
        return this.mRootTags.size();
    }

    public synchronized void manageChildren(int i6, int[] iArr, ViewAtIndex[] viewAtIndexArr, int[] iArr2) throws Throwable {
        Throwable th;
        final int i7;
        try {
            try {
                if (this.DEBUG_MODE) {
                    try {
                        AbstractC1855a.f(TAG, "createView[%d]: %s %s %s", Integer.valueOf(i6), iArr != null ? iArr.toString() : "<null>", viewAtIndexArr != null ? viewAtIndexArr.toString() : "<null>", iArr2 != null ? iArr2.toString() : "<null>");
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                UiThreadUtil.assertOnUiThread();
                final Set<Integer> pendingDeletionsForTag = getPendingDeletionsForTag(i6);
                final ViewGroup viewGroup = (ViewGroup) this.mTagsToViews.get(i6);
                final ViewGroupManager viewGroupManager = (ViewGroupManager) resolveViewManager(i6);
                if (viewGroup == null) {
                    throw new IllegalViewOperationException("Trying to manageChildren view with tag " + i6 + " which doesn't exist\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                }
                int childCount = viewGroupManager.getChildCount((ViewGroupManager) viewGroup);
                if (iArr != null) {
                    int length = iArr.length - 1;
                    while (length >= 0) {
                        int i8 = iArr[length];
                        if (i8 < 0) {
                            throw new IllegalViewOperationException("Trying to remove a negative view index:" + i8 + " view tag: " + i6 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                        }
                        if (viewGroupManager.getChildAt((ViewGroupManager) viewGroup, i8) == null) {
                            if (this.mRootTags.get(i6) && viewGroupManager.getChildCount((ViewGroupManager) viewGroup) == 0) {
                                return;
                            }
                            throw new IllegalViewOperationException("Trying to remove a view index above child count " + i8 + " view tag: " + i6 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                        }
                        if (i8 >= childCount) {
                            throw new IllegalViewOperationException("Trying to remove an out of order view index:" + i8 + " view tag: " + i6 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                        }
                        View childAt = viewGroupManager.getChildAt((ViewGroupManager) viewGroup, i8);
                        if (!this.mLayoutAnimationEnabled || !this.mLayoutAnimator.shouldAnimateLayout(childAt) || !arrayContains(iArr2, childAt.getId())) {
                            viewGroupManager.removeViewAt((ViewGroupManager) viewGroup, i8);
                        }
                        length--;
                        childCount = i8;
                    }
                }
                if (iArr2 != null) {
                    int i9 = 0;
                    while (i9 < iArr2.length) {
                        int i10 = iArr2[i9];
                        final View view = this.mTagsToViews.get(i10);
                        if (view == null) {
                            throw new IllegalViewOperationException("Trying to destroy unknown view tag: " + i10 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                        }
                        if (this.mLayoutAnimationEnabled && this.mLayoutAnimator.shouldAnimateLayout(view)) {
                            pendingDeletionsForTag.add(Integer.valueOf(i10));
                            i7 = i6;
                            this.mLayoutAnimator.deleteView(view, new LayoutAnimationListener() { // from class: com.facebook.react.uimanager.NativeViewHierarchyManager.1
                                @Override // com.facebook.react.uimanager.layoutanimation.LayoutAnimationListener
                                public void onAnimationEnd() {
                                    UiThreadUtil.assertOnUiThread();
                                    viewGroupManager.removeView(viewGroup, view);
                                    NativeViewHierarchyManager.this.dropView(view);
                                    pendingDeletionsForTag.remove(Integer.valueOf(view.getId()));
                                    if (pendingDeletionsForTag.isEmpty()) {
                                        NativeViewHierarchyManager.this.mPendingDeletionsForTag.remove(Integer.valueOf(i7));
                                    }
                                }
                            });
                        } else {
                            i7 = i6;
                            dropView(view);
                        }
                        i9++;
                        i6 = i7;
                    }
                }
                int i11 = i6;
                if (viewAtIndexArr != null) {
                    for (ViewAtIndex viewAtIndex : viewAtIndexArr) {
                        View view2 = this.mTagsToViews.get(viewAtIndex.mTag);
                        if (view2 == null) {
                            throw new IllegalViewOperationException("Trying to add unknown view tag: " + viewAtIndex.mTag + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, viewAtIndexArr, iArr2));
                        }
                        int i12 = viewAtIndex.mIndex;
                        if (!pendingDeletionsForTag.isEmpty()) {
                            i12 = 0;
                            int i13 = 0;
                            while (i12 < viewGroup.getChildCount() && i13 != viewAtIndex.mIndex) {
                                if (!pendingDeletionsForTag.contains(Integer.valueOf(viewGroup.getChildAt(i12).getId()))) {
                                    i13++;
                                }
                                i12++;
                            }
                        }
                        viewGroupManager.addView((ViewGroupManager) viewGroup, view2, i12);
                    }
                }
                if (pendingDeletionsForTag.isEmpty()) {
                    this.mPendingDeletionsForTag.remove(Integer.valueOf(i11));
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public synchronized void measure(int i6, int[] iArr) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.c(TAG, "measure[%d]", Integer.valueOf(i6));
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i6);
            if (view == null) {
                throw new IllegalViewOperationException("No native view for " + i6 + " currently exists");
            }
            View view2 = (View) RootViewUtil.getRootView(view);
            if (view2 == null) {
                throw new IllegalViewOperationException("Native view " + i6 + " is no longer on screen");
            }
            computeBoundingBox(view2, iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            computeBoundingBox(view, iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i8;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void measureInWindow(int i6, int[] iArr) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.c(TAG, "measureInWindow[%d]", Integer.valueOf(i6));
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i6);
            if (view == null) {
                throw new IllegalViewOperationException("No native view for " + i6 + " currently exists");
            }
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            iArr[0] = iArr[0] - rect.left;
            iArr[1] = iArr[1] - rect.top;
            iArr[2] = view.getWidth();
            iArr[3] = view.getHeight();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void removeRootView(int i6) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.c(TAG, "removeRootView[%d]", Integer.valueOf(i6));
            }
            UiThreadUtil.assertOnUiThread();
            if (!this.mRootTags.get(i6)) {
                SoftAssertions.assertUnreachable("View with tag " + i6 + " is not registered as a root view");
            }
            View view = this.mTagsToViews.get(i6);
            dropView(view);
            this.mRootTags.delete(i6);
            if (view != null) {
                view.setId(-1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized View resolveView(int i6) {
        View view;
        view = this.mTagsToViews.get(i6);
        if (view == null) {
            throw new IllegalViewOperationException("Trying to resolve view with tag " + i6 + " which doesn't exist");
        }
        return view;
    }

    public final synchronized ViewManager resolveViewManager(int i6) {
        ViewManager viewManager;
        viewManager = this.mTagsToViewManagers.get(i6);
        if (viewManager == null) {
            throw new IllegalViewOperationException("ViewManager for tag " + i6 + " could not be found.\n");
        }
        return viewManager;
    }

    public synchronized void sendAccessibilityEvent(int i6, int i7) {
        View view = this.mTagsToViews.get(i6);
        if (view == null) {
            throw new RetryableMountingLayerException("Could not find view with tag " + i6);
        }
        view.sendAccessibilityEvent(i7);
    }

    public synchronized void setChildren(int i6, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.d(TAG, "setChildren[%d]: %s", Integer.valueOf(i6), readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            ViewGroup viewGroup = (ViewGroup) this.mTagsToViews.get(i6);
            ViewGroupManager viewGroupManager = (ViewGroupManager) resolveViewManager(i6);
            for (int i7 = 0; i7 < readableArray.size(); i7++) {
                View view = this.mTagsToViews.get(readableArray.getInt(i7));
                if (view == null) {
                    throw new IllegalViewOperationException("Trying to add unknown view tag: " + readableArray.getInt(i7) + "\n detail: " + constructSetChildrenErrorMessage(viewGroup, viewGroupManager, readableArray));
                }
                viewGroupManager.addView((ViewGroupManager) viewGroup, view, i7);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void setJSResponder(int i6, int i7, boolean z6) {
        if (!z6) {
            this.mJSResponderHandler.setJSResponder(i7, null);
            return;
        }
        View view = this.mTagsToViews.get(i6);
        if (i7 != i6 && (view instanceof ViewParent)) {
            this.mJSResponderHandler.setJSResponder(i7, (ViewParent) view);
            return;
        }
        if (this.mRootTags.get(i6)) {
            SoftAssertions.assertUnreachable("Cannot block native responder on " + i6 + " that is a root view");
        }
        this.mJSResponderHandler.setJSResponder(i7, view.getParent());
    }

    public void setLayoutAnimationEnabled(boolean z6) {
        this.mLayoutAnimationEnabled = z6;
    }

    public synchronized void updateInstanceHandle(int i6, long j6) {
        UiThreadUtil.assertOnUiThread();
        try {
            updateInstanceHandle(resolveView(i6), j6);
        } catch (IllegalViewOperationException e6) {
            AbstractC1855a.n(TAG, "Unable to update properties for view tag " + i6, e6);
        }
    }

    @Deprecated
    public void updateLayout(int i6, int i7, int i8, int i9, int i10) throws Throwable {
        updateLayout(i6, i6, i7, i8, i9, i10, com.facebook.yoga.h.INHERIT);
    }

    public synchronized void updateProperties(int i6, ReactStylesDiffMap reactStylesDiffMap) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.d(TAG, "updateProperties[%d]: %s", Integer.valueOf(i6), reactStylesDiffMap.toString());
            }
            UiThreadUtil.assertOnUiThread();
            try {
                ViewManager viewManagerResolveViewManager = resolveViewManager(i6);
                View viewResolveView = resolveView(i6);
                if (reactStylesDiffMap != null) {
                    viewManagerResolveViewManager.updateProperties(viewResolveView, reactStylesDiffMap);
                }
            } catch (IllegalViewOperationException e6) {
                AbstractC1855a.n(TAG, "Unable to update properties for view tag " + i6, e6);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void updateViewExtraData(int i6, Object obj) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.d(TAG, "updateViewExtraData[%d]: %s", Integer.valueOf(i6), obj.toString());
            }
            UiThreadUtil.assertOnUiThread();
            resolveViewManager(i6).updateExtraData(resolveView(i6), obj);
        } catch (Throwable th) {
            throw th;
        }
    }

    public NativeViewHierarchyManager(ViewManagerRegistry viewManagerRegistry, RootViewManager rootViewManager) {
        ReactBuildConfig reactBuildConfig = ReactBuildConfig.INSTANCE;
        this.DEBUG_MODE = false;
        this.mJSResponderHandler = new JSResponderHandler();
        this.mLayoutAnimator = new LayoutAnimationController();
        this.mBoundingBox = new RectF();
        this.mViewManagers = viewManagerRegistry;
        this.mTagsToViews = new SparseArray<>();
        this.mTagsToViewManagers = new SparseArray<>();
        this.mRootTags = new SparseBooleanArray();
        this.mRootViewManager = rootViewManager;
    }

    public synchronized void updateLayout(int i6, int i7, int i8, int i9, int i10, int i11, com.facebook.yoga.h hVar) throws Throwable {
        Throwable th;
        Throwable th2;
        try {
            try {
                if (this.DEBUG_MODE) {
                    try {
                        AbstractC1855a.h(TAG, "updateLayout[%d]->[%d]: %d %d %d %d", Integer.valueOf(i7), Integer.valueOf(i6), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11));
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                }
                UiThreadUtil.assertOnUiThread();
                C1.b.a(0L, "NativeViewHierarchyManager_updateLayout").a("parentTag", i6).a("tag", i7).c();
                try {
                    View viewResolveView = resolveView(i7);
                    viewResolveView.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
                    ViewParent parent = viewResolveView.getParent();
                    if (parent instanceof RootView) {
                        try {
                            parent.requestLayout();
                        } catch (Throwable th4) {
                            th2 = th4;
                            C1.a.i(0L);
                            throw th2;
                        }
                    }
                    if (this.mRootTags.get(i6)) {
                        try {
                            updateLayout(viewResolveView, i8, i9, i10, i11);
                        } catch (Throwable th5) {
                            th = th5;
                            th2 = th;
                            C1.a.i(0L);
                            throw th2;
                        }
                    } else {
                        NativeModule nativeModule = (ViewManager) this.mTagsToViewManagers.get(i6);
                        if (!(nativeModule instanceof IViewManagerWithChildren)) {
                            throw new IllegalViewOperationException("Trying to use view with tag " + i6 + " as a parent, but its Manager doesn't implement IViewManagerWithChildren");
                        }
                        IViewManagerWithChildren iViewManagerWithChildren = (IViewManagerWithChildren) nativeModule;
                        if (iViewManagerWithChildren != null && !iViewManagerWithChildren.needsCustomLayoutForChildren()) {
                            updateLayout(viewResolveView, i8, i9, i10, i11);
                        }
                    }
                    C1.a.i(0L);
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                th = th;
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    private void updateInstanceHandle(View view, long j6) {
        UiThreadUtil.assertOnUiThread();
        view.setTag(R.id.view_tag_instance_handle, Long.valueOf(j6));
    }

    public synchronized void dispatchCommand(int i6, String str, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC1855a.e(TAG, "dispatchCommand[%d]: %s %s", Integer.valueOf(i6), str, readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i6);
            if (view != null) {
                resolveViewManager(i6).receiveCommand((ViewManager) view, str, readableArray);
            } else {
                throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i6 + "] and command " + str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void updateLayout(View view, int i6, int i7, int i8, int i9) {
        if (this.mLayoutAnimationEnabled && this.mLayoutAnimator.shouldAnimateLayout(view)) {
            this.mLayoutAnimator.applyLayoutUpdate(view, i6, i7, i8, i9);
        } else {
            view.layout(i6, i7, i6 + i8, i7 + i9);
        }
    }
}
