package com.facebook.react.uimanager.style;

import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ColorStopUtils {
    public static final ColorStopUtils INSTANCE = new ColorStopUtils();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LengthPercentageType.values().length];
            try {
                iArr[LengthPercentageType.POINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LengthPercentageType.PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ColorStopUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007e A[PHI: r6
      0x007e: PHI (r6v2 int) = (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v5 int) binds: [B:5:0x0013, B:8:0x0018, B:11:0x003d, B:12:0x003f, B:13:0x0041, B:24:0x0099, B:21:0x0089, B:17:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.facebook.react.uimanager.style.ProcessedColorStop> processColorTransitionHints(com.facebook.react.uimanager.style.ProcessedColorStop[] r23) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.style.ColorStopUtils.processColorTransitionHints(com.facebook.react.uimanager.style.ProcessedColorStop[]):java.util.List");
    }

    private final Float resolveColorStopPosition(LengthPercentage lengthPercentage, float f6) {
        if (lengthPercentage == null) {
            return null;
        }
        int i6 = WhenMappings.$EnumSwitchMapping$0[lengthPercentage.getType().ordinal()];
        if (i6 == 1) {
            return Float.valueOf(PixelUtil.toPixelFromDIP(lengthPercentage.resolve(0.0f)) / f6);
        }
        if (i6 == 2) {
            return Float.valueOf(lengthPercentage.resolve(1.0f));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final List<ProcessedColorStop> getFixedColorStops(List<ColorStop> colorStops, float f6) {
        m.f(colorStops, "colorStops");
        int size = colorStops.size();
        ProcessedColorStop[] processedColorStopArr = new ProcessedColorStop[size];
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            processedColorStopArr[i7] = new ProcessedColorStop(null, null, 3, null);
        }
        Float fResolveColorStopPosition = resolveColorStopPosition(colorStops.get(0).getPosition(), f6);
        float fFloatValue = fResolveColorStopPosition != null ? fResolveColorStopPosition.floatValue() : 0.0f;
        int size2 = colorStops.size();
        int i8 = 0;
        boolean z6 = false;
        while (i8 < size2) {
            ColorStop colorStop = colorStops.get(i8);
            Float fResolveColorStopPosition2 = resolveColorStopPosition(colorStop.getPosition(), f6);
            if (fResolveColorStopPosition2 == null) {
                fResolveColorStopPosition2 = i8 == 0 ? Float.valueOf(0.0f) : i8 == colorStops.size() - 1 ? Float.valueOf(1.0f) : null;
            }
            if (fResolveColorStopPosition2 != null) {
                fFloatValue = Math.max(fResolveColorStopPosition2.floatValue(), fFloatValue);
                processedColorStopArr[i8] = new ProcessedColorStop(colorStop.getColor(), Float.valueOf(fFloatValue));
            } else {
                z6 = true;
            }
            i8++;
        }
        if (z6) {
            for (int i9 = 1; i9 < size; i9++) {
                Float position = processedColorStopArr[i9].getPosition();
                Float position2 = processedColorStopArr[i6].getPosition();
                int i10 = i9 - i6;
                int i11 = i10 - 1;
                if (position != null && position2 != null && i11 > 0) {
                    float fFloatValue2 = (position.floatValue() - position2.floatValue()) / i10;
                    if (1 <= i11) {
                        int i12 = 1;
                        while (true) {
                            int i13 = i6 + i12;
                            processedColorStopArr[i13] = new ProcessedColorStop(colorStops.get(i13).getColor(), Float.valueOf(position2.floatValue() + (i12 * fFloatValue2)));
                            if (i12 == i11) {
                                break;
                            }
                            i12++;
                        }
                    }
                    i6 = i9;
                }
            }
        }
        return processColorTransitionHints(processedColorStopArr);
    }
}
