package androidx.appcompat.widget;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.AbstractC0549b0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class o0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: w, reason: collision with root package name */
    private static o0 f7730w;

    /* renamed from: x, reason: collision with root package name */
    private static o0 f7731x;

    /* renamed from: m, reason: collision with root package name */
    private final View f7732m;

    /* renamed from: n, reason: collision with root package name */
    private final CharSequence f7733n;

    /* renamed from: o, reason: collision with root package name */
    private final int f7734o;

    /* renamed from: p, reason: collision with root package name */
    private final Runnable f7735p = new Runnable() { // from class: androidx.appcompat.widget.m0
        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            this.f7726m.h(false);
        }
    };

    /* renamed from: q, reason: collision with root package name */
    private final Runnable f7736q = new Runnable() { // from class: androidx.appcompat.widget.n0
        @Override // java.lang.Runnable
        public final void run() {
            this.f7729m.d();
        }
    };

    /* renamed from: r, reason: collision with root package name */
    private int f7737r;

    /* renamed from: s, reason: collision with root package name */
    private int f7738s;

    /* renamed from: t, reason: collision with root package name */
    private p0 f7739t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f7740u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f7741v;

    private o0(View view, CharSequence charSequence) {
        this.f7732m = view;
        this.f7733n = charSequence;
        this.f7734o = AbstractC0549b0.e(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f7732m.removeCallbacks(this.f7735p);
    }

    private void c() {
        this.f7741v = true;
    }

    private void e() {
        this.f7732m.postDelayed(this.f7735p, ViewConfiguration.getLongPressTimeout());
    }

    private static void f(o0 o0Var) {
        o0 o0Var2 = f7730w;
        if (o0Var2 != null) {
            o0Var2.b();
        }
        f7730w = o0Var;
        if (o0Var != null) {
            o0Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        o0 o0Var = f7730w;
        if (o0Var != null && o0Var.f7732m == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new o0(view, charSequence);
            return;
        }
        o0 o0Var2 = f7731x;
        if (o0Var2 != null && o0Var2.f7732m == view) {
            o0Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean i(MotionEvent motionEvent) {
        int x6 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        if (!this.f7741v && Math.abs(x6 - this.f7737r) <= this.f7734o && Math.abs(y6 - this.f7738s) <= this.f7734o) {
            return false;
        }
        this.f7737r = x6;
        this.f7738s = y6;
        this.f7741v = false;
        return true;
    }

    void d() {
        if (f7731x == this) {
            f7731x = null;
            p0 p0Var = this.f7739t;
            if (p0Var != null) {
                p0Var.c();
                this.f7739t = null;
                c();
                this.f7732m.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f7730w == this) {
            f(null);
        }
        this.f7732m.removeCallbacks(this.f7736q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z6) throws Resources.NotFoundException {
        long longPressTimeout;
        long j6;
        long j7;
        if (this.f7732m.isAttachedToWindow()) {
            f(null);
            o0 o0Var = f7731x;
            if (o0Var != null) {
                o0Var.d();
            }
            f7731x = this;
            this.f7740u = z6;
            p0 p0Var = new p0(this.f7732m.getContext());
            this.f7739t = p0Var;
            p0Var.e(this.f7732m, this.f7737r, this.f7738s, this.f7740u, this.f7733n);
            this.f7732m.addOnAttachStateChangeListener(this);
            if (this.f7740u) {
                j7 = 2500;
            } else {
                if ((androidx.core.view.X.B(this.f7732m) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j6 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j6 = 15000;
                }
                j7 = j6 - longPressTimeout;
            }
            this.f7732m.removeCallbacks(this.f7736q);
            this.f7732m.postDelayed(this.f7736q, j7);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f7739t != null && this.f7740u) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f7732m.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f7732m.isEnabled() && this.f7739t == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        this.f7737r = view.getWidth() / 2;
        this.f7738s = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
