package com.facebook.react.fabric.internal.interop;

import T4.AbstractC0390o;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.fabric.interop.UIBlock;
import com.facebook.react.fabric.interop.UIBlockViewResolver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class InteropUIBlockListener implements UIManagerListener {
    private final List<UIBlock> beforeUIBlocks = new ArrayList();
    private final List<UIBlock> afterUIBlocks = new ArrayList();

    public final synchronized void addUIBlock(UIBlock block) {
        m.f(block, "block");
        this.afterUIBlocks.add(block);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uiManager) {
        m.f(uiManager, "uiManager");
        didMountItems(uiManager);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uiManager) {
        m.f(uiManager, "uiManager");
        if (uiManager instanceof UIBlockViewResolver) {
            synchronized (this) {
                if (this.afterUIBlocks.isEmpty()) {
                    return;
                }
                List listF0 = AbstractC0390o.f0(this.afterUIBlocks);
                this.afterUIBlocks.clear();
                Iterator it = listF0.iterator();
                while (it.hasNext()) {
                    ((UIBlock) it.next()).execute((UIBlockViewResolver) uiManager);
                }
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uiManager) {
        m.f(uiManager, "uiManager");
    }

    public final List<UIBlock> getAfterUIBlocks$ReactAndroid_release() {
        return this.afterUIBlocks;
    }

    public final List<UIBlock> getBeforeUIBlocks$ReactAndroid_release() {
        return this.beforeUIBlocks;
    }

    public final synchronized void prependUIBlock(UIBlock block) {
        m.f(block, "block");
        this.beforeUIBlocks.add(block);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uiManager) {
        m.f(uiManager, "uiManager");
        willMountItems(uiManager);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uiManager) {
        m.f(uiManager, "uiManager");
        if (uiManager instanceof UIBlockViewResolver) {
            synchronized (this) {
                if (this.beforeUIBlocks.isEmpty()) {
                    return;
                }
                List listF0 = AbstractC0390o.f0(this.beforeUIBlocks);
                this.beforeUIBlocks.clear();
                Iterator it = listF0.iterator();
                while (it.hasNext()) {
                    ((UIBlock) it.next()).execute((UIBlockViewResolver) uiManager);
                }
            }
        }
    }

    public static /* synthetic */ void getAfterUIBlocks$ReactAndroid_release$annotations() {
    }

    public static /* synthetic */ void getBeforeUIBlocks$ReactAndroid_release$annotations() {
    }
}
