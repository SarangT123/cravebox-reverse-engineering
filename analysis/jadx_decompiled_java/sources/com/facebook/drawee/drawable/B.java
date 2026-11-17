package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class B extends p {

    /* renamed from: l, reason: collision with root package name */
    public static final q f9876l = new B();

    private B() {
    }

    @Override // com.facebook.drawee.drawable.p
    public void getTransformImpl(Matrix matrix, Rect rect, int i6, int i7, float f6, float f7, float f8, float f9) {
        float fMax;
        float fMax2;
        if (f9 > f8) {
            float f10 = i6 * f9;
            fMax = rect.left + Math.max(Math.min((rect.width() * 0.5f) - (f6 * f10), 0.0f), rect.width() - f10);
            fMax2 = rect.top;
            f8 = f9;
        } else {
            fMax = rect.left;
            float f11 = i7 * f8;
            fMax2 = Math.max(Math.min((rect.height() * 0.5f) - (f7 * f11), 0.0f), rect.height() - f11) + rect.top;
        }
        matrix.setScale(f8, f8);
        matrix.postTranslate((int) (fMax + 0.5f), (int) (fMax2 + 0.5f));
    }

    public String toString() {
        return "focus_crop";
    }
}
