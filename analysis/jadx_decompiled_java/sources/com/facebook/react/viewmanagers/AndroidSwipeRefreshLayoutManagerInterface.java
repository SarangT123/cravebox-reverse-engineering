package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface AndroidSwipeRefreshLayoutManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setColors(T t6, ReadableArray readableArray);

    void setEnabled(T t6, boolean z6);

    void setNativeRefreshing(T t6, boolean z6);

    void setProgressBackgroundColor(T t6, Integer num);

    void setProgressViewOffset(T t6, float f6);

    void setRefreshing(T t6, boolean z6);

    void setSize(T t6, String str);
}
