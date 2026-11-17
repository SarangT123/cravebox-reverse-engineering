package com.facebook.drawee.drawable;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.drawee.drawable.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0772a extends Drawable implements Drawable.Callback, D, C {

    /* renamed from: m, reason: collision with root package name */
    private D f9877m;

    /* renamed from: o, reason: collision with root package name */
    private final Drawable[] f9879o;

    /* renamed from: p, reason: collision with root package name */
    private final InterfaceC0774c[] f9880p;

    /* renamed from: n, reason: collision with root package name */
    private final C0775d f9878n = new C0775d();

    /* renamed from: q, reason: collision with root package name */
    private final Rect f9881q = new Rect();

    /* renamed from: r, reason: collision with root package name */
    private boolean f9882r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f9883s = false;

    /* renamed from: t, reason: collision with root package name */
    private boolean f9884t = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.drawee.drawable.a$a, reason: collision with other inner class name */
    class C0197a implements InterfaceC0774c {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f9885m;

        C0197a(int i6) {
            this.f9885m = i6;
        }

        @Override // com.facebook.drawee.drawable.InterfaceC0774c
        public Drawable getDrawable() {
            return AbstractC0772a.this.b(this.f9885m);
        }

        @Override // com.facebook.drawee.drawable.InterfaceC0774c
        public Drawable setDrawable(Drawable drawable) {
            return AbstractC0772a.this.e(this.f9885m, drawable);
        }
    }

    public AbstractC0772a(Drawable[] drawableArr) {
        int i6 = 0;
        AbstractC1825k.g(drawableArr);
        this.f9879o = drawableArr;
        while (true) {
            Drawable[] drawableArr2 = this.f9879o;
            if (i6 >= drawableArr2.length) {
                this.f9880p = new InterfaceC0774c[drawableArr2.length];
                return;
            } else {
                C0776e.d(drawableArr2[i6], this, this);
                i6++;
            }
        }
    }

    private InterfaceC0774c a(int i6) {
        return new C0197a(i6);
    }

    public Drawable b(int i6) {
        AbstractC1825k.b(Boolean.valueOf(i6 >= 0));
        AbstractC1825k.b(Boolean.valueOf(i6 < this.f9879o.length));
        return this.f9879o[i6];
    }

    public InterfaceC0774c c(int i6) {
        AbstractC1825k.b(Boolean.valueOf(i6 >= 0));
        AbstractC1825k.b(Boolean.valueOf(i6 < this.f9880p.length));
        InterfaceC0774c[] interfaceC0774cArr = this.f9880p;
        if (interfaceC0774cArr[i6] == null) {
            interfaceC0774cArr[i6] = a(i6);
        }
        return this.f9880p[i6];
    }

    public int d() {
        return this.f9879o.length;
    }

    public Drawable e(int i6, Drawable drawable) {
        AbstractC1825k.b(Boolean.valueOf(i6 >= 0));
        AbstractC1825k.b(Boolean.valueOf(i6 < this.f9879o.length));
        Drawable drawable2 = this.f9879o[i6];
        if (drawable != drawable2) {
            if (drawable != null && this.f9884t) {
                drawable.mutate();
            }
            C0776e.d(this.f9879o[i6], null, null);
            C0776e.d(drawable, null, null);
            C0776e.e(drawable, this.f9878n);
            C0776e.a(drawable, this);
            C0776e.d(drawable, this, this);
            this.f9883s = false;
            this.f9879o[i6] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i6 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicHeight());
            }
            i6++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i6 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicWidth());
            }
            i6++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f9879o.length == 0) {
            return -2;
        }
        int i6 = 1;
        int iResolveOpacity = -1;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                return iResolveOpacity;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawable.getOpacity());
            }
            i6++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int i6 = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        Rect rect2 = this.f9881q;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i6++;
        }
    }

    @Override // com.facebook.drawee.drawable.D
    public void getRootBounds(RectF rectF) {
        D d6 = this.f9877m;
        if (d6 != null) {
            d6.getRootBounds(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // com.facebook.drawee.drawable.D
    public void getTransform(Matrix matrix) {
        D d6 = this.f9877m;
        if (d6 != null) {
            d6.getTransform(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!this.f9883s) {
            this.f9882r = false;
            int i6 = 0;
            while (true) {
                Drawable[] drawableArr = this.f9879o;
                boolean z6 = true;
                if (i6 >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i6];
                boolean z7 = this.f9882r;
                if (drawable == null || !drawable.isStateful()) {
                    z6 = false;
                }
                this.f9882r = z7 | z6;
                i6++;
            }
            this.f9883s = true;
        }
        return this.f9882r;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                this.f9884t = true;
                return this;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                drawable.mutate();
            }
            i6++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i6++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        int i7 = 0;
        boolean z6 = false;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i7 >= drawableArr.length) {
                return z6;
            }
            Drawable drawable = drawableArr[i7];
            if (drawable != null && drawable.setLevel(i6)) {
                z6 = true;
            }
            i7++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int i6 = 0;
        boolean z6 = false;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                return z6;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null && drawable.setState(iArr)) {
                z6 = true;
            }
            i6++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        scheduleSelf(runnable, j6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9878n.c(colorFilter);
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i6++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z6) {
        this.f9878n.d(z6);
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                drawable.setDither(z6);
            }
            i6++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z6) {
        this.f9878n.e(z6);
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                drawable.setFilterBitmap(z6);
            }
            i6++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f6, float f7) {
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                drawable.setHotspot(f6, f7);
            }
            i6++;
        }
    }

    @Override // com.facebook.drawee.drawable.C
    public void setTransformCallback(D d6) {
        this.f9877m = d6;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z6, boolean z7) {
        boolean visible = super.setVisible(z6, z7);
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr = this.f9879o;
            if (i6 >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i6];
            if (drawable != null) {
                drawable.setVisible(z6, z7);
            }
            i6++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
