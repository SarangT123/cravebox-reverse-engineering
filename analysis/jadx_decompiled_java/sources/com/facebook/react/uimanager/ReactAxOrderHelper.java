package com.facebook.react.uimanager;

import T4.AbstractC0390o;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.R;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactAxOrderHelper {
    public static final ReactAxOrderHelper INSTANCE = new ReactAxOrderHelper();

    private ReactAxOrderHelper() {
    }

    public static final void cleanUpAxOrder(View view) {
        kotlin.jvm.internal.m.f(view, "view");
        Boolean bool = (Boolean) view.getTag(R.id.original_focusability);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (((View) view.getTag(R.id.accessibility_order_parent)) != null) {
            view.setTag(R.id.accessibility_order_parent, null);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                kotlin.jvm.internal.m.e(childAt, "getChildAt(...)");
                cleanUpAxOrder(childAt);
            }
        }
    }

    public static final void restoreFocusability(View view) {
        kotlin.jvm.internal.m.f(view, "view");
        Boolean bool = (Boolean) view.getTag(R.id.original_focusability);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                kotlin.jvm.internal.m.e(childAt, "getChildAt(...)");
                restoreFocusability(childAt);
            }
        }
    }

    public final void buildAxOrderList(View view, View parent, List<?> axOrderList, View[] result) {
        int iP;
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(parent, "parent");
        kotlin.jvm.internal.m.f(axOrderList, "axOrderList");
        kotlin.jvm.internal.m.f(result, "result");
        Object tag = view.getTag(R.id.view_tag_native_id);
        view.setTag(R.id.accessibility_order_parent, parent);
        if (AbstractC0390o.H(axOrderList, tag) && (iP = AbstractC0390o.P(axOrderList, tag)) != -1) {
            result[iP] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                kotlin.jvm.internal.m.e(childAt, "getChildAt(...)");
                buildAxOrderList(childAt, parent, axOrderList, result);
            }
        }
    }

    public final void disableFocusForSubtree(View view, List<?> axOrderList) {
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(axOrderList, "axOrderList");
        if (!AbstractC0390o.H(axOrderList, view.getTag(R.id.view_tag_native_id))) {
            if (view.getTag(R.id.original_focusability) == null) {
                view.setTag(R.id.original_focusability, Boolean.valueOf(view.isFocusable()));
            }
            view.setFocusable(false);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                kotlin.jvm.internal.m.e(childAt, "getChildAt(...)");
                disableFocusForSubtree(childAt, axOrderList);
            }
        }
    }
}
