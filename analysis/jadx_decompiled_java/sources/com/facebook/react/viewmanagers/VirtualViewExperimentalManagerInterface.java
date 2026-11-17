package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface VirtualViewExperimentalManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setInitialHidden(T t6, boolean z6);

    void setRemoveClippedSubviews(T t6, boolean z6);

    void setRenderState(T t6, int i6);
}
