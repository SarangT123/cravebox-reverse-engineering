package com.facebook.react.uimanager;

import android.annotation.TargetApi;
import android.graphics.BlendMode;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@TargetApi(31)
/* loaded from: classes.dex */
public final class FilterHelper {
    public static final FilterHelper INSTANCE = new FilterHelper();

    private FilterHelper() {
    }

    public static /* synthetic */ RenderEffect createBlurEffect$default(FilterHelper filterHelper, float f6, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createBlurEffect(f6, renderEffect);
    }

    private final ColorMatrix createBrightnessColorMatrix(float f6) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(f6, f6, f6, 1.0f);
        return colorMatrix;
    }

    public static /* synthetic */ RenderEffect createBrightnessEffect$default(FilterHelper filterHelper, float f6, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createBrightnessEffect(f6, renderEffect);
    }

    private final RenderEffect createColorMatrixEffect(ColorMatrix colorMatrix, RenderEffect renderEffect) {
        if (renderEffect == null) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
            kotlin.jvm.internal.m.c(renderEffectCreateColorFilterEffect);
            return renderEffectCreateColorFilterEffect;
        }
        RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix), renderEffect);
        kotlin.jvm.internal.m.c(renderEffectCreateColorFilterEffect2);
        return renderEffectCreateColorFilterEffect2;
    }

    static /* synthetic */ RenderEffect createColorMatrixEffect$default(FilterHelper filterHelper, ColorMatrix colorMatrix, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createColorMatrixEffect(colorMatrix, renderEffect);
    }

    private final ColorMatrix createContrastColorMatrix(float f6) {
        float f7 = 255 * ((-(f6 / 2.0f)) + 0.5f);
        return new ColorMatrix(new float[]{f6, 0.0f, 0.0f, 0.0f, f7, 0.0f, f6, 0.0f, 0.0f, f7, 0.0f, 0.0f, f6, 0.0f, f7, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static /* synthetic */ RenderEffect createContrastEffect$default(FilterHelper filterHelper, float f6, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createContrastEffect(f6, renderEffect);
    }

    public static /* synthetic */ RenderEffect createDropShadowEffect$default(FilterHelper filterHelper, float f6, float f7, float f8, int i6, RenderEffect renderEffect, int i7, Object obj) {
        if ((i7 & 16) != 0) {
            renderEffect = null;
        }
        return filterHelper.createDropShadowEffect(f6, f7, f8, i6, renderEffect);
    }

    private final ColorMatrix createGrayscaleColorMatrix(float f6) {
        float f7 = 1 - f6;
        float f8 = 0.7152f - (f7 * 0.7152f);
        float f9 = 0.0722f - (f7 * 0.0722f);
        float f10 = 0.2126f - (f7 * 0.2126f);
        return new ColorMatrix(new float[]{(0.7874f * f7) + 0.2126f, f8, f9, 0.0f, 0.0f, f10, (0.2848f * f7) + 0.7152f, f9, 0.0f, 0.0f, f10, f8, (f7 * 0.9278f) + 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static /* synthetic */ RenderEffect createGrayscaleEffect$default(FilterHelper filterHelper, float f6, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createGrayscaleEffect(f6, renderEffect);
    }

    private final ColorMatrix createHueRotateColorMatrix(float f6) {
        double radians = Math.toRadians(f6);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f7 = 0.715f - (fCos * 0.715f);
        float f8 = fSin * 0.715f;
        float f9 = 0.072f - (fCos * 0.072f);
        float f10 = 0.213f - (fCos * 0.213f);
        return new ColorMatrix(new float[]{((fCos * 0.787f) + 0.213f) - (fSin * 0.213f), f7 - f8, (fSin * 0.928f) + f9, 0.0f, 0.0f, (0.143f * fSin) + f10, (0.285f * fCos) + 0.715f + (0.14f * fSin), f9 - (0.283f * fSin), 0.0f, 0.0f, f10 - (0.787f * fSin), f7 + f8, (fCos * 0.928f) + 0.072f + (fSin * 0.072f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static /* synthetic */ RenderEffect createHueRotateEffect$default(FilterHelper filterHelper, float f6, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createHueRotateEffect(f6, renderEffect);
    }

    private final ColorMatrix createInvertColorMatrix(float f6) {
        float f7 = 1 - (2 * f6);
        float f8 = f6 * 255;
        return new ColorMatrix(new float[]{f7, 0.0f, 0.0f, 0.0f, f8, 0.0f, f7, 0.0f, 0.0f, f8, 0.0f, 0.0f, f7, 0.0f, f8, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static /* synthetic */ RenderEffect createInvertEffect$default(FilterHelper filterHelper, float f6, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createInvertEffect(f6, renderEffect);
    }

    public static /* synthetic */ RenderEffect createOpacityEffect$default(FilterHelper filterHelper, float f6, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createOpacityEffect(f6, renderEffect);
    }

    private final ColorMatrix createSaturateColorMatrix(float f6) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(f6);
        return colorMatrix;
    }

    public static /* synthetic */ RenderEffect createSaturateEffect$default(FilterHelper filterHelper, float f6, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createSaturateEffect(f6, renderEffect);
    }

    private final ColorMatrix createSepiaColorMatrix(float f6) {
        float f7 = 1 - f6;
        return new ColorMatrix(new float[]{(0.607f * f7) + 0.393f, 0.769f - (f7 * 0.769f), 0.189f - (f7 * 0.189f), 0.0f, 0.0f, 0.349f - (f7 * 0.349f), (0.314f * f7) + 0.686f, 0.168f - (f7 * 0.168f), 0.0f, 0.0f, 0.272f - (f7 * 0.272f), 0.534f - (f7 * 0.534f), (f7 * 0.869f) + 0.131f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static /* synthetic */ RenderEffect createSepiaEffect$default(FilterHelper filterHelper, float f6, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createSepiaEffect(f6, renderEffect);
    }

    public static final boolean isOnlyColorMatrixFilters(ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() == 0) {
            return false;
        }
        int size = readableArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            ReadableMap map = readableArray.getMap(i6);
            kotlin.jvm.internal.m.c(map);
            String key = map.getEntryIterator().next().getKey();
            if (kotlin.jvm.internal.m.b(key, "blur") || kotlin.jvm.internal.m.b(key, "dropShadow")) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ RenderEffect parseAndCreateDropShadowEffect$default(FilterHelper filterHelper, ReadableMap readableMap, RenderEffect renderEffect, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.parseAndCreateDropShadowEffect(readableMap, renderEffect);
    }

    public static final ColorMatrixColorFilter parseColorMatrixFilters(ReadableArray readableArray) {
        ColorMatrix colorMatrixCreateSaturateColorMatrix;
        if (readableArray == null) {
            return null;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        int size = readableArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            ReadableMap map = readableArray.getMap(i6);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Map.Entry<String, Object> next = map.getEntryIterator().next();
            String key = next.getKey();
            Object value = next.getValue();
            kotlin.jvm.internal.m.d(value, "null cannot be cast to non-null type kotlin.Double");
            float fDoubleValue = (float) ((Double) value).doubleValue();
            switch (key.hashCode()) {
                case -2114203985:
                    if (!key.equals("saturate")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixCreateSaturateColorMatrix = INSTANCE.createSaturateColorMatrix(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixCreateSaturateColorMatrix);
                case -1267206133:
                    if (!key.equals(ViewProps.OPACITY)) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixCreateSaturateColorMatrix = INSTANCE.createOpacityColorMatrix(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixCreateSaturateColorMatrix);
                case -1183703082:
                    if (!key.equals("invert")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixCreateSaturateColorMatrix = INSTANCE.createInvertColorMatrix(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixCreateSaturateColorMatrix);
                case -905411385:
                    if (!key.equals("grayscale")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixCreateSaturateColorMatrix = INSTANCE.createGrayscaleColorMatrix(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixCreateSaturateColorMatrix);
                case -566947070:
                    if (!key.equals("contrast")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixCreateSaturateColorMatrix = INSTANCE.createContrastColorMatrix(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixCreateSaturateColorMatrix);
                case 109324790:
                    if (!key.equals("sepia")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixCreateSaturateColorMatrix = INSTANCE.createSepiaColorMatrix(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixCreateSaturateColorMatrix);
                case 648162385:
                    if (!key.equals("brightness")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixCreateSaturateColorMatrix = INSTANCE.createBrightnessColorMatrix(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixCreateSaturateColorMatrix);
                case 650888307:
                    if (!key.equals("hueRotate")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixCreateSaturateColorMatrix = INSTANCE.createHueRotateColorMatrix(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixCreateSaturateColorMatrix);
                default:
                    throw new IllegalArgumentException("Invalid color matrix filter: " + key);
            }
        }
        return new ColorMatrixColorFilter(colorMatrix);
    }

    public static final RenderEffect parseFilters(ReadableArray readableArray) {
        RenderEffect renderEffectCreateSaturateEffect = null;
        if (readableArray == null) {
            return null;
        }
        int size = readableArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            ReadableMap map = readableArray.getMap(i6);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Map.Entry<String, Object> next = map.getEntryIterator().next();
            String key = next.getKey();
            switch (key.hashCode()) {
                case -2114203985:
                    if (!key.equals("saturate")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    FilterHelper filterHelper = INSTANCE;
                    Object value = next.getValue();
                    kotlin.jvm.internal.m.d(value, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper.createSaturateEffect((float) ((Double) value).doubleValue(), renderEffectCreateSaturateEffect);
                case -1267206133:
                    if (!key.equals(ViewProps.OPACITY)) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    FilterHelper filterHelper2 = INSTANCE;
                    Object value2 = next.getValue();
                    kotlin.jvm.internal.m.d(value2, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper2.createOpacityEffect((float) ((Double) value2).doubleValue(), renderEffectCreateSaturateEffect);
                case -1183703082:
                    if (!key.equals("invert")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    FilterHelper filterHelper3 = INSTANCE;
                    Object value3 = next.getValue();
                    kotlin.jvm.internal.m.d(value3, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper3.createInvertEffect((float) ((Double) value3).doubleValue(), renderEffectCreateSaturateEffect);
                case -905411385:
                    if (!key.equals("grayscale")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    FilterHelper filterHelper4 = INSTANCE;
                    Object value4 = next.getValue();
                    kotlin.jvm.internal.m.d(value4, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper4.createGrayscaleEffect((float) ((Double) value4).doubleValue(), renderEffectCreateSaturateEffect);
                case -566947070:
                    if (!key.equals("contrast")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    FilterHelper filterHelper5 = INSTANCE;
                    Object value5 = next.getValue();
                    kotlin.jvm.internal.m.d(value5, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper5.createContrastEffect((float) ((Double) value5).doubleValue(), renderEffectCreateSaturateEffect);
                case 3027047:
                    if (!key.equals("blur")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    FilterHelper filterHelper6 = INSTANCE;
                    Object value6 = next.getValue();
                    kotlin.jvm.internal.m.d(value6, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper6.createBlurEffect((float) ((Double) value6).doubleValue(), renderEffectCreateSaturateEffect);
                case 109324790:
                    if (!key.equals("sepia")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    FilterHelper filterHelper7 = INSTANCE;
                    Object value7 = next.getValue();
                    kotlin.jvm.internal.m.d(value7, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper7.createSepiaEffect((float) ((Double) value7).doubleValue(), renderEffectCreateSaturateEffect);
                case 648162385:
                    if (!key.equals("brightness")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    FilterHelper filterHelper8 = INSTANCE;
                    Object value8 = next.getValue();
                    kotlin.jvm.internal.m.d(value8, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper8.createBrightnessEffect((float) ((Double) value8).doubleValue(), renderEffectCreateSaturateEffect);
                case 650888307:
                    if (!key.equals("hueRotate")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    FilterHelper filterHelper9 = INSTANCE;
                    Object value9 = next.getValue();
                    kotlin.jvm.internal.m.d(value9, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper9.createHueRotateEffect((float) ((Double) value9).doubleValue(), renderEffectCreateSaturateEffect);
                case 906978543:
                    if (!key.equals("dropShadow")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    FilterHelper filterHelper10 = INSTANCE;
                    Object value10 = next.getValue();
                    kotlin.jvm.internal.m.d(value10, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
                    renderEffectCreateSaturateEffect = filterHelper10.parseAndCreateDropShadowEffect((ReadableMap) value10, renderEffectCreateSaturateEffect);
                default:
                    throw new IllegalArgumentException("Invalid filter name: " + key);
            }
        }
        return renderEffectCreateSaturateEffect;
    }

    public final RenderEffect createBlurEffect(float f6, RenderEffect renderEffect) {
        if (f6 <= 0.5d) {
            return null;
        }
        float fSigmaToRadius$ReactAndroid_release = sigmaToRadius$ReactAndroid_release(f6);
        return renderEffect == null ? RenderEffect.createBlurEffect(fSigmaToRadius$ReactAndroid_release, fSigmaToRadius$ReactAndroid_release, Shader.TileMode.DECAL) : RenderEffect.createBlurEffect(fSigmaToRadius$ReactAndroid_release, fSigmaToRadius$ReactAndroid_release, renderEffect, Shader.TileMode.DECAL);
    }

    public final RenderEffect createBrightnessEffect(float f6, RenderEffect renderEffect) {
        return createColorMatrixEffect(createBrightnessColorMatrix(f6), renderEffect);
    }

    public final RenderEffect createContrastEffect(float f6, RenderEffect renderEffect) {
        return createColorMatrixEffect(createContrastColorMatrix(f6), renderEffect);
    }

    public final RenderEffect createDropShadowEffect(float f6, float f7, float f8, int i6, RenderEffect renderEffect) {
        RenderEffect renderEffectCreateOffsetEffect;
        RenderEffect renderEffectCreateOffsetEffect2;
        if (renderEffect == null) {
            renderEffectCreateOffsetEffect2 = RenderEffect.createOffsetEffect(0.0f, 0.0f);
            kotlin.jvm.internal.m.e(renderEffectCreateOffsetEffect2, "createOffsetEffect(...)");
            renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(f6, f7);
            kotlin.jvm.internal.m.e(renderEffectCreateOffsetEffect, "createOffsetEffect(...)");
        } else {
            RenderEffect renderEffectCreateOffsetEffect3 = RenderEffect.createOffsetEffect(0.0f, 0.0f, renderEffect);
            kotlin.jvm.internal.m.e(renderEffectCreateOffsetEffect3, "createOffsetEffect(...)");
            renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(f6, f7, renderEffect);
            kotlin.jvm.internal.m.e(renderEffectCreateOffsetEffect, "createOffsetEffect(...)");
            renderEffectCreateOffsetEffect2 = renderEffectCreateOffsetEffect3;
        }
        x.a();
        RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(w.a(i6, BlendMode.SRC_IN), renderEffectCreateOffsetEffect);
        kotlin.jvm.internal.m.e(renderEffectCreateColorFilterEffect, "createColorFilterEffect(...)");
        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(f8, f8, renderEffectCreateColorFilterEffect, Shader.TileMode.DECAL);
        kotlin.jvm.internal.m.e(renderEffectCreateBlurEffect, "createBlurEffect(...)");
        RenderEffect renderEffectCreateBlendModeEffect = RenderEffect.createBlendModeEffect(renderEffectCreateBlurEffect, renderEffectCreateOffsetEffect2, BlendMode.SRC_OVER);
        kotlin.jvm.internal.m.e(renderEffectCreateBlendModeEffect, "createBlendModeEffect(...)");
        return renderEffectCreateBlendModeEffect;
    }

    public final RenderEffect createGrayscaleEffect(float f6, RenderEffect renderEffect) {
        return createColorMatrixEffect(createGrayscaleColorMatrix(f6), renderEffect);
    }

    public final RenderEffect createHueRotateEffect(float f6, RenderEffect renderEffect) {
        return createColorMatrixEffect(createHueRotateColorMatrix(f6), renderEffect);
    }

    public final RenderEffect createInvertEffect(float f6, RenderEffect renderEffect) {
        return createColorMatrixEffect(createInvertColorMatrix(f6), renderEffect);
    }

    public final ColorMatrix createOpacityColorMatrix(float f6) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(1.0f, 1.0f, 1.0f, f6);
        return colorMatrix;
    }

    public final RenderEffect createOpacityEffect(float f6, RenderEffect renderEffect) {
        return createColorMatrixEffect(createOpacityColorMatrix(f6), renderEffect);
    }

    public final RenderEffect createSaturateEffect(float f6, RenderEffect renderEffect) {
        return createColorMatrixEffect(createSaturateColorMatrix(f6), renderEffect);
    }

    public final RenderEffect createSepiaEffect(float f6, RenderEffect renderEffect) {
        return createColorMatrixEffect(createSepiaColorMatrix(f6), renderEffect);
    }

    public final RenderEffect parseAndCreateDropShadowEffect(ReadableMap filterValues, RenderEffect renderEffect) {
        kotlin.jvm.internal.m.f(filterValues, "filterValues");
        PixelUtil pixelUtil = PixelUtil.INSTANCE;
        return createDropShadowEffect(pixelUtil.dpToPx(filterValues.getDouble("offsetX")), pixelUtil.dpToPx(filterValues.getDouble("offsetY")), filterValues.hasKey("standardDeviation") ? sigmaToRadius$ReactAndroid_release((float) filterValues.getDouble("standardDeviation")) : 0.0f, filterValues.hasKey(ViewProps.COLOR) ? filterValues.getInt(ViewProps.COLOR) : -16777216, renderEffect);
    }

    public final float sigmaToRadius$ReactAndroid_release(float f6) {
        float pixelFromDIP = PixelUtil.toPixelFromDIP(f6);
        if (pixelFromDIP > 0.5f) {
            return (pixelFromDIP - 0.5f) / 0.57735f;
        }
        return 0.0f;
    }
}
