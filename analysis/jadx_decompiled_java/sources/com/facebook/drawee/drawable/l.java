package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class l extends g implements i {

    /* renamed from: A, reason: collision with root package name */
    private final Path f9941A;

    /* renamed from: B, reason: collision with root package name */
    private final Path f9942B;

    /* renamed from: C, reason: collision with root package name */
    private final RectF f9943C;

    /* renamed from: m, reason: collision with root package name */
    b f9944m;

    /* renamed from: n, reason: collision with root package name */
    private final RectF f9945n;

    /* renamed from: o, reason: collision with root package name */
    private RectF f9946o;

    /* renamed from: p, reason: collision with root package name */
    private Matrix f9947p;

    /* renamed from: q, reason: collision with root package name */
    private final float[] f9948q;

    /* renamed from: r, reason: collision with root package name */
    final float[] f9949r;

    /* renamed from: s, reason: collision with root package name */
    final Paint f9950s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f9951t;

    /* renamed from: u, reason: collision with root package name */
    private float f9952u;

    /* renamed from: v, reason: collision with root package name */
    private int f9953v;

    /* renamed from: w, reason: collision with root package name */
    private int f9954w;

    /* renamed from: x, reason: collision with root package name */
    private float f9955x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f9956y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f9957z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9958a;

        static {
            int[] iArr = new int[b.values().length];
            f9958a = iArr;
            try {
                iArr[b.CLIPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9958a[b.OVERLAY_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum b {
        OVERLAY_COLOR,
        CLIPPING
    }

    public l(Drawable drawable) {
        super((Drawable) AbstractC1825k.g(drawable));
        this.f9944m = b.OVERLAY_COLOR;
        this.f9945n = new RectF();
        this.f9948q = new float[8];
        this.f9949r = new float[8];
        this.f9950s = new Paint(1);
        this.f9951t = false;
        this.f9952u = 0.0f;
        this.f9953v = 0;
        this.f9954w = 0;
        this.f9955x = 0.0f;
        this.f9956y = false;
        this.f9957z = false;
        this.f9941A = new Path();
        this.f9942B = new Path();
        this.f9943C = new RectF();
    }

    private void k() {
        float[] fArr;
        this.f9941A.reset();
        this.f9942B.reset();
        this.f9943C.set(getBounds());
        RectF rectF = this.f9943C;
        float f6 = this.f9955x;
        rectF.inset(f6, f6);
        if (this.f9944m == b.OVERLAY_COLOR) {
            this.f9941A.addRect(this.f9943C, Path.Direction.CW);
        }
        if (this.f9951t) {
            this.f9941A.addCircle(this.f9943C.centerX(), this.f9943C.centerY(), Math.min(this.f9943C.width(), this.f9943C.height()) / 2.0f, Path.Direction.CW);
        } else {
            this.f9941A.addRoundRect(this.f9943C, this.f9948q, Path.Direction.CW);
        }
        RectF rectF2 = this.f9943C;
        float f7 = this.f9955x;
        rectF2.inset(-f7, -f7);
        RectF rectF3 = this.f9943C;
        float f8 = this.f9952u;
        rectF3.inset(f8 / 2.0f, f8 / 2.0f);
        if (this.f9951t) {
            this.f9942B.addCircle(this.f9943C.centerX(), this.f9943C.centerY(), Math.min(this.f9943C.width(), this.f9943C.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i6 = 0;
            while (true) {
                fArr = this.f9949r;
                if (i6 >= fArr.length) {
                    break;
                }
                fArr[i6] = (this.f9948q[i6] + this.f9955x) - (this.f9952u / 2.0f);
                i6++;
            }
            this.f9942B.addRoundRect(this.f9943C, fArr, Path.Direction.CW);
        }
        RectF rectF4 = this.f9943C;
        float f9 = this.f9952u;
        rectF4.inset((-f9) / 2.0f, (-f9) / 2.0f);
    }

    @Override // com.facebook.drawee.drawable.i
    public void b(boolean z6) {
        this.f9951t = z6;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void c(boolean z6) {
        if (this.f9957z != z6) {
            this.f9957z = z6;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void d(boolean z6) {
        this.f9956y = z6;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f9945n.set(getBounds());
        int i6 = a.f9958a[this.f9944m.ordinal()];
        if (i6 == 1) {
            int iSave = canvas.save();
            canvas.clipPath(this.f9941A);
            super.draw(canvas);
            canvas.restoreToCount(iSave);
        } else if (i6 == 2) {
            if (this.f9956y) {
                RectF rectF = this.f9946o;
                if (rectF == null) {
                    this.f9946o = new RectF(this.f9945n);
                    this.f9947p = new Matrix();
                } else {
                    rectF.set(this.f9945n);
                }
                RectF rectF2 = this.f9946o;
                float f6 = this.f9952u;
                rectF2.inset(f6, f6);
                Matrix matrix = this.f9947p;
                if (matrix != null) {
                    matrix.setRectToRect(this.f9945n, this.f9946o, Matrix.ScaleToFit.FILL);
                }
                int iSave2 = canvas.save();
                canvas.clipRect(this.f9945n);
                canvas.concat(this.f9947p);
                super.draw(canvas);
                canvas.restoreToCount(iSave2);
            } else {
                super.draw(canvas);
            }
            this.f9950s.setStyle(Paint.Style.FILL);
            this.f9950s.setColor(this.f9954w);
            this.f9950s.setStrokeWidth(0.0f);
            this.f9950s.setFilterBitmap(i());
            this.f9941A.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f9941A, this.f9950s);
            if (this.f9951t) {
                float fWidth = ((this.f9945n.width() - this.f9945n.height()) + this.f9952u) / 2.0f;
                float fHeight = ((this.f9945n.height() - this.f9945n.width()) + this.f9952u) / 2.0f;
                if (fWidth > 0.0f) {
                    RectF rectF3 = this.f9945n;
                    float f7 = rectF3.left;
                    canvas.drawRect(f7, rectF3.top, f7 + fWidth, rectF3.bottom, this.f9950s);
                    RectF rectF4 = this.f9945n;
                    float f8 = rectF4.right;
                    canvas.drawRect(f8 - fWidth, rectF4.top, f8, rectF4.bottom, this.f9950s);
                }
                if (fHeight > 0.0f) {
                    RectF rectF5 = this.f9945n;
                    float f9 = rectF5.left;
                    float f10 = rectF5.top;
                    canvas.drawRect(f9, f10, rectF5.right, f10 + fHeight, this.f9950s);
                    RectF rectF6 = this.f9945n;
                    float f11 = rectF6.left;
                    float f12 = rectF6.bottom;
                    canvas.drawRect(f11, f12 - fHeight, rectF6.right, f12, this.f9950s);
                }
            }
        }
        if (this.f9953v != 0) {
            this.f9950s.setStyle(Paint.Style.STROKE);
            this.f9950s.setColor(this.f9953v);
            this.f9950s.setStrokeWidth(this.f9952u);
            this.f9941A.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f9942B, this.f9950s);
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void e(float f6) {
        this.f9955x = f6;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void f(float f6) {
        Arrays.fill(this.f9948q, f6);
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void h(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f9948q, 0.0f);
        } else {
            AbstractC1825k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f9948q, 0, 8);
        }
        k();
        invalidateSelf();
    }

    public boolean i() {
        return this.f9957z;
    }

    public void j(int i6) {
        this.f9954w = i6;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        k();
    }

    @Override // com.facebook.drawee.drawable.i
    public void setBorder(int i6, float f6) {
        this.f9953v = i6;
        this.f9952u = f6;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void a(boolean z6) {
    }
}
