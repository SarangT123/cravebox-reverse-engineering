package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import q0.AbstractC1825k;
import q0.InterfaceC1818d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public class NativeBlurFilter {
    static {
        e.a();
    }

    public static void a(Bitmap bitmap, int i6, int i7) {
        AbstractC1825k.g(bitmap);
        AbstractC1825k.b(Boolean.valueOf(i6 > 0));
        AbstractC1825k.b(Boolean.valueOf(i7 > 0));
        nativeIterativeBoxBlur(bitmap, i6, i7);
    }

    @InterfaceC1818d
    private static native void nativeIterativeBoxBlur(Bitmap bitmap, int i6, int i7);
}
