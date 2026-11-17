package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.T;
import com.facebook.react.uimanager.ViewDefaults;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ActionMenuView extends T implements e.b, androidx.appcompat.view.menu.k {

    /* renamed from: B, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f7332B;

    /* renamed from: C, reason: collision with root package name */
    private Context f7333C;

    /* renamed from: D, reason: collision with root package name */
    private int f7334D;

    /* renamed from: E, reason: collision with root package name */
    private boolean f7335E;

    /* renamed from: F, reason: collision with root package name */
    private C0523c f7336F;

    /* renamed from: G, reason: collision with root package name */
    private j.a f7337G;

    /* renamed from: H, reason: collision with root package name */
    e.a f7338H;

    /* renamed from: I, reason: collision with root package name */
    private boolean f7339I;

    /* renamed from: J, reason: collision with root package name */
    private int f7340J;

    /* renamed from: K, reason: collision with root package name */
    private int f7341K;

    /* renamed from: L, reason: collision with root package name */
    private int f7342L;

    /* renamed from: M, reason: collision with root package name */
    e f7343M;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        boolean a();

        boolean b();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c extends T.a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f7344a;

        /* renamed from: b, reason: collision with root package name */
        public int f7345b;

        /* renamed from: c, reason: collision with root package name */
        public int f7346c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f7347d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f7348e;

        /* renamed from: f, reason: collision with root package name */
        boolean f7349f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super((ViewGroup.LayoutParams) cVar);
            this.f7344a = cVar.f7344a;
        }

        public c(int i6, int i7) {
            super(i6, i7);
            this.f7344a = false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class d implements e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e eVar2 = ActionMenuView.this.f7343M;
            return eVar2 != null && eVar2.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            e.a aVar = ActionMenuView.this.f7338H;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static int H(android.view.View r5, int r6, int r7, int r8, int r9) {
        /*
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.appcompat.widget.ActionMenuView$c r0 = (androidx.appcompat.widget.ActionMenuView.c) r0
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            int r1 = r1 - r9
            int r8 = android.view.View.MeasureSpec.getMode(r8)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            boolean r9 = r5 instanceof androidx.appcompat.view.menu.ActionMenuItemView
            if (r9 == 0) goto L1b
            r9 = r5
            androidx.appcompat.view.menu.ActionMenuItemView r9 = (androidx.appcompat.view.menu.ActionMenuItemView) r9
            goto L1c
        L1b:
            r9 = 0
        L1c:
            r1 = 0
            r2 = 1
            if (r9 == 0) goto L28
            boolean r9 = r9.f()
            if (r9 == 0) goto L28
            r9 = r2
            goto L29
        L28:
            r9 = r1
        L29:
            if (r7 <= 0) goto L4c
            r3 = 2
            if (r9 == 0) goto L30
            if (r7 < r3) goto L4c
        L30:
            int r7 = r7 * r6
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r4)
            r5.measure(r7, r8)
            int r7 = r5.getMeasuredWidth()
            int r4 = r7 / r6
            int r7 = r7 % r6
            if (r7 == 0) goto L45
            int r4 = r4 + 1
        L45:
            if (r9 == 0) goto L4a
            if (r4 >= r3) goto L4a
            goto L4d
        L4a:
            r3 = r4
            goto L4d
        L4c:
            r3 = r1
        L4d:
            boolean r7 = r0.f7344a
            if (r7 != 0) goto L54
            if (r9 == 0) goto L54
            r1 = r2
        L54:
            r0.f7347d = r1
            r0.f7345b = r3
            int r6 = r6 * r3
            r7 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r7)
            r5.measure(r6, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.H(android.view.View, int, int, int, int):int");
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    private void I(int i6, int i7) {
        long j6;
        int i8;
        int i9;
        boolean z6;
        boolean z7;
        ?? r32;
        int i10;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, paddingTop, -2);
        int i11 = size - paddingLeft;
        int i12 = this.f7341K;
        int i13 = i11 / i12;
        int i14 = i11 % i12;
        if (i13 == 0) {
            setMeasuredDimension(i11, 0);
            return;
        }
        int i15 = i12 + (i14 / i13);
        int childCount = getChildCount();
        int iMax = 0;
        int i16 = 0;
        boolean z8 = false;
        int i17 = 0;
        int iMax2 = 0;
        int i18 = 0;
        long j7 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            int i19 = size2;
            if (childAt.getVisibility() == 8) {
                i10 = i15;
            } else {
                boolean z9 = childAt instanceof ActionMenuItemView;
                i17++;
                if (z9) {
                    int i20 = this.f7342L;
                    z7 = z9;
                    r32 = 0;
                    childAt.setPadding(i20, 0, i20, 0);
                } else {
                    z7 = z9;
                    r32 = 0;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f7349f = r32;
                cVar.f7346c = r32;
                cVar.f7345b = r32;
                cVar.f7347d = r32;
                ((LinearLayout.LayoutParams) cVar).leftMargin = r32;
                ((LinearLayout.LayoutParams) cVar).rightMargin = r32;
                cVar.f7348e = z7 && ((ActionMenuItemView) childAt).f();
                int iH = H(childAt, i15, cVar.f7344a ? 1 : i13, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iH);
                i10 = i15;
                if (cVar.f7347d) {
                    i18++;
                }
                if (cVar.f7344a) {
                    z8 = true;
                }
                i13 -= iH;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iH == 1) {
                    j7 |= 1 << i16;
                }
            }
            i16++;
            size2 = i19;
            i15 = i10;
        }
        int i21 = size2;
        int i22 = i15;
        char c6 = 2;
        boolean z10 = z8 && i17 == 2;
        boolean z11 = false;
        while (i18 > 0 && i13 > 0) {
            int i23 = ViewDefaults.NUMBER_OF_LINES;
            long j8 = 0;
            char c7 = c6;
            int i24 = 0;
            int i25 = 0;
            j6 = 1;
            while (i25 < childCount) {
                c cVar2 = (c) getChildAt(i25).getLayoutParams();
                boolean z12 = z10;
                if (cVar2.f7347d) {
                    int i26 = cVar2.f7345b;
                    if (i26 < i23) {
                        j8 = 1 << i25;
                        i23 = i26;
                        i24 = 1;
                    } else if (i26 == i23) {
                        j8 |= 1 << i25;
                        i24++;
                    }
                }
                i25++;
                z10 = z12;
            }
            boolean z13 = z10;
            j7 |= j8;
            if (i24 > i13) {
                break;
            }
            int i27 = i23 + 1;
            int i28 = 0;
            while (i28 < childCount) {
                View childAt2 = getChildAt(i28);
                c cVar3 = (c) childAt2.getLayoutParams();
                long j9 = 1 << i28;
                if ((j8 & j9) == 0) {
                    if (cVar3.f7345b == i27) {
                        j7 |= j9;
                    }
                    i9 = i28;
                } else {
                    if (!z13 || !cVar3.f7348e) {
                        i9 = i28;
                        z6 = true;
                    } else if (i13 == 1) {
                        int i29 = this.f7342L;
                        z6 = true;
                        i9 = i28;
                        childAt2.setPadding(i29 + i22, 0, i29, 0);
                    } else {
                        i9 = i28;
                        z6 = true;
                    }
                    cVar3.f7345b++;
                    cVar3.f7349f = z6;
                    i13--;
                }
                i28 = i9 + 1;
            }
            c6 = c7;
            z10 = z13;
            z11 = true;
        }
        j6 = 1;
        boolean z14 = !z8 && i17 == 1;
        if (i13 <= 0 || j7 == 0 || (i13 >= i17 - 1 && !z14 && iMax2 <= 1)) {
            i8 = 0;
        } else {
            float fBitCount = Long.bitCount(j7);
            if (z14) {
                i8 = 0;
            } else {
                if ((j7 & j6) != 0) {
                    i8 = 0;
                    if (!((c) getChildAt(0).getLayoutParams()).f7348e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i8 = 0;
                }
                int i30 = childCount - 1;
                if ((j7 & (1 << i30)) != 0 && !((c) getChildAt(i30).getLayoutParams()).f7348e) {
                    fBitCount -= 0.5f;
                }
            }
            int i31 = fBitCount > 0.0f ? (int) ((i13 * i22) / fBitCount) : i8;
            boolean z15 = z11;
            for (int i32 = i8; i32 < childCount; i32++) {
                if ((j7 & (1 << i32)) != 0) {
                    View childAt3 = getChildAt(i32);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f7346c = i31;
                        cVar4.f7349f = true;
                        if (i32 == 0 && !cVar4.f7348e) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = (-i31) / 2;
                        }
                        z15 = true;
                    } else if (cVar4.f7344a) {
                        cVar4.f7346c = i31;
                        cVar4.f7349f = true;
                        ((LinearLayout.LayoutParams) cVar4).rightMargin = (-i31) / 2;
                        z15 = true;
                    } else {
                        if (i32 != 0) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = i31 / 2;
                        }
                        if (i32 != childCount - 1) {
                            ((LinearLayout.LayoutParams) cVar4).rightMargin = i31 / 2;
                        }
                    }
                }
            }
            z11 = z15;
        }
        if (z11) {
            for (int i33 = i8; i33 < childCount; i33++) {
                View childAt4 = getChildAt(i33);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f7349f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f7345b * i22) + cVar5.f7346c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i11, mode != 1073741824 ? iMax : i21);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.T
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        c cVar = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (((LinearLayout.LayoutParams) cVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
        }
        return cVar;
    }

    public c B() {
        c cVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        cVarGenerateDefaultLayoutParams.f7344a = true;
        return cVarGenerateDefaultLayoutParams;
    }

    protected boolean C(int i6) {
        boolean zA = false;
        if (i6 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i6 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i6);
        if (i6 < getChildCount() && (childAt instanceof a)) {
            zA = ((a) childAt).a();
        }
        return (i6 <= 0 || !(childAt2 instanceof a)) ? zA : ((a) childAt2).b() | zA;
    }

    public boolean D() {
        C0523c c0523c = this.f7336F;
        return c0523c != null && c0523c.B();
    }

    public boolean E() {
        C0523c c0523c = this.f7336F;
        return c0523c != null && c0523c.D();
    }

    public boolean F() {
        C0523c c0523c = this.f7336F;
        return c0523c != null && c0523c.E();
    }

    public boolean G() {
        return this.f7335E;
    }

    public androidx.appcompat.view.menu.e J() {
        return this.f7332B;
    }

    public void K(j.a aVar, e.a aVar2) {
        this.f7337G = aVar;
        this.f7338H = aVar2;
    }

    public boolean L() {
        C0523c c0523c = this.f7336F;
        return c0523c != null && c0523c.K();
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean a(androidx.appcompat.view.menu.g gVar) {
        return this.f7332B.M(gVar, 0);
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(androidx.appcompat.view.menu.e eVar) {
        this.f7332B = eVar;
    }

    @Override // androidx.appcompat.widget.T, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f7332B == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            this.f7332B = eVar;
            eVar.S(new d());
            C0523c c0523c = new C0523c(context);
            this.f7336F = c0523c;
            c0523c.J(true);
            C0523c c0523c2 = this.f7336F;
            j.a bVar = this.f7337G;
            if (bVar == null) {
                bVar = new b();
            }
            c0523c2.f(bVar);
            this.f7332B.c(this.f7336F, this.f7333C);
            this.f7336F.H(this);
        }
        return this.f7332B;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f7336F.A();
    }

    public int getPopupTheme() {
        return this.f7334D;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0523c c0523c = this.f7336F;
        if (c0523c != null) {
            c0523c.b(false);
            if (this.f7336F.E()) {
                this.f7336F.B();
                this.f7336F.K();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x();
    }

    @Override // androidx.appcompat.widget.T, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        int width;
        int paddingLeft;
        if (!this.f7339I) {
            super.onLayout(z6, i6, i7, i8, i9);
            return;
        }
        int childCount = getChildCount();
        int i10 = (i9 - i7) / 2;
        int dividerWidth = getDividerWidth();
        int i11 = i8 - i6;
        int paddingRight = (i11 - getPaddingRight()) - getPaddingLeft();
        boolean zB = r0.b(this);
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f7344a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (C(i14)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zB) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i15 = i10 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i15, width, measuredHeight + i15);
                    paddingRight -= measuredWidth;
                    i12 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    C(i14);
                    i13++;
                }
            }
        }
        if (childCount == 1 && i12 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i16 = (i11 / 2) - (measuredWidth2 / 2);
            int i17 = i10 - (measuredHeight2 / 2);
            childAt2.layout(i16, i17, measuredWidth2 + i16, measuredHeight2 + i17);
            return;
        }
        int i18 = i13 - (i12 ^ 1);
        int iMax = Math.max(0, i18 > 0 ? paddingRight / i18 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt3 = getChildAt(i19);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f7344a) {
                    int i20 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i21 = i10 - (measuredHeight3 / 2);
                    childAt3.layout(i20 - measuredWidth3, i21, i20, measuredHeight3 + i21);
                    width2 = i20 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt4 = getChildAt(i22);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f7344a) {
                int i23 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i24 = i10 - (measuredHeight4 / 2);
                childAt4.layout(i23, i24, i23 + measuredWidth4, measuredHeight4 + i24);
                paddingLeft2 = i23 + measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.T, android.view.View
    protected void onMeasure(int i6, int i7) {
        androidx.appcompat.view.menu.e eVar;
        boolean z6 = this.f7339I;
        boolean z7 = View.MeasureSpec.getMode(i6) == 1073741824;
        this.f7339I = z7;
        if (z6 != z7) {
            this.f7340J = 0;
        }
        int size = View.MeasureSpec.getSize(i6);
        if (this.f7339I && (eVar = this.f7332B) != null && size != this.f7340J) {
            this.f7340J = size;
            eVar.L(true);
        }
        int childCount = getChildCount();
        if (this.f7339I && childCount > 0) {
            I(i6, i7);
            return;
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            c cVar = (c) getChildAt(i8).getLayoutParams();
            ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
            ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
        }
        super.onMeasure(i6, i7);
    }

    public void setExpandedActionViewsExclusive(boolean z6) {
        this.f7336F.G(z6);
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.f7343M = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f7336F.I(drawable);
    }

    public void setOverflowReserved(boolean z6) {
        this.f7335E = z6;
    }

    public void setPopupTheme(int i6) {
        if (this.f7334D != i6) {
            this.f7334D = i6;
            if (i6 == 0) {
                this.f7333C = getContext();
            } else {
                this.f7333C = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setPresenter(C0523c c0523c) {
        this.f7336F = c0523c;
        c0523c.H(this);
    }

    public void x() {
        C0523c c0523c = this.f7336F;
        if (c0523c != null) {
            c0523c.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.T
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.T
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f7341K = (int) (56.0f * f6);
        this.f7342L = (int) (f6 * 4.0f);
        this.f7333C = context;
        this.f7334D = 0;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b implements j.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z6) {
        }
    }
}
