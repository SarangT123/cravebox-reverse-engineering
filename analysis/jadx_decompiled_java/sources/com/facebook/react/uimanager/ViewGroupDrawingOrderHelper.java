package com.facebook.react.uimanager;

import T4.AbstractC0390o;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.ArrayList;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ViewGroupDrawingOrderHelper {
    private int[] drawingOrderIndices;
    private int numberOfChildrenWithZIndex;
    private final ViewGroup viewGroup;

    public ViewGroupDrawingOrderHelper(ViewGroup viewGroup) {
        kotlin.jvm.internal.m.f(viewGroup, "viewGroup");
        this.viewGroup = viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getChildDrawingOrder$lambda$0(View view, View view2) {
        ViewGroupManager.Companion companion = ViewGroupManager.Companion;
        Integer viewZIndex = companion.getViewZIndex(view);
        int iIntValue = viewZIndex != null ? viewZIndex.intValue() : 0;
        Integer viewZIndex2 = companion.getViewZIndex(view2);
        return iIntValue - (viewZIndex2 != null ? viewZIndex2.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getChildDrawingOrder$lambda$1(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public final int getChildDrawingOrder(int i6, int i7) {
        int[] iArr = this.drawingOrderIndices;
        if (iArr != null && (i7 >= iArr.length || iArr[i7] >= i6)) {
            AbstractC1855a.K("ReactNative", "getChildDrawingOrder index out of bounds! Please check any custom view manipulations you may have done. childCount = %d, index = %d", Integer.valueOf(i6), Integer.valueOf(i7));
            update();
        }
        if (iArr == null) {
            ArrayList arrayList = new ArrayList();
            for (int i8 = 0; i8 < i6; i8++) {
                arrayList.add(this.viewGroup.getChildAt(i8));
            }
            final Function2 function2 = new Function2() { // from class: com.facebook.react.uimanager.L
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(ViewGroupDrawingOrderHelper.getChildDrawingOrder$lambda$0((View) obj, (View) obj2));
                }
            };
            AbstractC0390o.s(arrayList, new Comparator() { // from class: com.facebook.react.uimanager.M
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ViewGroupDrawingOrderHelper.getChildDrawingOrder$lambda$1(function2, obj, obj2);
                }
            });
            int[] iArr2 = new int[i6];
            for (int i9 = 0; i9 < i6; i9++) {
                Object obj = arrayList.get(i9);
                kotlin.jvm.internal.m.e(obj, "get(...)");
                iArr2[i9] = this.viewGroup.indexOfChild((View) obj);
            }
            this.drawingOrderIndices = iArr2;
            iArr = iArr2;
        }
        return iArr[i7];
    }

    public final void handleAddView(View view) {
        kotlin.jvm.internal.m.f(view, "view");
        if (ViewGroupManager.Companion.getViewZIndex(view) != null) {
            this.numberOfChildrenWithZIndex++;
        }
        this.drawingOrderIndices = null;
    }

    public final void handleRemoveView(View view) {
        if (ViewGroupManager.Companion.getViewZIndex(view) != null) {
            this.numberOfChildrenWithZIndex--;
        }
        this.drawingOrderIndices = null;
    }

    public final boolean shouldEnableCustomDrawingOrder() {
        return this.numberOfChildrenWithZIndex > 0;
    }

    public final void update() {
        this.numberOfChildrenWithZIndex = 0;
        int childCount = this.viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (ViewGroupManager.Companion.getViewZIndex(this.viewGroup.getChildAt(i6)) != null) {
                this.numberOfChildrenWithZIndex++;
            }
        }
        this.drawingOrderIndices = null;
    }
}
