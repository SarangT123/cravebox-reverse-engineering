package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0539t extends PopupWindow {

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f7769b = false;

    /* renamed from: a, reason: collision with root package name */
    private boolean f7770a;

    public C0539t(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        a(context, attributeSet, i6, i7);
    }

    private void a(Context context, AttributeSet attributeSet, int i6, int i7) {
        g0 g0VarU = g0.u(context, attributeSet, d.j.f14639Y1, i6, i7);
        if (g0VarU.r(d.j.f14648a2)) {
            b(g0VarU.a(d.j.f14648a2, false));
        }
        setBackgroundDrawable(g0VarU.f(d.j.f14643Z1));
        g0VarU.w();
    }

    private void b(boolean z6) {
        if (f7769b) {
            this.f7770a = z6;
        } else {
            androidx.core.widget.h.a(this, z6);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i6, int i7) {
        if (f7769b && this.f7770a) {
            i7 -= view.getHeight();
        }
        super.showAsDropDown(view, i6, i7);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i6, int i7, int i8, int i9) {
        if (f7769b && this.f7770a) {
            i7 -= view.getHeight();
        }
        super.update(view, i6, i7, i8, i9);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i6, int i7, int i8) {
        if (f7769b && this.f7770a) {
            i7 -= view.getHeight();
        }
        super.showAsDropDown(view, i6, i7, i8);
    }
}
