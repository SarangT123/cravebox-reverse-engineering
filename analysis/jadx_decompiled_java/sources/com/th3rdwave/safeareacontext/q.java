package com.th3rdwave.safeareacontext;

import T4.E;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class q {
    public static final Map a(a insets) {
        kotlin.jvm.internal.m.f(insets, "insets");
        return E.j(S4.o.a(ViewProps.TOP, Float.valueOf(PixelUtil.toDIPFromPixel(insets.d()))), S4.o.a(ViewProps.RIGHT, Float.valueOf(PixelUtil.toDIPFromPixel(insets.c()))), S4.o.a(ViewProps.BOTTOM, Float.valueOf(PixelUtil.toDIPFromPixel(insets.a()))), S4.o.a(ViewProps.LEFT, Float.valueOf(PixelUtil.toDIPFromPixel(insets.b()))));
    }

    public static final WritableMap b(a insets) {
        kotlin.jvm.internal.m.f(insets, "insets");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble(ViewProps.TOP, PixelUtil.toDIPFromPixel(insets.d()));
        writableMapCreateMap.putDouble(ViewProps.RIGHT, PixelUtil.toDIPFromPixel(insets.c()));
        writableMapCreateMap.putDouble(ViewProps.BOTTOM, PixelUtil.toDIPFromPixel(insets.a()));
        writableMapCreateMap.putDouble(ViewProps.LEFT, PixelUtil.toDIPFromPixel(insets.b()));
        return writableMapCreateMap;
    }

    public static final Map c(c rect) {
        kotlin.jvm.internal.m.f(rect, "rect");
        return E.j(S4.o.a("x", Float.valueOf(PixelUtil.toDIPFromPixel(rect.c()))), S4.o.a("y", Float.valueOf(PixelUtil.toDIPFromPixel(rect.d()))), S4.o.a("width", Float.valueOf(PixelUtil.toDIPFromPixel(rect.b()))), S4.o.a("height", Float.valueOf(PixelUtil.toDIPFromPixel(rect.a()))));
    }

    public static final WritableMap d(c rect) {
        kotlin.jvm.internal.m.f(rect, "rect");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", PixelUtil.toDIPFromPixel(rect.c()));
        writableMapCreateMap.putDouble("y", PixelUtil.toDIPFromPixel(rect.d()));
        writableMapCreateMap.putDouble("width", PixelUtil.toDIPFromPixel(rect.b()));
        writableMapCreateMap.putDouble("height", PixelUtil.toDIPFromPixel(rect.a()));
        return writableMapCreateMap;
    }
}
