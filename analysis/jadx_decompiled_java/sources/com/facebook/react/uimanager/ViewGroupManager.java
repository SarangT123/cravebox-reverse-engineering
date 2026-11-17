package com.facebook.react.uimanager;

import T4.AbstractC0390o;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class ViewGroupManager<T extends ViewGroup> extends BaseViewManager<T, LayoutShadowNode> implements IViewGroupManager<T> {
    public static final Companion Companion = new Companion(null);
    private static final WeakHashMap<View, Integer> zIndexHash = new WeakHashMap<>();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Integer getViewZIndex(View view) {
            return (Integer) ViewGroupManager.zIndexHash.get(view);
        }

        public final void setViewZIndex(View view, int i6) {
            kotlin.jvm.internal.m.f(view, "view");
            ViewGroupManager.zIndexHash.put(view, Integer.valueOf(i6));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewGroupManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static final Integer getViewZIndex(View view) {
        return Companion.getViewZIndex(view);
    }

    public static final void setViewZIndex(View view, int i6) {
        Companion.setViewZIndex(view, i6);
    }

    public final void addViews(T parent, List<? extends View> views) {
        kotlin.jvm.internal.m.f(parent, "parent");
        kotlin.jvm.internal.m.f(views, "views");
        UiThreadUtil.assertOnUiThread();
        int i6 = 0;
        for (Object obj : views) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                AbstractC0390o.p();
            }
            addView((ViewGroupManager<T>) parent, (View) obj, i6);
            i6 = i7;
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends LayoutShadowNode> getShadowNodeClass() {
        return LayoutShadowNode.class;
    }

    @Override // com.facebook.react.uimanager.IViewManagerWithChildren
    public boolean needsCustomLayoutForChildren() {
        return false;
    }

    public void removeView(T parent, View view) {
        kotlin.jvm.internal.m.f(parent, "parent");
        kotlin.jvm.internal.m.f(view, "view");
        UiThreadUtil.assertOnUiThread();
        int childCount = getChildCount((ViewGroupManager<T>) parent);
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt((ViewGroupManager<T>) parent, i6) == view) {
                removeViewAt((ViewGroupManager<T>) parent, i6);
                return;
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(T root, Object extraData) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(extraData, "extraData");
    }

    public /* synthetic */ ViewGroupManager(ReactApplicationContext reactApplicationContext, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : reactApplicationContext);
    }

    @Override // com.facebook.react.uimanager.IViewGroupManager
    public void addView(T parent, View child, int i6) {
        kotlin.jvm.internal.m.f(parent, "parent");
        kotlin.jvm.internal.m.f(child, "child");
        parent.addView(child, i6);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public LayoutShadowNode createShadowNodeInstance() {
        return new LayoutShadowNode();
    }

    @Override // com.facebook.react.uimanager.IViewGroupManager
    public View getChildAt(T parent, int i6) {
        kotlin.jvm.internal.m.f(parent, "parent");
        return parent.getChildAt(i6);
    }

    @Override // com.facebook.react.uimanager.IViewGroupManager
    public int getChildCount(T parent) {
        kotlin.jvm.internal.m.f(parent, "parent");
        return parent.getChildCount();
    }

    @Override // com.facebook.react.uimanager.IViewGroupManager
    public void removeViewAt(T parent, int i6) {
        kotlin.jvm.internal.m.f(parent, "parent");
        UiThreadUtil.assertOnUiThread();
        parent.removeViewAt(i6);
    }

    public ViewGroupManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }
}
