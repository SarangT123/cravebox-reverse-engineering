package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface AndroidSwitchManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setDisabled(T t6, boolean z6);

    void setEnabled(T t6, boolean z6);

    void setNativeValue(T t6, boolean z6);

    void setOn(T t6, boolean z6);

    void setThumbColor(T t6, Integer num);

    void setThumbTintColor(T t6, Integer num);

    void setTrackColorForFalse(T t6, Integer num);

    void setTrackColorForTrue(T t6, Integer num);

    void setTrackTintColor(T t6, Integer num);

    void setValue(T t6, boolean z6);
}
