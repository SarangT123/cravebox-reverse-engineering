package com.facebook.react.views.scroll;

import T4.AbstractC0390o;
import T4.L;
import android.graphics.Rect;
import android.view.ViewGroup;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.views.virtual.VirtualViewMode;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class VirtualViewContainerStateExperimental extends VirtualViewContainerState {
    private Set<String> HPV;

    /* renamed from: P, reason: collision with root package name */
    private Set<String> f11003P;

    /* renamed from: V, reason: collision with root package name */
    private Set<String> f11004V;
    private final boolean horizontal;
    private final IntervalTree virtualViews;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualViewContainerStateExperimental(ViewGroup scrollView) {
        super(scrollView);
        m.f(scrollView, "scrollView");
        boolean z6 = false;
        if (!(scrollView instanceof ReactScrollView) && (scrollView instanceof ReactHorizontalScrollView)) {
            z6 = true;
        }
        this.horizontal = z6;
        this.virtualViews = new IntervalTree(z6);
        this.HPV = new LinkedHashSet();
        this.f11003P = new LinkedHashSet();
        this.f11004V = new LinkedHashSet();
    }

    private final void updateMode(VirtualView virtualView) {
        VirtualViewMode virtualViewMode;
        Rect containerRelativeRect = virtualView.getContainerRelativeRect();
        VirtualViewMode virtualViewMode2 = VirtualViewMode.Hidden;
        Rect emptyRect = getEmptyRect();
        if (VirtualViewContainerKt.rectsOverlap(containerRelativeRect, getVisibleRect())) {
            emptyRect = getVisibleRect();
            virtualViewMode = (getOnWindowFocusChangeListener() == null || getScrollView().hasWindowFocus()) ? VirtualViewMode.Visible : VirtualViewMode.Prerender;
        } else if (VirtualViewContainerKt.rectsOverlap(containerRelativeRect, getPrerenderRect())) {
            virtualViewMode = VirtualViewMode.Prerender;
            emptyRect = getPrerenderRect();
        } else {
            virtualViewMode = (getHysteresisRatio() <= 0.0d || !VirtualViewContainerKt.rectsOverlap(containerRelativeRect, getHysteresisRect())) ? virtualViewMode2 : null;
        }
        if (virtualViewMode != null) {
            virtualView.onModeChange(virtualViewMode, emptyRect);
        }
        if (virtualViewMode == VirtualViewMode.Visible) {
            this.HPV.add(virtualView.getVirtualViewID());
            this.f11003P.remove(virtualView.getVirtualViewID());
            this.f11004V.add(virtualView.getVirtualViewID());
        } else if (virtualViewMode == VirtualViewMode.Prerender) {
            this.HPV.add(virtualView.getVirtualViewID());
            this.f11003P.add(virtualView.getVirtualViewID());
            this.f11004V.remove(virtualView.getVirtualViewID());
        } else if (virtualViewMode == virtualViewMode2) {
            this.HPV.remove(virtualView.getVirtualViewID());
            this.f11003P.remove(virtualView.getVirtualViewID());
            this.f11004V.remove(virtualView.getVirtualViewID());
        } else {
            this.HPV.add(virtualView.getVirtualViewID());
            this.f11003P.remove(virtualView.getVirtualViewID());
            this.f11004V.remove(virtualView.getVirtualViewID());
        }
    }

    private final void updateModesAll() {
        Set<String> setQuery = getVirtualViews().query(getVisibleRect());
        Set<String> setQuery2 = getVirtualViews().query(getPrerenderRect());
        Set<String> setQuery3 = getVirtualViews().query(getHysteresisRect());
        if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerStateExperimental:updateModes", "V: " + this.f11004V + ", P: " + this.f11003P + ", HPV: " + this.HPV);
        }
        Set setD = L.d(setQuery2, setQuery);
        if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerStateExperimental:updateModes", "V': " + setQuery + ", P': " + setD + ", HPV': " + setQuery3);
        }
        Set setD2 = L.d(setQuery, this.f11004V);
        Set setD3 = L.d(setD, this.f11003P);
        Set setD4 = L.d(this.HPV, setQuery3);
        if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerStateExperimental:updateModes", "toV: " + setD2 + ", toP: " + setD3 + ", toH: " + setD4);
        }
        Iterator it = setD2.iterator();
        while (it.hasNext()) {
            VirtualView virtualView = getVirtualViews().getVirtualView((String) it.next());
            if (virtualView != null) {
                virtualView.onModeChange(VirtualViewMode.Visible, getVisibleRect());
            }
        }
        Iterator it2 = setD3.iterator();
        while (it2.hasNext()) {
            VirtualView virtualView2 = getVirtualViews().getVirtualView((String) it2.next());
            if (virtualView2 != null) {
                virtualView2.onModeChange(VirtualViewMode.Prerender, getPrerenderRect());
            }
        }
        Iterator it3 = setD4.iterator();
        while (it3.hasNext()) {
            VirtualView virtualView3 = getVirtualViews().getVirtualView((String) it3.next());
            if (virtualView3 != null) {
                virtualView3.onModeChange(VirtualViewMode.Hidden, getEmptyRect());
            }
        }
        this.f11004V = setQuery;
        this.f11003P = AbstractC0390o.i0(setD);
        this.HPV = AbstractC0390o.i0(setQuery3);
    }

    public final Set<String> getHPV() {
        return this.HPV;
    }

    public final Set<String> getP() {
        return this.f11003P;
    }

    public final Set<String> getV() {
        return this.f11004V;
    }

    @Override // com.facebook.react.views.scroll.VirtualViewContainerState
    public void onChange(VirtualView virtualView) {
        m.f(virtualView, "virtualView");
        if (getVirtualViews().add(virtualView)) {
            if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
                AbstractC1855a.b("VirtualViewContainerStateExperimental:add", "virtualViewID=" + virtualView.getVirtualViewID());
            }
        } else if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerStateExperimental:update", "virtualViewID=" + virtualView.getVirtualViewID());
        }
        updateModes(virtualView);
    }

    public final void setHPV(Set<String> set) {
        m.f(set, "<set-?>");
        this.HPV = set;
    }

    public final void setP(Set<String> set) {
        m.f(set, "<set-?>");
        this.f11003P = set;
    }

    public final void setV(Set<String> set) {
        m.f(set, "<set-?>");
        this.f11004V = set;
    }

    @Override // com.facebook.react.views.scroll.VirtualViewContainerState
    protected void updateModes(VirtualView virtualView) {
        updateRects();
        if (virtualView != null) {
            updateMode(virtualView);
        } else {
            updateModesAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.views.scroll.VirtualViewContainerState
    public IntervalTree getVirtualViews() {
        return this.virtualViews;
    }
}
