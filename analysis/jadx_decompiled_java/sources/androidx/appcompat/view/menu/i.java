package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.j;
import androidx.core.view.AbstractC0578s;
import d.AbstractC1346d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final Context f7203a;

    /* renamed from: b, reason: collision with root package name */
    private final e f7204b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f7205c;

    /* renamed from: d, reason: collision with root package name */
    private final int f7206d;

    /* renamed from: e, reason: collision with root package name */
    private final int f7207e;

    /* renamed from: f, reason: collision with root package name */
    private View f7208f;

    /* renamed from: g, reason: collision with root package name */
    private int f7209g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7210h;

    /* renamed from: i, reason: collision with root package name */
    private j.a f7211i;

    /* renamed from: j, reason: collision with root package name */
    private h f7212j;

    /* renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f7213k;

    /* renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f7214l;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.e();
        }
    }

    public i(Context context, e eVar, View view, boolean z6, int i6) {
        this(context, eVar, view, z6, i6, 0);
    }

    private h a() {
        Display defaultDisplay = ((WindowManager) this.f7203a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        h bVar = Math.min(point.x, point.y) >= this.f7203a.getResources().getDimensionPixelSize(AbstractC1346d.f14419a) ? new b(this.f7203a, this.f7208f, this.f7206d, this.f7207e, this.f7205c) : new l(this.f7203a, this.f7204b, this.f7208f, this.f7206d, this.f7207e, this.f7205c);
        bVar.j(this.f7204b);
        bVar.s(this.f7214l);
        bVar.n(this.f7208f);
        bVar.f(this.f7211i);
        bVar.p(this.f7210h);
        bVar.q(this.f7209g);
        return bVar;
    }

    private void l(int i6, int i7, boolean z6, boolean z7) {
        h hVarC = c();
        hVarC.t(z7);
        if (z6) {
            if ((AbstractC0578s.a(this.f7209g, this.f7208f.getLayoutDirection()) & 7) == 5) {
                i6 -= this.f7208f.getWidth();
            }
            hVarC.r(i6);
            hVarC.u(i7);
            int i8 = (int) ((this.f7203a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            hVarC.o(new Rect(i6 - i8, i7 - i8, i6 + i8, i7 + i8));
        }
        hVarC.show();
    }

    public void b() {
        if (d()) {
            this.f7212j.dismiss();
        }
    }

    public h c() {
        if (this.f7212j == null) {
            this.f7212j = a();
        }
        return this.f7212j;
    }

    public boolean d() {
        h hVar = this.f7212j;
        return hVar != null && hVar.isShowing();
    }

    protected void e() {
        this.f7212j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f7213k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f7208f = view;
    }

    public void g(boolean z6) {
        this.f7210h = z6;
        h hVar = this.f7212j;
        if (hVar != null) {
            hVar.p(z6);
        }
    }

    public void h(int i6) {
        this.f7209g = i6;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f7213k = onDismissListener;
    }

    public void j(j.a aVar) {
        this.f7211i = aVar;
        h hVar = this.f7212j;
        if (hVar != null) {
            hVar.f(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f7208f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i6, int i7) {
        if (d()) {
            return true;
        }
        if (this.f7208f == null) {
            return false;
        }
        l(i6, i7, true, true);
        return true;
    }

    public i(Context context, e eVar, View view, boolean z6, int i6, int i7) {
        this.f7209g = 8388611;
        this.f7214l = new a();
        this.f7203a = context;
        this.f7204b = eVar;
        this.f7208f = view;
        this.f7205c = z6;
        this.f7206d = i6;
        this.f7207e = i7;
    }
}
