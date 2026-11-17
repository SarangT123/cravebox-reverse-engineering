package com.facebook.react.animated;

import T4.AbstractC0390o;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class AnimatedNode {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_ANIMATED_NODE_CHILD_COUNT = 1;
    public static final int INITIAL_BFS_COLOR = 0;
    public int BFSColor;
    public int activeIncomingNodes;
    public List<AnimatedNode> children;
    public int tag = -1;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void addChild$ReactAndroid_release(AnimatedNode child) {
        m.f(child, "child");
        List arrayList = this.children;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.children = arrayList;
        }
        arrayList.add(child);
        child.onAttachedToNode$ReactAndroid_release(this);
    }

    public void onAttachedToNode$ReactAndroid_release(AnimatedNode parent) {
        m.f(parent, "parent");
    }

    public void onDetachedFromNode$ReactAndroid_release(AnimatedNode parent) {
        m.f(parent, "parent");
    }

    public abstract String prettyPrint$ReactAndroid_release();

    public final String prettyPrintWithChildren$ReactAndroid_release() {
        String str;
        List<AnimatedNode> list = this.children;
        String strT = list != null ? AbstractC0390o.T(list, " ", null, null, 0, null, null, 62, null) : null;
        String strPrettyPrint$ReactAndroid_release = prettyPrint$ReactAndroid_release();
        if (strT == null || AbstractC1715h.Z(strT)) {
            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        } else {
            str = " children: " + strT;
        }
        return strPrettyPrint$ReactAndroid_release + str;
    }

    public final void removeChild$ReactAndroid_release(AnimatedNode child) {
        m.f(child, "child");
        List<AnimatedNode> list = this.children;
        if (list == null) {
            return;
        }
        child.onDetachedFromNode$ReactAndroid_release(this);
        list.remove(child);
    }

    public void update$ReactAndroid_release() {
    }
}
