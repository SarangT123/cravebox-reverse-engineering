package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.core.view.AbstractC0563i0;
import androidx.core.view.C0559g0;
import d.AbstractC1343a;
import d.AbstractC1347e;
import e.AbstractC1424a;
import i.C1571a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class k0 implements J {

    /* renamed from: a, reason: collision with root package name */
    Toolbar f7701a;

    /* renamed from: b, reason: collision with root package name */
    private int f7702b;

    /* renamed from: c, reason: collision with root package name */
    private View f7703c;

    /* renamed from: d, reason: collision with root package name */
    private View f7704d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f7705e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f7706f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f7707g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7708h;

    /* renamed from: i, reason: collision with root package name */
    CharSequence f7709i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f7710j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f7711k;

    /* renamed from: l, reason: collision with root package name */
    Window.Callback f7712l;

    /* renamed from: m, reason: collision with root package name */
    boolean f7713m;

    /* renamed from: n, reason: collision with root package name */
    private C0523c f7714n;

    /* renamed from: o, reason: collision with root package name */
    private int f7715o;

    /* renamed from: p, reason: collision with root package name */
    private int f7716p;

    /* renamed from: q, reason: collision with root package name */
    private Drawable f7717q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements View.OnClickListener {

        /* renamed from: m, reason: collision with root package name */
        final C1571a f7718m;

        a() {
            this.f7718m = new C1571a(k0.this.f7701a.getContext(), 0, R.id.home, 0, 0, k0.this.f7709i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            k0 k0Var = k0.this;
            Window.Callback callback = k0Var.f7712l;
            if (callback == null || !k0Var.f7713m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f7718m);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractC0563i0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7720a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7721b;

        b(int i6) {
            this.f7721b = i6;
        }

        @Override // androidx.core.view.AbstractC0563i0, androidx.core.view.InterfaceC0561h0
        public void a(View view) {
            this.f7720a = true;
        }

        @Override // androidx.core.view.InterfaceC0561h0
        public void b(View view) {
            if (this.f7720a) {
                return;
            }
            k0.this.f7701a.setVisibility(this.f7721b);
        }

        @Override // androidx.core.view.AbstractC0563i0, androidx.core.view.InterfaceC0561h0
        public void c(View view) {
            k0.this.f7701a.setVisibility(0);
        }
    }

    public k0(Toolbar toolbar, boolean z6) {
        this(toolbar, z6, d.h.f14523a, AbstractC1347e.f14460n);
    }

    private void G(CharSequence charSequence) {
        this.f7709i = charSequence;
        if ((this.f7702b & 8) != 0) {
            this.f7701a.setTitle(charSequence);
            if (this.f7708h) {
                androidx.core.view.X.Z(this.f7701a.getRootView(), charSequence);
            }
        }
    }

    private void H() {
        if ((this.f7702b & 4) != 0) {
            if (TextUtils.isEmpty(this.f7711k)) {
                this.f7701a.setNavigationContentDescription(this.f7716p);
            } else {
                this.f7701a.setNavigationContentDescription(this.f7711k);
            }
        }
    }

    private void I() {
        if ((this.f7702b & 4) == 0) {
            this.f7701a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f7701a;
        Drawable drawable = this.f7707g;
        if (drawable == null) {
            drawable = this.f7717q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void J() {
        Drawable drawable;
        int i6 = this.f7702b;
        if ((i6 & 2) == 0) {
            drawable = null;
        } else if ((i6 & 1) == 0 || (drawable = this.f7706f) == null) {
            drawable = this.f7705e;
        }
        this.f7701a.setLogo(drawable);
    }

    private int x() {
        if (this.f7701a.getNavigationIcon() == null) {
            return 11;
        }
        this.f7717q = this.f7701a.getNavigationIcon();
        return 15;
    }

    public void A(Drawable drawable) {
        this.f7706f = drawable;
        J();
    }

    public void B(int i6) {
        C(i6 == 0 ? null : getContext().getString(i6));
    }

    public void C(CharSequence charSequence) {
        this.f7711k = charSequence;
        H();
    }

    public void D(Drawable drawable) {
        this.f7707g = drawable;
        I();
    }

    public void E(CharSequence charSequence) {
        this.f7710j = charSequence;
        if ((this.f7702b & 8) != 0) {
            this.f7701a.setSubtitle(charSequence);
        }
    }

    public void F(CharSequence charSequence) {
        this.f7708h = true;
        G(charSequence);
    }

    @Override // androidx.appcompat.widget.J
    public void a(Menu menu, j.a aVar) {
        if (this.f7714n == null) {
            C0523c c0523c = new C0523c(this.f7701a.getContext());
            this.f7714n = c0523c;
            c0523c.p(d.f.f14485g);
        }
        this.f7714n.f(aVar);
        this.f7701a.K((androidx.appcompat.view.menu.e) menu, this.f7714n);
    }

    @Override // androidx.appcompat.widget.J
    public boolean b() {
        return this.f7701a.B();
    }

    @Override // androidx.appcompat.widget.J
    public void c() {
        this.f7713m = true;
    }

    @Override // androidx.appcompat.widget.J
    public void collapseActionView() {
        this.f7701a.e();
    }

    @Override // androidx.appcompat.widget.J
    public boolean d() {
        return this.f7701a.d();
    }

    @Override // androidx.appcompat.widget.J
    public boolean e() {
        return this.f7701a.A();
    }

    @Override // androidx.appcompat.widget.J
    public boolean f() {
        return this.f7701a.w();
    }

    @Override // androidx.appcompat.widget.J
    public boolean g() {
        return this.f7701a.Q();
    }

    @Override // androidx.appcompat.widget.J
    public Context getContext() {
        return this.f7701a.getContext();
    }

    @Override // androidx.appcompat.widget.J
    public CharSequence getTitle() {
        return this.f7701a.getTitle();
    }

    @Override // androidx.appcompat.widget.J
    public void h() {
        this.f7701a.f();
    }

    @Override // androidx.appcompat.widget.J
    public void i(a0 a0Var) {
        View view = this.f7703c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f7701a;
            if (parent == toolbar) {
                toolbar.removeView(this.f7703c);
            }
        }
        this.f7703c = a0Var;
    }

    @Override // androidx.appcompat.widget.J
    public boolean j() {
        return this.f7701a.v();
    }

    @Override // androidx.appcompat.widget.J
    public void k(int i6) {
        View view;
        int i7 = this.f7702b ^ i6;
        this.f7702b = i6;
        if (i7 != 0) {
            if ((i7 & 4) != 0) {
                if ((i6 & 4) != 0) {
                    H();
                }
                I();
            }
            if ((i7 & 3) != 0) {
                J();
            }
            if ((i7 & 8) != 0) {
                if ((i6 & 8) != 0) {
                    this.f7701a.setTitle(this.f7709i);
                    this.f7701a.setSubtitle(this.f7710j);
                } else {
                    this.f7701a.setTitle((CharSequence) null);
                    this.f7701a.setSubtitle((CharSequence) null);
                }
            }
            if ((i7 & 16) == 0 || (view = this.f7704d) == null) {
                return;
            }
            if ((i6 & 16) != 0) {
                this.f7701a.addView(view);
            } else {
                this.f7701a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.J
    public Menu l() {
        return this.f7701a.getMenu();
    }

    @Override // androidx.appcompat.widget.J
    public void m(int i6) {
        A(i6 != 0 ? AbstractC1424a.b(getContext(), i6) : null);
    }

    @Override // androidx.appcompat.widget.J
    public int n() {
        return this.f7715o;
    }

    @Override // androidx.appcompat.widget.J
    public C0559g0 o(int i6, long j6) {
        return androidx.core.view.X.c(this.f7701a).b(i6 == 0 ? 1.0f : 0.0f).e(j6).g(new b(i6));
    }

    @Override // androidx.appcompat.widget.J
    public void p(j.a aVar, e.a aVar2) {
        this.f7701a.L(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.J
    public void q(int i6) {
        this.f7701a.setVisibility(i6);
    }

    @Override // androidx.appcompat.widget.J
    public ViewGroup r() {
        return this.f7701a;
    }

    @Override // androidx.appcompat.widget.J
    public void setIcon(int i6) {
        setIcon(i6 != 0 ? AbstractC1424a.b(getContext(), i6) : null);
    }

    @Override // androidx.appcompat.widget.J
    public void setWindowCallback(Window.Callback callback) {
        this.f7712l = callback;
    }

    @Override // androidx.appcompat.widget.J
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f7708h) {
            return;
        }
        G(charSequence);
    }

    @Override // androidx.appcompat.widget.J
    public int t() {
        return this.f7702b;
    }

    @Override // androidx.appcompat.widget.J
    public void u() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.J
    public void v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.J
    public void w(boolean z6) {
        this.f7701a.setCollapsible(z6);
    }

    public void y(View view) {
        View view2 = this.f7704d;
        if (view2 != null && (this.f7702b & 16) != 0) {
            this.f7701a.removeView(view2);
        }
        this.f7704d = view;
        if (view == null || (this.f7702b & 16) == 0) {
            return;
        }
        this.f7701a.addView(view);
    }

    public void z(int i6) {
        if (i6 == this.f7716p) {
            return;
        }
        this.f7716p = i6;
        if (TextUtils.isEmpty(this.f7701a.getNavigationContentDescription())) {
            B(this.f7716p);
        }
    }

    public k0(Toolbar toolbar, boolean z6, int i6, int i7) {
        Drawable drawable;
        this.f7715o = 0;
        this.f7716p = 0;
        this.f7701a = toolbar;
        this.f7709i = toolbar.getTitle();
        this.f7710j = toolbar.getSubtitle();
        this.f7708h = this.f7709i != null;
        this.f7707g = toolbar.getNavigationIcon();
        g0 g0VarU = g0.u(toolbar.getContext(), null, d.j.f14645a, AbstractC1343a.f14386c, 0);
        this.f7717q = g0VarU.f(d.j.f14700l);
        if (z6) {
            CharSequence charSequenceO = g0VarU.o(d.j.f14730r);
            if (!TextUtils.isEmpty(charSequenceO)) {
                F(charSequenceO);
            }
            CharSequence charSequenceO2 = g0VarU.o(d.j.f14720p);
            if (!TextUtils.isEmpty(charSequenceO2)) {
                E(charSequenceO2);
            }
            Drawable drawableF = g0VarU.f(d.j.f14710n);
            if (drawableF != null) {
                A(drawableF);
            }
            Drawable drawableF2 = g0VarU.f(d.j.f14705m);
            if (drawableF2 != null) {
                setIcon(drawableF2);
            }
            if (this.f7707g == null && (drawable = this.f7717q) != null) {
                D(drawable);
            }
            k(g0VarU.j(d.j.f14680h, 0));
            int iM = g0VarU.m(d.j.f14675g, 0);
            if (iM != 0) {
                y(LayoutInflater.from(this.f7701a.getContext()).inflate(iM, (ViewGroup) this.f7701a, false));
                k(this.f7702b | 16);
            }
            int iL = g0VarU.l(d.j.f14690j, 0);
            if (iL > 0) {
                ViewGroup.LayoutParams layoutParams = this.f7701a.getLayoutParams();
                layoutParams.height = iL;
                this.f7701a.setLayoutParams(layoutParams);
            }
            int iD = g0VarU.d(d.j.f14670f, -1);
            int iD2 = g0VarU.d(d.j.f14665e, -1);
            if (iD >= 0 || iD2 >= 0) {
                this.f7701a.J(Math.max(iD, 0), Math.max(iD2, 0));
            }
            int iM2 = g0VarU.m(d.j.f14735s, 0);
            if (iM2 != 0) {
                Toolbar toolbar2 = this.f7701a;
                toolbar2.N(toolbar2.getContext(), iM2);
            }
            int iM3 = g0VarU.m(d.j.f14725q, 0);
            if (iM3 != 0) {
                Toolbar toolbar3 = this.f7701a;
                toolbar3.M(toolbar3.getContext(), iM3);
            }
            int iM4 = g0VarU.m(d.j.f14715o, 0);
            if (iM4 != 0) {
                this.f7701a.setPopupTheme(iM4);
            }
        } else {
            this.f7702b = x();
        }
        g0VarU.w();
        z(i6);
        this.f7711k = this.f7701a.getNavigationContentDescription();
        this.f7701a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.J
    public void setIcon(Drawable drawable) {
        this.f7705e = drawable;
        J();
    }

    @Override // androidx.appcompat.widget.J
    public void s(boolean z6) {
    }
}
