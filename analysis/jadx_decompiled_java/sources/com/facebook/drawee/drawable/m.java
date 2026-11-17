package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class m extends Drawable implements i, C {

    /* renamed from: B, reason: collision with root package name */
    RectF f9963B;

    /* renamed from: H, reason: collision with root package name */
    Matrix f9969H;

    /* renamed from: I, reason: collision with root package name */
    Matrix f9970I;

    /* renamed from: O, reason: collision with root package name */
    private D f9976O;

    /* renamed from: m, reason: collision with root package name */
    private final Drawable f9977m;

    /* renamed from: w, reason: collision with root package name */
    float[] f9987w;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f9978n = false;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f9979o = false;

    /* renamed from: p, reason: collision with root package name */
    protected float f9980p = 0.0f;

    /* renamed from: q, reason: collision with root package name */
    protected final Path f9981q = new Path();

    /* renamed from: r, reason: collision with root package name */
    protected boolean f9982r = true;

    /* renamed from: s, reason: collision with root package name */
    protected int f9983s = 0;

    /* renamed from: t, reason: collision with root package name */
    protected final Path f9984t = new Path();

    /* renamed from: u, reason: collision with root package name */
    private final float[] f9985u = new float[8];

    /* renamed from: v, reason: collision with root package name */
    final float[] f9986v = new float[8];

    /* renamed from: x, reason: collision with root package name */
    final RectF f9988x = new RectF();

    /* renamed from: y, reason: collision with root package name */
    final RectF f9989y = new RectF();

    /* renamed from: z, reason: collision with root package name */
    final RectF f9990z = new RectF();

    /* renamed from: A, reason: collision with root package name */
    final RectF f9962A = new RectF();

    /* renamed from: C, reason: collision with root package name */
    final Matrix f9964C = new Matrix();

    /* renamed from: D, reason: collision with root package name */
    final Matrix f9965D = new Matrix();

    /* renamed from: E, reason: collision with root package name */
    final Matrix f9966E = new Matrix();

    /* renamed from: F, reason: collision with root package name */
    final Matrix f9967F = new Matrix();

    /* renamed from: G, reason: collision with root package name */
    final Matrix f9968G = new Matrix();

    /* renamed from: J, reason: collision with root package name */
    final Matrix f9971J = new Matrix();

    /* renamed from: K, reason: collision with root package name */
    private float f9972K = 0.0f;

    /* renamed from: L, reason: collision with root package name */
    private boolean f9973L = false;

    /* renamed from: M, reason: collision with root package name */
    private boolean f9974M = false;

    /* renamed from: N, reason: collision with root package name */
    private boolean f9975N = true;

    m(Drawable drawable) {
        this.f9977m = drawable;
    }

    private static Matrix g(Matrix matrix) {
        if (matrix == null) {
            return null;
        }
        return new Matrix(matrix);
    }

    private static boolean j(Matrix matrix, Matrix matrix2) {
        if (matrix == null && matrix2 == null) {
            return true;
        }
        if (matrix == null || matrix2 == null) {
            return false;
        }
        return matrix.equals(matrix2);
    }

    @Override // com.facebook.drawee.drawable.i
    public void b(boolean z6) {
        this.f9978n = z6;
        this.f9975N = true;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void c(boolean z6) {
        if (this.f9974M != z6) {
            this.f9974M = z6;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.f9977m.clearColorFilter();
    }

    @Override // com.facebook.drawee.drawable.i
    public void d(boolean z6) {
        if (this.f9973L != z6) {
            this.f9973L = z6;
            this.f9975N = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (k1.b.d()) {
            k1.b.a("RoundedDrawable#draw");
        }
        this.f9977m.draw(canvas);
        if (k1.b.d()) {
            k1.b.b();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void e(float f6) {
        if (this.f9972K != f6) {
            this.f9972K = f6;
            this.f9975N = true;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void f(float f6) {
        AbstractC1825k.i(f6 >= 0.0f);
        Arrays.fill(this.f9985u, f6);
        this.f9979o = f6 != 0.0f;
        this.f9975N = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9977m.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f9977m.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f9977m.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f9977m.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f9977m.getOpacity();
    }

    @Override // com.facebook.drawee.drawable.i
    public void h(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f9985u, 0.0f);
            this.f9979o = false;
        } else {
            AbstractC1825k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f9985u, 0, 8);
            this.f9979o = false;
            for (int i6 = 0; i6 < 8; i6++) {
                this.f9979o |= fArr[i6] > 0.0f;
            }
        }
        this.f9975N = true;
        invalidateSelf();
    }

    public boolean i() {
        return this.f9974M;
    }

    boolean k() {
        return this.f9978n || this.f9979o || this.f9980p > 0.0f;
    }

    protected void l() {
        float[] fArr;
        if (this.f9975N) {
            this.f9984t.reset();
            RectF rectF = this.f9988x;
            float f6 = this.f9980p;
            rectF.inset(f6 / 2.0f, f6 / 2.0f);
            if (this.f9978n) {
                this.f9984t.addCircle(this.f9988x.centerX(), this.f9988x.centerY(), Math.min(this.f9988x.width(), this.f9988x.height()) / 2.0f, Path.Direction.CW);
            } else {
                int i6 = 0;
                while (true) {
                    fArr = this.f9986v;
                    if (i6 >= fArr.length) {
                        break;
                    }
                    fArr[i6] = (this.f9985u[i6] + this.f9972K) - (this.f9980p / 2.0f);
                    i6++;
                }
                this.f9984t.addRoundRect(this.f9988x, fArr, Path.Direction.CW);
            }
            RectF rectF2 = this.f9988x;
            float f7 = this.f9980p;
            rectF2.inset((-f7) / 2.0f, (-f7) / 2.0f);
            this.f9981q.reset();
            float f8 = this.f9972K + (this.f9973L ? this.f9980p : 0.0f);
            this.f9988x.inset(f8, f8);
            if (this.f9978n) {
                this.f9981q.addCircle(this.f9988x.centerX(), this.f9988x.centerY(), Math.min(this.f9988x.width(), this.f9988x.height()) / 2.0f, Path.Direction.CW);
            } else if (this.f9973L) {
                if (this.f9987w == null) {
                    this.f9987w = new float[8];
                }
                for (int i7 = 0; i7 < this.f9986v.length; i7++) {
                    this.f9987w[i7] = this.f9985u[i7] - this.f9980p;
                }
                this.f9981q.addRoundRect(this.f9988x, this.f9987w, Path.Direction.CW);
            } else {
                this.f9981q.addRoundRect(this.f9988x, this.f9985u, Path.Direction.CW);
            }
            float f9 = -f8;
            this.f9988x.inset(f9, f9);
            this.f9981q.setFillType(Path.FillType.WINDING);
            this.f9975N = false;
        }
    }

    protected void m() {
        Matrix matrix;
        Matrix matrix2;
        D d6 = this.f9976O;
        if (d6 != null) {
            d6.getTransform(this.f9966E);
            this.f9976O.getRootBounds(this.f9988x);
        } else {
            this.f9966E.reset();
            this.f9988x.set(getBounds());
        }
        this.f9990z.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        this.f9962A.set(this.f9977m.getBounds());
        Matrix matrix3 = this.f9964C;
        RectF rectF = this.f9990z;
        RectF rectF2 = this.f9962A;
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        matrix3.setRectToRect(rectF, rectF2, scaleToFit);
        if (this.f9973L) {
            RectF rectF3 = this.f9963B;
            if (rectF3 == null) {
                this.f9963B = new RectF(this.f9988x);
            } else {
                rectF3.set(this.f9988x);
            }
            RectF rectF4 = this.f9963B;
            float f6 = this.f9980p;
            rectF4.inset(f6, f6);
            if (this.f9969H == null) {
                this.f9969H = new Matrix();
            }
            this.f9969H.setRectToRect(this.f9988x, this.f9963B, scaleToFit);
        } else {
            Matrix matrix4 = this.f9969H;
            if (matrix4 != null) {
                matrix4.reset();
            }
        }
        if (!this.f9966E.equals(this.f9967F) || !this.f9964C.equals(this.f9965D) || ((matrix2 = this.f9969H) != null && !j(matrix2, this.f9970I))) {
            this.f9982r = true;
            this.f9966E.invert(this.f9968G);
            this.f9971J.set(this.f9966E);
            if (this.f9973L && (matrix = this.f9969H) != null) {
                this.f9971J.postConcat(matrix);
            }
            this.f9971J.preConcat(this.f9964C);
            this.f9967F.set(this.f9966E);
            this.f9965D.set(this.f9964C);
            if (this.f9973L) {
                Matrix matrix5 = this.f9970I;
                if (matrix5 == null) {
                    this.f9970I = g(this.f9969H);
                } else {
                    matrix5.set(this.f9969H);
                }
            } else {
                Matrix matrix6 = this.f9970I;
                if (matrix6 != null) {
                    matrix6.reset();
                }
            }
        }
        if (this.f9988x.equals(this.f9989y)) {
            return;
        }
        this.f9975N = true;
        this.f9989y.set(this.f9988x);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f9977m.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f9977m.setAlpha(i6);
    }

    @Override // com.facebook.drawee.drawable.i
    public void setBorder(int i6, float f6) {
        if (this.f9983s == i6 && this.f9980p == f6) {
            return;
        }
        this.f9983s = i6;
        this.f9980p = f6;
        this.f9975N = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i6, PorterDuff.Mode mode) {
        this.f9977m.setColorFilter(i6, mode);
    }

    @Override // com.facebook.drawee.drawable.C
    public void setTransformCallback(D d6) {
        this.f9976O = d6;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9977m.setColorFilter(colorFilter);
    }

    public void a(boolean z6) {
    }
}
