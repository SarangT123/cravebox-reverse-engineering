package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.AbstractC0548b;
import d.AbstractC1343a;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0523c extends androidx.appcompat.view.menu.a implements AbstractC0548b.a {

    /* renamed from: A, reason: collision with root package name */
    private boolean f7605A;

    /* renamed from: B, reason: collision with root package name */
    private int f7606B;

    /* renamed from: C, reason: collision with root package name */
    private int f7607C;

    /* renamed from: D, reason: collision with root package name */
    private int f7608D;

    /* renamed from: E, reason: collision with root package name */
    private boolean f7609E;

    /* renamed from: F, reason: collision with root package name */
    private boolean f7610F;

    /* renamed from: G, reason: collision with root package name */
    private boolean f7611G;

    /* renamed from: H, reason: collision with root package name */
    private boolean f7612H;

    /* renamed from: I, reason: collision with root package name */
    private int f7613I;

    /* renamed from: J, reason: collision with root package name */
    private final SparseBooleanArray f7614J;

    /* renamed from: K, reason: collision with root package name */
    e f7615K;

    /* renamed from: L, reason: collision with root package name */
    a f7616L;

    /* renamed from: M, reason: collision with root package name */
    RunnableC0144c f7617M;

    /* renamed from: N, reason: collision with root package name */
    private b f7618N;

    /* renamed from: O, reason: collision with root package name */
    final f f7619O;

    /* renamed from: P, reason: collision with root package name */
    int f7620P;

    /* renamed from: w, reason: collision with root package name */
    d f7621w;

    /* renamed from: x, reason: collision with root package name */
    private Drawable f7622x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f7623y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f7624z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.widget.c$a */
    private class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, AbstractC1343a.f14392i);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = C0523c.this.f7621w;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) C0523c.this).f7083u : view2);
            }
            j(C0523c.this.f7619O);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            C0523c c0523c = C0523c.this;
            c0523c.f7616L = null;
            c0523c.f7620P = 0;
            super.e();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.widget.c$b */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public i.e a() {
            a aVar = C0523c.this.f7616L;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    private class RunnableC0144c implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private e f7627m;

        public RunnableC0144c(e eVar) {
            this.f7627m = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) C0523c.this).f7077o != null) {
                ((androidx.appcompat.view.menu.a) C0523c.this).f7077o.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) C0523c.this).f7083u;
            if (view != null && view.getWindowToken() != null && this.f7627m.m()) {
                C0523c.this.f7615K = this.f7627m;
            }
            C0523c.this.f7617M = null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.widget.c$d */
    private class d extends r implements ActionMenuView.a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.appcompat.widget.c$d$a */
        class a extends S {

            /* renamed from: v, reason: collision with root package name */
            final /* synthetic */ C0523c f7630v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, C0523c c0523c) {
                super(view);
                this.f7630v = c0523c;
            }

            @Override // androidx.appcompat.widget.S
            public i.e b() {
                e eVar = C0523c.this.f7615K;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.S
            public boolean c() {
                C0523c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.S
            public boolean d() {
                C0523c c0523c = C0523c.this;
                if (c0523c.f7617M != null) {
                    return false;
                }
                c0523c.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, AbstractC1343a.f14391h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            l0.a(this, getContentDescription());
            setOnTouchListener(new a(this, C0523c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C0523c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i6, int i7, int i8, int i9) {
            boolean frame = super.setFrame(i6, i7, i8, i9);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                androidx.core.graphics.drawable.a.d(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.widget.c$e */
    private class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z6) {
            super(context, eVar, view, z6, AbstractC1343a.f14392i);
            h(8388613);
            j(C0523c.this.f7619O);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            if (((androidx.appcompat.view.menu.a) C0523c.this).f7077o != null) {
                ((androidx.appcompat.view.menu.a) C0523c.this).f7077o.close();
            }
            C0523c.this.f7615K = null;
            super.e();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.widget.c$f */
    private class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z6) {
            if (eVar instanceof androidx.appcompat.view.menu.m) {
                eVar.D().e(false);
            }
            j.a aVarM = C0523c.this.m();
            if (aVarM != null) {
                aVarM.a(eVar, z6);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) C0523c.this).f7077o) {
                return false;
            }
            C0523c.this.f7620P = ((androidx.appcompat.view.menu.m) eVar).getItem().getItemId();
            j.a aVarM = C0523c.this.m();
            if (aVarM != null) {
                return aVarM.b(eVar);
            }
            return false;
        }
    }

    public C0523c(Context context) {
        super(context, d.g.f14507c, d.g.f14506b);
        this.f7614J = new SparseBooleanArray();
        this.f7619O = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f7083u;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f7621w;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f7623y) {
            return this.f7622x;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        RunnableC0144c runnableC0144c = this.f7617M;
        if (runnableC0144c != null && (obj = this.f7083u) != null) {
            ((View) obj).removeCallbacks(runnableC0144c);
            this.f7617M = null;
            return true;
        }
        e eVar = this.f7615K;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.f7616L;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.f7617M != null || E();
    }

    public boolean E() {
        e eVar = this.f7615K;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f7609E) {
            this.f7608D = androidx.appcompat.view.a.b(this.f7076n).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f7077o;
        if (eVar != null) {
            eVar.L(true);
        }
    }

    public void G(boolean z6) {
        this.f7612H = z6;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f7083u = actionMenuView;
        actionMenuView.b(this.f7077o);
    }

    public void I(Drawable drawable) {
        d dVar = this.f7621w;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f7623y = true;
            this.f7622x = drawable;
        }
    }

    public void J(boolean z6) {
        this.f7624z = z6;
        this.f7605A = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f7624z || E() || (eVar = this.f7077o) == null || this.f7083u == null || this.f7617M != null || eVar.z().isEmpty()) {
            return false;
        }
        RunnableC0144c runnableC0144c = new RunnableC0144c(new e(this.f7076n, this.f7077o, this.f7621w, true));
        this.f7617M = runnableC0144c;
        ((View) this.f7083u).post(runnableC0144c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void a(androidx.appcompat.view.menu.e eVar, boolean z6) {
        y();
        super.a(eVar, z6);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void b(boolean z6) {
        super.b(z6);
        ((View) this.f7083u).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f7077o;
        boolean z7 = false;
        if (eVar != null) {
            ArrayList arrayListS = eVar.s();
            int size = arrayListS.size();
            for (int i6 = 0; i6 < size; i6++) {
                AbstractC0548b abstractC0548bB = ((androidx.appcompat.view.menu.g) arrayListS.get(i6)).b();
                if (abstractC0548bB != null) {
                    abstractC0548bB.h(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f7077o;
        ArrayList arrayListZ = eVar2 != null ? eVar2.z() : null;
        if (this.f7624z && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z7 = !((androidx.appcompat.view.menu.g) arrayListZ.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z7 = true;
            }
        }
        if (z7) {
            if (this.f7621w == null) {
                this.f7621w = new d(this.f7075m);
            }
            ViewGroup viewGroup = (ViewGroup) this.f7621w.getParent();
            if (viewGroup != this.f7083u) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f7621w);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f7083u;
                actionMenuView.addView(this.f7621w, actionMenuView.B());
            }
        } else {
            d dVar = this.f7621w;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f7083u;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f7621w);
                }
            }
        }
        ((ActionMenuView) this.f7083u).setOverflowReserved(this.f7624z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        ArrayList arrayListE;
        int size;
        int i6;
        int iH;
        boolean z6;
        int i7;
        C0523c c0523c = this;
        androidx.appcompat.view.menu.e eVar = c0523c.f7077o;
        View view = null;
        ?? r32 = 0;
        if (eVar != null) {
            arrayListE = eVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i8 = c0523c.f7608D;
        int i9 = c0523c.f7607C;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0523c.f7083u;
        boolean z7 = false;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) arrayListE.get(i12);
            if (gVar.o()) {
                i10++;
            } else if (gVar.n()) {
                i11++;
            } else {
                z7 = true;
            }
            if (c0523c.f7612H && gVar.isActionViewExpanded()) {
                i8 = 0;
            }
        }
        if (c0523c.f7624z && (z7 || i11 + i10 > i8)) {
            i8--;
        }
        int i13 = i8 - i10;
        SparseBooleanArray sparseBooleanArray = c0523c.f7614J;
        sparseBooleanArray.clear();
        if (c0523c.f7610F) {
            int i14 = c0523c.f7613I;
            iH = i9 / i14;
            i6 = i14 + ((i9 % i14) / iH);
        } else {
            i6 = 0;
            iH = 0;
        }
        int i15 = 0;
        int i16 = 0;
        while (i15 < size) {
            androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) arrayListE.get(i15);
            if (gVar2.o()) {
                View viewN = c0523c.n(gVar2, view, viewGroup);
                if (c0523c.f7610F) {
                    iH -= ActionMenuView.H(viewN, i6, iH, iMakeMeasureSpec, r32);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i9 -= measuredWidth;
                if (i16 == 0) {
                    i16 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
                z6 = r32;
                i7 = size;
            } else if (gVar2.n()) {
                int groupId2 = gVar2.getGroupId();
                boolean z8 = sparseBooleanArray.get(groupId2);
                boolean z9 = (i13 > 0 || z8) && i9 > 0 && (!c0523c.f7610F || iH > 0);
                boolean z10 = z9;
                i7 = size;
                if (z9) {
                    View viewN2 = c0523c.n(gVar2, null, viewGroup);
                    if (c0523c.f7610F) {
                        int iH2 = ActionMenuView.H(viewN2, i6, iH, iMakeMeasureSpec, 0);
                        iH -= iH2;
                        if (iH2 == 0) {
                            z10 = false;
                        }
                    } else {
                        viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z11 = z10;
                    int measuredWidth2 = viewN2.getMeasuredWidth();
                    i9 -= measuredWidth2;
                    if (i16 == 0) {
                        i16 = measuredWidth2;
                    }
                    z9 = z11 & (!c0523c.f7610F ? i9 + i16 <= 0 : i9 < 0);
                }
                if (z9 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z8) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i17 = 0; i17 < i15; i17++) {
                        androidx.appcompat.view.menu.g gVar3 = (androidx.appcompat.view.menu.g) arrayListE.get(i17);
                        if (gVar3.getGroupId() == groupId2) {
                            if (gVar3.l()) {
                                i13++;
                            }
                            gVar3.u(false);
                        }
                    }
                }
                if (z9) {
                    i13--;
                }
                gVar2.u(z9);
                z6 = false;
            } else {
                z6 = r32;
                i7 = size;
                gVar2.u(z6);
            }
            i15++;
            r32 = z6;
            size = i7;
            view = null;
            c0523c = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void g(Context context, androidx.appcompat.view.menu.e eVar) {
        super.g(context, eVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f7605A) {
            this.f7624z = aVarB.f();
        }
        if (!this.f7611G) {
            this.f7606B = aVarB.c();
        }
        if (!this.f7609E) {
            this.f7608D = aVarB.d();
        }
        int measuredWidth = this.f7606B;
        if (this.f7624z) {
            if (this.f7621w == null) {
                d dVar = new d(this.f7075m);
                this.f7621w = dVar;
                if (this.f7623y) {
                    dVar.setImageDrawable(this.f7622x);
                    this.f7622x = null;
                    this.f7623y = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f7621w.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f7621w.getMeasuredWidth();
        } else {
            this.f7621w = null;
        }
        this.f7607C = measuredWidth;
        this.f7613I = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean i(androidx.appcompat.view.menu.m mVar) {
        boolean z6 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.f0() != this.f7077o) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.f0();
        }
        View viewZ = z(mVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.f7620P = mVar.getItem().getItemId();
        int size = mVar.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                break;
            }
            MenuItem item = mVar.getItem(i6);
            if (item.isVisible() && item.getIcon() != null) {
                z6 = true;
                break;
            }
            i6++;
        }
        a aVar = new a(this.f7076n, mVar, viewZ);
        this.f7616L = aVar;
        aVar.g(z6);
        this.f7616L.k();
        super.i(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public void j(androidx.appcompat.view.menu.g gVar, k.a aVar) {
        aVar.d(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f7083u);
        if (this.f7618N == null) {
            this.f7618N = new b();
        }
        actionMenuItemView.setPopupCallback(this.f7618N);
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean l(ViewGroup viewGroup, int i6) {
        if (viewGroup.getChildAt(i6) == this.f7621w) {
            return false;
        }
        return super.l(viewGroup, i6);
    }

    @Override // androidx.appcompat.view.menu.a
    public View n(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.n(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.k o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k kVar = this.f7083u;
        androidx.appcompat.view.menu.k kVarO = super.o(viewGroup);
        if (kVar != kVarO) {
            ((ActionMenuView) kVarO).setPresenter(this);
        }
        return kVarO;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean q(int i6, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }

    public boolean y() {
        return B() | C();
    }
}
