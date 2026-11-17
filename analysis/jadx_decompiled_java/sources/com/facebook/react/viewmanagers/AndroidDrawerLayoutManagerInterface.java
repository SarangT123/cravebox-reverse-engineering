package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface AndroidDrawerLayoutManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void closeDrawer(T t6);

    void openDrawer(T t6);

    void setDrawerBackgroundColor(T t6, Integer num);

    void setDrawerLockMode(T t6, String str);

    void setDrawerPosition(T t6, String str);

    void setDrawerWidth(T t6, Float f6);

    void setKeyboardDismissMode(T t6, String str);

    void setStatusBarBackgroundColor(T t6, Integer num);
}
