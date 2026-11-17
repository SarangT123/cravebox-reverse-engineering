package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0545z extends C0540u {

    /* renamed from: d, reason: collision with root package name */
    private final SeekBar f7780d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f7781e;

    /* renamed from: f, reason: collision with root package name */
    private ColorStateList f7782f;

    /* renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f7783g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7784h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7785i;

    C0545z(SeekBar seekBar) {
        super(seekBar);
        this.f7782f = null;
        this.f7783g = null;
        this.f7784h = false;
        this.f7785i = false;
        this.f7780d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f7781e;
        if (drawable != null) {
            if (this.f7784h || this.f7785i) {
                Drawable drawableJ = androidx.core.graphics.drawable.a.j(drawable.mutate());
                this.f7781e = drawableJ;
                if (this.f7784h) {
                    androidx.core.graphics.drawable.a.g(drawableJ, this.f7782f);
                }
                if (this.f7785i) {
                    androidx.core.graphics.drawable.a.h(this.f7781e, this.f7783g);
                }
                if (this.f7781e.isStateful()) {
                    this.f7781e.setState(this.f7780d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C0540u
    void c(AttributeSet attributeSet, int i6) {
        super.c(attributeSet, i6);
        g0 g0VarU = g0.u(this.f7780d.getContext(), attributeSet, d.j.f14617T, i6, 0);
        SeekBar seekBar = this.f7780d;
        androidx.core.view.X.U(seekBar, seekBar.getContext(), d.j.f14617T, attributeSet, g0VarU.q(), i6, 0);
        Drawable drawableG = g0VarU.g(d.j.f14621U);
        if (drawableG != null) {
            this.f7780d.setThumb(drawableG);
        }
        j(g0VarU.f(d.j.f14625V));
        if (g0VarU.r(d.j.f14633X)) {
            this.f7783g = O.d(g0VarU.j(d.j.f14633X, -1), this.f7783g);
            this.f7785i = true;
        }
        if (g0VarU.r(d.j.f14629W)) {
            this.f7782f = g0VarU.c(d.j.f14629W);
            this.f7784h = true;
        }
        g0VarU.w();
        f();
    }

    void g(Canvas canvas) {
        if (this.f7781e != null) {
            int max = this.f7780d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f7781e.getIntrinsicWidth();
                int intrinsicHeight = this.f7781e.getIntrinsicHeight();
                int i6 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i7 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f7781e.setBounds(-i6, -i7, i6, i7);
                float width = ((this.f7780d.getWidth() - this.f7780d.getPaddingLeft()) - this.f7780d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f7780d.getPaddingLeft(), this.f7780d.getHeight() / 2);
                for (int i8 = 0; i8 <= max; i8++) {
                    this.f7781e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f7781e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f7780d.getDrawableState())) {
            this.f7780d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f7781e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f7781e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f7781e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f7780d);
            androidx.core.graphics.drawable.a.e(drawable, this.f7780d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f7780d.getDrawableState());
            }
            f();
        }
        this.f7780d.invalidate();
    }
}
