package com.facebook.drawee.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class j extends m {

    /* renamed from: V, reason: collision with root package name */
    private static boolean f9919V = false;

    /* renamed from: P, reason: collision with root package name */
    private final Paint f9920P;

    /* renamed from: Q, reason: collision with root package name */
    private final Paint f9921Q;

    /* renamed from: R, reason: collision with root package name */
    private final Bitmap f9922R;

    /* renamed from: S, reason: collision with root package name */
    private WeakReference f9923S;

    /* renamed from: T, reason: collision with root package name */
    private boolean f9924T;

    /* renamed from: U, reason: collision with root package name */
    private RectF f9925U;

    public j(Resources resources, Bitmap bitmap, Paint paint, boolean z6) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.f9920P = paint2;
        Paint paint3 = new Paint(1);
        this.f9921Q = paint3;
        this.f9925U = null;
        this.f9922R = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
        this.f9924T = z6;
    }

    public static boolean n() {
        return f9919V;
    }

    private void o() {
        Shader shader;
        WeakReference weakReference = this.f9923S;
        if (weakReference == null || weakReference.get() != this.f9922R) {
            this.f9923S = new WeakReference(this.f9922R);
            if (this.f9922R != null) {
                Paint paint = this.f9920P;
                Bitmap bitmap = this.f9922R;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                this.f9982r = true;
            }
        }
        if (this.f9982r && (shader = this.f9920P.getShader()) != null) {
            shader.setLocalMatrix(this.f9971J);
            this.f9982r = false;
        }
        this.f9920P.setFilterBitmap(i());
    }

    @Override // com.facebook.drawee.drawable.m, com.facebook.drawee.drawable.i
    public void a(boolean z6) {
        this.f9924T = z6;
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (k1.b.d()) {
            k1.b.a("RoundedBitmapDrawable#draw");
        }
        if (!k()) {
            super.draw(canvas);
            if (k1.b.d()) {
                k1.b.b();
                return;
            }
            return;
        }
        m();
        l();
        o();
        int iSave = canvas.save();
        canvas.concat(this.f9968G);
        if (this.f9924T || this.f9925U == null) {
            canvas.drawPath(this.f9981q, this.f9920P);
        } else {
            int iSave2 = canvas.save();
            canvas.clipRect(this.f9925U);
            canvas.drawPath(this.f9981q, this.f9920P);
            canvas.restoreToCount(iSave2);
        }
        float f6 = this.f9980p;
        if (f6 > 0.0f) {
            this.f9921Q.setStrokeWidth(f6);
            this.f9921Q.setColor(C0776e.c(this.f9983s, this.f9920P.getAlpha()));
            canvas.drawPath(this.f9984t, this.f9921Q);
        }
        canvas.restoreToCount(iSave);
        if (k1.b.d()) {
            k1.b.b();
        }
    }

    @Override // com.facebook.drawee.drawable.m
    boolean k() {
        return super.k() && this.f9922R != null;
    }

    @Override // com.facebook.drawee.drawable.m
    protected void m() {
        super.m();
        if (this.f9924T) {
            return;
        }
        if (this.f9925U == null) {
            this.f9925U = new RectF();
        }
        this.f9971J.mapRect(this.f9925U, this.f9990z);
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        super.setAlpha(i6);
        if (i6 != this.f9920P.getAlpha()) {
            this.f9920P.setAlpha(i6);
            super.setAlpha(i6);
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f9920P.setColorFilter(colorFilter);
    }
}
