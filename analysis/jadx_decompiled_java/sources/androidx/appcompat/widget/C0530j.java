package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import e.AbstractC1424a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0530j {

    /* renamed from: a, reason: collision with root package name */
    private final CompoundButton f7685a;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f7686b = null;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f7687c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7688d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7689e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f7690f;

    C0530j(CompoundButton compoundButton) {
        this.f7685a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f7685a);
        if (drawableA != null) {
            if (this.f7688d || this.f7689e) {
                Drawable drawableMutate = androidx.core.graphics.drawable.a.j(drawableA).mutate();
                if (this.f7688d) {
                    androidx.core.graphics.drawable.a.g(drawableMutate, this.f7686b);
                }
                if (this.f7689e) {
                    androidx.core.graphics.drawable.a.h(drawableMutate, this.f7687c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f7685a.getDrawableState());
                }
                this.f7685a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f7686b;
    }

    PorterDuff.Mode c() {
        return this.f7687c;
    }

    void d(AttributeSet attributeSet, int i6) {
        int iM;
        int iM2;
        g0 g0VarU = g0.u(this.f7685a.getContext(), attributeSet, d.j.f14622U0, i6, 0);
        CompoundButton compoundButton = this.f7685a;
        androidx.core.view.X.U(compoundButton, compoundButton.getContext(), d.j.f14622U0, attributeSet, g0VarU.q(), i6, 0);
        try {
            if (g0VarU.r(d.j.f14630W0) && (iM2 = g0VarU.m(d.j.f14630W0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f7685a;
                    compoundButton2.setButtonDrawable(AbstractC1424a.b(compoundButton2.getContext(), iM2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (g0VarU.r(d.j.f14626V0) && (iM = g0VarU.m(d.j.f14626V0, 0)) != 0) {
                CompoundButton compoundButton3 = this.f7685a;
                compoundButton3.setButtonDrawable(AbstractC1424a.b(compoundButton3.getContext(), iM));
            }
            if (g0VarU.r(d.j.f14634X0)) {
                androidx.core.widget.c.b(this.f7685a, g0VarU.c(d.j.f14634X0));
            }
            if (g0VarU.r(d.j.f14638Y0)) {
                androidx.core.widget.c.c(this.f7685a, O.d(g0VarU.j(d.j.f14638Y0, -1), null));
            }
            g0VarU.w();
        } catch (Throwable th) {
            g0VarU.w();
            throw th;
        }
    }

    void e() {
        if (this.f7690f) {
            this.f7690f = false;
        } else {
            this.f7690f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f7686b = colorStateList;
        this.f7688d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f7687c = mode;
        this.f7689e = true;
        a();
    }
}
