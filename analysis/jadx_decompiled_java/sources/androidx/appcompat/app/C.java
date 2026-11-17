package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.J;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC0563i0;
import androidx.core.view.C0559g0;
import androidx.core.view.InterfaceC0561h0;
import androidx.core.view.InterfaceC0565j0;
import androidx.core.view.X;
import d.AbstractC1343a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class C extends AbstractC0518a implements ActionBarOverlayLayout.d {

    /* renamed from: D, reason: collision with root package name */
    private static final Interpolator f6769D = new AccelerateInterpolator();

    /* renamed from: E, reason: collision with root package name */
    private static final Interpolator f6770E = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    Context f6774a;

    /* renamed from: b, reason: collision with root package name */
    private Context f6775b;

    /* renamed from: c, reason: collision with root package name */
    private Activity f6776c;

    /* renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f6777d;

    /* renamed from: e, reason: collision with root package name */
    ActionBarContainer f6778e;

    /* renamed from: f, reason: collision with root package name */
    J f6779f;

    /* renamed from: g, reason: collision with root package name */
    ActionBarContextView f6780g;

    /* renamed from: h, reason: collision with root package name */
    View f6781h;

    /* renamed from: k, reason: collision with root package name */
    private boolean f6784k;

    /* renamed from: l, reason: collision with root package name */
    d f6785l;

    /* renamed from: m, reason: collision with root package name */
    androidx.appcompat.view.b f6786m;

    /* renamed from: n, reason: collision with root package name */
    b.a f6787n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f6788o;

    /* renamed from: q, reason: collision with root package name */
    private boolean f6790q;

    /* renamed from: t, reason: collision with root package name */
    boolean f6793t;

    /* renamed from: u, reason: collision with root package name */
    boolean f6794u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f6795v;

    /* renamed from: x, reason: collision with root package name */
    androidx.appcompat.view.h f6797x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f6798y;

    /* renamed from: z, reason: collision with root package name */
    boolean f6799z;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f6782i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private int f6783j = -1;

    /* renamed from: p, reason: collision with root package name */
    private ArrayList f6789p = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    private int f6791r = 0;

    /* renamed from: s, reason: collision with root package name */
    boolean f6792s = true;

    /* renamed from: w, reason: collision with root package name */
    private boolean f6796w = true;

    /* renamed from: A, reason: collision with root package name */
    final InterfaceC0561h0 f6771A = new a();

    /* renamed from: B, reason: collision with root package name */
    final InterfaceC0561h0 f6772B = new b();

    /* renamed from: C, reason: collision with root package name */
    final InterfaceC0565j0 f6773C = new c();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends AbstractC0563i0 {
        a() {
        }

        @Override // androidx.core.view.InterfaceC0561h0
        public void b(View view) {
            View view2;
            C c6 = C.this;
            if (c6.f6792s && (view2 = c6.f6781h) != null) {
                view2.setTranslationY(0.0f);
                C.this.f6778e.setTranslationY(0.0f);
            }
            C.this.f6778e.setVisibility(8);
            C.this.f6778e.setTransitioning(false);
            C c7 = C.this;
            c7.f6797x = null;
            c7.w();
            ActionBarOverlayLayout actionBarOverlayLayout = C.this.f6777d;
            if (actionBarOverlayLayout != null) {
                X.T(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractC0563i0 {
        b() {
        }

        @Override // androidx.core.view.InterfaceC0561h0
        public void b(View view) {
            C c6 = C.this;
            c6.f6797x = null;
            c6.f6778e.requestLayout();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements InterfaceC0565j0 {
        c() {
        }

        @Override // androidx.core.view.InterfaceC0565j0
        public void a(View view) {
            ((View) C.this.f6778e.getParent()).invalidate();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public class d extends androidx.appcompat.view.b implements e.a {

        /* renamed from: o, reason: collision with root package name */
        private final Context f6803o;

        /* renamed from: p, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f6804p;

        /* renamed from: q, reason: collision with root package name */
        private b.a f6805q;

        /* renamed from: r, reason: collision with root package name */
        private WeakReference f6806r;

        public d(Context context, b.a aVar) {
            this.f6803o = context;
            this.f6805q = aVar;
            androidx.appcompat.view.menu.e eVarT = new androidx.appcompat.view.menu.e(context).T(1);
            this.f6804p = eVarT;
            eVarT.S(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            b.a aVar = this.f6805q;
            if (aVar != null) {
                return aVar.d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f6805q == null) {
                return;
            }
            k();
            C.this.f6780g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            C c6 = C.this;
            if (c6.f6785l != this) {
                return;
            }
            if (C.v(c6.f6793t, c6.f6794u, false)) {
                this.f6805q.a(this);
            } else {
                C c7 = C.this;
                c7.f6786m = this;
                c7.f6787n = this.f6805q;
            }
            this.f6805q = null;
            C.this.u(false);
            C.this.f6780g.g();
            C c8 = C.this;
            c8.f6777d.setHideOnContentScrollEnabled(c8.f6799z);
            C.this.f6785l = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference weakReference = this.f6806r;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f6804p;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f6803o);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return C.this.f6780g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return C.this.f6780g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (C.this.f6785l != this) {
                return;
            }
            this.f6804p.e0();
            try {
                this.f6805q.c(this, this.f6804p);
            } finally {
                this.f6804p.d0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return C.this.f6780g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            C.this.f6780g.setCustomView(view);
            this.f6806r = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i6) {
            o(C.this.f6774a.getResources().getString(i6));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            C.this.f6780g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i6) {
            r(C.this.f6774a.getResources().getString(i6));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            C.this.f6780g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z6) {
            super.s(z6);
            C.this.f6780g.setTitleOptional(z6);
        }

        public boolean t() {
            this.f6804p.e0();
            try {
                return this.f6805q.b(this, this.f6804p);
            } finally {
                this.f6804p.d0();
            }
        }
    }

    public C(Activity activity, boolean z6) {
        this.f6776c = activity;
        View decorView = activity.getWindow().getDecorView();
        C(decorView);
        if (z6) {
            return;
        }
        this.f6781h = decorView.findViewById(R.id.content);
    }

    private void B() {
        if (this.f6795v) {
            this.f6795v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f6777d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            L(false);
        }
    }

    private void C(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(d.f.f14494p);
        this.f6777d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f6779f = z(view.findViewById(d.f.f14479a));
        this.f6780g = (ActionBarContextView) view.findViewById(d.f.f14484f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(d.f.f14481c);
        this.f6778e = actionBarContainer;
        J j6 = this.f6779f;
        if (j6 == null || this.f6780g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f6774a = j6.getContext();
        boolean z6 = (this.f6779f.t() & 4) != 0;
        if (z6) {
            this.f6784k = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f6774a);
        I(aVarB.a() || z6);
        G(aVarB.e());
        TypedArray typedArrayObtainStyledAttributes = this.f6774a.obtainStyledAttributes(null, d.j.f14645a, AbstractC1343a.f14386c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(d.j.f14695k, false)) {
            H(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.j.f14685i, 0);
        if (dimensionPixelSize != 0) {
            F(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void G(boolean z6) {
        this.f6790q = z6;
        if (z6) {
            this.f6778e.setTabContainer(null);
            this.f6779f.i(null);
        } else {
            this.f6779f.i(null);
            this.f6778e.setTabContainer(null);
        }
        boolean z7 = false;
        boolean z8 = A() == 2;
        this.f6779f.w(!this.f6790q && z8);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f6777d;
        if (!this.f6790q && z8) {
            z7 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z7);
    }

    private boolean J() {
        return this.f6778e.isLaidOut();
    }

    private void K() {
        if (this.f6795v) {
            return;
        }
        this.f6795v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f6777d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        L(false);
    }

    private void L(boolean z6) {
        if (v(this.f6793t, this.f6794u, this.f6795v)) {
            if (this.f6796w) {
                return;
            }
            this.f6796w = true;
            y(z6);
            return;
        }
        if (this.f6796w) {
            this.f6796w = false;
            x(z6);
        }
    }

    static boolean v(boolean z6, boolean z7, boolean z8) {
        if (z8) {
            return true;
        }
        return (z6 || z7) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private J z(View view) {
        if (view instanceof J) {
            return (J) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    public int A() {
        return this.f6779f.n();
    }

    public void D(boolean z6) {
        E(z6 ? 4 : 0, 4);
    }

    public void E(int i6, int i7) {
        int iT = this.f6779f.t();
        if ((i7 & 4) != 0) {
            this.f6784k = true;
        }
        this.f6779f.k((i6 & i7) | ((~i7) & iT));
    }

    public void F(float f6) {
        X.d0(this.f6778e, f6);
    }

    public void H(boolean z6) {
        if (z6 && !this.f6777d.r()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f6799z = z6;
        this.f6777d.setHideOnContentScrollEnabled(z6);
    }

    public void I(boolean z6) {
        this.f6779f.s(z6);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f6794u) {
            this.f6794u = false;
            L(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z6) {
        this.f6792s = z6;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f6794u) {
            return;
        }
        this.f6794u = true;
        L(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.h hVar = this.f6797x;
        if (hVar != null) {
            hVar.a();
            this.f6797x = null;
        }
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public boolean g() {
        J j6 = this.f6779f;
        if (j6 == null || !j6.j()) {
            return false;
        }
        this.f6779f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public void h(boolean z6) {
        if (z6 == this.f6788o) {
            return;
        }
        this.f6788o = z6;
        if (this.f6789p.size() <= 0) {
            return;
        }
        y.a(this.f6789p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public int i() {
        return this.f6779f.t();
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public Context j() {
        if (this.f6775b == null) {
            TypedValue typedValue = new TypedValue();
            this.f6774a.getTheme().resolveAttribute(AbstractC1343a.f14388e, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                this.f6775b = new ContextThemeWrapper(this.f6774a, i6);
            } else {
                this.f6775b = this.f6774a;
            }
        }
        return this.f6775b;
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public void l(Configuration configuration) {
        G(androidx.appcompat.view.a.b(this.f6774a).e());
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public boolean n(int i6, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f6785l;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i6, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i6) {
        this.f6791r = i6;
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public void q(boolean z6) {
        if (this.f6784k) {
            return;
        }
        D(z6);
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public void r(boolean z6) {
        androidx.appcompat.view.h hVar;
        this.f6798y = z6;
        if (z6 || (hVar = this.f6797x) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public void s(CharSequence charSequence) {
        this.f6779f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public androidx.appcompat.view.b t(b.a aVar) {
        d dVar = this.f6785l;
        if (dVar != null) {
            dVar.c();
        }
        this.f6777d.setHideOnContentScrollEnabled(false);
        this.f6780g.k();
        d dVar2 = new d(this.f6780g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f6785l = dVar2;
        dVar2.k();
        this.f6780g.h(dVar2);
        u(true);
        return dVar2;
    }

    public void u(boolean z6) {
        C0559g0 c0559g0O;
        C0559g0 c0559g0F;
        if (z6) {
            K();
        } else {
            B();
        }
        if (!J()) {
            if (z6) {
                this.f6779f.q(4);
                this.f6780g.setVisibility(0);
                return;
            } else {
                this.f6779f.q(0);
                this.f6780g.setVisibility(8);
                return;
            }
        }
        if (z6) {
            c0559g0F = this.f6779f.o(4, 100L);
            c0559g0O = this.f6780g.f(0, 200L);
        } else {
            c0559g0O = this.f6779f.o(0, 200L);
            c0559g0F = this.f6780g.f(8, 100L);
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(c0559g0F, c0559g0O);
        hVar.h();
    }

    void w() {
        b.a aVar = this.f6787n;
        if (aVar != null) {
            aVar.a(this.f6786m);
            this.f6786m = null;
            this.f6787n = null;
        }
    }

    public void x(boolean z6) {
        View view;
        androidx.appcompat.view.h hVar = this.f6797x;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f6791r != 0 || (!this.f6798y && !z6)) {
            this.f6771A.b(null);
            return;
        }
        this.f6778e.setAlpha(1.0f);
        this.f6778e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f6 = -this.f6778e.getHeight();
        if (z6) {
            this.f6778e.getLocationInWindow(new int[]{0, 0});
            f6 -= r5[1];
        }
        C0559g0 c0559g0L = X.c(this.f6778e).l(f6);
        c0559g0L.j(this.f6773C);
        hVar2.c(c0559g0L);
        if (this.f6792s && (view = this.f6781h) != null) {
            hVar2.c(X.c(view).l(f6));
        }
        hVar2.f(f6769D);
        hVar2.e(250L);
        hVar2.g(this.f6771A);
        this.f6797x = hVar2;
        hVar2.h();
    }

    public void y(boolean z6) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f6797x;
        if (hVar != null) {
            hVar.a();
        }
        this.f6778e.setVisibility(0);
        if (this.f6791r == 0 && (this.f6798y || z6)) {
            this.f6778e.setTranslationY(0.0f);
            float f6 = -this.f6778e.getHeight();
            if (z6) {
                this.f6778e.getLocationInWindow(new int[]{0, 0});
                f6 -= r5[1];
            }
            this.f6778e.setTranslationY(f6);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            C0559g0 c0559g0L = X.c(this.f6778e).l(0.0f);
            c0559g0L.j(this.f6773C);
            hVar2.c(c0559g0L);
            if (this.f6792s && (view2 = this.f6781h) != null) {
                view2.setTranslationY(f6);
                hVar2.c(X.c(this.f6781h).l(0.0f));
            }
            hVar2.f(f6770E);
            hVar2.e(250L);
            hVar2.g(this.f6772B);
            this.f6797x = hVar2;
            hVar2.h();
        } else {
            this.f6778e.setAlpha(1.0f);
            this.f6778e.setTranslationY(0.0f);
            if (this.f6792s && (view = this.f6781h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f6772B.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f6777d;
        if (actionBarOverlayLayout != null) {
            X.T(actionBarOverlayLayout);
        }
    }

    public C(Dialog dialog) {
        C(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }
}
