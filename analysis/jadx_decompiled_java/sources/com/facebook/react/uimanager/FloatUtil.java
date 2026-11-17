package com.facebook.react.uimanager;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class FloatUtil {
    private static final float EPSILON = 1.0E-5f;
    public static final FloatUtil INSTANCE = new FloatUtil();

    private FloatUtil() {
    }

    public static final boolean floatsEqual(float f6, float f7) {
        return (Float.isNaN(f6) || Float.isNaN(f7)) ? Float.isNaN(f6) && Float.isNaN(f7) : Math.abs(f7 - f6) < EPSILON;
    }

    public static final boolean floatsEqual(Float f6, Float f7) {
        if (f6 == null) {
            return f7 == null;
        }
        if (f7 == null) {
            return false;
        }
        return floatsEqual(f6.floatValue(), f7.floatValue());
    }
}
