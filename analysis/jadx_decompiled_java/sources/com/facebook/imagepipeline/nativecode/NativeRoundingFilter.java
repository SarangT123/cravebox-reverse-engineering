package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import q0.AbstractC1825k;
import q0.InterfaceC1818d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public class NativeRoundingFilter {
    static {
        e.a();
    }

    @InterfaceC1818d
    private static native void nativeAddRoundedCornersFilter(Bitmap bitmap, int i6, int i7, int i8, int i9);

    @InterfaceC1818d
    private static native void nativeToCircleFastFilter(Bitmap bitmap, boolean z6);

    @InterfaceC1818d
    private static native void nativeToCircleFilter(Bitmap bitmap, boolean z6);

    @InterfaceC1818d
    private static native void nativeToCircleWithBorderFilter(Bitmap bitmap, int i6, int i7, boolean z6);

    @InterfaceC1818d
    public static void toCircle(Bitmap bitmap, boolean z6) {
        AbstractC1825k.g(bitmap);
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFilter(bitmap, z6);
    }

    @InterfaceC1818d
    public static void toCircleFast(Bitmap bitmap, boolean z6) {
        AbstractC1825k.g(bitmap);
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFastFilter(bitmap, z6);
    }
}
