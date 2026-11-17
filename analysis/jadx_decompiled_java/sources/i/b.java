package i;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import m.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class b {

    /* renamed from: a, reason: collision with root package name */
    final Context f15749a;

    /* renamed from: b, reason: collision with root package name */
    private g f15750b;

    /* renamed from: c, reason: collision with root package name */
    private g f15751c;

    b(Context context) {
        this.f15749a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof o.b)) {
            return menuItem;
        }
        o.b bVar = (o.b) menuItem;
        if (this.f15750b == null) {
            this.f15750b = new g();
        }
        MenuItem menuItem2 = (MenuItem) this.f15750b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.f15749a, bVar);
        this.f15750b.put(bVar, cVar);
        return cVar;
    }

    final void e() {
        g gVar = this.f15750b;
        if (gVar != null) {
            gVar.clear();
        }
        g gVar2 = this.f15751c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    final void f(int i6) {
        if (this.f15750b == null) {
            return;
        }
        int i7 = 0;
        while (i7 < this.f15750b.size()) {
            if (((o.b) this.f15750b.i(i7)).getGroupId() == i6) {
                this.f15750b.j(i7);
                i7--;
            }
            i7++;
        }
    }

    final void g(int i6) {
        if (this.f15750b == null) {
            return;
        }
        for (int i7 = 0; i7 < this.f15750b.size(); i7++) {
            if (((o.b) this.f15750b.i(i7)).getItemId() == i6) {
                this.f15750b.j(i7);
                return;
            }
        }
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }
}
