package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.content.res.f;
import java.lang.ref.WeakReference;
import v.AbstractC1993c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class C {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f7357a;

    /* renamed from: b, reason: collision with root package name */
    private e0 f7358b;

    /* renamed from: c, reason: collision with root package name */
    private e0 f7359c;

    /* renamed from: d, reason: collision with root package name */
    private e0 f7360d;

    /* renamed from: e, reason: collision with root package name */
    private e0 f7361e;

    /* renamed from: f, reason: collision with root package name */
    private e0 f7362f;

    /* renamed from: g, reason: collision with root package name */
    private e0 f7363g;

    /* renamed from: h, reason: collision with root package name */
    private e0 f7364h;

    /* renamed from: i, reason: collision with root package name */
    private final E f7365i;

    /* renamed from: j, reason: collision with root package name */
    private int f7366j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f7367k = -1;

    /* renamed from: l, reason: collision with root package name */
    private Typeface f7368l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f7369m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ TextView f7374m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Typeface f7375n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f7376o;

        b(TextView textView, Typeface typeface, int i6) {
            this.f7374m = textView;
            this.f7375n = typeface;
            this.f7376o = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7374m.setTypeface(this.f7375n, this.f7376o);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class c {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class d {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i6, int i7, int i8, int i9) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
        }

        static void c(TextView textView, int[] iArr, int i6) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class e {
        static Typeface a(Typeface typeface, int i6, boolean z6) {
            return Typeface.create(typeface, i6, z6);
        }
    }

    C(TextView textView) {
        this.f7357a = textView;
        this.f7365i = new E(textView);
    }

    private void B(int i6, float f6) {
        this.f7365i.t(i6, f6);
    }

    private void C(Context context, g0 g0Var) {
        String strN;
        this.f7366j = g0Var.j(d.j.f14560E2, this.f7366j);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            int iJ = g0Var.j(d.j.f14572H2, -1);
            this.f7367k = iJ;
            if (iJ != -1) {
                this.f7366j &= 2;
            }
        }
        if (!g0Var.r(d.j.f14568G2) && !g0Var.r(d.j.f14576I2)) {
            if (g0Var.r(d.j.f14556D2)) {
                this.f7369m = false;
                int iJ2 = g0Var.j(d.j.f14556D2, 1);
                if (iJ2 == 1) {
                    this.f7368l = Typeface.SANS_SERIF;
                    return;
                } else if (iJ2 == 2) {
                    this.f7368l = Typeface.SERIF;
                    return;
                } else {
                    if (iJ2 != 3) {
                        return;
                    }
                    this.f7368l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f7368l = null;
        int i7 = g0Var.r(d.j.f14576I2) ? d.j.f14576I2 : d.j.f14568G2;
        int i8 = this.f7367k;
        int i9 = this.f7366j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceI = g0Var.i(i7, this.f7366j, new a(i8, i9, new WeakReference(this.f7357a)));
                if (typefaceI != null) {
                    if (i6 < 28 || this.f7367k == -1) {
                        this.f7368l = typefaceI;
                    } else {
                        this.f7368l = e.a(Typeface.create(typefaceI, 0), this.f7367k, (this.f7366j & 2) != 0);
                    }
                }
                this.f7369m = this.f7368l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f7368l != null || (strN = g0Var.n(i7)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f7367k == -1) {
            this.f7368l = Typeface.create(strN, this.f7366j);
        } else {
            this.f7368l = e.a(Typeface.create(strN, 0), this.f7367k, (this.f7366j & 2) != 0);
        }
    }

    private void a(Drawable drawable, e0 e0Var) {
        if (drawable == null || e0Var == null) {
            return;
        }
        C0531k.i(drawable, e0Var, this.f7357a.getDrawableState());
    }

    private static e0 d(Context context, C0531k c0531k, int i6) {
        ColorStateList colorStateListF = c0531k.f(context, i6);
        if (colorStateListF == null) {
            return null;
        }
        e0 e0Var = new e0();
        e0Var.f7661d = true;
        e0Var.f7658a = colorStateListF;
        return e0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f7357a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f7357a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f7357a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f7357a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f7357a.getCompoundDrawables();
        TextView textView2 = this.f7357a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        e0 e0Var = this.f7364h;
        this.f7358b = e0Var;
        this.f7359c = e0Var;
        this.f7360d = e0Var;
        this.f7361e = e0Var;
        this.f7362f = e0Var;
        this.f7363g = e0Var;
    }

    void A(int i6, float f6) {
        if (r0.f7764c || l()) {
            return;
        }
        B(i6, f6);
    }

    void b() {
        if (this.f7358b != null || this.f7359c != null || this.f7360d != null || this.f7361e != null) {
            Drawable[] compoundDrawables = this.f7357a.getCompoundDrawables();
            a(compoundDrawables[0], this.f7358b);
            a(compoundDrawables[1], this.f7359c);
            a(compoundDrawables[2], this.f7360d);
            a(compoundDrawables[3], this.f7361e);
        }
        if (this.f7362f == null && this.f7363g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f7357a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f7362f);
        a(compoundDrawablesRelative[2], this.f7363g);
    }

    void c() {
        this.f7365i.a();
    }

    int e() {
        return this.f7365i.f();
    }

    int f() {
        return this.f7365i.g();
    }

    int g() {
        return this.f7365i.h();
    }

    int[] h() {
        return this.f7365i.i();
    }

    int i() {
        return this.f7365i.j();
    }

    ColorStateList j() {
        e0 e0Var = this.f7364h;
        if (e0Var != null) {
            return e0Var.f7658a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        e0 e0Var = this.f7364h;
        if (e0Var != null) {
            return e0Var.f7659b;
        }
        return null;
    }

    boolean l() {
        return this.f7365i.n();
    }

    void m(AttributeSet attributeSet, int i6) {
        boolean zA;
        boolean z6;
        String strN;
        String strN2;
        boolean z7;
        int iA;
        float fE;
        Context context = this.f7357a.getContext();
        C0531k c0531kB = C0531k.b();
        g0 g0VarU = g0.u(context, attributeSet, d.j.f14637Y, i6, 0);
        TextView textView = this.f7357a;
        androidx.core.view.X.U(textView, textView.getContext(), d.j.f14637Y, attributeSet, g0VarU.q(), i6, 0);
        int iM = g0VarU.m(d.j.f14641Z, -1);
        if (g0VarU.r(d.j.f14656c0)) {
            this.f7358b = d(context, c0531kB, g0VarU.m(d.j.f14656c0, 0));
        }
        if (g0VarU.r(d.j.f14646a0)) {
            this.f7359c = d(context, c0531kB, g0VarU.m(d.j.f14646a0, 0));
        }
        if (g0VarU.r(d.j.f14661d0)) {
            this.f7360d = d(context, c0531kB, g0VarU.m(d.j.f14661d0, 0));
        }
        if (g0VarU.r(d.j.f14651b0)) {
            this.f7361e = d(context, c0531kB, g0VarU.m(d.j.f14651b0, 0));
        }
        if (g0VarU.r(d.j.f14666e0)) {
            this.f7362f = d(context, c0531kB, g0VarU.m(d.j.f14666e0, 0));
        }
        if (g0VarU.r(d.j.f14671f0)) {
            this.f7363g = d(context, c0531kB, g0VarU.m(d.j.f14671f0, 0));
        }
        g0VarU.w();
        boolean z8 = this.f7357a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iM != -1) {
            g0 g0VarS = g0.s(context, iM, d.j.f14548B2);
            if (z8 || !g0VarS.r(d.j.f14584K2)) {
                zA = false;
                z6 = false;
            } else {
                zA = g0VarS.a(d.j.f14584K2, false);
                z6 = true;
            }
            C(context, g0VarS);
            int i7 = Build.VERSION.SDK_INT;
            strN2 = g0VarS.r(d.j.f14588L2) ? g0VarS.n(d.j.f14588L2) : null;
            strN = (i7 < 26 || !g0VarS.r(d.j.f14580J2)) ? null : g0VarS.n(d.j.f14580J2);
            g0VarS.w();
        } else {
            zA = false;
            z6 = false;
            strN = null;
            strN2 = null;
        }
        g0 g0VarU2 = g0.u(context, attributeSet, d.j.f14548B2, i6, 0);
        if (z8 || !g0VarU2.r(d.j.f14584K2)) {
            z7 = z6;
        } else {
            zA = g0VarU2.a(d.j.f14584K2, false);
            z7 = true;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (g0VarU2.r(d.j.f14588L2)) {
            strN2 = g0VarU2.n(d.j.f14588L2);
        }
        if (i8 >= 26 && g0VarU2.r(d.j.f14580J2)) {
            strN = g0VarU2.n(d.j.f14580J2);
        }
        if (i8 >= 28 && g0VarU2.r(d.j.f14552C2) && g0VarU2.e(d.j.f14552C2, -1) == 0) {
            this.f7357a.setTextSize(0, 0.0f);
        }
        C(context, g0VarU2);
        g0VarU2.w();
        if (!z8 && z7) {
            s(zA);
        }
        Typeface typeface = this.f7368l;
        if (typeface != null) {
            if (this.f7367k == -1) {
                this.f7357a.setTypeface(typeface, this.f7366j);
            } else {
                this.f7357a.setTypeface(typeface);
            }
        }
        if (strN != null) {
            d.d(this.f7357a, strN);
        }
        if (strN2 != null) {
            c.b(this.f7357a, c.a(strN2));
        }
        this.f7365i.o(attributeSet, i6);
        if (r0.f7764c && this.f7365i.j() != 0) {
            int[] iArrI = this.f7365i.i();
            if (iArrI.length > 0) {
                if (d.a(this.f7357a) != -1.0f) {
                    d.b(this.f7357a, this.f7365i.g(), this.f7365i.f(), this.f7365i.h(), 0);
                } else {
                    d.c(this.f7357a, iArrI, 0);
                }
            }
        }
        g0 g0VarT = g0.t(context, attributeSet, d.j.f14676g0);
        int iM2 = g0VarT.m(d.j.f14716o0, -1);
        Drawable drawableC = iM2 != -1 ? c0531kB.c(context, iM2) : null;
        int iM3 = g0VarT.m(d.j.f14741t0, -1);
        Drawable drawableC2 = iM3 != -1 ? c0531kB.c(context, iM3) : null;
        int iM4 = g0VarT.m(d.j.f14721p0, -1);
        Drawable drawableC3 = iM4 != -1 ? c0531kB.c(context, iM4) : null;
        int iM5 = g0VarT.m(d.j.f14706m0, -1);
        Drawable drawableC4 = iM5 != -1 ? c0531kB.c(context, iM5) : null;
        int iM6 = g0VarT.m(d.j.f14726q0, -1);
        Drawable drawableC5 = iM6 != -1 ? c0531kB.c(context, iM6) : null;
        int iM7 = g0VarT.m(d.j.f14711n0, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iM7 != -1 ? c0531kB.c(context, iM7) : null);
        if (g0VarT.r(d.j.f14731r0)) {
            androidx.core.widget.i.f(this.f7357a, g0VarT.c(d.j.f14731r0));
        }
        if (g0VarT.r(d.j.f14736s0)) {
            androidx.core.widget.i.g(this.f7357a, O.d(g0VarT.j(d.j.f14736s0, -1), null));
        }
        int iE = g0VarT.e(d.j.f14751v0, -1);
        int iE2 = g0VarT.e(d.j.f14756w0, -1);
        if (g0VarT.r(d.j.f14761x0)) {
            TypedValue typedValueV = g0VarT.v(d.j.f14761x0);
            if (typedValueV == null || typedValueV.type != 5) {
                fE = g0VarT.e(d.j.f14761x0, -1);
                iA = -1;
            } else {
                iA = r.i.a(typedValueV.data);
                fE = TypedValue.complexToFloat(typedValueV.data);
            }
        } else {
            iA = -1;
            fE = -1.0f;
        }
        g0VarT.w();
        if (iE != -1) {
            androidx.core.widget.i.h(this.f7357a, iE);
        }
        if (iE2 != -1) {
            androidx.core.widget.i.i(this.f7357a, iE2);
        }
        if (fE != -1.0f) {
            if (iA == -1) {
                androidx.core.widget.i.j(this.f7357a, (int) fE);
            } else {
                androidx.core.widget.i.k(this.f7357a, iA, fE);
            }
        }
    }

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f7369m) {
            this.f7368l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f7366j));
                } else {
                    textView.setTypeface(typeface, this.f7366j);
                }
            }
        }
    }

    void o(boolean z6, int i6, int i7, int i8, int i9) {
        if (r0.f7764c) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i6) {
        String strN;
        g0 g0VarS = g0.s(context, i6, d.j.f14548B2);
        if (g0VarS.r(d.j.f14584K2)) {
            s(g0VarS.a(d.j.f14584K2, false));
        }
        int i7 = Build.VERSION.SDK_INT;
        if (g0VarS.r(d.j.f14552C2) && g0VarS.e(d.j.f14552C2, -1) == 0) {
            this.f7357a.setTextSize(0, 0.0f);
        }
        C(context, g0VarS);
        if (i7 >= 26 && g0VarS.r(d.j.f14580J2) && (strN = g0VarS.n(d.j.f14580J2)) != null) {
            d.d(this.f7357a, strN);
        }
        g0VarS.w();
        Typeface typeface = this.f7368l;
        if (typeface != null) {
            this.f7357a.setTypeface(typeface, this.f7366j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        AbstractC1993c.f(editorInfo, textView.getText());
    }

    void s(boolean z6) {
        this.f7357a.setAllCaps(z6);
    }

    void t(int i6, int i7, int i8, int i9) {
        this.f7365i.p(i6, i7, i8, i9);
    }

    void u(int[] iArr, int i6) {
        this.f7365i.q(iArr, i6);
    }

    void v(int i6) {
        this.f7365i.r(i6);
    }

    void w(ColorStateList colorStateList) {
        if (this.f7364h == null) {
            this.f7364h = new e0();
        }
        e0 e0Var = this.f7364h;
        e0Var.f7658a = colorStateList;
        e0Var.f7661d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f7364h == null) {
            this.f7364h = new e0();
        }
        e0 e0Var = this.f7364h;
        e0Var.f7659b = mode;
        e0Var.f7660c = mode != null;
        z();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends f.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7370a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7371b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f7372c;

        a(int i6, int i7, WeakReference weakReference) {
            this.f7370a = i6;
            this.f7371b = i7;
            this.f7372c = weakReference;
        }

        @Override // androidx.core.content.res.f.e
        public void g(Typeface typeface) {
            int i6;
            if (Build.VERSION.SDK_INT >= 28 && (i6 = this.f7370a) != -1) {
                typeface = e.a(typeface, i6, (this.f7371b & 2) != 0);
            }
            C.this.n(this.f7372c, typeface);
        }

        @Override // androidx.core.content.res.f.e
        public void f(int i6) {
        }
    }
}
