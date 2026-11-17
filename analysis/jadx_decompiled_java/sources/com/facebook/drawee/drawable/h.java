package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends g {

    /* renamed from: m, reason: collision with root package name */
    public final Matrix f9914m;

    /* renamed from: n, reason: collision with root package name */
    private final int f9915n;

    /* renamed from: o, reason: collision with root package name */
    private final int f9916o;

    /* renamed from: p, reason: collision with root package name */
    private final Matrix f9917p;

    /* renamed from: q, reason: collision with root package name */
    private final RectF f9918q;

    public h(Drawable drawable, int i6, int i7) {
        super(drawable);
        this.f9914m = new Matrix();
        this.f9915n = i6 - (i6 % 90);
        this.f9916o = (i7 < 0 || i7 > 8) ? 0 : i7;
        this.f9917p = new Matrix();
        this.f9918q = new RectF();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i6;
        kotlin.jvm.internal.m.f(canvas, "canvas");
        if (this.f9915n <= 0 && ((i6 = this.f9916o) == 0 || i6 == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.f9914m);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i6 = this.f9916o;
        return (i6 == 5 || i6 == 7 || this.f9915n % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i6 = this.f9916o;
        return (i6 == 5 || i6 == 7 || this.f9915n % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // com.facebook.drawee.drawable.g, com.facebook.drawee.drawable.D
    public void getTransform(Matrix transform) {
        kotlin.jvm.internal.m.f(transform, "transform");
        getParentTransform(transform);
        if (this.f9914m.isIdentity()) {
            return;
        }
        transform.preConcat(this.f9914m);
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        int i6;
        kotlin.jvm.internal.m.f(bounds, "bounds");
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        int i7 = this.f9915n;
        if (i7 <= 0 && ((i6 = this.f9916o) == 0 || i6 == 1)) {
            current.setBounds(bounds);
            return;
        }
        int i8 = this.f9916o;
        if (i8 == 2) {
            this.f9914m.setScale(-1.0f, 1.0f);
        } else if (i8 == 7) {
            this.f9914m.setRotate(270.0f, bounds.centerX(), bounds.centerY());
            this.f9914m.postScale(-1.0f, 1.0f);
        } else if (i8 == 4) {
            this.f9914m.setScale(1.0f, -1.0f);
        } else if (i8 != 5) {
            this.f9914m.setRotate(i7, bounds.centerX(), bounds.centerY());
        } else {
            this.f9914m.setRotate(270.0f, bounds.centerX(), bounds.centerY());
            this.f9914m.postScale(1.0f, -1.0f);
        }
        this.f9917p.reset();
        this.f9914m.invert(this.f9917p);
        this.f9918q.set(bounds);
        this.f9917p.mapRect(this.f9918q);
        RectF rectF = this.f9918q;
        current.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
