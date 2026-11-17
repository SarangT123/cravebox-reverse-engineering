package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements j {

    /* renamed from: m, reason: collision with root package name */
    protected Context f7075m;

    /* renamed from: n, reason: collision with root package name */
    protected Context f7076n;

    /* renamed from: o, reason: collision with root package name */
    protected e f7077o;

    /* renamed from: p, reason: collision with root package name */
    protected LayoutInflater f7078p;

    /* renamed from: q, reason: collision with root package name */
    protected LayoutInflater f7079q;

    /* renamed from: r, reason: collision with root package name */
    private j.a f7080r;

    /* renamed from: s, reason: collision with root package name */
    private int f7081s;

    /* renamed from: t, reason: collision with root package name */
    private int f7082t;

    /* renamed from: u, reason: collision with root package name */
    protected k f7083u;

    /* renamed from: v, reason: collision with root package name */
    private int f7084v;

    public a(Context context, int i6, int i7) {
        this.f7075m = context;
        this.f7078p = LayoutInflater.from(context);
        this.f7081s = i6;
        this.f7082t = i7;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z6) {
        j.a aVar = this.f7080r;
        if (aVar != null) {
            aVar.a(eVar, z6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void b(boolean z6) {
        ViewGroup viewGroup = (ViewGroup) this.f7083u;
        if (viewGroup == null) {
            return;
        }
        e eVar = this.f7077o;
        int i6 = 0;
        if (eVar != null) {
            eVar.r();
            ArrayList arrayListE = this.f7077o.E();
            int size = arrayListE.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                g gVar = (g) arrayListE.get(i8);
                if (q(i7, gVar)) {
                    View childAt = viewGroup.getChildAt(i7);
                    g itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                    View viewN = n(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        viewN.setPressed(false);
                        viewN.jumpDrawablesToCurrentState();
                    }
                    if (viewN != childAt) {
                        h(viewN, i7);
                    }
                    i7++;
                }
            }
            i6 = i7;
        }
        while (i6 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i6)) {
                i6++;
            }
        }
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
        this.f7080r = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(Context context, e eVar) {
        this.f7076n = context;
        this.f7079q = LayoutInflater.from(context);
        this.f7077o = eVar;
    }

    protected void h(View view, int i6) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f7083u).addView(view, i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.e] */
    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        j.a aVar = this.f7080r;
        m mVar2 = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            mVar2 = this.f7077o;
        }
        return aVar.b(mVar2);
    }

    public abstract void j(g gVar, k.a aVar);

    public k.a k(ViewGroup viewGroup) {
        return (k.a) this.f7078p.inflate(this.f7082t, viewGroup, false);
    }

    protected boolean l(ViewGroup viewGroup, int i6) {
        viewGroup.removeViewAt(i6);
        return true;
    }

    public j.a m() {
        return this.f7080r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View n(g gVar, View view, ViewGroup viewGroup) {
        k.a aVarK = view instanceof k.a ? (k.a) view : k(viewGroup);
        j(gVar, aVarK);
        return (View) aVarK;
    }

    public k o(ViewGroup viewGroup) {
        if (this.f7083u == null) {
            k kVar = (k) this.f7078p.inflate(this.f7081s, viewGroup, false);
            this.f7083u = kVar;
            kVar.b(this.f7077o);
            b(true);
        }
        return this.f7083u;
    }

    public void p(int i6) {
        this.f7084v = i6;
    }

    public abstract boolean q(int i6, g gVar);
}
