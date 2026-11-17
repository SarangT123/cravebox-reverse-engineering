package com.facebook.react.views.scroll;

import android.graphics.Rect;
import com.facebook.react.views.virtual.VirtualViewMode;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface VirtualView {
    Rect getContainerRelativeRect();

    String getVirtualViewID();

    void onModeChange(VirtualViewMode virtualViewMode, Rect rect);
}
