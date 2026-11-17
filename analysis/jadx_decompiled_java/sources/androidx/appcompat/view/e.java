package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e extends b implements e.a {

    /* renamed from: o, reason: collision with root package name */
    private Context f6979o;

    /* renamed from: p, reason: collision with root package name */
    private ActionBarContextView f6980p;

    /* renamed from: q, reason: collision with root package name */
    private b.a f6981q;

    /* renamed from: r, reason: collision with root package name */
    private WeakReference f6982r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f6983s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f6984t;

    /* renamed from: u, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f6985u;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z6) {
        this.f6979o = context;
        this.f6980p = actionBarContextView;
        this.f6981q = aVar;
        androidx.appcompat.view.menu.e eVarT = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).T(1);
        this.f6985u = eVarT;
        eVarT.S(this);
        this.f6984t = z6;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f6981q.d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f6980p.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f6983s) {
            return;
        }
        this.f6983s = true;
        this.f6981q.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference weakReference = this.f6982r;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f6985u;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f6980p.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f6980p.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f6980p.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f6981q.c(this, this.f6985u);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f6980p.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f6980p.setCustomView(view);
        this.f6982r = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i6) {
        o(this.f6979o.getString(i6));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f6980p.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i6) {
        r(this.f6979o.getString(i6));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f6980p.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z6) {
        super.s(z6);
        this.f6980p.setTitleOptional(z6);
    }
}
