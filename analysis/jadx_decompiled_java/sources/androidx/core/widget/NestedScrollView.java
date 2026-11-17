package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.B;
import androidx.core.view.C;
import androidx.core.view.C0546a;
import androidx.core.view.C0574o;
import androidx.core.view.E;
import androidx.core.view.F;
import androidx.core.view.InterfaceC0576p;
import androidx.core.view.X;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.progressbar.ProgressBarContainerView;
import com.microsoft.codepush.react.CodePushConstants;
import n.AbstractC1718a;
import s.w;
import s.y;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements E {

    /* renamed from: P, reason: collision with root package name */
    private static final float f8205P = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: Q, reason: collision with root package name */
    private static final a f8206Q = new a();

    /* renamed from: R, reason: collision with root package name */
    private static final int[] f8207R = {R.attr.fillViewport};

    /* renamed from: A, reason: collision with root package name */
    private int f8208A;

    /* renamed from: B, reason: collision with root package name */
    private int f8209B;

    /* renamed from: C, reason: collision with root package name */
    private int f8210C;

    /* renamed from: D, reason: collision with root package name */
    private int f8211D;

    /* renamed from: E, reason: collision with root package name */
    private final int[] f8212E;

    /* renamed from: F, reason: collision with root package name */
    private final int[] f8213F;

    /* renamed from: G, reason: collision with root package name */
    private int f8214G;

    /* renamed from: H, reason: collision with root package name */
    private int f8215H;

    /* renamed from: I, reason: collision with root package name */
    private e f8216I;

    /* renamed from: J, reason: collision with root package name */
    private final F f8217J;

    /* renamed from: K, reason: collision with root package name */
    private final C f8218K;

    /* renamed from: L, reason: collision with root package name */
    private float f8219L;

    /* renamed from: M, reason: collision with root package name */
    private d f8220M;

    /* renamed from: N, reason: collision with root package name */
    final c f8221N;

    /* renamed from: O, reason: collision with root package name */
    C0574o f8222O;

    /* renamed from: m, reason: collision with root package name */
    private final float f8223m;

    /* renamed from: n, reason: collision with root package name */
    private long f8224n;

    /* renamed from: o, reason: collision with root package name */
    private final Rect f8225o;

    /* renamed from: p, reason: collision with root package name */
    private OverScroller f8226p;

    /* renamed from: q, reason: collision with root package name */
    public EdgeEffect f8227q;

    /* renamed from: r, reason: collision with root package name */
    public EdgeEffect f8228r;

    /* renamed from: s, reason: collision with root package name */
    private int f8229s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f8230t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f8231u;

    /* renamed from: v, reason: collision with root package name */
    private View f8232v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f8233w;

    /* renamed from: x, reason: collision with root package name */
    private VelocityTracker f8234x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f8235y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f8236z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a extends C0546a {
        a() {
        }

        @Override // androidx.core.view.C0546a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            y.a(accessibilityEvent, nestedScrollView.getScrollX());
            y.b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.C0546a
        public void onInitializeAccessibilityNodeInfo(View view, w wVar) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            wVar.p0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            wVar.H0(true);
            if (nestedScrollView.getScrollY() > 0) {
                wVar.b(w.a.f17222q);
                wVar.b(w.a.f17189B);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                wVar.b(w.a.f17221p);
                wVar.b(w.a.f17191D);
            }
        }

        @Override // androidx.core.view.C0546a
        public boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
            if (super.performAccessibilityAction(view, i6, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i6 != 4096) {
                if (i6 == 8192 || i6 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.Q(0, iMax, true);
                    return true;
                }
                if (i6 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.Q(0, iMin, true);
            return true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {
        static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements InterfaceC0576p {
        c() {
        }

        @Override // androidx.core.view.InterfaceC0576p
        public boolean a(float f6) {
            if (f6 == 0.0f) {
                return false;
            }
            c();
            NestedScrollView.this.p((int) f6);
            return true;
        }

        @Override // androidx.core.view.InterfaceC0576p
        public float b() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }

        @Override // androidx.core.view.InterfaceC0576p
        public void c() {
            NestedScrollView.this.f8226p.abortAnimation();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface d {
        void a(NestedScrollView nestedScrollView, int i6, int i7, int i8, int i9);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: m, reason: collision with root package name */
        public int f8238m;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i6) {
                return new e[i6];
            }
        }

        e(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f8238m + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f8238m);
        }

        e(Parcel parcel) {
            super(parcel);
            this.f8238m = parcel.readInt();
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1718a.f16538c);
    }

    private boolean A(View view, int i6, int i7) {
        view.getDrawingRect(this.f8225o);
        offsetDescendantRectToMyCoords(view, this.f8225o);
        return this.f8225o.bottom + i6 >= getScrollY() && this.f8225o.top - i6 <= getScrollY() + i7;
    }

    private void B(int i6, int i7, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i6);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f8218K.e(0, scrollY2, 0, i6 - scrollY2, null, i7, iArr);
    }

    private void C(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f8211D) {
            int i6 = actionIndex == 0 ? 1 : 0;
            this.f8229s = (int) motionEvent.getY(i6);
            this.f8211D = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f8234x;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void F() {
        VelocityTracker velocityTracker = this.f8234x;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8234x = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int G(int r4, float r5) {
        /*
            r3 = this;
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r4 = (float) r4
            int r0 = r3.getHeight()
            float r0 = (float) r0
            float r4 = r4 / r0
            android.widget.EdgeEffect r0 = r3.f8227q
            float r0 = androidx.core.widget.d.b(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L31
            android.widget.EdgeEffect r0 = r3.f8227q
            float r4 = -r4
            float r4 = androidx.core.widget.d.d(r0, r4, r5)
            float r4 = -r4
            android.widget.EdgeEffect r5 = r3.f8227q
            float r5 = androidx.core.widget.d.b(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L2f
            android.widget.EdgeEffect r5 = r3.f8227q
            r5.onRelease()
        L2f:
            r1 = r4
            goto L54
        L31:
            android.widget.EdgeEffect r0 = r3.f8228r
            float r0 = androidx.core.widget.d.b(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L54
            android.widget.EdgeEffect r0 = r3.f8228r
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r5
            float r4 = androidx.core.widget.d.d(r0, r4, r2)
            android.widget.EdgeEffect r5 = r3.f8228r
            float r5 = androidx.core.widget.d.b(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L2f
            android.widget.EdgeEffect r5 = r3.f8228r
            r5.onRelease()
            goto L2f
        L54:
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r1 = r1 * r4
            int r4 = java.lang.Math.round(r1)
            if (r4 == 0) goto L63
            r3.invalidate()
        L63:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.G(int, float):int");
    }

    private void H(boolean z6) {
        if (z6) {
            R(2, 1);
        } else {
            T(1);
        }
        this.f8215H = getScrollY();
        postInvalidateOnAnimation();
    }

    private boolean I(int i6, int i7, int i8) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i9 = height + scrollY;
        boolean z6 = false;
        boolean z7 = i6 == 33;
        View viewO = o(z7, i7, i8);
        if (viewO == null) {
            viewO = this;
        }
        if (i7 < scrollY || i8 > i9) {
            J(z7 ? i7 - scrollY : i8 - i9, 0, 1, true);
            z6 = true;
        }
        if (viewO != findFocus()) {
            viewO.requestFocus(i6);
        }
        return z6;
    }

    private int J(int i6, int i7, int i8, boolean z6) {
        int i9;
        int i10;
        VelocityTracker velocityTracker;
        if (i8 == 1) {
            R(2, i8);
        }
        boolean z7 = false;
        if (i(0, i6, this.f8213F, this.f8212E, i8)) {
            int i11 = i6 - this.f8213F[1];
            i10 = this.f8212E[1];
            i9 = i11;
        } else {
            i9 = i6;
            i10 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z8 = d() && !z6;
        int i12 = i9;
        boolean z9 = D(0, i9, 0, scrollY, 0, scrollRange, 0, 0, true) && !s(i8);
        int scrollY2 = getScrollY() - scrollY;
        int[] iArr = this.f8213F;
        iArr[1] = 0;
        j(0, scrollY2, 0, i12 - scrollY2, this.f8212E, i8, iArr);
        int i13 = i10 + this.f8212E[1];
        int i14 = i12 - this.f8213F[1];
        int i15 = scrollY + i14;
        if (i15 < 0) {
            if (z8) {
                androidx.core.widget.d.d(this.f8227q, (-i14) / getHeight(), i7 / getWidth());
                if (!this.f8228r.isFinished()) {
                    this.f8228r.onRelease();
                }
            }
        } else if (i15 > scrollRange && z8) {
            androidx.core.widget.d.d(this.f8228r, i14 / getHeight(), 1.0f - (i7 / getWidth()));
            if (!this.f8227q.isFinished()) {
                this.f8227q.onRelease();
            }
        }
        if (this.f8227q.isFinished() && this.f8228r.isFinished()) {
            z7 = z9;
        } else {
            postInvalidateOnAnimation();
        }
        if (z7 && i8 == 0 && (velocityTracker = this.f8234x) != null) {
            velocityTracker.clear();
        }
        if (i8 == 1) {
            T(i8);
            this.f8227q.onRelease();
            this.f8228r.onRelease();
        }
        return i13;
    }

    private void K(View view) {
        view.getDrawingRect(this.f8225o);
        offsetDescendantRectToMyCoords(view, this.f8225o);
        int iG = g(this.f8225o);
        if (iG != 0) {
            scrollBy(0, iG);
        }
    }

    private boolean L(Rect rect, boolean z6) {
        int iG = g(rect);
        boolean z7 = iG != 0;
        if (z7) {
            if (z6) {
                scrollBy(0, iG);
                return z7;
            }
            N(0, iG);
        }
        return z7;
    }

    private boolean M(EdgeEffect edgeEffect, int i6) {
        if (i6 > 0) {
            return true;
        }
        return r(-i6) < androidx.core.widget.d.b(edgeEffect) * ((float) getHeight());
    }

    private void O(int i6, int i7, int i8, boolean z6) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f8224n > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f8226p.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i7 + scrollY, Math.max(0, height - height2))) - scrollY, i8);
            H(z6);
        } else {
            if (!this.f8226p.isFinished()) {
                a();
            }
            scrollBy(i6, i7);
        }
        this.f8224n = AnimationUtils.currentAnimationTimeMillis();
    }

    private boolean S(MotionEvent motionEvent) {
        boolean z6;
        if (androidx.core.widget.d.b(this.f8227q) != 0.0f) {
            androidx.core.widget.d.d(this.f8227q, 0.0f, motionEvent.getX() / getWidth());
            z6 = true;
        } else {
            z6 = false;
        }
        if (androidx.core.widget.d.b(this.f8228r) == 0.0f) {
            return z6;
        }
        androidx.core.widget.d.d(this.f8228r, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void a() {
        this.f8226p.abortAnimation();
        T(1);
    }

    private boolean d() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0);
    }

    private boolean e() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    private static int f(int i6, int i7, int i8) {
        if (i7 >= i8 || i6 < 0) {
            return 0;
        }
        return i7 + i6 > i8 ? i8 - i7 : i6;
    }

    private void k(int i6) {
        if (i6 != 0) {
            if (this.f8236z) {
                N(0, i6);
            } else {
                scrollBy(0, i6);
            }
        }
    }

    private boolean l(int i6) {
        if (androidx.core.widget.d.b(this.f8227q) != 0.0f) {
            if (M(this.f8227q, i6)) {
                this.f8227q.onAbsorb(i6);
                return true;
            }
            p(-i6);
            return true;
        }
        if (androidx.core.widget.d.b(this.f8228r) == 0.0f) {
            return false;
        }
        int i7 = -i6;
        if (M(this.f8228r, i7)) {
            this.f8228r.onAbsorb(i7);
            return true;
        }
        p(i7);
        return true;
    }

    private void m() {
        this.f8211D = -1;
        this.f8233w = false;
        F();
        T(0);
        this.f8227q.onRelease();
        this.f8228r.onRelease();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.view.View o(boolean r13, int r14, int r15) {
        /*
            r12 = this;
            r0 = 2
            java.util.ArrayList r0 = r12.getFocusables(r0)
            int r1 = r0.size()
            r2 = 0
            r3 = 0
            r4 = r3
            r5 = r4
        Ld:
            if (r4 >= r1) goto L53
            java.lang.Object r6 = r0.get(r4)
            android.view.View r6 = (android.view.View) r6
            int r7 = r6.getTop()
            int r8 = r6.getBottom()
            if (r14 >= r8) goto L50
            if (r7 >= r15) goto L50
            r9 = 1
            if (r14 >= r7) goto L28
            if (r8 >= r15) goto L28
            r10 = r9
            goto L29
        L28:
            r10 = r3
        L29:
            if (r2 != 0) goto L2e
            r2 = r6
            r5 = r10
            goto L50
        L2e:
            if (r13 == 0) goto L36
            int r11 = r2.getTop()
            if (r7 < r11) goto L3e
        L36:
            if (r13 != 0) goto L40
            int r7 = r2.getBottom()
            if (r8 <= r7) goto L40
        L3e:
            r7 = r9
            goto L41
        L40:
            r7 = r3
        L41:
            if (r5 == 0) goto L48
            if (r10 == 0) goto L50
            if (r7 == 0) goto L50
            goto L4f
        L48:
            if (r10 == 0) goto L4d
            r2 = r6
            r5 = r9
            goto L50
        L4d:
            if (r7 == 0) goto L50
        L4f:
            r2 = r6
        L50:
            int r4 = r4 + 1
            goto Ld
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.o(boolean, int, int):android.view.View");
    }

    private float r(int i6) {
        double dLog = Math.log((Math.abs(i6) * 0.35f) / (this.f8223m * 0.015f));
        float f6 = f8205P;
        return (float) (this.f8223m * 0.015f * Math.exp((f6 / (f6 - 1.0d)) * dLog));
    }

    private boolean t(int i6, int i7) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i7 >= childAt.getTop() - scrollY && i7 < childAt.getBottom() - scrollY && i6 >= childAt.getLeft() && i6 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    private void u() {
        VelocityTracker velocityTracker = this.f8234x;
        if (velocityTracker == null) {
            this.f8234x = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void v() {
        this.f8226p = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(CodePushConstants.DOWNLOAD_BUFFER_SIZE);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f8208A = viewConfiguration.getScaledTouchSlop();
        this.f8209B = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f8210C = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void w() {
        if (this.f8234x == null) {
            this.f8234x = VelocityTracker.obtain();
        }
    }

    private void x(int i6, int i7) {
        this.f8229s = i6;
        this.f8211D = i7;
        R(2, 0);
    }

    private boolean y(View view) {
        return !A(view, 0, getHeight());
    }

    private static boolean z(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && z((View) parent, view2);
    }

    boolean D(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, boolean z6) {
        boolean z7;
        boolean z8;
        int i14;
        int overScrollMode = getOverScrollMode();
        boolean z9 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z10 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z11 = overScrollMode == 0 || (overScrollMode == 1 && z9);
        boolean z12 = overScrollMode == 0 || (overScrollMode == 1 && z10);
        int i15 = i8 + i6;
        int i16 = !z11 ? 0 : i12;
        int i17 = i9 + i7;
        int i18 = !z12 ? 0 : i13;
        int i19 = -i16;
        int i20 = i16 + i10;
        int i21 = -i18;
        int i22 = i18 + i11;
        if (i15 > i20) {
            i15 = i20;
            z7 = true;
        } else if (i15 < i19) {
            z7 = true;
            i15 = i19;
        } else {
            z7 = false;
        }
        if (i17 > i22) {
            i17 = i22;
            z8 = true;
        } else if (i17 < i21) {
            z8 = true;
            i17 = i21;
        } else {
            z8 = false;
        }
        if (!z8 || s(1)) {
            i14 = i15;
        } else {
            int i23 = i15;
            this.f8226p.springBack(i23, i17, 0, 0, 0, getScrollRange());
            i14 = i23;
        }
        onOverScrolled(i14, i17, z7, z8);
        return z7 || z8;
    }

    public boolean E(int i6) {
        boolean z6 = i6 == 130;
        int height = getHeight();
        if (z6) {
            this.f8225o.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f8225o;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f8225o.top = getScrollY() - height;
            Rect rect2 = this.f8225o;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f8225o;
        int i7 = rect3.top;
        int i8 = height + i7;
        rect3.bottom = i8;
        return I(i6, i7, i8);
    }

    public final void N(int i6, int i7) {
        O(i6, i7, 250, false);
    }

    void P(int i6, int i7, int i8, boolean z6) {
        O(i6 - getScrollX(), i7 - getScrollY(), i8, z6);
    }

    void Q(int i6, int i7, boolean z6) {
        P(i6, i7, 250, z6);
    }

    public boolean R(int i6, int i7) {
        return this.f8218K.q(i6, i7);
    }

    public void T(int i6) {
        this.f8218K.s(i6);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public boolean c(int i6) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i6);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !A(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i6 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i6 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i6 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            J(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.f8225o);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f8225o);
            J(g(this.f8225o), 0, 1, true);
            viewFindNextFocus.requestFocus(i6);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && y(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        int i6;
        if (this.f8226p.isFinished()) {
            return;
        }
        this.f8226p.computeScrollOffset();
        int currY = this.f8226p.getCurrY();
        int iH = h(currY - this.f8215H);
        this.f8215H = currY;
        int[] iArr = this.f8213F;
        iArr[1] = 0;
        i(0, iH, iArr, null, 1);
        int i7 = iH - this.f8213F[1];
        int scrollRange = getScrollRange();
        if (i7 != 0) {
            int scrollY = getScrollY();
            D(0, i7, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            i6 = scrollRange;
            int scrollY2 = getScrollY() - scrollY;
            int i8 = i7 - scrollY2;
            int[] iArr2 = this.f8213F;
            iArr2[1] = 0;
            j(0, scrollY2, 0, i8, this.f8212E, 1, iArr2);
            i7 = i8 - this.f8213F[1];
        } else {
            i6 = scrollRange;
        }
        if (i7 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && i6 > 0)) {
                if (i7 < 0) {
                    if (this.f8227q.isFinished()) {
                        this.f8227q.onAbsorb((int) this.f8226p.getCurrVelocity());
                    }
                } else if (this.f8228r.isFinished()) {
                    this.f8228r.onAbsorb((int) this.f8226p.getCurrVelocity());
                }
            }
            a();
        }
        if (this.f8226p.isFinished()) {
            T(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || n(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f6, float f7, boolean z6) {
        return this.f8218K.a(f6, f7, z6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f6, float f7) {
        return this.f8218K.b(f6, f7);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return i(i6, i7, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return this.f8218K.f(i6, i7, i8, i9, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.f8227q.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (b.a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.f8227q.setSize(width, height);
            if (this.f8227q.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.f8228r.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (b.a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (b.a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f8228r.setSize(width2, height2);
        if (this.f8228r.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    protected int g(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i6 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i7 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i6 - verticalFadingEdgeLength : i6;
        int i8 = rect.bottom;
        if (i8 > i7 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i7, (childAt.getBottom() + layoutParams.bottomMargin) - i6);
        }
        if (rect.top >= scrollY || i8 >= i7) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i7 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f8217J.a();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    float getVerticalScrollFactorCompat() {
        if (this.f8219L == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f8219L = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f8219L;
    }

    int h(int i6) {
        int height = getHeight();
        if (i6 > 0 && androidx.core.widget.d.b(this.f8227q) != 0.0f) {
            int iRound = Math.round(((-height) / 4.0f) * androidx.core.widget.d.d(this.f8227q, ((-i6) * 4.0f) / height, 0.5f));
            if (iRound != i6) {
                this.f8227q.finish();
            }
            return i6 - iRound;
        }
        if (i6 >= 0 || androidx.core.widget.d.b(this.f8228r) == 0.0f) {
            return i6;
        }
        float f6 = height;
        int iRound2 = Math.round((f6 / 4.0f) * androidx.core.widget.d.d(this.f8228r, (i6 * 4.0f) / f6, 0.5f));
        if (iRound2 != i6) {
            this.f8228r.finish();
        }
        return i6 - iRound2;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return s(0);
    }

    public boolean i(int i6, int i7, int[] iArr, int[] iArr2, int i8) {
        return this.f8218K.d(i6, i7, iArr, iArr2, i8);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f8218K.m();
    }

    public void j(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        this.f8218K.e(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i6, int i7) {
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public boolean n(KeyEvent keyEvent) {
        this.f8225o.setEmpty();
        if (!e()) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? q(33) : c(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? q(130) : c(130);
            }
            if (keyCode == 62) {
                E(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
            if (keyCode == 92) {
                return q(33);
            }
            if (keyCode == 93) {
                return q(130);
            }
            if (keyCode == 122) {
                E(33);
                return false;
            }
            if (keyCode == 123) {
                E(130);
                return false;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8231u = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i6;
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f8233w) {
            if (B.a(motionEvent, 2)) {
                i6 = 9;
                axisValue = motionEvent.getAxisValue(9);
                width = (int) motionEvent.getX();
            } else if (B.a(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i6 = 26;
                axisValue = axisValue2;
            } else {
                i6 = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                J(-((int) (axisValue * getVerticalScrollFactorCompat())), width, 1, B.a(motionEvent, 8194));
                if (i6 != 0) {
                    this.f8222O.g(motionEvent, i6);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        int measuredHeight = 0;
        this.f8230t = false;
        View view = this.f8232v;
        if (view != null && z(view, this)) {
            K(this.f8232v);
        }
        this.f8232v = null;
        if (!this.f8231u) {
            if (this.f8216I != null) {
                scrollTo(getScrollX(), this.f8216I.f8238m);
                this.f8216I = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iF = f(scrollY, paddingTop, measuredHeight);
            if (iF != scrollY) {
                scrollTo(getScrollX(), iF);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f8231u = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f8235y && View.MeasureSpec.getMode(i7) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z6) {
        if (z6) {
            return false;
        }
        dispatchNestedFling(0.0f, f7, true);
        p((int) f7);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return dispatchNestedPreFling(f6, f7);
    }

    @Override // androidx.core.view.D
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr, int i8) {
        i(i6, i7, iArr, null, i8);
    }

    @Override // androidx.core.view.E
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        B(i9, i10, iArr);
    }

    @Override // androidx.core.view.D
    public void onNestedScrollAccepted(View view, View view2, int i6, int i7) {
        this.f8217J.c(view, view2, i6, i7);
        R(2, i7);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i6, int i7, boolean z6, boolean z7) {
        super.scrollTo(i6, i7);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i6, Rect rect) {
        if (i6 == 2) {
            i6 = 130;
        } else if (i6 == 1) {
            i6 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i6) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i6);
        if (viewFindNextFocus == null || y(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i6, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        this.f8216I = eVar;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        eVar.f8238m = getScrollY();
        return eVar;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i6, int i7, int i8, int i9) {
        super.onScrollChanged(i6, i7, i8, i9);
        d dVar = this.f8220M;
        if (dVar != null) {
            dVar.a(this, i6, i7, i8, i9);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !A(viewFindFocus, 0, i9)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f8225o);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f8225o);
        k(g(this.f8225o));
    }

    @Override // androidx.core.view.D
    public boolean onStartNestedScroll(View view, View view2, int i6, int i7) {
        return (i6 & 2) != 0;
    }

    @Override // androidx.core.view.D
    public void onStopNestedScroll(View view, int i6) {
        this.f8217J.e(view, i6);
        T(i6);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        w();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f8214G = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f8214G);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f8234x;
                velocityTracker.computeCurrentVelocity(ProgressBarContainerView.MAX_PROGRESS, this.f8210C);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f8211D);
                if (Math.abs(yVelocity) >= this.f8209B) {
                    if (!l(yVelocity)) {
                        int i6 = -yVelocity;
                        float f6 = i6;
                        if (!dispatchNestedPreFling(0.0f, f6)) {
                            dispatchNestedFling(0.0f, f6, true);
                            p(i6);
                        }
                    }
                } else if (this.f8226p.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                m();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f8211D);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f8211D + " in onTouchEvent");
                } else {
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int i7 = this.f8229s - y6;
                    int iG = i7 - G(i7, motionEvent.getX(iFindPointerIndex));
                    if (!this.f8233w && Math.abs(iG) > this.f8208A) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f8233w = true;
                        iG = iG > 0 ? iG - this.f8208A : iG + this.f8208A;
                    }
                    if (this.f8233w) {
                        int iJ = J(iG, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f8229s = y6 - iJ;
                        this.f8214G += iJ;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f8233w && getChildCount() > 0 && this.f8226p.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                m();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f8229s = (int) motionEvent.getY(actionIndex);
                this.f8211D = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                C(motionEvent);
                this.f8229s = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f8211D));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f8233w && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f8226p.isFinished()) {
                a();
            }
            x((int) motionEvent.getY(), motionEvent.getPointerId(0));
        }
        VelocityTracker velocityTracker2 = this.f8234x;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public void p(int i6) {
        if (getChildCount() > 0) {
            this.f8226p.fling(getScrollX(), getScrollY(), 0, i6, 0, 0, androidx.customview.widget.a.INVALID_ID, ViewDefaults.NUMBER_OF_LINES, 0, 0);
            H(true);
        }
    }

    public boolean q(int i6) {
        int childCount;
        boolean z6 = i6 == 130;
        int height = getHeight();
        Rect rect = this.f8225o;
        rect.top = 0;
        rect.bottom = height;
        if (z6 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f8225o.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f8225o;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f8225o;
        return I(i6, rect3.top, rect3.bottom);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f8230t) {
            this.f8232v = view2;
        } else {
            K(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z6) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return L(rect, z6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z6) {
        if (z6) {
            F();
        }
        super.requestDisallowInterceptTouchEvent(z6);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f8230t = true;
        super.requestLayout();
    }

    public boolean s(int i6) {
        return this.f8218K.l(i6);
    }

    @Override // android.view.View
    public void scrollTo(int i6, int i7) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iF = f(i6, width, width2);
            int iF2 = f(i7, height, height2);
            if (iF == getScrollX() && iF2 == getScrollY()) {
                return;
            }
            super.scrollTo(iF, iF2);
        }
    }

    public void setFillViewport(boolean z6) {
        if (z6 != this.f8235y) {
            this.f8235y = z6;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z6) {
        this.f8218K.n(z6);
    }

    public void setOnScrollChangeListener(d dVar) {
        this.f8220M = dVar;
    }

    public void setSmoothScrollingEnabled(boolean z6) {
        this.f8236z = z6;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i6) {
        return R(i6, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        T(0);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f8225o = new Rect();
        this.f8230t = true;
        this.f8231u = false;
        this.f8232v = null;
        this.f8233w = false;
        this.f8236z = true;
        this.f8211D = -1;
        this.f8212E = new int[2];
        this.f8213F = new int[2];
        c cVar = new c();
        this.f8221N = cVar;
        this.f8222O = new C0574o(getContext(), cVar);
        this.f8227q = androidx.core.widget.d.a(context, attributeSet);
        this.f8228r = androidx.core.widget.d.a(context, attributeSet);
        this.f8223m = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        v();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8207R, i6, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f8217J = new F(this);
        this.f8218K = new C(this);
        setNestedScrollingEnabled(true);
        X.W(this, f8206Q);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        onNestedPreScroll(view, i6, i7, iArr, 0);
    }

    @Override // androidx.core.view.D
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10) {
        B(i9, i10, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        return onStartNestedScroll(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        B(i9, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        onNestedScrollAccepted(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6) {
        if (getChildCount() <= 0) {
            super.addView(view, i6);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i6, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
