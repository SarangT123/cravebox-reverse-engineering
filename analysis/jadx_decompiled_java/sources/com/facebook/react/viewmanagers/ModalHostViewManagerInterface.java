package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface ModalHostViewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setAllowSwipeDismissal(T t6, boolean z6);

    void setAnimated(T t6, boolean z6);

    void setAnimationType(T t6, String str);

    void setHardwareAccelerated(T t6, boolean z6);

    void setIdentifier(T t6, int i6);

    void setNavigationBarTranslucent(T t6, boolean z6);

    void setPresentationStyle(T t6, String str);

    void setStatusBarTranslucent(T t6, boolean z6);

    void setSupportedOrientations(T t6, ReadableArray readableArray);

    void setTransparent(T t6, boolean z6);

    void setVisible(T t6, boolean z6);
}
