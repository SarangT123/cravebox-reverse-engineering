package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.j;
import androidx.core.view.C0569l0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ViewDefaults;
import d.AbstractC1343a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements I, androidx.core.view.D, androidx.core.view.E {

    /* renamed from: S, reason: collision with root package name */
    static final int[] f7294S = {AbstractC1343a.f14385b, R.attr.windowContentOverlay};

    /* renamed from: T, reason: collision with root package name */
    private static final C0569l0 f7295T = new C0569l0.b().c(androidx.core.graphics.b.b(0, 1, 0, 1)).a();

    /* renamed from: U, reason: collision with root package name */
    private static final Rect f7296U = new Rect();

    /* renamed from: A, reason: collision with root package name */
    private final Rect f7297A;

    /* renamed from: B, reason: collision with root package name */
    private final Rect f7298B;

    /* renamed from: C, reason: collision with root package name */
    private final Rect f7299C;

    /* renamed from: D, reason: collision with root package name */
    private final Rect f7300D;

    /* renamed from: E, reason: collision with root package name */
    private final Rect f7301E;

    /* renamed from: F, reason: collision with root package name */
    private final Rect f7302F;

    /* renamed from: G, reason: collision with root package name */
    private C0569l0 f7303G;

    /* renamed from: H, reason: collision with root package name */
    private C0569l0 f7304H;

    /* renamed from: I, reason: collision with root package name */
    private C0569l0 f7305I;

    /* renamed from: J, reason: collision with root package name */
    private C0569l0 f7306J;

    /* renamed from: K, reason: collision with root package name */
    private d f7307K;

    /* renamed from: L, reason: collision with root package name */
    private OverScroller f7308L;

    /* renamed from: M, reason: collision with root package name */
    ViewPropertyAnimator f7309M;

    /* renamed from: N, reason: collision with root package name */
    final AnimatorListenerAdapter f7310N;

    /* renamed from: O, reason: collision with root package name */
    private final Runnable f7311O;

    /* renamed from: P, reason: collision with root package name */
    private final Runnable f7312P;

    /* renamed from: Q, reason: collision with root package name */
    private final androidx.core.view.F f7313Q;

    /* renamed from: R, reason: collision with root package name */
    private final f f7314R;

    /* renamed from: m, reason: collision with root package name */
    private int f7315m;

    /* renamed from: n, reason: collision with root package name */
    private int f7316n;

    /* renamed from: o, reason: collision with root package name */
    private ContentFrameLayout f7317o;

    /* renamed from: p, reason: collision with root package name */
    ActionBarContainer f7318p;

    /* renamed from: q, reason: collision with root package name */
    private J f7319q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f7320r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f7321s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f7322t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f7323u;

    /* renamed from: v, reason: collision with root package name */
    boolean f7324v;

    /* renamed from: w, reason: collision with root package name */
    private int f7325w;

    /* renamed from: x, reason: collision with root package name */
    private int f7326x;

    /* renamed from: y, reason: collision with root package name */
    private final Rect f7327y;

    /* renamed from: z, reason: collision with root package name */
    private final Rect f7328z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f7309M = null;
            actionBarOverlayLayout.f7324v = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f7309M = null;
            actionBarOverlayLayout.f7324v = false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.p();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f7309M = actionBarOverlayLayout.f7318p.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f7310N);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.p();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f7309M = actionBarOverlayLayout.f7318p.animate().translationY(-ActionBarOverlayLayout.this.f7318p.getHeight()).setListener(ActionBarOverlayLayout.this.f7310N);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface d {
        void a();

        void b();

        void c(boolean z6);

        void d();

        void e();

        void onWindowVisibilityChanged(int i6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i6, int i7) {
            super(i6, i7);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class f extends View {
        f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7316n = 0;
        this.f7327y = new Rect();
        this.f7328z = new Rect();
        this.f7297A = new Rect();
        this.f7298B = new Rect();
        this.f7299C = new Rect();
        this.f7300D = new Rect();
        this.f7301E = new Rect();
        this.f7302F = new Rect();
        C0569l0 c0569l0 = C0569l0.f8147b;
        this.f7303G = c0569l0;
        this.f7304H = c0569l0;
        this.f7305I = c0569l0;
        this.f7306J = c0569l0;
        this.f7310N = new a();
        this.f7311O = new b();
        this.f7312P = new c();
        q(context);
        this.f7313Q = new androidx.core.view.F(this);
        f fVar = new f(context);
        this.f7314R = fVar;
        addView(fVar);
    }

    private void j() {
        p();
        this.f7312P.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean k(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = r0
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = r0
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = r0
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            return r0
        L35:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.k(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    private boolean l() {
        androidx.core.view.X.d(this.f7314R, f7295T, this.f7298B);
        return !this.f7298B.equals(f7296U);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private J o(View view) {
        if (view instanceof J) {
            return (J) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void q(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f7294S);
        this.f7315m = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f7320r = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f7308L = new OverScroller(context);
    }

    private void s() {
        p();
        postDelayed(this.f7312P, 600L);
    }

    private void t() {
        p();
        postDelayed(this.f7311O, 600L);
    }

    private void v() {
        p();
        this.f7311O.run();
    }

    private boolean w(float f6) {
        this.f7308L.fling(0, 0, 0, (int) f6, 0, 0, androidx.customview.widget.a.INVALID_ID, ViewDefaults.NUMBER_OF_LINES);
        return this.f7308L.getFinalY() > this.f7318p.getHeight();
    }

    @Override // androidx.appcompat.widget.I
    public void a(Menu menu, j.a aVar) {
        u();
        this.f7319q.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.I
    public boolean b() {
        u();
        return this.f7319q.b();
    }

    @Override // androidx.appcompat.widget.I
    public void c() {
        u();
        this.f7319q.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.I
    public boolean d() {
        u();
        return this.f7319q.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f7320r != null) {
            int bottom = this.f7318p.getVisibility() == 0 ? (int) (this.f7318p.getBottom() + this.f7318p.getTranslationY() + 0.5f) : 0;
            this.f7320r.setBounds(0, bottom, getWidth(), this.f7320r.getIntrinsicHeight() + bottom);
            this.f7320r.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.I
    public boolean e() {
        u();
        return this.f7319q.e();
    }

    @Override // androidx.appcompat.widget.I
    public boolean f() {
        u();
        return this.f7319q.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.I
    public boolean g() {
        u();
        return this.f7319q.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f7318p;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f7313Q.a();
    }

    public CharSequence getTitle() {
        u();
        return this.f7319q.getTitle();
    }

    @Override // androidx.appcompat.widget.I
    public void h(int i6) {
        u();
        if (i6 == 2) {
            this.f7319q.u();
        } else if (i6 == 5) {
            this.f7319q.v();
        } else {
            if (i6 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.I
    public void i() {
        u();
        this.f7319q.h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        u();
        C0569l0 c0569l0W = C0569l0.w(windowInsets, this);
        boolean zK = k(this.f7318p, new Rect(c0569l0W.i(), c0569l0W.k(), c0569l0W.j(), c0569l0W.h()), true, true, false, true);
        androidx.core.view.X.d(this, c0569l0W, this.f7327y);
        Rect rect = this.f7327y;
        C0569l0 c0569l0L = c0569l0W.l(rect.left, rect.top, rect.right, rect.bottom);
        this.f7303G = c0569l0L;
        boolean z6 = true;
        if (!this.f7304H.equals(c0569l0L)) {
            this.f7304H = this.f7303G;
            zK = true;
        }
        if (this.f7328z.equals(this.f7327y)) {
            z6 = zK;
        } else {
            this.f7328z.set(this.f7327y);
        }
        if (z6) {
            requestLayout();
        }
        return c0569l0W.a().c().b().u();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        q(getContext());
        androidx.core.view.X.T(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i11 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i11, i12, measuredWidth + i11, measuredHeight + i12);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int measuredHeight;
        u();
        measureChildWithMargins(this.f7318p, i6, 0, i7, 0);
        e eVar = (e) this.f7318p.getLayoutParams();
        int iMax = Math.max(0, this.f7318p.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f7318p.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f7318p.getMeasuredState());
        boolean z6 = (androidx.core.view.X.B(this) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0;
        if (z6) {
            measuredHeight = this.f7315m;
            if (this.f7322t && this.f7318p.getTabContainer() != null) {
                measuredHeight += this.f7315m;
            }
        } else {
            measuredHeight = this.f7318p.getVisibility() != 8 ? this.f7318p.getMeasuredHeight() : 0;
        }
        this.f7297A.set(this.f7327y);
        this.f7305I = this.f7303G;
        if (this.f7321s || z6 || !l()) {
            this.f7305I = new C0569l0.b(this.f7305I).c(androidx.core.graphics.b.b(this.f7305I.i(), this.f7305I.k() + measuredHeight, this.f7305I.j(), this.f7305I.h())).a();
        } else {
            Rect rect = this.f7297A;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f7305I = this.f7305I.l(0, measuredHeight, 0, 0);
        }
        k(this.f7317o, this.f7297A, true, true, true, true);
        if (!this.f7306J.equals(this.f7305I)) {
            C0569l0 c0569l0 = this.f7305I;
            this.f7306J = c0569l0;
            androidx.core.view.X.e(this.f7317o, c0569l0);
        }
        measureChildWithMargins(this.f7317o, i6, 0, i7, 0);
        e eVar2 = (e) this.f7317o.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f7317o.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f7317o.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f7317o.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i6, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z6) {
        if (!this.f7323u || !z6) {
            return false;
        }
        if (w(f7)) {
            j();
        } else {
            v();
        }
        this.f7324v = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
    }

    @Override // androidx.core.view.E
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        onNestedScroll(view, i6, i7, i8, i9, i10);
    }

    @Override // androidx.core.view.D
    public void onNestedScrollAccepted(View view, View view2, int i6, int i7) {
        if (i7 == 0) {
            onNestedScrollAccepted(view, view2, i6);
        }
    }

    @Override // androidx.core.view.D
    public boolean onStartNestedScroll(View view, View view2, int i6, int i7) {
        return i7 == 0 && onStartNestedScroll(view, view2, i6);
    }

    @Override // androidx.core.view.D
    public void onStopNestedScroll(View view, int i6) {
        if (i6 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i6) {
        super.onWindowSystemUiVisibilityChanged(i6);
        u();
        int i7 = this.f7326x ^ i6;
        this.f7326x = i6;
        boolean z6 = (i6 & 4) == 0;
        boolean z7 = (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0;
        d dVar = this.f7307K;
        if (dVar != null) {
            dVar.c(!z7);
            if (z6 || !z7) {
                this.f7307K.a();
            } else {
                this.f7307K.d();
            }
        }
        if ((i7 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0 || this.f7307K == null) {
            return;
        }
        androidx.core.view.X.T(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        this.f7316n = i6;
        d dVar = this.f7307K;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i6);
        }
    }

    void p() {
        removeCallbacks(this.f7311O);
        removeCallbacks(this.f7312P);
        ViewPropertyAnimator viewPropertyAnimator = this.f7309M;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean r() {
        return this.f7321s;
    }

    public void setActionBarHideOffset(int i6) {
        p();
        this.f7318p.setTranslationY(-Math.max(0, Math.min(i6, this.f7318p.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f7307K = dVar;
        if (getWindowToken() != null) {
            this.f7307K.onWindowVisibilityChanged(this.f7316n);
            int i6 = this.f7326x;
            if (i6 != 0) {
                onWindowSystemUiVisibilityChanged(i6);
                androidx.core.view.X.T(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z6) {
        this.f7322t = z6;
    }

    public void setHideOnContentScrollEnabled(boolean z6) {
        if (z6 != this.f7323u) {
            this.f7323u = z6;
            if (z6) {
                return;
            }
            p();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i6) {
        u();
        this.f7319q.setIcon(i6);
    }

    public void setLogo(int i6) {
        u();
        this.f7319q.m(i6);
    }

    public void setOverlayMode(boolean z6) {
        this.f7321s = z6;
    }

    @Override // androidx.appcompat.widget.I
    public void setWindowCallback(Window.Callback callback) {
        u();
        this.f7319q.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.I
    public void setWindowTitle(CharSequence charSequence) {
        u();
        this.f7319q.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void u() {
        if (this.f7317o == null) {
            this.f7317o = (ContentFrameLayout) findViewById(d.f.f14480b);
            this.f7318p = (ActionBarContainer) findViewById(d.f.f14481c);
            this.f7319q = o(findViewById(d.f.f14479a));
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    @Override // androidx.core.view.D
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr, int i8) {
        if (i8 == 0) {
            onNestedPreScroll(view, i6, i7, iArr);
        }
    }

    @Override // androidx.core.view.D
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10) {
        if (i10 == 0) {
            onNestedScroll(view, i6, i7, i8, i9);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        this.f7313Q.b(view, view2, i6);
        this.f7325w = getActionBarHideOffset();
        p();
        d dVar = this.f7307K;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        if ((i6 & 2) == 0 || this.f7318p.getVisibility() != 0) {
            return false;
        }
        return this.f7323u;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f7323u && !this.f7324v) {
            if (this.f7325w <= this.f7318p.getHeight()) {
                t();
            } else {
                s();
            }
        }
        d dVar = this.f7307K;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        int i10 = this.f7325w + i7;
        this.f7325w = i10;
        setActionBarHideOffset(i10);
    }

    public void setIcon(Drawable drawable) {
        u();
        this.f7319q.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z6) {
    }

    public void setUiOptions(int i6) {
    }
}
