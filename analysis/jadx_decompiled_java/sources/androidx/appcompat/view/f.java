package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import java.util.ArrayList;
import o.InterfaceMenuC1736a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    final Context f6986a;

    /* renamed from: b, reason: collision with root package name */
    final b f6987b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f6988a;

        /* renamed from: b, reason: collision with root package name */
        final Context f6989b;

        /* renamed from: c, reason: collision with root package name */
        final ArrayList f6990c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        final m.g f6991d = new m.g();

        public a(Context context, ActionMode.Callback callback) {
            this.f6989b = context;
            this.f6988a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.f6991d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            i.d dVar = new i.d(this.f6989b, (InterfaceMenuC1736a) menu);
            this.f6991d.put(menu, dVar);
            return dVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.f6988a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f6988a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f6988a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(b bVar, MenuItem menuItem) {
            return this.f6988a.onActionItemClicked(e(bVar), new i.c(this.f6989b, (o.b) menuItem));
        }

        public ActionMode e(b bVar) {
            int size = this.f6990c.size();
            for (int i6 = 0; i6 < size; i6++) {
                f fVar = (f) this.f6990c.get(i6);
                if (fVar != null && fVar.f6987b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f6989b, bVar);
            this.f6990c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f6986a = context;
        this.f6987b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f6987b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f6987b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new i.d(this.f6986a, (InterfaceMenuC1736a) this.f6987b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f6987b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f6987b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f6987b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f6987b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f6987b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f6987b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f6987b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f6987b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f6987b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f6987b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f6987b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z6) {
        this.f6987b.s(z6);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i6) {
        this.f6987b.n(i6);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i6) {
        this.f6987b.q(i6);
    }
}
