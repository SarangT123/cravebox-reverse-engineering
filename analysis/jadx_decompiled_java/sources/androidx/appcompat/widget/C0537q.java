package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import e.AbstractC1424a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0537q {

    /* renamed from: a, reason: collision with root package name */
    private final ImageView f7752a;

    /* renamed from: b, reason: collision with root package name */
    private e0 f7753b;

    /* renamed from: c, reason: collision with root package name */
    private e0 f7754c;

    /* renamed from: d, reason: collision with root package name */
    private e0 f7755d;

    /* renamed from: e, reason: collision with root package name */
    private int f7756e = 0;

    public C0537q(ImageView imageView) {
        this.f7752a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f7755d == null) {
            this.f7755d = new e0();
        }
        e0 e0Var = this.f7755d;
        e0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f7752a);
        if (colorStateListA != null) {
            e0Var.f7661d = true;
            e0Var.f7658a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f7752a);
        if (modeB != null) {
            e0Var.f7660c = true;
            e0Var.f7659b = modeB;
        }
        if (!e0Var.f7661d && !e0Var.f7660c) {
            return false;
        }
        C0531k.i(drawable, e0Var, this.f7752a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f7753b != null;
    }

    void b() {
        if (this.f7752a.getDrawable() != null) {
            this.f7752a.getDrawable().setLevel(this.f7756e);
        }
    }

    void c() {
        Drawable drawable = this.f7752a.getDrawable();
        if (drawable != null) {
            O.a(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            e0 e0Var = this.f7754c;
            if (e0Var != null) {
                C0531k.i(drawable, e0Var, this.f7752a.getDrawableState());
                return;
            }
            e0 e0Var2 = this.f7753b;
            if (e0Var2 != null) {
                C0531k.i(drawable, e0Var2, this.f7752a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        e0 e0Var = this.f7754c;
        if (e0Var != null) {
            return e0Var.f7658a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        e0 e0Var = this.f7754c;
        if (e0Var != null) {
            return e0Var.f7659b;
        }
        return null;
    }

    boolean f() {
        return !(this.f7752a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i6) {
        int iM;
        g0 g0VarU = g0.u(this.f7752a.getContext(), attributeSet, d.j.f14601P, i6, 0);
        ImageView imageView = this.f7752a;
        androidx.core.view.X.U(imageView, imageView.getContext(), d.j.f14601P, attributeSet, g0VarU.q(), i6, 0);
        try {
            Drawable drawable = this.f7752a.getDrawable();
            if (drawable == null && (iM = g0VarU.m(d.j.f14605Q, -1)) != -1 && (drawable = AbstractC1424a.b(this.f7752a.getContext(), iM)) != null) {
                this.f7752a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                O.a(drawable);
            }
            if (g0VarU.r(d.j.f14609R)) {
                androidx.core.widget.e.c(this.f7752a, g0VarU.c(d.j.f14609R));
            }
            if (g0VarU.r(d.j.f14613S)) {
                androidx.core.widget.e.d(this.f7752a, O.d(g0VarU.j(d.j.f14613S, -1), null));
            }
            g0VarU.w();
        } catch (Throwable th) {
            g0VarU.w();
            throw th;
        }
    }

    void h(Drawable drawable) {
        this.f7756e = drawable.getLevel();
    }

    public void i(int i6) {
        if (i6 != 0) {
            Drawable drawableB = AbstractC1424a.b(this.f7752a.getContext(), i6);
            if (drawableB != null) {
                O.a(drawableB);
            }
            this.f7752a.setImageDrawable(drawableB);
        } else {
            this.f7752a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f7754c == null) {
            this.f7754c = new e0();
        }
        e0 e0Var = this.f7754c;
        e0Var.f7658a = colorStateList;
        e0Var.f7661d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f7754c == null) {
            this.f7754c = new e0();
        }
        e0 e0Var = this.f7754c;
        e0Var.f7659b = mode;
        e0Var.f7660c = true;
        c();
    }
}
