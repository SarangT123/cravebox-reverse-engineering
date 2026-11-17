package com.facebook.react.uimanager;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.C0569l0;
import androidx.core.view.X;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DisplayMetricsHolder {
    private static final String INITIALIZATION_MISSING_MESSAGE = "DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics";
    public static final DisplayMetricsHolder INSTANCE = new DisplayMetricsHolder();
    private static DisplayMetrics screenDisplayMetrics;
    private static DisplayMetrics windowDisplayMetrics;

    private DisplayMetricsHolder() {
    }

    public static final WritableMap getDisplayMetricsWritableMap(double d6) {
        if (windowDisplayMetrics == null) {
            throw new IllegalStateException(INITIALIZATION_MISSING_MESSAGE);
        }
        if (screenDisplayMetrics == null) {
            throw new IllegalStateException(INITIALIZATION_MISSING_MESSAGE);
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        DisplayMetricsHolder displayMetricsHolder = INSTANCE;
        DisplayMetrics displayMetrics = windowDisplayMetrics;
        kotlin.jvm.internal.m.d(displayMetrics, "null cannot be cast to non-null type android.util.DisplayMetrics");
        writableNativeMap.putMap("windowPhysicalPixels", displayMetricsHolder.getPhysicalPixelsWritableMap(displayMetrics, d6));
        DisplayMetrics displayMetrics2 = screenDisplayMetrics;
        kotlin.jvm.internal.m.d(displayMetrics2, "null cannot be cast to non-null type android.util.DisplayMetrics");
        writableNativeMap.putMap("screenPhysicalPixels", displayMetricsHolder.getPhysicalPixelsWritableMap(displayMetrics2, d6));
        return writableNativeMap;
    }

    public static final long getEncodedScreenSizeWithoutVerticalInsets(Activity activity) {
        Window window;
        View decorView;
        C0569l0 c0569l0Y;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || (c0569l0Y = X.y(decorView)) == null) {
            return 0L;
        }
        androidx.core.graphics.b bVarF = c0569l0Y.f(C0569l0.m.d() | C0569l0.m.c() | C0569l0.m.a());
        kotlin.jvm.internal.m.e(bVarF, "getInsets(...)");
        int i6 = bVarF.f8000b + bVarF.f8002d;
        DisplayMetricsHolder displayMetricsHolder = INSTANCE;
        PixelUtil pixelUtil = PixelUtil.INSTANCE;
        if (screenDisplayMetrics == null) {
            throw new IllegalStateException("Required value was null.");
        }
        float fPxToDp = pixelUtil.pxToDp(r2.widthPixels);
        if (screenDisplayMetrics != null) {
            return displayMetricsHolder.encodeFloatsToLong$ReactAndroid_release(fPxToDp, pixelUtil.pxToDp(r4.heightPixels - i6));
        }
        throw new IllegalStateException("Required value was null.");
    }

    private final WritableMap getPhysicalPixelsWritableMap(DisplayMetrics displayMetrics, double d6) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("width", displayMetrics.widthPixels);
        writableNativeMap.putInt("height", displayMetrics.heightPixels);
        writableNativeMap.putDouble("scale", displayMetrics.density);
        writableNativeMap.putDouble("fontScale", d6);
        writableNativeMap.putDouble("densityDpi", displayMetrics.densityDpi);
        return writableNativeMap;
    }

    public static final DisplayMetrics getScreenDisplayMetrics() {
        DisplayMetrics displayMetrics = screenDisplayMetrics;
        if (displayMetrics == null) {
            throw new IllegalStateException(INITIALIZATION_MISSING_MESSAGE);
        }
        kotlin.jvm.internal.m.d(displayMetrics, "null cannot be cast to non-null type android.util.DisplayMetrics");
        return displayMetrics;
    }

    public static final DisplayMetrics getWindowDisplayMetrics() {
        DisplayMetrics displayMetrics = windowDisplayMetrics;
        if (displayMetrics == null) {
            throw new IllegalStateException(INITIALIZATION_MISSING_MESSAGE);
        }
        kotlin.jvm.internal.m.d(displayMetrics, "null cannot be cast to non-null type android.util.DisplayMetrics");
        return displayMetrics;
    }

    public static final void initDisplayMetrics(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        windowDisplayMetrics = displayMetrics;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(displayMetrics);
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics2);
        displayMetrics2.scaledDensity = displayMetrics.scaledDensity;
        screenDisplayMetrics = displayMetrics2;
    }

    public static final void initDisplayMetricsIfNotInitialized(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        if (screenDisplayMetrics != null) {
            return;
        }
        initDisplayMetrics(context);
    }

    public static final void setScreenDisplayMetrics(DisplayMetrics displayMetrics) {
        screenDisplayMetrics = displayMetrics;
    }

    public static final void setWindowDisplayMetrics(DisplayMetrics displayMetrics) {
        windowDisplayMetrics = displayMetrics;
    }

    public final long encodeFloatsToLong$ReactAndroid_release(float f6, float f7) {
        return Float.floatToRawIntBits(f7) | (Float.floatToRawIntBits(f6) << 32);
    }

    public final int getStatusBarHeightPx$ReactAndroid_release(Activity activity) {
        Window window;
        View decorView;
        C0569l0 c0569l0Y;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || (c0569l0Y = X.y(decorView)) == null) {
            return 0;
        }
        return c0569l0Y.f(C0569l0.m.d() | C0569l0.m.c() | C0569l0.m.a()).f8000b;
    }

    private static /* synthetic */ void getScreenDisplayMetrics$annotations() {
    }

    private static /* synthetic */ void getWindowDisplayMetrics$annotations() {
    }
}
