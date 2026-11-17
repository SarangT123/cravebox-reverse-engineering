package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class z extends p {

    /* renamed from: l, reason: collision with root package name */
    public static final q f10017l = new z();

    private z() {
    }

    @Override // com.facebook.drawee.drawable.p
    public void getTransformImpl(Matrix matrix, Rect rect, int i6, int i7, float f6, float f7, float f8, float f9) {
        float f10 = rect.left;
        float f11 = rect.top;
        matrix.setScale(f8, f9);
        matrix.postTranslate((int) (f10 + 0.5f), (int) (f11 + 0.5f));
    }

    public String toString() {
        return "fit_xy";
    }
}
