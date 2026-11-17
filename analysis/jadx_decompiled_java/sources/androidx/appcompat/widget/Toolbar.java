package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AbstractC0518a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.AbstractC0578s;
import androidx.core.view.C0584y;
import androidx.core.view.InterfaceC0581v;
import d.AbstractC1343a;
import e.AbstractC1424a;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import w.AbstractC2014a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC0581v {

    /* renamed from: A, reason: collision with root package name */
    private int f7466A;

    /* renamed from: B, reason: collision with root package name */
    private int f7467B;

    /* renamed from: C, reason: collision with root package name */
    private int f7468C;

    /* renamed from: D, reason: collision with root package name */
    private int f7469D;

    /* renamed from: E, reason: collision with root package name */
    private int f7470E;

    /* renamed from: F, reason: collision with root package name */
    private Z f7471F;

    /* renamed from: G, reason: collision with root package name */
    private int f7472G;

    /* renamed from: H, reason: collision with root package name */
    private int f7473H;

    /* renamed from: I, reason: collision with root package name */
    private int f7474I;

    /* renamed from: J, reason: collision with root package name */
    private CharSequence f7475J;

    /* renamed from: K, reason: collision with root package name */
    private CharSequence f7476K;

    /* renamed from: L, reason: collision with root package name */
    private ColorStateList f7477L;

    /* renamed from: M, reason: collision with root package name */
    private ColorStateList f7478M;

    /* renamed from: N, reason: collision with root package name */
    private boolean f7479N;

    /* renamed from: O, reason: collision with root package name */
    private boolean f7480O;

    /* renamed from: P, reason: collision with root package name */
    private final ArrayList f7481P;

    /* renamed from: Q, reason: collision with root package name */
    private final ArrayList f7482Q;

    /* renamed from: R, reason: collision with root package name */
    private final int[] f7483R;

    /* renamed from: S, reason: collision with root package name */
    final C0584y f7484S;

    /* renamed from: T, reason: collision with root package name */
    private ArrayList f7485T;

    /* renamed from: U, reason: collision with root package name */
    h f7486U;

    /* renamed from: V, reason: collision with root package name */
    private final ActionMenuView.e f7487V;

    /* renamed from: W, reason: collision with root package name */
    private k0 f7488W;

    /* renamed from: a0, reason: collision with root package name */
    private C0523c f7489a0;

    /* renamed from: b0, reason: collision with root package name */
    private f f7490b0;

    /* renamed from: c0, reason: collision with root package name */
    private j.a f7491c0;

    /* renamed from: d0, reason: collision with root package name */
    e.a f7492d0;

    /* renamed from: e0, reason: collision with root package name */
    private boolean f7493e0;

    /* renamed from: f0, reason: collision with root package name */
    private OnBackInvokedCallback f7494f0;

    /* renamed from: g0, reason: collision with root package name */
    private OnBackInvokedDispatcher f7495g0;

    /* renamed from: h0, reason: collision with root package name */
    private boolean f7496h0;

    /* renamed from: i0, reason: collision with root package name */
    private final Runnable f7497i0;

    /* renamed from: m, reason: collision with root package name */
    ActionMenuView f7498m;

    /* renamed from: n, reason: collision with root package name */
    private TextView f7499n;

    /* renamed from: o, reason: collision with root package name */
    private TextView f7500o;

    /* renamed from: p, reason: collision with root package name */
    private ImageButton f7501p;

    /* renamed from: q, reason: collision with root package name */
    private ImageView f7502q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f7503r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f7504s;

    /* renamed from: t, reason: collision with root package name */
    ImageButton f7505t;

    /* renamed from: u, reason: collision with root package name */
    View f7506u;

    /* renamed from: v, reason: collision with root package name */
    private Context f7507v;

    /* renamed from: w, reason: collision with root package name */
    private int f7508w;

    /* renamed from: x, reason: collision with root package name */
    private int f7509x;

    /* renamed from: y, reason: collision with root package name */
    private int f7510y;

    /* renamed from: z, reason: collision with root package name */
    int f7511z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f7484S.h(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.f7486U;
            if (hVar != null) {
                return hVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.Q();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements e.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e.a aVar = Toolbar.this.f7492d0;
            return aVar != null && aVar.a(eVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (!Toolbar.this.f7498m.F()) {
                Toolbar.this.f7484S.i(eVar);
            }
            e.a aVar = Toolbar.this.f7492d0;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class e {
        static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.j0
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1343a.f14383I);
    }

    private int C(View view, int i6, int[] iArr, int i7) {
        g gVar = (g) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i6 + Math.max(0, i8);
        iArr[0] = Math.max(0, -i8);
        int iQ = q(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int D(View view, int i6, int[] iArr, int i7) {
        g gVar = (g) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i6 - Math.max(0, i8);
        iArr[1] = Math.max(0, -i8);
        int iQ = q(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int E(View view, int i6, int i7, int i8, int i9, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i10 = marginLayoutParams.leftMargin - iArr[0];
        int i11 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i10) + Math.max(0, i11);
        iArr[0] = Math.max(0, -i10);
        iArr[1] = Math.max(0, -i11);
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + iMax + i7, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void F(View view, int i6, int i7, int i8, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i10 >= 0) {
            if (mode != 0) {
                i10 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i10);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f7484S.f(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f7485T = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.f7497i0);
        post(this.f7497i0);
    }

    private boolean O() {
        if (!this.f7493e0) {
            return false;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List list, int i6) {
        boolean z6 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iA = AbstractC0578s.a(i6, getLayoutDirection());
        list.clear();
        if (!z6) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f7519b == 0 && P(childAt) && p(gVar.f6808a) == iA) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            View childAt2 = getChildAt(i8);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f7519b == 0 && P(childAt2) && p(gVar2.f6808a) == iA) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z6) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        g gVarGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        gVarGenerateDefaultLayoutParams.f7519b = 1;
        if (!z6 || this.f7506u == null) {
            addView(view, gVarGenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f7482Q.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i6 = 0; i6 < menu.size(); i6++) {
            arrayList.add(menu.getItem(i6));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f7471F == null) {
            this.f7471F = new Z();
        }
    }

    private void i() {
        if (this.f7502q == null) {
            this.f7502q = new r(getContext());
        }
    }

    private void j() {
        k();
        if (this.f7498m.J() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f7498m.getMenu();
            if (this.f7490b0 == null) {
                this.f7490b0 = new f();
            }
            this.f7498m.setExpandedActionViewsExclusive(true);
            eVar.c(this.f7490b0, this.f7507v);
            R();
        }
    }

    private void k() {
        if (this.f7498m == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f7498m = actionMenuView;
            actionMenuView.setPopupTheme(this.f7508w);
            this.f7498m.setOnMenuItemClickListener(this.f7487V);
            this.f7498m.K(this.f7491c0, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f6808a = (this.f7511z & 112) | 8388613;
            this.f7498m.setLayoutParams(gVarGenerateDefaultLayoutParams);
            c(this.f7498m, false);
        }
    }

    private void l() {
        if (this.f7501p == null) {
            this.f7501p = new C0536p(getContext(), null, AbstractC1343a.f14382H);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f6808a = (this.f7511z & 112) | 8388611;
            this.f7501p.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int p(int i6) {
        int layoutDirection = getLayoutDirection();
        int iA = AbstractC0578s.a(i6, layoutDirection) & 7;
        return (iA == 1 || iA == 3 || iA == 5) ? iA : layoutDirection == 1 ? 5 : 3;
    }

    private int q(View view, int i6) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i7 = i6 > 0 ? (measuredHeight - i6) / 2 : 0;
        int iR = r(gVar.f6808a);
        if (iR == 48) {
            return getPaddingTop() - i7;
        }
        if (iR == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i7;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i8 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i8) {
            iMax = i8;
        } else {
            int i9 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i10 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i9 < i10) {
                iMax = Math.max(0, iMax - (i10 - i9));
            }
        }
        return paddingTop + iMax;
    }

    private int r(int i6) {
        int i7 = i6 & 112;
        return (i7 == 16 || i7 == 48 || i7 == 80) ? i7 : this.f7474I & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List list, int[] iArr) {
        int i6 = iArr[0];
        int i7 = iArr[1];
        int size = list.size();
        int i8 = 0;
        int measuredWidth = 0;
        while (i8 < size) {
            View view = (View) list.get(i8);
            g gVar = (g) view.getLayoutParams();
            int i9 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i6;
            int i10 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i7;
            int iMax = Math.max(0, i9);
            int iMax2 = Math.max(0, i10);
            int iMax3 = Math.max(0, -i9);
            int iMax4 = Math.max(0, -i10);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i8++;
            i7 = iMax4;
            i6 = iMax3;
        }
        return measuredWidth;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.f7482Q.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f7498m;
        return actionMenuView != null && actionMenuView.E();
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f7498m;
        return actionMenuView != null && actionMenuView.F();
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f7519b != 2 && childAt != this.f7498m) {
                removeViewAt(childCount);
                this.f7482Q.add(childAt);
            }
        }
    }

    public void J(int i6, int i7) {
        h();
        this.f7471F.g(i6, i7);
    }

    public void K(androidx.appcompat.view.menu.e eVar, C0523c c0523c) {
        if (eVar == null && this.f7498m == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e eVarJ = this.f7498m.J();
        if (eVarJ == eVar) {
            return;
        }
        if (eVarJ != null) {
            eVarJ.P(this.f7489a0);
            eVarJ.P(this.f7490b0);
        }
        if (this.f7490b0 == null) {
            this.f7490b0 = new f();
        }
        c0523c.G(true);
        if (eVar != null) {
            eVar.c(c0523c, this.f7507v);
            eVar.c(this.f7490b0, this.f7507v);
        } else {
            c0523c.g(this.f7507v, null);
            this.f7490b0.g(this.f7507v, null);
            c0523c.b(true);
            this.f7490b0.b(true);
        }
        this.f7498m.setPopupTheme(this.f7508w);
        this.f7498m.setPresenter(c0523c);
        this.f7489a0 = c0523c;
        R();
    }

    public void L(j.a aVar, e.a aVar2) {
        this.f7491c0 = aVar;
        this.f7492d0 = aVar2;
        ActionMenuView actionMenuView = this.f7498m;
        if (actionMenuView != null) {
            actionMenuView.K(aVar, aVar2);
        }
    }

    public void M(Context context, int i6) {
        this.f7510y = i6;
        TextView textView = this.f7500o;
        if (textView != null) {
            textView.setTextAppearance(context, i6);
        }
    }

    public void N(Context context, int i6) {
        this.f7509x = i6;
        TextView textView = this.f7499n;
        if (textView != null) {
            textView.setTextAppearance(context, i6);
        }
    }

    public boolean Q() {
        ActionMenuView actionMenuView = this.f7498m;
        return actionMenuView != null && actionMenuView.L();
    }

    void R() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z6 = v() && onBackInvokedDispatcherA != null && isAttachedToWindow() && this.f7496h0;
            if (z6 && this.f7495g0 == null) {
                if (this.f7494f0 == null) {
                    this.f7494f0 = e.b(new Runnable() { // from class: androidx.appcompat.widget.h0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f7677m.e();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.f7494f0);
                this.f7495g0 = onBackInvokedDispatcherA;
                return;
            }
            if (z6 || (onBackInvokedDispatcher = this.f7495g0) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f7494f0);
            this.f7495g0 = null;
        }
    }

    void a() {
        for (int size = this.f7482Q.size() - 1; size >= 0; size--) {
            addView((View) this.f7482Q.get(size));
        }
        this.f7482Q.clear();
    }

    @Override // androidx.core.view.InterfaceC0581v
    public void addMenuProvider(androidx.core.view.A a6) {
        this.f7484S.c(a6);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f7498m) != null && actionMenuView.G();
    }

    public void e() {
        f fVar = this.f7490b0;
        androidx.appcompat.view.menu.g gVar = fVar == null ? null : fVar.f7517n;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f7498m;
        if (actionMenuView != null) {
            actionMenuView.x();
        }
    }

    void g() {
        if (this.f7505t == null) {
            C0536p c0536p = new C0536p(getContext(), null, AbstractC1343a.f14382H);
            this.f7505t = c0536p;
            c0536p.setImageDrawable(this.f7503r);
            this.f7505t.setContentDescription(this.f7504s);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f6808a = (this.f7511z & 112) | 8388611;
            gVarGenerateDefaultLayoutParams.f7519b = 2;
            this.f7505t.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f7505t.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f7505t;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f7505t;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        Z z6 = this.f7471F;
        if (z6 != null) {
            return z6.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i6 = this.f7473H;
        return i6 != Integer.MIN_VALUE ? i6 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        Z z6 = this.f7471F;
        if (z6 != null) {
            return z6.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        Z z6 = this.f7471F;
        if (z6 != null) {
            return z6.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        Z z6 = this.f7471F;
        if (z6 != null) {
            return z6.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i6 = this.f7472G;
        return i6 != Integer.MIN_VALUE ? i6 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVarJ;
        ActionMenuView actionMenuView = this.f7498m;
        return (actionMenuView == null || (eVarJ = actionMenuView.J()) == null || !eVarJ.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f7473H, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f7472G, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f7502q;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f7502q;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f7498m.getMenu();
    }

    View getNavButtonView() {
        return this.f7501p;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f7501p;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f7501p;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C0523c getOuterActionMenuPresenter() {
        return this.f7489a0;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f7498m.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f7507v;
    }

    public int getPopupTheme() {
        return this.f7508w;
    }

    public CharSequence getSubtitle() {
        return this.f7476K;
    }

    final TextView getSubtitleTextView() {
        return this.f7500o;
    }

    public CharSequence getTitle() {
        return this.f7475J;
    }

    public int getTitleMarginBottom() {
        return this.f7470E;
    }

    public int getTitleMarginEnd() {
        return this.f7468C;
    }

    public int getTitleMarginStart() {
        return this.f7467B;
    }

    public int getTitleMarginTop() {
        return this.f7469D;
    }

    final TextView getTitleTextView() {
        return this.f7499n;
    }

    public J getWrapper() {
        if (this.f7488W == null) {
            this.f7488W = new k0(this, true);
        }
        return this.f7488W;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g ? new g((g) layoutParams) : layoutParams instanceof AbstractC0518a.C0140a ? new g((AbstractC0518a.C0140a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        R();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f7497i0);
        R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f7480O = false;
        }
        if (!this.f7480O) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f7480O = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f7480O = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ec A[LOOP:2: B:116:0x02ea->B:117:0x02ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.f7483R;
        boolean zB = r0.b(this);
        int i8 = !zB ? 1 : 0;
        if (P(this.f7501p)) {
            F(this.f7501p, i6, 0, i7, 0, this.f7466A);
            measuredWidth = this.f7501p.getMeasuredWidth() + s(this.f7501p);
            iMax = Math.max(0, this.f7501p.getMeasuredHeight() + t(this.f7501p));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f7501p.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (P(this.f7505t)) {
            F(this.f7505t, i6, 0, i7, 0, this.f7466A);
            measuredWidth = this.f7505t.getMeasuredWidth() + s(this.f7505t);
            iMax = Math.max(iMax, this.f7505t.getMeasuredHeight() + t(this.f7505t));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f7505t.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (P(this.f7498m)) {
            F(this.f7498m, i6, iMax3, i7, 0, this.f7466A);
            measuredWidth2 = this.f7498m.getMeasuredWidth() + s(this.f7498m);
            iMax = Math.max(iMax, this.f7498m.getMeasuredHeight() + t(this.f7498m));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f7498m.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i8] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (P(this.f7506u)) {
            iArr = iArr2;
            iMax4 += E(this.f7506u, i6, iMax4, i7, 0, iArr);
            iMax = Math.max(iMax, this.f7506u.getMeasuredHeight() + t(this.f7506u));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f7506u.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (P(this.f7502q)) {
            iMax4 += E(this.f7502q, i6, iMax4, i7, 0, iArr);
            iMax = Math.max(iMax, this.f7502q.getMeasuredHeight() + t(this.f7502q));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f7502q.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (((g) childAt.getLayoutParams()).f7519b == 0 && P(childAt)) {
                iMax4 += E(childAt, i6, iMax4, i7, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i10 = iMax4;
        int i11 = this.f7469D + this.f7470E;
        int i12 = this.f7467B + this.f7468C;
        if (P(this.f7499n)) {
            E(this.f7499n, i6, i10 + i12, i7, i11, iArr);
            int measuredWidth3 = this.f7499n.getMeasuredWidth() + s(this.f7499n);
            int measuredHeight2 = this.f7499n.getMeasuredHeight() + t(this.f7499n);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f7499n.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (P(this.f7500o)) {
            iMax2 = Math.max(iMax2, E(this.f7500o, i6, i10 + i12, i7, i11 + measuredHeight, iArr));
            measuredHeight += this.f7500o.getMeasuredHeight() + t(this.f7500o);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f7500o.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i10 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i6, (-16777216) & iCombineMeasuredStates2), O() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        ActionMenuView actionMenuView = this.f7498m;
        androidx.appcompat.view.menu.e eVarJ = actionMenuView != null ? actionMenuView.J() : null;
        int i6 = iVar.f7520o;
        if (i6 != 0 && this.f7490b0 != null && eVarJ != null && (menuItemFindItem = eVarJ.findItem(i6)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f7521p) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        h();
        this.f7471F.f(i6 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        i iVar = new i(super.onSaveInstanceState());
        f fVar = this.f7490b0;
        if (fVar != null && (gVar = fVar.f7517n) != null) {
            iVar.f7520o = gVar.getItemId();
        }
        iVar.f7521p = B();
        return iVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f7479N = false;
        }
        if (!this.f7479N) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f7479N = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f7479N = false;
        }
        return true;
    }

    @Override // androidx.core.view.InterfaceC0581v
    public void removeMenuProvider(androidx.core.view.A a6) {
        this.f7484S.j(a6);
    }

    public void setBackInvokedCallbackEnabled(boolean z6) {
        if (this.f7496h0 != z6) {
            this.f7496h0 = z6;
            R();
        }
    }

    public void setCollapseContentDescription(int i6) {
        setCollapseContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setCollapseIcon(int i6) {
        setCollapseIcon(AbstractC1424a.b(getContext(), i6));
    }

    public void setCollapsible(boolean z6) {
        this.f7493e0 = z6;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i6) {
        if (i6 < 0) {
            i6 = androidx.customview.widget.a.INVALID_ID;
        }
        if (i6 != this.f7473H) {
            this.f7473H = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i6) {
        if (i6 < 0) {
            i6 = androidx.customview.widget.a.INVALID_ID;
        }
        if (i6 != this.f7472G) {
            this.f7472G = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i6) {
        setLogo(AbstractC1424a.b(getContext(), i6));
    }

    public void setLogoDescription(int i6) {
        setLogoDescription(getContext().getText(i6));
    }

    public void setNavigationContentDescription(int i6) {
        setNavigationContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setNavigationIcon(int i6) {
        setNavigationIcon(AbstractC1424a.b(getContext(), i6));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f7501p.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.f7486U = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f7498m.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i6) {
        if (this.f7508w != i6) {
            this.f7508w = i6;
            if (i6 == 0) {
                this.f7507v = getContext();
            } else {
                this.f7507v = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setSubtitle(int i6) {
        setSubtitle(getContext().getText(i6));
    }

    public void setSubtitleTextColor(int i6) {
        setSubtitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setTitle(int i6) {
        setTitle(getContext().getText(i6));
    }

    public void setTitleMarginBottom(int i6) {
        this.f7470E = i6;
        requestLayout();
    }

    public void setTitleMarginEnd(int i6) {
        this.f7468C = i6;
        requestLayout();
    }

    public void setTitleMarginStart(int i6) {
        this.f7467B = i6;
        requestLayout();
    }

    public void setTitleMarginTop(int i6) {
        this.f7469D = i6;
        requestLayout();
    }

    public void setTitleTextColor(int i6) {
        setTitleTextColor(ColorStateList.valueOf(i6));
    }

    public boolean v() {
        f fVar = this.f7490b0;
        return (fVar == null || fVar.f7517n == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f7498m;
        return actionMenuView != null && actionMenuView.D();
    }

    public void x(int i6) {
        getMenuInflater().inflate(i6, getMenu());
    }

    public void y() {
        ArrayList arrayList = this.f7485T;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        G();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class g extends AbstractC0518a.C0140a {

        /* renamed from: b, reason: collision with root package name */
        int f7519b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7519b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i6, int i7) {
            super(i6, i7);
            this.f7519b = 0;
            this.f6808a = 8388627;
        }

        public g(g gVar) {
            super((AbstractC0518a.C0140a) gVar);
            this.f7519b = 0;
            this.f7519b = gVar.f7519b;
        }

        public g(AbstractC0518a.C0140a c0140a) {
            super(c0140a);
            this.f7519b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7519b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7519b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f7474I = 8388627;
        this.f7481P = new ArrayList();
        this.f7482Q = new ArrayList();
        this.f7483R = new int[2];
        this.f7484S = new C0584y(new Runnable() { // from class: androidx.appcompat.widget.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f7684m.y();
            }
        });
        this.f7485T = new ArrayList();
        this.f7487V = new a();
        this.f7497i0 = new b();
        g0 g0VarU = g0.u(getContext(), attributeSet, d.j.f14592M2, i6, 0);
        androidx.core.view.X.U(this, context, d.j.f14592M2, attributeSet, g0VarU.q(), i6, 0);
        this.f7509x = g0VarU.m(d.j.f14719o3, 0);
        this.f7510y = g0VarU.m(d.j.f14674f3, 0);
        this.f7474I = g0VarU.k(d.j.f14596N2, this.f7474I);
        this.f7511z = g0VarU.k(d.j.f14600O2, 48);
        int iD = g0VarU.d(d.j.f14689i3, 0);
        iD = g0VarU.r(d.j.f14714n3) ? g0VarU.d(d.j.f14714n3, iD) : iD;
        this.f7470E = iD;
        this.f7469D = iD;
        this.f7468C = iD;
        this.f7467B = iD;
        int iD2 = g0VarU.d(d.j.f14704l3, -1);
        if (iD2 >= 0) {
            this.f7467B = iD2;
        }
        int iD3 = g0VarU.d(d.j.f14699k3, -1);
        if (iD3 >= 0) {
            this.f7468C = iD3;
        }
        int iD4 = g0VarU.d(d.j.f14709m3, -1);
        if (iD4 >= 0) {
            this.f7469D = iD4;
        }
        int iD5 = g0VarU.d(d.j.f14694j3, -1);
        if (iD5 >= 0) {
            this.f7470E = iD5;
        }
        this.f7466A = g0VarU.e(d.j.f14644Z2, -1);
        int iD6 = g0VarU.d(d.j.f14628V2, androidx.customview.widget.a.INVALID_ID);
        int iD7 = g0VarU.d(d.j.f14612R2, androidx.customview.widget.a.INVALID_ID);
        int iE = g0VarU.e(d.j.f14620T2, 0);
        int iE2 = g0VarU.e(d.j.f14624U2, 0);
        h();
        this.f7471F.e(iE, iE2);
        if (iD6 != Integer.MIN_VALUE || iD7 != Integer.MIN_VALUE) {
            this.f7471F.g(iD6, iD7);
        }
        this.f7472G = g0VarU.d(d.j.f14632W2, androidx.customview.widget.a.INVALID_ID);
        this.f7473H = g0VarU.d(d.j.f14616S2, androidx.customview.widget.a.INVALID_ID);
        this.f7503r = g0VarU.f(d.j.f14608Q2);
        this.f7504s = g0VarU.o(d.j.f14604P2);
        CharSequence charSequenceO = g0VarU.o(d.j.f14684h3);
        if (!TextUtils.isEmpty(charSequenceO)) {
            setTitle(charSequenceO);
        }
        CharSequence charSequenceO2 = g0VarU.o(d.j.f14669e3);
        if (!TextUtils.isEmpty(charSequenceO2)) {
            setSubtitle(charSequenceO2);
        }
        this.f7507v = getContext();
        setPopupTheme(g0VarU.m(d.j.f14664d3, 0));
        Drawable drawableF = g0VarU.f(d.j.f14659c3);
        if (drawableF != null) {
            setNavigationIcon(drawableF);
        }
        CharSequence charSequenceO3 = g0VarU.o(d.j.f14654b3);
        if (!TextUtils.isEmpty(charSequenceO3)) {
            setNavigationContentDescription(charSequenceO3);
        }
        Drawable drawableF2 = g0VarU.f(d.j.f14636X2);
        if (drawableF2 != null) {
            setLogo(drawableF2);
        }
        CharSequence charSequenceO4 = g0VarU.o(d.j.f14640Y2);
        if (!TextUtils.isEmpty(charSequenceO4)) {
            setLogoDescription(charSequenceO4);
        }
        if (g0VarU.r(d.j.f14724p3)) {
            setTitleTextColor(g0VarU.c(d.j.f14724p3));
        }
        if (g0VarU.r(d.j.f14679g3)) {
            setSubtitleTextColor(g0VarU.c(d.j.f14679g3));
        }
        if (g0VarU.r(d.j.f14649a3)) {
            x(g0VarU.m(d.j.f14649a3, 0));
        }
        g0VarU.w();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f7505t;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f7505t.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f7505t;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f7503r);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f7502q)) {
                c(this.f7502q, true);
            }
        } else {
            ImageView imageView = this.f7502q;
            if (imageView != null && z(imageView)) {
                removeView(this.f7502q);
                this.f7482Q.remove(this.f7502q);
            }
        }
        ImageView imageView2 = this.f7502q;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f7502q;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f7501p;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            l0.a(this.f7501p, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f7501p)) {
                c(this.f7501p, true);
            }
        } else {
            ImageButton imageButton = this.f7501p;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f7501p);
                this.f7482Q.remove(this.f7501p);
            }
        }
        ImageButton imageButton2 = this.f7501p;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f7500o;
            if (textView != null && z(textView)) {
                removeView(this.f7500o);
                this.f7482Q.remove(this.f7500o);
            }
        } else {
            if (this.f7500o == null) {
                Context context = getContext();
                D d6 = new D(context);
                this.f7500o = d6;
                d6.setSingleLine();
                this.f7500o.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f7510y;
                if (i6 != 0) {
                    this.f7500o.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f7478M;
                if (colorStateList != null) {
                    this.f7500o.setTextColor(colorStateList);
                }
            }
            if (!z(this.f7500o)) {
                c(this.f7500o, true);
            }
        }
        TextView textView2 = this.f7500o;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f7476K = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f7478M = colorStateList;
        TextView textView = this.f7500o;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f7499n;
            if (textView != null && z(textView)) {
                removeView(this.f7499n);
                this.f7482Q.remove(this.f7499n);
            }
        } else {
            if (this.f7499n == null) {
                Context context = getContext();
                D d6 = new D(context);
                this.f7499n = d6;
                d6.setSingleLine();
                this.f7499n.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f7509x;
                if (i6 != 0) {
                    this.f7499n.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f7477L;
                if (colorStateList != null) {
                    this.f7499n.setTextColor(colorStateList);
                }
            }
            if (!z(this.f7499n)) {
                c(this.f7499n, true);
            }
        }
        TextView textView2 = this.f7499n;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f7475J = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f7477L = colorStateList;
        TextView textView = this.f7499n;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class i extends AbstractC2014a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: o, reason: collision with root package name */
        int f7520o;

        /* renamed from: p, reason: collision with root package name */
        boolean f7521p;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i6) {
                return new i[i6];
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7520o = parcel.readInt();
            this.f7521p = parcel.readInt() != 0;
        }

        @Override // w.AbstractC2014a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f7520o);
            parcel.writeInt(this.f7521p ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class f implements androidx.appcompat.view.menu.j {

        /* renamed from: m, reason: collision with root package name */
        androidx.appcompat.view.menu.e f7516m;

        /* renamed from: n, reason: collision with root package name */
        androidx.appcompat.view.menu.g f7517n;

        f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void b(boolean z6) {
            if (this.f7517n != null) {
                androidx.appcompat.view.menu.e eVar = this.f7516m;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        if (this.f7516m.getItem(i6) == this.f7517n) {
                            return;
                        }
                    }
                }
                d(this.f7516m, this.f7517n);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean c() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean d(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f7506u;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f7506u);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f7505t);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f7506u = null;
            toolbar3.a();
            this.f7517n = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f7505t.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f7505t);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f7505t);
            }
            Toolbar.this.f7506u = gVar.getActionView();
            this.f7517n = gVar;
            ViewParent parent2 = Toolbar.this.f7506u.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f7506u);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.f6808a = (toolbar4.f7511z & 112) | 8388611;
                gVarGenerateDefaultLayoutParams.f7519b = 2;
                toolbar4.f7506u.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f7506u);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f7506u;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).onActionViewExpanded();
            }
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public void g(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f7516m;
            if (eVar2 != null && (gVar = this.f7517n) != null) {
                eVar2.f(gVar);
            }
            this.f7516m = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean i(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void a(androidx.appcompat.view.menu.e eVar, boolean z6) {
        }
    }
}
