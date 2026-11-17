package com.facebook.react.views.view;

import i5.AbstractC1589a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ColorUtil {
    public static final ColorUtil INSTANCE = new ColorUtil();

    private ColorUtil() {
    }

    private final int clamp255(double d6) {
        return Math.max(0, Math.min(255, AbstractC1589a.b(d6)));
    }

    public static final int normalize(double d6, double d7, double d8, double d9) {
        ColorUtil colorUtil = INSTANCE;
        return (colorUtil.clamp255(d6) << 16) | (colorUtil.clamp255(d9 * 255) << 24) | (colorUtil.clamp255(d7) << 8) | colorUtil.clamp255(d8);
    }
}
