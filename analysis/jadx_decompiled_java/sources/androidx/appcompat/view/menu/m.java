package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class m extends e implements SubMenu {

    /* renamed from: B, reason: collision with root package name */
    private e f7239B;

    /* renamed from: C, reason: collision with root package name */
    private g f7240C;

    public m(Context context, e eVar, g gVar) {
        super(context);
        this.f7239B = eVar;
        this.f7240C = gVar;
    }

    @Override // androidx.appcompat.view.menu.e
    public e D() {
        return this.f7239B.D();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean G() {
        return this.f7239B.G();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean H() {
        return this.f7239B.H();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean I() {
        return this.f7239B.I();
    }

    @Override // androidx.appcompat.view.menu.e
    public void S(e.a aVar) {
        this.f7239B.S(aVar);
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean f(g gVar) {
        return this.f7239B.f(gVar);
    }

    public Menu f0() {
        return this.f7239B;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f7240C;
    }

    @Override // androidx.appcompat.view.menu.e
    boolean h(e eVar, MenuItem menuItem) {
        return super.h(eVar, menuItem) || this.f7239B.h(eVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean k(g gVar) {
        return this.f7239B.k(gVar);
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public void setGroupDividerEnabled(boolean z6) {
        this.f7239B.setGroupDividerEnabled(z6);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.W(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.Z(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.a0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f7240C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public void setQwertyMode(boolean z6) {
        this.f7239B.setQwertyMode(z6);
    }

    @Override // androidx.appcompat.view.menu.e
    public String t() {
        g gVar = this.f7240C;
        int itemId = gVar != null ? gVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.t() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i6) {
        return (SubMenu) super.V(i6);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i6) {
        return (SubMenu) super.Y(i6);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i6) {
        this.f7240C.setIcon(i6);
        return this;
    }
}
