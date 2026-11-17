package com.facebook.react.views.scroll;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class IntervalNode {
    private int height;
    private Interval interval;
    private IntervalNode left;
    private int max;
    private IntervalNode right;
    private VirtualView virtualView;

    public IntervalNode(Interval interval, VirtualView virtualView, int i6, int i7, IntervalNode intervalNode, IntervalNode intervalNode2) {
        m.f(interval, "interval");
        m.f(virtualView, "virtualView");
        this.interval = interval;
        this.virtualView = virtualView;
        this.max = i6;
        this.height = i7;
        this.left = intervalNode;
        this.right = intervalNode2;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Interval getInterval() {
        return this.interval;
    }

    public final IntervalNode getLeft() {
        return this.left;
    }

    public final int getMax() {
        return this.max;
    }

    public final IntervalNode getRight() {
        return this.right;
    }

    public final VirtualView getVirtualView() {
        return this.virtualView;
    }

    public final void setHeight(int i6) {
        this.height = i6;
    }

    public final void setInterval(Interval interval) {
        m.f(interval, "<set-?>");
        this.interval = interval;
    }

    public final void setLeft(IntervalNode intervalNode) {
        this.left = intervalNode;
    }

    public final void setMax(int i6) {
        this.max = i6;
    }

    public final void setRight(IntervalNode intervalNode) {
        this.right = intervalNode;
    }

    public final void setVirtualView(VirtualView virtualView) {
        m.f(virtualView, "<set-?>");
        this.virtualView = virtualView;
    }

    public /* synthetic */ IntervalNode(Interval interval, VirtualView virtualView, int i6, int i7, IntervalNode intervalNode, IntervalNode intervalNode2, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(interval, virtualView, (i8 & 4) != 0 ? interval.getEnd() : i6, (i8 & 8) != 0 ? 1 : i7, (i8 & 16) != 0 ? null : intervalNode, (i8 & 32) != 0 ? null : intervalNode2);
    }
}
