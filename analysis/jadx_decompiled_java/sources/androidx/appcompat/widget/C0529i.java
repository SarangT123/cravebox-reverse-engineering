package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import e.AbstractC1424a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0529i {

    /* renamed from: a, reason: collision with root package name */
    private final CheckedTextView f7678a;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f7679b = null;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f7680c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7681d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7682e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f7683f;

    C0529i(CheckedTextView checkedTextView) {
        this.f7678a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f7678a);
        if (drawableA != null) {
            if (this.f7681d || this.f7682e) {
                Drawable drawableMutate = androidx.core.graphics.drawable.a.j(drawableA).mutate();
                if (this.f7681d) {
                    androidx.core.graphics.drawable.a.g(drawableMutate, this.f7679b);
                }
                if (this.f7682e) {
                    androidx.core.graphics.drawable.a.h(drawableMutate, this.f7680c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f7678a.getDrawableState());
                }
                this.f7678a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f7679b;
    }

    PorterDuff.Mode c() {
        return this.f7680c;
    }

    void d(AttributeSet attributeSet, int i6) {
        int iM;
        int iM2;
        g0 g0VarU = g0.u(this.f7678a.getContext(), attributeSet, d.j.f14602P0, i6, 0);
        CheckedTextView checkedTextView = this.f7678a;
        androidx.core.view.X.U(checkedTextView, checkedTextView.getContext(), d.j.f14602P0, attributeSet, g0VarU.q(), i6, 0);
        try {
            if (g0VarU.r(d.j.f14610R0) && (iM2 = g0VarU.m(d.j.f14610R0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f7678a;
                    checkedTextView2.setCheckMarkDrawable(AbstractC1424a.b(checkedTextView2.getContext(), iM2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (g0VarU.r(d.j.f14606Q0) && (iM = g0VarU.m(d.j.f14606Q0, 0)) != 0) {
                CheckedTextView checkedTextView3 = this.f7678a;
                checkedTextView3.setCheckMarkDrawable(AbstractC1424a.b(checkedTextView3.getContext(), iM));
            }
            if (g0VarU.r(d.j.f14614S0)) {
                androidx.core.widget.b.b(this.f7678a, g0VarU.c(d.j.f14614S0));
            }
            if (g0VarU.r(d.j.f14618T0)) {
                androidx.core.widget.b.c(this.f7678a, O.d(g0VarU.j(d.j.f14618T0, -1), null));
            }
            g0VarU.w();
        } catch (Throwable th) {
            g0VarU.w();
            throw th;
        }
    }

    void e() {
        if (this.f7683f) {
            this.f7683f = false;
        } else {
            this.f7683f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f7679b = colorStateList;
        this.f7681d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f7680c = mode;
        this.f7682e = true;
        a();
    }
}
