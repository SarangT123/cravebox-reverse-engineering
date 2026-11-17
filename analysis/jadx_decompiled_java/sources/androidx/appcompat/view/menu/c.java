package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c implements j, AdapterView.OnItemClickListener {

    /* renamed from: m, reason: collision with root package name */
    Context f7122m;

    /* renamed from: n, reason: collision with root package name */
    LayoutInflater f7123n;

    /* renamed from: o, reason: collision with root package name */
    e f7124o;

    /* renamed from: p, reason: collision with root package name */
    ExpandedMenuView f7125p;

    /* renamed from: q, reason: collision with root package name */
    int f7126q;

    /* renamed from: r, reason: collision with root package name */
    int f7127r;

    /* renamed from: s, reason: collision with root package name */
    int f7128s;

    /* renamed from: t, reason: collision with root package name */
    private j.a f7129t;

    /* renamed from: u, reason: collision with root package name */
    a f7130u;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class a extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        private int f7131a = -1;

        public a() {
            a();
        }

        void a() {
            g gVarV = c.this.f7124o.v();
            if (gVarV != null) {
                ArrayList arrayListZ = c.this.f7124o.z();
                int size = arrayListZ.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (((g) arrayListZ.get(i6)) == gVarV) {
                        this.f7131a = i6;
                        return;
                    }
                }
            }
            this.f7131a = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i6) {
            ArrayList arrayListZ = c.this.f7124o.z();
            int i7 = i6 + c.this.f7126q;
            int i8 = this.f7131a;
            if (i8 >= 0 && i7 >= i8) {
                i7++;
            }
            return (g) arrayListZ.get(i7);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f7124o.z().size() - c.this.f7126q;
            return this.f7131a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f7123n.inflate(cVar.f7128s, viewGroup, false);
            }
            ((k.a) view).d(getItem(i6), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(Context context, int i6) {
        this(i6, 0);
        this.f7122m = context;
        this.f7123n = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z6) {
        j.a aVar = this.f7129t;
        if (aVar != null) {
            aVar.a(eVar, z6);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(boolean z6) {
        a aVar = this.f7130u;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(j.a aVar) {
        this.f7129t = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(Context context, e eVar) {
        if (this.f7127r != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f7127r);
            this.f7122m = contextThemeWrapper;
            this.f7123n = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f7122m != null) {
            this.f7122m = context;
            if (this.f7123n == null) {
                this.f7123n = LayoutInflater.from(context);
            }
        }
        this.f7124o = eVar;
        a aVar = this.f7130u;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public ListAdapter h() {
        if (this.f7130u == null) {
            this.f7130u = new a();
        }
        return this.f7130u;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).d(null);
        j.a aVar = this.f7129t;
        if (aVar == null) {
            return true;
        }
        aVar.b(mVar);
        return true;
    }

    public k j(ViewGroup viewGroup) {
        if (this.f7125p == null) {
            this.f7125p = (ExpandedMenuView) this.f7123n.inflate(d.g.f14511g, viewGroup, false);
            if (this.f7130u == null) {
                this.f7130u = new a();
            }
            this.f7125p.setAdapter((ListAdapter) this.f7130u);
            this.f7125p.setOnItemClickListener(this);
        }
        return this.f7125p;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        this.f7124o.N(this.f7130u.getItem(i6), this, 0);
    }

    public c(int i6, int i7) {
        this.f7128s = i6;
        this.f7127r = i7;
    }
}
