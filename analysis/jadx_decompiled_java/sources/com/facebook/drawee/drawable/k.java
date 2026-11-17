package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class k extends Drawable implements i {

    /* renamed from: o, reason: collision with root package name */
    float[] f9929o;

    /* renamed from: m, reason: collision with root package name */
    private final float[] f9927m = new float[8];

    /* renamed from: n, reason: collision with root package name */
    final float[] f9928n = new float[8];

    /* renamed from: p, reason: collision with root package name */
    final Paint f9930p = new Paint(1);

    /* renamed from: q, reason: collision with root package name */
    private boolean f9931q = false;

    /* renamed from: r, reason: collision with root package name */
    private float f9932r = 0.0f;

    /* renamed from: s, reason: collision with root package name */
    private float f9933s = 0.0f;

    /* renamed from: t, reason: collision with root package name */
    private int f9934t = 0;

    /* renamed from: u, reason: collision with root package name */
    private boolean f9935u = false;

    /* renamed from: v, reason: collision with root package name */
    private boolean f9936v = false;

    /* renamed from: w, reason: collision with root package name */
    final Path f9937w = new Path();

    /* renamed from: x, reason: collision with root package name */
    final Path f9938x = new Path();

    /* renamed from: y, reason: collision with root package name */
    private int f9939y = 0;

    /* renamed from: z, reason: collision with root package name */
    private final RectF f9940z = new RectF();

    /* renamed from: A, reason: collision with root package name */
    private int f9926A = 255;

    public k(int i6) {
        j(i6);
    }

    public static k g(ColorDrawable colorDrawable) {
        return new k(colorDrawable.getColor());
    }

    private void k() {
        float[] fArr;
        float[] fArr2;
        this.f9937w.reset();
        this.f9938x.reset();
        this.f9940z.set(getBounds());
        RectF rectF = this.f9940z;
        float f6 = this.f9932r;
        rectF.inset(f6 / 2.0f, f6 / 2.0f);
        int i6 = 0;
        if (this.f9931q) {
            this.f9938x.addCircle(this.f9940z.centerX(), this.f9940z.centerY(), Math.min(this.f9940z.width(), this.f9940z.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i7 = 0;
            while (true) {
                fArr = this.f9928n;
                if (i7 >= fArr.length) {
                    break;
                }
                fArr[i7] = (this.f9927m[i7] + this.f9933s) - (this.f9932r / 2.0f);
                i7++;
            }
            this.f9938x.addRoundRect(this.f9940z, fArr, Path.Direction.CW);
        }
        RectF rectF2 = this.f9940z;
        float f7 = this.f9932r;
        rectF2.inset((-f7) / 2.0f, (-f7) / 2.0f);
        float f8 = this.f9933s + (this.f9935u ? this.f9932r : 0.0f);
        this.f9940z.inset(f8, f8);
        if (this.f9931q) {
            this.f9937w.addCircle(this.f9940z.centerX(), this.f9940z.centerY(), Math.min(this.f9940z.width(), this.f9940z.height()) / 2.0f, Path.Direction.CW);
        } else if (this.f9935u) {
            if (this.f9929o == null) {
                this.f9929o = new float[8];
            }
            while (true) {
                fArr2 = this.f9929o;
                if (i6 >= fArr2.length) {
                    break;
                }
                fArr2[i6] = this.f9927m[i6] - this.f9932r;
                i6++;
            }
            this.f9937w.addRoundRect(this.f9940z, fArr2, Path.Direction.CW);
        } else {
            this.f9937w.addRoundRect(this.f9940z, this.f9927m, Path.Direction.CW);
        }
        float f9 = -f8;
        this.f9940z.inset(f9, f9);
    }

    @Override // com.facebook.drawee.drawable.i
    public void b(boolean z6) {
        this.f9931q = z6;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void c(boolean z6) {
        if (this.f9936v != z6) {
            this.f9936v = z6;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void d(boolean z6) {
        if (this.f9935u != z6) {
            this.f9935u = z6;
            k();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f9930p.setColor(C0776e.c(this.f9939y, this.f9926A));
        this.f9930p.setStyle(Paint.Style.FILL);
        this.f9930p.setFilterBitmap(i());
        canvas.drawPath(this.f9937w, this.f9930p);
        if (this.f9932r != 0.0f) {
            this.f9930p.setColor(C0776e.c(this.f9934t, this.f9926A));
            this.f9930p.setStyle(Paint.Style.STROKE);
            this.f9930p.setStrokeWidth(this.f9932r);
            canvas.drawPath(this.f9938x, this.f9930p);
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void e(float f6) {
        if (this.f9933s != f6) {
            this.f9933s = f6;
            k();
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void f(float f6) {
        AbstractC1825k.c(f6 >= 0.0f, "radius should be non negative");
        Arrays.fill(this.f9927m, f6);
        k();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9926A;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return C0776e.b(C0776e.c(this.f9939y, this.f9926A));
    }

    @Override // com.facebook.drawee.drawable.i
    public void h(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f9927m, 0.0f);
        } else {
            AbstractC1825k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f9927m, 0, 8);
        }
        k();
        invalidateSelf();
    }

    public boolean i() {
        return this.f9936v;
    }

    public void j(int i6) {
        if (this.f9939y != i6) {
            this.f9939y = i6;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        k();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (i6 != this.f9926A) {
            this.f9926A = i6;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void setBorder(int i6, float f6) {
        if (this.f9934t != i6) {
            this.f9934t = i6;
            invalidateSelf();
        }
        if (this.f9932r != f6) {
            this.f9932r = f6;
            k();
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void a(boolean z6) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
