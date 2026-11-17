package com.facebook.react.uimanager.drawable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BoxShadowBorderRadiusKt {
    public static final float adjustRadiusForSpread(float f6, float f7) {
        float fPow;
        if (f6 < Math.abs(f7)) {
            fPow = 1 + ((float) Math.pow((f6 / Math.abs(f7)) - r0, 3));
        } else {
            fPow = 1.0f;
        }
        return j5.d.b(f6 + (f7 * fPow), 0.0f);
    }
}
