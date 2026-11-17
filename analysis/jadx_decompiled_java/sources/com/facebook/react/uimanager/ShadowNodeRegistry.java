package com.facebook.react.uimanager;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p1.AbstractC1798a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ShadowNodeRegistry {
    private static final Companion Companion = new Companion(null);
    private final SparseArray<ReactShadowNode<?>> tagsToCSSNodes = new SparseArray<>();
    private final SparseBooleanArray rootTags = new SparseBooleanArray();
    private final SingleThreadAsserter threadAsserter = new SingleThreadAsserter();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public final class SingleThreadAsserter {
        private Thread thread;

        public SingleThreadAsserter() {
        }

        public final void assertNow() {
            Thread threadCurrentThread = Thread.currentThread();
            if (this.thread == null) {
                this.thread = threadCurrentThread;
            }
            AbstractC1798a.a(kotlin.jvm.internal.m.b(this.thread, threadCurrentThread));
        }
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("ShadowNodeRegistry", LegacyArchitectureLogLevel.ERROR);
    }

    public final void addNode(ReactShadowNode<?> node) {
        kotlin.jvm.internal.m.f(node, "node");
        this.threadAsserter.assertNow();
        this.tagsToCSSNodes.put(node.getReactTag(), node);
    }

    public final void addRootNode(ReactShadowNode<?> node) {
        kotlin.jvm.internal.m.f(node, "node");
        this.threadAsserter.assertNow();
        int reactTag = node.getReactTag();
        this.tagsToCSSNodes.put(reactTag, node);
        this.rootTags.put(reactTag, true);
    }

    public final ReactShadowNode<?> getNode(int i6) {
        this.threadAsserter.assertNow();
        return this.tagsToCSSNodes.get(i6);
    }

    public final int getRootNodeCount() {
        this.threadAsserter.assertNow();
        return this.rootTags.size();
    }

    public final int getRootTag(int i6) {
        this.threadAsserter.assertNow();
        return this.rootTags.keyAt(i6);
    }

    public final boolean isRootNode(int i6) {
        this.threadAsserter.assertNow();
        return this.rootTags.get(i6);
    }

    public final void removeNode(int i6) {
        this.threadAsserter.assertNow();
        if (!this.rootTags.get(i6)) {
            this.tagsToCSSNodes.remove(i6);
            return;
        }
        throw new IllegalViewOperationException("Trying to remove root node " + i6 + " without using removeRootNode!");
    }

    public final void removeRootNode(int i6) {
        this.threadAsserter.assertNow();
        if (i6 == -1) {
            return;
        }
        if (this.rootTags.get(i6)) {
            this.tagsToCSSNodes.remove(i6);
            this.rootTags.delete(i6);
        } else {
            throw new IllegalViewOperationException("View with tag " + i6 + " is not registered as a root view");
        }
    }
}
