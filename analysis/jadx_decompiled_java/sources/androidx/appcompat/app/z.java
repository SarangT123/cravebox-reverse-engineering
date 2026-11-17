package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.i;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.J;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.k0;
import androidx.core.view.X;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class z extends AbstractC0518a {

    /* renamed from: a, reason: collision with root package name */
    final J f6955a;

    /* renamed from: b, reason: collision with root package name */
    final Window.Callback f6956b;

    /* renamed from: c, reason: collision with root package name */
    final i.g f6957c;

    /* renamed from: d, reason: collision with root package name */
    boolean f6958d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6959e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6960f;

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f6961g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f6962h = new a();

    /* renamed from: i, reason: collision with root package name */
    private final Toolbar.h f6963i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.this.v();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return z.this.f6956b.onMenuItemSelected(0, menuItem);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class c implements j.a {

        /* renamed from: m, reason: collision with root package name */
        private boolean f6966m;

        c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z6) {
            if (this.f6966m) {
                return;
            }
            this.f6966m = true;
            z.this.f6955a.h();
            z.this.f6956b.onPanelClosed(108, eVar);
            this.f6966m = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            z.this.f6956b.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class d implements e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (z.this.f6955a.b()) {
                z.this.f6956b.onPanelClosed(108, eVar);
            } else if (z.this.f6956b.onPreparePanel(0, null, eVar)) {
                z.this.f6956b.onMenuOpened(108, eVar);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class e implements i.g {
        e() {
        }

        @Override // androidx.appcompat.app.i.g
        public boolean a(int i6) {
            if (i6 != 0) {
                return false;
            }
            z zVar = z.this;
            if (zVar.f6958d) {
                return false;
            }
            zVar.f6955a.c();
            z.this.f6958d = true;
            return false;
        }

        @Override // androidx.appcompat.app.i.g
        public View onCreatePanelView(int i6) {
            if (i6 == 0) {
                return new View(z.this.f6955a.getContext());
            }
            return null;
        }
    }

    z(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f6963i = bVar;
        r.f.f(toolbar);
        k0 k0Var = new k0(toolbar, false);
        this.f6955a = k0Var;
        this.f6956b = (Window.Callback) r.f.f(callback);
        k0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        k0Var.setWindowTitle(charSequence);
        this.f6957c = new e();
    }

    private Menu u() {
        if (!this.f6959e) {
            this.f6955a.p(new c(), new d());
            this.f6959e = true;
        }
        return this.f6955a.l();
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public boolean f() {
        return this.f6955a.f();
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public boolean g() {
        if (!this.f6955a.j()) {
            return false;
        }
        this.f6955a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public void h(boolean z6) {
        if (z6 == this.f6960f) {
            return;
        }
        this.f6960f = z6;
        if (this.f6961g.size() <= 0) {
            return;
        }
        y.a(this.f6961g.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public int i() {
        return this.f6955a.t();
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public Context j() {
        return this.f6955a.getContext();
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public boolean k() {
        this.f6955a.r().removeCallbacks(this.f6962h);
        X.R(this.f6955a.r(), this.f6962h);
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public void l(Configuration configuration) {
        super.l(configuration);
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    void m() {
        this.f6955a.r().removeCallbacks(this.f6962h);
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public boolean n(int i6, KeyEvent keyEvent) {
        Menu menuU = u();
        if (menuU == null) {
            return false;
        }
        menuU.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuU.performShortcut(i6, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public boolean o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            p();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public boolean p() {
        return this.f6955a.g();
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public void s(CharSequence charSequence) {
        this.f6955a.setWindowTitle(charSequence);
    }

    void v() {
        Menu menuU = u();
        androidx.appcompat.view.menu.e eVar = menuU instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menuU : null;
        if (eVar != null) {
            eVar.e0();
        }
        try {
            menuU.clear();
            if (!this.f6956b.onCreatePanelMenu(0, menuU) || !this.f6956b.onPreparePanel(0, null, menuU)) {
                menuU.clear();
            }
            if (eVar != null) {
                eVar.d0();
            }
        } catch (Throwable th) {
            if (eVar != null) {
                eVar.d0();
            }
            throw th;
        }
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public void q(boolean z6) {
    }

    @Override // androidx.appcompat.app.AbstractC0518a
    public void r(boolean z6) {
    }
}
