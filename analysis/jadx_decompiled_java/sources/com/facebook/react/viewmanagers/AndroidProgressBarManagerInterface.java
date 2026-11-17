package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface AndroidProgressBarManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setAnimating(T t6, boolean z6);

    void setColor(T t6, Integer num);

    void setIndeterminate(T t6, boolean z6);

    void setProgress(T t6, double d6);

    void setStyleAttr(T t6, String str);

    void setTestID(T t6, String str);

    void setTypeAttr(T t6, String str);
}
