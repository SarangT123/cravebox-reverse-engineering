package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import q0.AbstractC1823i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class o extends g {

    /* renamed from: m, reason: collision with root package name */
    private q f9991m;

    /* renamed from: n, reason: collision with root package name */
    public Object f9992n;

    /* renamed from: o, reason: collision with root package name */
    public PointF f9993o;

    /* renamed from: p, reason: collision with root package name */
    public int f9994p;

    /* renamed from: q, reason: collision with root package name */
    public int f9995q;

    /* renamed from: r, reason: collision with root package name */
    public Matrix f9996r;

    /* renamed from: s, reason: collision with root package name */
    private final Matrix f9997s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Drawable drawable, q scaleType) {
        super(drawable);
        kotlin.jvm.internal.m.f(scaleType, "scaleType");
        this.f9997s = new Matrix();
        this.f9991m = scaleType;
    }

    private final void j() {
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        if (this.f9994p == current.getIntrinsicWidth() && this.f9995q == current.getIntrinsicHeight()) {
            return;
        }
        i();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        kotlin.jvm.internal.m.f(canvas, "canvas");
        j();
        if (this.f9996r == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.f9996r);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.drawable.g, com.facebook.drawee.drawable.D
    public void getTransform(Matrix transform) {
        kotlin.jvm.internal.m.f(transform, "transform");
        getParentTransform(transform);
        j();
        Matrix matrix = this.f9996r;
        if (matrix != null) {
            transform.preConcat(matrix);
        }
    }

    public final void i() {
        float f6;
        Drawable current = getCurrent();
        if (current == null) {
            this.f9995q = 0;
            this.f9994p = 0;
            this.f9996r = null;
            return;
        }
        Rect bounds = getBounds();
        kotlin.jvm.internal.m.e(bounds, "getBounds(...)");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = current.getIntrinsicWidth();
        this.f9994p = intrinsicWidth;
        int intrinsicHeight = current.getIntrinsicHeight();
        this.f9995q = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            current.setBounds(bounds);
            this.f9996r = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            current.setBounds(bounds);
            this.f9996r = null;
            return;
        }
        if (this.f9991m == q.f9998a) {
            current.setBounds(bounds);
            this.f9996r = null;
            return;
        }
        current.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        this.f9997s.reset();
        q qVar = this.f9991m;
        Matrix matrix = this.f9997s;
        PointF pointF = this.f9993o;
        float f7 = 0.5f;
        if (pointF != null) {
            kotlin.jvm.internal.m.c(pointF);
            f6 = pointF.x;
        } else {
            f6 = 0.5f;
        }
        PointF pointF2 = this.f9993o;
        if (pointF2 != null) {
            kotlin.jvm.internal.m.c(pointF2);
            f7 = pointF2.y;
        }
        qVar.getTransform(matrix, bounds, intrinsicWidth, intrinsicHeight, f6, f7);
        this.f9996r = this.f9997s;
    }

    public final PointF k() {
        return this.f9993o;
    }

    public final q l() {
        return this.f9991m;
    }

    public final void m(PointF pointF) {
        if (AbstractC1823i.a(this.f9993o, pointF)) {
            return;
        }
        if (pointF == null) {
            this.f9993o = null;
        } else {
            if (this.f9993o == null) {
                this.f9993o = new PointF();
            }
            PointF pointF2 = this.f9993o;
            kotlin.jvm.internal.m.c(pointF2);
            pointF2.set(pointF);
        }
        i();
        invalidateSelf();
    }

    public final void n(q scaleType) {
        kotlin.jvm.internal.m.f(scaleType, "scaleType");
        if (AbstractC1823i.a(this.f9991m, scaleType)) {
            return;
        }
        this.f9991m = scaleType;
        this.f9992n = null;
        i();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        kotlin.jvm.internal.m.f(bounds, "bounds");
        i();
    }

    @Override // com.facebook.drawee.drawable.g
    public Drawable setCurrent(Drawable drawable) {
        Drawable current = super.setCurrent(drawable);
        i();
        return current;
    }
}
