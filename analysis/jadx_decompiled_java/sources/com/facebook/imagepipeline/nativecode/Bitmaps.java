package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import q0.AbstractC1825k;
import q0.InterfaceC1818d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public class Bitmaps {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f10275a = 0;

    static {
        d.a();
    }

    @InterfaceC1818d
    public static void copyBitmap(Bitmap bitmap, Bitmap bitmap2) {
        AbstractC1825k.b(Boolean.valueOf(bitmap2.getConfig() == bitmap.getConfig()));
        AbstractC1825k.b(Boolean.valueOf(bitmap.isMutable()));
        AbstractC1825k.b(Boolean.valueOf(bitmap.getWidth() == bitmap2.getWidth()));
        AbstractC1825k.b(Boolean.valueOf(bitmap.getHeight() == bitmap2.getHeight()));
        nativeCopyBitmap(bitmap, bitmap.getRowBytes(), bitmap2, bitmap2.getRowBytes(), bitmap.getHeight());
    }

    @InterfaceC1818d
    private static native void nativeCopyBitmap(Bitmap bitmap, int i6, Bitmap bitmap2, int i7, int i8);
}
