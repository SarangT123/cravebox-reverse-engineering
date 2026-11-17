package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.W;
import d.AbstractC1346d;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class l extends h implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, j, View.OnKeyListener {

    /* renamed from: H, reason: collision with root package name */
    private static final int f7216H = d.g.f14517m;

    /* renamed from: A, reason: collision with root package name */
    private j.a f7217A;

    /* renamed from: B, reason: collision with root package name */
    ViewTreeObserver f7218B;

    /* renamed from: C, reason: collision with root package name */
    private boolean f7219C;

    /* renamed from: D, reason: collision with root package name */
    private boolean f7220D;

    /* renamed from: E, reason: collision with root package name */
    private int f7221E;

    /* renamed from: G, reason: collision with root package name */
    private boolean f7223G;

    /* renamed from: n, reason: collision with root package name */
    private final Context f7224n;

    /* renamed from: o, reason: collision with root package name */
    private final e f7225o;

    /* renamed from: p, reason: collision with root package name */
    private final d f7226p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f7227q;

    /* renamed from: r, reason: collision with root package name */
    private final int f7228r;

    /* renamed from: s, reason: collision with root package name */
    private final int f7229s;

    /* renamed from: t, reason: collision with root package name */
    private final int f7230t;

    /* renamed from: u, reason: collision with root package name */
    final W f7231u;

    /* renamed from: x, reason: collision with root package name */
    private PopupWindow.OnDismissListener f7234x;

    /* renamed from: y, reason: collision with root package name */
    private View f7235y;

    /* renamed from: z, reason: collision with root package name */
    View f7236z;

    /* renamed from: v, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f7232v = new a();

    /* renamed from: w, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f7233w = new b();

    /* renamed from: F, reason: collision with root package name */
    private int f7222F = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (!l.this.isShowing() || l.this.f7231u.v()) {
                return;
            }
            View view = l.this.f7236z;
            if (view == null || !view.isShown()) {
                l.this.dismiss();
            } else {
                l.this.f7231u.show();
            }
        }
    }

    public l(Context context, e eVar, View view, int i6, int i7, boolean z6) {
        this.f7224n = context;
        this.f7225o = eVar;
        this.f7227q = z6;
        this.f7226p = new d(eVar, LayoutInflater.from(context), z6, f7216H);
        this.f7229s = i6;
        this.f7230t = i7;
        Resources resources = context.getResources();
        this.f7228r = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC1346d.f14420b));
        this.f7235y = view;
        this.f7231u = new W(context, null, i6, i7);
        eVar.c(this, context);
    }

    private boolean x() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        View view;
        if (isShowing()) {
            return true;
        }
        if (this.f7219C || (view = this.f7235y) == null) {
            return false;
        }
        this.f7236z = view;
        this.f7231u.E(this);
        this.f7231u.F(this);
        this.f7231u.D(true);
        View view2 = this.f7236z;
        boolean z6 = this.f7218B == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f7218B = viewTreeObserver;
        if (z6) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f7232v);
        }
        view2.addOnAttachStateChangeListener(this.f7233w);
        this.f7231u.x(view2);
        this.f7231u.A(this.f7222F);
        if (!this.f7220D) {
            this.f7221E = h.m(this.f7226p, null, this.f7224n, this.f7228r);
            this.f7220D = true;
        }
        this.f7231u.z(this.f7221E);
        this.f7231u.C(2);
        this.f7231u.B(l());
        this.f7231u.show();
        ListView listViewH = this.f7231u.h();
        listViewH.setOnKeyListener(this);
        if (this.f7223G && this.f7225o.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f7224n).inflate(d.g.f14516l, (ViewGroup) listViewH, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f7225o.x());
            }
            frameLayout.setEnabled(false);
            listViewH.addHeaderView(frameLayout, null, false);
        }
        this.f7231u.n(this.f7226p);
        this.f7231u.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z6) {
        if (eVar != this.f7225o) {
            return;
        }
        dismiss();
        j.a aVar = this.f7217A;
        if (aVar != null) {
            aVar.a(eVar, z6);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(boolean z6) {
        this.f7220D = false;
        d dVar = this.f7226p;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // i.e
    public void dismiss() {
        if (isShowing()) {
            this.f7231u.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(j.a aVar) {
        this.f7217A = aVar;
    }

    @Override // i.e
    public ListView h() {
        return this.f7231u.h();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f7224n, mVar, this.f7236z, this.f7227q, this.f7229s, this.f7230t);
            iVar.j(this.f7217A);
            iVar.g(h.v(mVar));
            iVar.i(this.f7234x);
            this.f7234x = null;
            this.f7225o.e(false);
            int iA = this.f7231u.a();
            int iM = this.f7231u.m();
            if ((Gravity.getAbsoluteGravity(this.f7222F, this.f7235y.getLayoutDirection()) & 7) == 5) {
                iA += this.f7235y.getWidth();
            }
            if (iVar.n(iA, iM)) {
                j.a aVar = this.f7217A;
                if (aVar == null) {
                    return true;
                }
                aVar.b(mVar);
                return true;
            }
        }
        return false;
    }

    @Override // i.e
    public boolean isShowing() {
        return !this.f7219C && this.f7231u.isShowing();
    }

    @Override // androidx.appcompat.view.menu.h
    public void n(View view) {
        this.f7235y = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f7219C = true;
        this.f7225o.close();
        ViewTreeObserver viewTreeObserver = this.f7218B;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f7218B = this.f7236z.getViewTreeObserver();
            }
            this.f7218B.removeGlobalOnLayoutListener(this.f7232v);
            this.f7218B = null;
        }
        this.f7236z.removeOnAttachStateChangeListener(this.f7233w);
        PopupWindow.OnDismissListener onDismissListener = this.f7234x;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i6 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void p(boolean z6) {
        this.f7226p.d(z6);
    }

    @Override // androidx.appcompat.view.menu.h
    public void q(int i6) {
        this.f7222F = i6;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(int i6) {
        this.f7231u.c(i6);
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(PopupWindow.OnDismissListener onDismissListener) {
        this.f7234x = onDismissListener;
    }

    @Override // i.e
    public void show() {
        if (!x()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(boolean z6) {
        this.f7223G = z6;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(int i6) {
        this.f7231u.j(i6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.f7218B;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.f7218B = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.f7218B.removeGlobalOnLayoutListener(lVar.f7232v);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void j(e eVar) {
    }
}
