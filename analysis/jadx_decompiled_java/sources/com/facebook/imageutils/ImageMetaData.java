package com.facebook.imageutils;

import S4.j;
import android.graphics.ColorSpace;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ImageMetaData {

    /* renamed from: a, reason: collision with root package name */
    private final ColorSpace f10643a;

    /* renamed from: b, reason: collision with root package name */
    private final j f10644b;

    public ImageMetaData(int i6, int i7, ColorSpace colorSpace) {
        this.f10643a = colorSpace;
        this.f10644b = (i6 == -1 || i7 == -1) ? null : new j(Integer.valueOf(i6), Integer.valueOf(i7));
    }

    public final ColorSpace getColorSpace() {
        return this.f10643a;
    }

    public final j getDimensions() {
        return this.f10644b;
    }
}
