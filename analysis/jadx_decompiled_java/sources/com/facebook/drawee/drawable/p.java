package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class p implements q {
    @Override // com.facebook.drawee.drawable.q
    public Matrix getTransform(Matrix matrix, Rect rect, int i6, int i7, float f6, float f7) {
        getTransformImpl(matrix, rect, i6, i7, f6, f7, rect.width() / i6, rect.height() / i7);
        return matrix;
    }

    public abstract void getTransformImpl(Matrix matrix, Rect rect, int i6, int i7, float f6, float f7, float f8, float f9);
}
