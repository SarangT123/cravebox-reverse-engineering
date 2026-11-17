package com.facebook.react.uimanager;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.touch.ReactHitSlopView;
import com.facebook.react.uimanager.common.ViewUtil;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import kotlin.enums.EnumEntries;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TouchTargetHelper {
    public static final TouchTargetHelper INSTANCE = new TouchTargetHelper();
    private static final float[] eventCoords = new float[2];
    private static final PointF tempPoint = new PointF();
    private static final float[] matrixTransformCoords = new float[2];
    private static final Matrix inverseMatrix = new Matrix();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class TouchTargetReturnType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TouchTargetReturnType[] $VALUES;
        public static final TouchTargetReturnType SELF = new TouchTargetReturnType("SELF", 0);
        public static final TouchTargetReturnType CHILD = new TouchTargetReturnType("CHILD", 1);

        private static final /* synthetic */ TouchTargetReturnType[] $values() {
            return new TouchTargetReturnType[]{SELF, CHILD};
        }

        static {
            TouchTargetReturnType[] touchTargetReturnTypeArr$values = $values();
            $VALUES = touchTargetReturnTypeArr$values;
            $ENTRIES = Z4.a.a(touchTargetReturnTypeArr$values);
        }

        private TouchTargetReturnType(String str, int i6) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TouchTargetReturnType valueOf(String str) {
            return (TouchTargetReturnType) Enum.valueOf(TouchTargetReturnType.class, str);
        }

        public static TouchTargetReturnType[] values() {
            return (TouchTargetReturnType[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class ViewTarget {
        private final View view;
        private final int viewId;

        public ViewTarget(int i6, View view) {
            this.viewId = i6;
            this.view = view;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ViewTarget) && ((ViewTarget) obj).getViewId() == this.viewId;
        }

        public final View getView() {
            return this.view;
        }

        public final int getViewId() {
            return this.viewId;
        }

        public int hashCode() {
            return Integer.hashCode(this.viewId);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PointerEvents.values().length];
            try {
                iArr[PointerEvents.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PointerEvents.BOX_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PointerEvents.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PointerEvents.BOX_NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TouchTargetHelper() {
    }

    @SuppressLint({"ResourceType"})
    private final View findClosestReactAncestor(View view) {
        while (view != null && view.getId() <= 0) {
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return view;
    }

    @SuppressLint({"ResourceType"})
    public static final List<ViewTarget> findTargetPathAndCoordinatesForTouch(float f6, float f7, ViewGroup viewGroup, float[] viewCoords) {
        int touchTargetForView;
        kotlin.jvm.internal.m.f(viewGroup, "viewGroup");
        kotlin.jvm.internal.m.f(viewCoords, "viewCoords");
        UiThreadUtil.assertOnUiThread();
        viewCoords[0] = f6;
        viewCoords[1] = f7;
        ArrayList arrayList = new ArrayList();
        View viewFindTouchTargetViewWithPointerEvents = INSTANCE.findTouchTargetViewWithPointerEvents(viewCoords, viewGroup, arrayList);
        if (viewFindTouchTargetViewWithPointerEvents != null) {
            int i6 = 0;
            while (viewFindTouchTargetViewWithPointerEvents != null && viewFindTouchTargetViewWithPointerEvents.getId() <= 0) {
                Object parent = viewFindTouchTargetViewWithPointerEvents.getParent();
                viewFindTouchTargetViewWithPointerEvents = parent instanceof View ? (View) parent : null;
                i6++;
            }
            if (i6 > 0 && i6 <= arrayList.size()) {
                arrayList.subList(i6, arrayList.size());
            }
            if (viewFindTouchTargetViewWithPointerEvents != null && (touchTargetForView = INSTANCE.getTouchTargetForView(viewFindTouchTargetViewWithPointerEvents, viewCoords[0], viewCoords[1])) != viewFindTouchTargetViewWithPointerEvents.getId()) {
                arrayList.add(0, new ViewTarget(touchTargetForView, null));
            }
        }
        return arrayList;
    }

    public static final int findTargetTagAndCoordinatesForTouch(float f6, float f7, ViewGroup viewGroup, float[] viewCoords, int[] iArr) {
        View viewFindClosestReactAncestor;
        kotlin.jvm.internal.m.f(viewGroup, "viewGroup");
        kotlin.jvm.internal.m.f(viewCoords, "viewCoords");
        UiThreadUtil.assertOnUiThread();
        int id = viewGroup.getId();
        viewCoords[0] = f6;
        viewCoords[1] = f7;
        TouchTargetHelper touchTargetHelper = INSTANCE;
        View viewFindTouchTargetViewWithPointerEvents = touchTargetHelper.findTouchTargetViewWithPointerEvents(viewCoords, viewGroup, null);
        if (viewFindTouchTargetViewWithPointerEvents == null || (viewFindClosestReactAncestor = touchTargetHelper.findClosestReactAncestor(viewFindTouchTargetViewWithPointerEvents)) == null) {
            return id;
        }
        if (iArr != null) {
            iArr[0] = viewFindClosestReactAncestor.getId();
        }
        return touchTargetHelper.getTouchTargetForView(viewFindClosestReactAncestor, viewCoords[0], viewCoords[1]);
    }

    public static final int findTargetTagForTouch(float f6, float f7, ViewGroup viewGroup) {
        kotlin.jvm.internal.m.f(viewGroup, "viewGroup");
        return findTargetTagAndCoordinatesForTouch(f6, f7, viewGroup, eventCoords, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View findTouchTargetView(float[] fArr, View view, EnumSet<TouchTargetReturnType> enumSet, List<ViewTarget> list) {
        if (enumSet.contains(TouchTargetReturnType.CHILD) && (view instanceof ViewGroup)) {
            if (!isTouchPointInView(fArr[0], fArr[1], view)) {
                if (view instanceof ReactOverflowViewWithInset) {
                    if (ViewUtil.getUIManagerType(view.getId()) == 2 && !isTouchPointInViewWithOverflowInset(fArr[0], fArr[1], view)) {
                        return null;
                    }
                    String overflow = ((ReactOverflowView) view).getOverflow();
                    if (kotlin.jvm.internal.m.b(ViewProps.HIDDEN, overflow) || kotlin.jvm.internal.m.b(ViewProps.SCROLL, overflow)) {
                        return null;
                    }
                }
                if (((ViewGroup) view).getClipChildren()) {
                    return null;
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            ReactZIndexedViewGroup reactZIndexedViewGroup = view instanceof ReactZIndexedViewGroup ? (ReactZIndexedViewGroup) view : null;
            for (int i6 = childCount - 1; -1 < i6; i6--) {
                View childAt = viewGroup.getChildAt(reactZIndexedViewGroup != null ? reactZIndexedViewGroup.getZIndexMappedChildIndex(i6) : i6);
                PointF pointF = tempPoint;
                float f6 = fArr[0];
                float f7 = fArr[1];
                kotlin.jvm.internal.m.c(childAt);
                getChildPoint(f6, f7, viewGroup, childAt, pointF);
                float f8 = fArr[0];
                float f9 = fArr[1];
                fArr[0] = pointF.x;
                fArr[1] = pointF.y;
                View viewFindTouchTargetViewWithPointerEvents = findTouchTargetViewWithPointerEvents(fArr, childAt, list);
                if (viewFindTouchTargetViewWithPointerEvents != null) {
                    return viewFindTouchTargetViewWithPointerEvents;
                }
                fArr[0] = f8;
                fArr[1] = f9;
            }
        }
        if (enumSet.contains(TouchTargetReturnType.SELF) && isTouchPointInView(fArr[0], fArr[1], view)) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View findTouchTargetViewWithPointerEvents(float[] fArr, View view, List<ViewTarget> list) {
        PointerEvents pointerEvents = view instanceof ReactPointerEventsView ? ((ReactPointerEventsView) view).getPointerEvents() : PointerEvents.AUTO;
        if (!view.isEnabled()) {
            int i6 = WhenMappings.$EnumSwitchMapping$0[pointerEvents.ordinal()];
            if (i6 == 1) {
                pointerEvents = PointerEvents.BOX_NONE;
            } else if (i6 == 2) {
                pointerEvents = PointerEvents.NONE;
            }
        }
        int i7 = WhenMappings.$EnumSwitchMapping$0[pointerEvents.ordinal()];
        if (i7 == 2) {
            EnumSet<TouchTargetReturnType> enumSetOf = EnumSet.of(TouchTargetReturnType.SELF);
            kotlin.jvm.internal.m.e(enumSetOf, "of(...)");
            View viewFindTouchTargetView = findTouchTargetView(fArr, view, enumSetOf, list);
            if (viewFindTouchTargetView != null && list != null) {
                list.add(new ViewTarget(view.getId(), view));
            }
            return viewFindTouchTargetView;
        }
        if (i7 != 3) {
            if (i7 != 4) {
                if (pointerEvents != PointerEvents.AUTO) {
                    AbstractC1855a.I("ReactNative", "Unknown pointer event type: " + pointerEvents);
                }
                if (!(view instanceof ReactCompoundViewGroup) || !isTouchPointInView(fArr[0], fArr[1], view) || !((ReactCompoundViewGroup) view).interceptsTouchEvent(fArr[0], fArr[1])) {
                    EnumSet<TouchTargetReturnType> enumSetOf2 = EnumSet.of(TouchTargetReturnType.SELF, TouchTargetReturnType.CHILD);
                    kotlin.jvm.internal.m.e(enumSetOf2, "of(...)");
                    View viewFindTouchTargetView2 = findTouchTargetView(fArr, view, enumSetOf2, list);
                    if (viewFindTouchTargetView2 != null && list != null) {
                        list.add(new ViewTarget(view.getId(), view));
                    }
                    return viewFindTouchTargetView2;
                }
                if (list != null) {
                    list.add(new ViewTarget(view.getId(), view));
                    return view;
                }
            } else {
                EnumSet<TouchTargetReturnType> enumSetOf3 = EnumSet.of(TouchTargetReturnType.CHILD);
                kotlin.jvm.internal.m.e(enumSetOf3, "of(...)");
                View viewFindTouchTargetView3 = findTouchTargetView(fArr, view, enumSetOf3, list);
                if (viewFindTouchTargetView3 != null) {
                    if (list != null) {
                        list.add(new ViewTarget(view.getId(), view));
                    }
                    return viewFindTouchTargetView3;
                }
                if ((view instanceof ReactCompoundView) && isTouchPointInView(fArr[0], fArr[1], view) && ((ReactCompoundView) view).reactTagForTouch(fArr[0], fArr[1]) != view.getId()) {
                    if (list != null) {
                        list.add(new ViewTarget(view.getId(), view));
                    }
                }
            }
            return view;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ View findTouchTargetViewWithPointerEvents$default(TouchTargetHelper touchTargetHelper, float[] fArr, View view, List list, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            list = null;
        }
        return touchTargetHelper.findTouchTargetViewWithPointerEvents(fArr, view, list);
    }

    private final void getChildPoint(float f6, float f7, ViewGroup viewGroup, View view, PointF pointF) {
        float scrollX = (f6 + viewGroup.getScrollX()) - view.getLeft();
        float scrollY = (f7 + viewGroup.getScrollY()) - view.getTop();
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            float[] fArr = matrixTransformCoords;
            fArr[0] = scrollX;
            fArr[1] = scrollY;
            Matrix matrix2 = inverseMatrix;
            matrix.invert(matrix2);
            matrix2.mapPoints(fArr);
            float f8 = fArr[0];
            scrollY = fArr[1];
            scrollX = f8;
        }
        pointF.set(scrollX, scrollY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getTouchTargetForView(View view, float f6, float f7) {
        return view instanceof ReactCompoundView ? ((ReactCompoundView) view).reactTagForTouch(f6, f7) : view.getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isTouchPointInView(float f6, float f7, View view) {
        ReactHitSlopView reactHitSlopView = view instanceof ReactHitSlopView ? (ReactHitSlopView) view : null;
        Rect hitSlopRect = reactHitSlopView != null ? reactHitSlopView.getHitSlopRect() : null;
        return hitSlopRect != null ? f6 >= ((float) (-hitSlopRect.left)) && f6 < ((float) (view.getWidth() + hitSlopRect.right)) && f7 >= ((float) (-hitSlopRect.top)) && f7 < ((float) (view.getHeight() + hitSlopRect.bottom)) : f6 >= 0.0f && f6 < ((float) view.getWidth()) && f7 >= 0.0f && f7 < ((float) view.getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isTouchPointInViewWithOverflowInset(float f6, float f7, View view) {
        if (!(view instanceof ReactOverflowViewWithInset)) {
            return false;
        }
        Rect overflowInset = ((ReactOverflowViewWithInset) view).getOverflowInset();
        return f6 >= ((float) overflowInset.left) && f6 < ((float) (view.getWidth() - overflowInset.right)) && f7 >= ((float) overflowInset.top) && f7 < ((float) (view.getHeight() - overflowInset.bottom));
    }

    public static final int findTargetTagForTouch(float f6, float f7, ViewGroup viewGroup, int[] iArr) {
        kotlin.jvm.internal.m.f(viewGroup, "viewGroup");
        return findTargetTagAndCoordinatesForTouch(f6, f7, viewGroup, eventCoords, iArr);
    }
}
