package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class s extends p {

    /* renamed from: l, reason: collision with root package name */
    public static final q f10010l = new s();

    private s() {
    }

    @Override // com.facebook.drawee.drawable.p
    public void getTransformImpl(Matrix matrix, Rect rect, int i6, int i7, float f6, float f7, float f8, float f9) {
        float fHeight;
        float fWidth;
        if (f9 > f8) {
            fWidth = rect.left + ((rect.width() - (i6 * f9)) * 0.5f);
            fHeight = rect.top;
            f8 = f9;
        } else {
            float f10 = rect.left;
            fHeight = ((rect.height() - (i7 * f8)) * 0.5f) + rect.top;
            fWidth = f10;
        }
        matrix.setScale(f8, f8);
        matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
    }

    public String toString() {
        return "center_crop";
    }
}
