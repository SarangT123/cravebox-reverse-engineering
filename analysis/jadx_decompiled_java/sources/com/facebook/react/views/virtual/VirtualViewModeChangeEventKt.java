package com.facebook.react.views.virtual;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class VirtualViewModeChangeEventKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ReadableMap toReadableMap(Rect rect) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        PixelUtil pixelUtil = PixelUtil.INSTANCE;
        writableMapCreateMap.putDouble("x", pixelUtil.pxToDp(rect.left));
        writableMapCreateMap.putDouble("y", pixelUtil.pxToDp(rect.top));
        writableMapCreateMap.putDouble("width", pixelUtil.pxToDp(rect.width()));
        writableMapCreateMap.putDouble("height", pixelUtil.pxToDp(rect.height()));
        return writableMapCreateMap;
    }
}
