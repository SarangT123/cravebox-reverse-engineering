package com.facebook.react.uimanager;

import android.util.DisplayMetrics;
import android.util.TypedValue;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class PixelUtil {
    public static final PixelUtil INSTANCE = new PixelUtil();

    private PixelUtil() {
    }

    public static final float getDisplayMetricDensity() {
        return DisplayMetricsHolder.getScreenDisplayMetrics().density;
    }

    public static final float toDIPFromPixel(float f6) {
        if (Float.isNaN(f6)) {
            return Float.NaN;
        }
        return f6 / DisplayMetricsHolder.getScreenDisplayMetrics().density;
    }

    public static final float toPixelFromDIP(float f6) {
        if (Float.isNaN(f6)) {
            return Float.NaN;
        }
        return TypedValue.applyDimension(1, f6, DisplayMetricsHolder.getScreenDisplayMetrics());
    }

    public static final float toPixelFromSP(float f6) {
        return toPixelFromSP$default(f6, 0.0f, 2, null);
    }

    public static /* synthetic */ float toPixelFromSP$default(float f6, float f7, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            f7 = Float.NaN;
        }
        return toPixelFromSP(f6, f7);
    }

    public final float dpToPx(int i6) {
        return toPixelFromDIP(i6);
    }

    public final float pxToDp(int i6) {
        return toDIPFromPixel(i6);
    }

    public static final float toPixelFromSP(float f6, float f7) {
        if (Float.isNaN(f6)) {
            return Float.NaN;
        }
        DisplayMetrics screenDisplayMetrics = DisplayMetricsHolder.getScreenDisplayMetrics();
        float fApplyDimension = TypedValue.applyDimension(2, f6, screenDisplayMetrics);
        return f7 >= 1.0f ? Math.min(fApplyDimension, f6 * screenDisplayMetrics.density * f7) : fApplyDimension;
    }

    public final float dpToPx(long j6) {
        return toPixelFromDIP(j6);
    }

    public final float pxToDp(long j6) {
        return toDIPFromPixel(j6);
    }

    public final float dpToPx(float f6) {
        return toPixelFromDIP(f6);
    }

    public final float pxToDp(float f6) {
        return toDIPFromPixel(f6);
    }

    public static final float toPixelFromDIP(double d6) {
        return toPixelFromDIP((float) d6);
    }

    public final float dpToPx(double d6) {
        return toPixelFromDIP((float) d6);
    }

    public final float pxToDp(double d6) {
        return toDIPFromPixel((float) d6);
    }

    public static final float toPixelFromSP(double d6) {
        return toPixelFromSP$default((float) d6, 0.0f, 2, null);
    }
}
