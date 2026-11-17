package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0525e {

    /* renamed from: a, reason: collision with root package name */
    private final View f7652a;

    /* renamed from: d, reason: collision with root package name */
    private e0 f7655d;

    /* renamed from: e, reason: collision with root package name */
    private e0 f7656e;

    /* renamed from: f, reason: collision with root package name */
    private e0 f7657f;

    /* renamed from: c, reason: collision with root package name */
    private int f7654c = -1;

    /* renamed from: b, reason: collision with root package name */
    private final C0531k f7653b = C0531k.b();

    C0525e(View view) {
        this.f7652a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f7657f == null) {
            this.f7657f = new e0();
        }
        e0 e0Var = this.f7657f;
        e0Var.a();
        ColorStateList colorStateListM = androidx.core.view.X.m(this.f7652a);
        if (colorStateListM != null) {
            e0Var.f7661d = true;
            e0Var.f7658a = colorStateListM;
        }
        PorterDuff.Mode modeN = androidx.core.view.X.n(this.f7652a);
        if (modeN != null) {
            e0Var.f7660c = true;
            e0Var.f7659b = modeN;
        }
        if (!e0Var.f7661d && !e0Var.f7660c) {
            return false;
        }
        C0531k.i(drawable, e0Var, this.f7652a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f7655d != null;
    }

    void b() {
        Drawable background = this.f7652a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            e0 e0Var = this.f7656e;
            if (e0Var != null) {
                C0531k.i(background, e0Var, this.f7652a.getDrawableState());
                return;
            }
            e0 e0Var2 = this.f7655d;
            if (e0Var2 != null) {
                C0531k.i(background, e0Var2, this.f7652a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        e0 e0Var = this.f7656e;
        if (e0Var != null) {
            return e0Var.f7658a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        e0 e0Var = this.f7656e;
        if (e0Var != null) {
            return e0Var.f7659b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i6) {
        g0 g0VarU = g0.u(this.f7652a.getContext(), attributeSet, d.j.f14744t3, i6, 0);
        View view = this.f7652a;
        androidx.core.view.X.U(view, view.getContext(), d.j.f14744t3, attributeSet, g0VarU.q(), i6, 0);
        try {
            if (g0VarU.r(d.j.f14749u3)) {
                this.f7654c = g0VarU.m(d.j.f14749u3, -1);
                ColorStateList colorStateListF = this.f7653b.f(this.f7652a.getContext(), this.f7654c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (g0VarU.r(d.j.f14754v3)) {
                androidx.core.view.X.b0(this.f7652a, g0VarU.c(d.j.f14754v3));
            }
            if (g0VarU.r(d.j.f14759w3)) {
                androidx.core.view.X.c0(this.f7652a, O.d(g0VarU.j(d.j.f14759w3, -1), null));
            }
            g0VarU.w();
        } catch (Throwable th) {
            g0VarU.w();
            throw th;
        }
    }

    void f(Drawable drawable) {
        this.f7654c = -1;
        h(null);
        b();
    }

    void g(int i6) {
        this.f7654c = i6;
        C0531k c0531k = this.f7653b;
        h(c0531k != null ? c0531k.f(this.f7652a.getContext(), i6) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f7655d == null) {
                this.f7655d = new e0();
            }
            e0 e0Var = this.f7655d;
            e0Var.f7658a = colorStateList;
            e0Var.f7661d = true;
        } else {
            this.f7655d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f7656e == null) {
            this.f7656e = new e0();
        }
        e0 e0Var = this.f7656e;
        e0Var.f7658a = colorStateList;
        e0Var.f7661d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f7656e == null) {
            this.f7656e = new e0();
        }
        e0 e0Var = this.f7656e;
        e0Var.f7659b = mode;
        e0Var.f7660c = true;
        b();
    }
}
