package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AbstractC0578s;
import androidx.core.view.C0546a;
import androidx.core.view.X;
import androidx.customview.widget.c;
import com.microsoft.codepush.react.CodePushConstants;
import java.util.ArrayList;
import java.util.List;
import s.w;
import w.AbstractC2014a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a extends ViewGroup {
    private static final boolean ALLOW_EDGE_LOCK = false;
    private static final boolean CHILDREN_DISALLOW_INTERCEPT = true;
    private static final int DEFAULT_SCRIM_COLOR = -1728053248;
    private static final int DRAWER_ELEVATION = 10;
    public static final int LOCK_MODE_LOCKED_CLOSED = 1;
    public static final int LOCK_MODE_LOCKED_OPEN = 2;
    public static final int LOCK_MODE_UNDEFINED = 3;
    public static final int LOCK_MODE_UNLOCKED = 0;
    private static final int MIN_DRAWER_MARGIN = 64;
    private static final int MIN_FLING_VELOCITY = 400;
    private static final int PEEK_DELAY = 160;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "DrawerLayout";
    private static final float TOUCH_SLOP_SENSITIVITY = 1.0f;
    private final c mChildAccessibilityDelegate;
    private Rect mChildHitRect;
    private Matrix mChildInvertedMatrix;
    private boolean mChildrenCanceledTouch;
    private boolean mDisallowInterceptRequested;
    private boolean mDrawStatusBarBackground;
    private float mDrawerElevation;
    private int mDrawerState;
    private boolean mFirstLayout;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private Object mLastInsets;
    private final g mLeftCallback;
    private final androidx.customview.widget.c mLeftDragger;
    private d mListener;
    private List<d> mListeners;
    private int mLockModeEnd;
    private int mLockModeLeft;
    private int mLockModeRight;
    private int mLockModeStart;
    private int mMinDrawerMargin;
    private final ArrayList<View> mNonDrawerViews;
    private final g mRightCallback;
    private final androidx.customview.widget.c mRightDragger;
    private int mScrimColor;
    private float mScrimOpacity;
    private Paint mScrimPaint;
    private Drawable mShadowEnd;
    private Drawable mShadowLeft;
    private Drawable mShadowLeftResolved;
    private Drawable mShadowRight;
    private Drawable mShadowRightResolved;
    private Drawable mShadowStart;
    private Drawable mStatusBarBackground;
    private CharSequence mTitleLeft;
    private CharSequence mTitleRight;
    private static final int[] THEME_ATTRS = {R.attr.colorPrimaryDark};
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    static final boolean CAN_HIDE_DESCENDANTS = true;
    private static final boolean SET_DRAWER_SHADOW_FROM_ELEVATION = true;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.drawerlayout.widget.a$a, reason: collision with other inner class name */
    class ViewOnApplyWindowInsetsListenerC0170a implements View.OnApplyWindowInsetsListener {
        ViewOnApplyWindowInsetsListenerC0170a() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((a) view).setChildInsets(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends C0546a {

        /* renamed from: a, reason: collision with root package name */
        private final Rect f8628a = new Rect();

        b() {
        }

        private void c(w wVar, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (a.includeChildForAccessibility(childAt)) {
                    wVar.c(childAt);
                }
            }
        }

        private void d(w wVar, w wVar2) {
            Rect rect = this.f8628a;
            wVar2.m(rect);
            wVar.l0(rect);
            wVar2.n(rect);
            wVar.m0(rect);
            wVar.P0(wVar2.b0());
            wVar.A0(wVar2.A());
            wVar.p0(wVar2.q());
            wVar.t0(wVar2.u());
            wVar.u0(wVar2.Q());
            wVar.q0(wVar2.O());
            wVar.v0(wVar2.R());
            wVar.w0(wVar2.S());
            wVar.j0(wVar2.L());
            wVar.I0(wVar2.Z());
            wVar.z0(wVar2.V());
            wVar.a(wVar2.k());
        }

        @Override // androidx.core.view.C0546a
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewFindVisibleDrawer = a.this.findVisibleDrawer();
            if (viewFindVisibleDrawer == null) {
                return true;
            }
            CharSequence drawerTitle = a.this.getDrawerTitle(a.this.getDrawerViewAbsoluteGravity(viewFindVisibleDrawer));
            if (drawerTitle == null) {
                return true;
            }
            text.add(drawerTitle);
            return true;
        }

        @Override // androidx.core.view.C0546a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(a.class.getName());
        }

        @Override // androidx.core.view.C0546a
        public void onInitializeAccessibilityNodeInfo(View view, w wVar) {
            if (a.CAN_HIDE_DESCENDANTS) {
                super.onInitializeAccessibilityNodeInfo(view, wVar);
            } else {
                w wVarE0 = w.e0(wVar);
                super.onInitializeAccessibilityNodeInfo(view, wVarE0);
                wVar.J0(view);
                Object objX = X.x(view);
                if (objX instanceof View) {
                    wVar.C0((View) objX);
                }
                d(wVar, wVarE0);
                wVarE0.g0();
                c(wVar, (ViewGroup) view);
            }
            wVar.p0(a.class.getName());
            wVar.v0(false);
            wVar.w0(false);
            wVar.h0(w.a.f17209d);
            wVar.h0(w.a.f17210e);
        }

        @Override // androidx.core.view.C0546a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (a.CAN_HIDE_DESCENDANTS || a.includeChildForAccessibility(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends C0546a {
        c() {
        }

        @Override // androidx.core.view.C0546a
        public void onInitializeAccessibilityNodeInfo(View view, w wVar) {
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            if (a.includeChildForAccessibility(view)) {
                return;
            }
            wVar.C0(null);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface d {
        void onDrawerClosed(View view);

        void onDrawerOpened(View view);

        void onDrawerSlide(View view, float f6);

        void onDrawerStateChanged(int i6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class g extends c.AbstractC0166c {

        /* renamed from: a, reason: collision with root package name */
        private final int f8639a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.customview.widget.c f8640b;

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f8641c = new RunnableC0172a();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.drawerlayout.widget.a$g$a, reason: collision with other inner class name */
        class RunnableC0172a implements Runnable {
            RunnableC0172a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.o();
            }
        }

        g(int i6) {
            this.f8639a = i6;
        }

        private void n() {
            View viewFindDrawerWithGravity = a.this.findDrawerWithGravity(this.f8639a == 3 ? 5 : 3);
            if (viewFindDrawerWithGravity != null) {
                a.this.closeDrawer(viewFindDrawerWithGravity);
            }
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public int a(View view, int i6, int i7) {
            if (a.this.checkDrawerViewAbsoluteGravity(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i6, 0));
            }
            int width = a.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i6, width));
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public int b(View view, int i6, int i7) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public int d(View view) {
            if (a.this.isDrawerView(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public void f(int i6, int i7) {
            View viewFindDrawerWithGravity = (i6 & 1) == 1 ? a.this.findDrawerWithGravity(3) : a.this.findDrawerWithGravity(5);
            if (viewFindDrawerWithGravity == null || a.this.getDrawerLockMode(viewFindDrawerWithGravity) != 0) {
                return;
            }
            this.f8640b.b(viewFindDrawerWithGravity, i7);
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public boolean g(int i6) {
            return false;
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public void h(int i6, int i7) {
            a.this.postDelayed(this.f8641c, 160L);
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public void i(View view, int i6) {
            ((e) view.getLayoutParams()).f8632c = false;
            n();
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public void j(int i6) {
            a.this.updateDrawerState(this.f8639a, i6, this.f8640b.v());
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public void k(View view, int i6, int i7, int i8, int i9) {
            float width = (a.this.checkDrawerViewAbsoluteGravity(view, 3) ? i6 + r3 : a.this.getWidth() - i6) / view.getWidth();
            a.this.setDrawerViewOffset(view, width);
            view.setVisibility(width == 0.0f ? 4 : 0);
            a.this.invalidate();
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public void l(View view, float f6, float f7) {
            int i6;
            float drawerViewOffset = a.this.getDrawerViewOffset(view);
            int width = view.getWidth();
            if (a.this.checkDrawerViewAbsoluteGravity(view, 3)) {
                i6 = (f6 > 0.0f || (f6 == 0.0f && drawerViewOffset > 0.5f)) ? 0 : -width;
            } else {
                int width2 = a.this.getWidth();
                if (f6 < 0.0f || (f6 == 0.0f && drawerViewOffset > 0.5f)) {
                    width2 -= width;
                }
                i6 = width2;
            }
            this.f8640b.M(i6, view.getTop());
            a.this.invalidate();
        }

        @Override // androidx.customview.widget.c.AbstractC0166c
        public boolean m(View view, int i6) {
            return a.this.isDrawerView(view) && a.this.checkDrawerViewAbsoluteGravity(view, this.f8639a) && a.this.getDrawerLockMode(view) == 0;
        }

        void o() {
            View viewFindDrawerWithGravity;
            int width;
            int iW = this.f8640b.w();
            boolean z6 = this.f8639a == 3;
            if (z6) {
                viewFindDrawerWithGravity = a.this.findDrawerWithGravity(3);
                width = (viewFindDrawerWithGravity != null ? -viewFindDrawerWithGravity.getWidth() : 0) + iW;
            } else {
                viewFindDrawerWithGravity = a.this.findDrawerWithGravity(5);
                width = a.this.getWidth() - iW;
            }
            if (viewFindDrawerWithGravity != null) {
                if (((!z6 || viewFindDrawerWithGravity.getLeft() >= width) && (z6 || viewFindDrawerWithGravity.getLeft() <= width)) || a.this.getDrawerLockMode(viewFindDrawerWithGravity) != 0) {
                    return;
                }
                e eVar = (e) viewFindDrawerWithGravity.getLayoutParams();
                this.f8640b.O(viewFindDrawerWithGravity, width, viewFindDrawerWithGravity.getTop());
                eVar.f8632c = true;
                a.this.invalidate();
                n();
                a.this.cancelChildViewTouch();
            }
        }

        public void p() {
            a.this.removeCallbacks(this.f8641c);
        }

        public void q(androidx.customview.widget.c cVar) {
            this.f8640b = cVar;
        }
    }

    public a(Context context) {
        this(context, null);
    }

    private boolean a(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventB = b(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventB);
            motionEventB.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    private MotionEvent b(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.mChildInvertedMatrix == null) {
                this.mChildInvertedMatrix = new Matrix();
            }
            matrix.invert(this.mChildInvertedMatrix);
            motionEventObtain.transform(this.mChildInvertedMatrix);
        }
        return motionEventObtain;
    }

    private static boolean c(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean d() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (((e) getChildAt(i6).getLayoutParams()).f8632c) {
                return true;
            }
        }
        return false;
    }

    private boolean e() {
        return findVisibleDrawer() != null;
    }

    private boolean f(float f6, float f7, View view) {
        if (this.mChildHitRect == null) {
            this.mChildHitRect = new Rect();
        }
        view.getHitRect(this.mChildHitRect);
        return this.mChildHitRect.contains((int) f6, (int) f7);
    }

    private boolean g(Drawable drawable, int i6) {
        if (drawable == null || !androidx.core.graphics.drawable.a.a(drawable)) {
            return false;
        }
        androidx.core.graphics.drawable.a.e(drawable, i6);
        return true;
    }

    static String gravityToString(int i6) {
        return (i6 & 3) == 3 ? "LEFT" : (i6 & 5) == 5 ? "RIGHT" : Integer.toHexString(i6);
    }

    private Drawable h() {
        int iS = X.s(this);
        if (iS == 0) {
            Drawable drawable = this.mShadowStart;
            if (drawable != null) {
                g(drawable, iS);
                return this.mShadowStart;
            }
        } else {
            Drawable drawable2 = this.mShadowEnd;
            if (drawable2 != null) {
                g(drawable2, iS);
                return this.mShadowEnd;
            }
        }
        return this.mShadowLeft;
    }

    private Drawable i() {
        int iS = X.s(this);
        if (iS == 0) {
            Drawable drawable = this.mShadowEnd;
            if (drawable != null) {
                g(drawable, iS);
                return this.mShadowEnd;
            }
        } else {
            Drawable drawable2 = this.mShadowStart;
            if (drawable2 != null) {
                g(drawable2, iS);
                return this.mShadowStart;
            }
        }
        return this.mShadowRight;
    }

    static boolean includeChildForAccessibility(View view) {
        return (X.r(view) == 4 || X.r(view) == 2) ? false : true;
    }

    private void j() {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return;
        }
        this.mShadowLeftResolved = h();
        this.mShadowRightResolved = i();
    }

    private void k(View view, boolean z6) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((z6 || isDrawerView(childAt)) && !(z6 && childAt == view)) {
                X.e0(childAt, 4);
            } else {
                X.e0(childAt, 1);
            }
        }
    }

    public void addDrawerListener(d dVar) {
        if (dVar == null) {
            return;
        }
        if (this.mListeners == null) {
            this.mListeners = new ArrayList();
        }
        this.mListeners.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i6, int i7) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z6 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!isDrawerView(childAt)) {
                this.mNonDrawerViews.add(childAt);
            } else if (isDrawerOpen(childAt)) {
                childAt.addFocusables(arrayList, i6, i7);
                z6 = true;
            }
        }
        if (!z6) {
            int size = this.mNonDrawerViews.size();
            for (int i9 = 0; i9 < size; i9++) {
                View view = this.mNonDrawerViews.get(i9);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i6, i7);
                }
            }
        }
        this.mNonDrawerViews.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        if (findOpenDrawer() != null || isDrawerView(view)) {
            X.e0(view, 4);
        } else {
            X.e0(view, 1);
        }
        if (CAN_HIDE_DESCENDANTS) {
            return;
        }
        X.W(view, this.mChildAccessibilityDelegate);
    }

    void cancelChildViewTouch() {
        if (this.mChildrenCanceledTouch) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            getChildAt(i6).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.mChildrenCanceledTouch = true;
    }

    boolean checkDrawerViewAbsoluteGravity(View view, int i6) {
        return (getDrawerViewAbsoluteGravity(view) & i6) == i6;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    public void closeDrawer(View view) {
        closeDrawer(view, true);
    }

    public void closeDrawers() {
        closeDrawers(false);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i6 = 0; i6 < childCount; i6++) {
            fMax = Math.max(fMax, ((e) getChildAt(i6).getLayoutParams()).f8631b);
        }
        this.mScrimOpacity = fMax;
        boolean zM = this.mLeftDragger.m(true);
        boolean zM2 = this.mRightDragger.m(true);
        if (zM || zM2) {
            X.Q(this);
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.mScrimOpacity <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x6 = motionEvent.getX();
        float y6 = motionEvent.getY();
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            View childAt = getChildAt(i6);
            if (f(x6, y6, childAt) && !isContentView(childAt) && a(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    void dispatchOnDrawerClosed(View view) {
        View rootView;
        e eVar = (e) view.getLayoutParams();
        if ((eVar.f8633d & 1) == 1) {
            eVar.f8633d = 0;
            List<d> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).onDrawerClosed(view);
                }
            }
            k(view, false);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    void dispatchOnDrawerOpened(View view) {
        e eVar = (e) view.getLayoutParams();
        if ((eVar.f8633d & 1) == 0) {
            eVar.f8633d = 1;
            List<d> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).onDrawerOpened(view);
                }
            }
            k(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    void dispatchOnDrawerSlide(View view, float f6) {
        List<d> list = this.mListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mListeners.get(size).onDrawerSlide(view, f6);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        int height = getHeight();
        boolean zIsContentView = isContentView(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i6 = 0;
        if (zIsContentView) {
            int childCount = getChildCount();
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                if (childAt != view && childAt.getVisibility() == 0 && c(childAt) && isDrawerView(childAt) && childAt.getHeight() >= height) {
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i7) {
                            i7 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i7, 0, width, getHeight());
            i6 = i7;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j6);
        canvas.restoreToCount(iSave);
        float f6 = this.mScrimOpacity;
        if (f6 > 0.0f && zIsContentView) {
            this.mScrimPaint.setColor((this.mScrimColor & 16777215) | (((int) ((((-16777216) & r14) >>> 24) * f6)) << 24));
            canvas.drawRect(i6, 0.0f, width, getHeight(), this.mScrimPaint);
            return zDrawChild;
        }
        if (this.mShadowLeftResolved != null && checkDrawerViewAbsoluteGravity(view, 3)) {
            int intrinsicWidth = this.mShadowLeftResolved.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.mLeftDragger.w(), TOUCH_SLOP_SENSITIVITY));
            this.mShadowLeftResolved.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.mShadowLeftResolved.setAlpha((int) (fMax * 255.0f));
            this.mShadowLeftResolved.draw(canvas);
            return zDrawChild;
        }
        if (this.mShadowRightResolved != null && checkDrawerViewAbsoluteGravity(view, 5)) {
            int intrinsicWidth2 = this.mShadowRightResolved.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.mRightDragger.w(), TOUCH_SLOP_SENSITIVITY));
            this.mShadowRightResolved.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.mShadowRightResolved.setAlpha((int) (fMax2 * 255.0f));
            this.mShadowRightResolved.draw(canvas);
        }
        return zDrawChild;
    }

    View findDrawerWithGravity(int i6) {
        int iA = AbstractC0578s.a(i6, X.s(this)) & 7;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if ((getDrawerViewAbsoluteGravity(childAt) & 7) == iA) {
                return childAt;
            }
        }
        return null;
    }

    View findOpenDrawer() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((((e) childAt.getLayoutParams()).f8633d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    View findVisibleDrawer() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (isDrawerView(childAt) && isDrawerVisible(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e ? new e((e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public float getDrawerElevation() {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return this.mDrawerElevation;
        }
        return 0.0f;
    }

    public int getDrawerLockMode(int i6) {
        int iS = X.s(this);
        if (i6 == 3) {
            int i7 = this.mLockModeLeft;
            if (i7 != 3) {
                return i7;
            }
            int i8 = iS == 0 ? this.mLockModeStart : this.mLockModeEnd;
            if (i8 != 3) {
                return i8;
            }
            return 0;
        }
        if (i6 == 5) {
            int i9 = this.mLockModeRight;
            if (i9 != 3) {
                return i9;
            }
            int i10 = iS == 0 ? this.mLockModeEnd : this.mLockModeStart;
            if (i10 != 3) {
                return i10;
            }
            return 0;
        }
        if (i6 == 8388611) {
            int i11 = this.mLockModeStart;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iS == 0 ? this.mLockModeLeft : this.mLockModeRight;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i6 != 8388613) {
            return 0;
        }
        int i13 = this.mLockModeEnd;
        if (i13 != 3) {
            return i13;
        }
        int i14 = iS == 0 ? this.mLockModeRight : this.mLockModeLeft;
        if (i14 != 3) {
            return i14;
        }
        return 0;
    }

    public CharSequence getDrawerTitle(int i6) {
        int iA = AbstractC0578s.a(i6, X.s(this));
        if (iA == 3) {
            return this.mTitleLeft;
        }
        if (iA == 5) {
            return this.mTitleRight;
        }
        return null;
    }

    int getDrawerViewAbsoluteGravity(View view) {
        return AbstractC0578s.a(((e) view.getLayoutParams()).f8630a, X.s(this));
    }

    float getDrawerViewOffset(View view) {
        return ((e) view.getLayoutParams()).f8631b;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.mStatusBarBackground;
    }

    boolean isContentView(View view) {
        return ((e) view.getLayoutParams()).f8630a == 0;
    }

    public boolean isDrawerOpen(View view) {
        if (isDrawerView(view)) {
            return (((e) view.getLayoutParams()).f8633d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    boolean isDrawerView(View view) {
        int iA = AbstractC0578s.a(((e) view.getLayoutParams()).f8630a, X.s(view));
        return ((iA & 3) == 0 && (iA & 5) == 0) ? false : true;
    }

    public boolean isDrawerVisible(View view) {
        if (isDrawerView(view)) {
            return ((e) view.getLayoutParams()).f8631b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    void moveDrawerToOffset(View view, float f6) {
        float drawerViewOffset = getDrawerViewOffset(view);
        float width = view.getWidth();
        int i6 = ((int) (width * f6)) - ((int) (drawerViewOffset * width));
        if (!checkDrawerViewAbsoluteGravity(view, 3)) {
            i6 = -i6;
        }
        view.offsetLeftAndRight(i6);
        setDrawerViewOffset(view, f6);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.mDrawStatusBarBackground || this.mStatusBarBackground == null) {
            return;
        }
        Object obj = this.mLastInsets;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.mStatusBarBackground.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.mStatusBarBackground.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            androidx.customview.widget.c r1 = r6.mLeftDragger
            boolean r1 = r1.N(r7)
            androidx.customview.widget.c r2 = r6.mRightDragger
            boolean r2 = r2.N(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L31
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L31
            goto L38
        L1e:
            androidx.customview.widget.c r7 = r6.mLeftDragger
            boolean r7 = r7.d(r4)
            if (r7 == 0) goto L38
            androidx.drawerlayout.widget.a$g r7 = r6.mLeftCallback
            r7.p()
            androidx.drawerlayout.widget.a$g r7 = r6.mRightCallback
            r7.p()
            goto L38
        L31:
            r6.closeDrawers(r2)
            r6.mDisallowInterceptRequested = r3
            r6.mChildrenCanceledTouch = r3
        L38:
            r7 = r3
            goto L64
        L3a:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.mInitialMotionX = r0
            r6.mInitialMotionY = r7
            float r4 = r6.mScrimOpacity
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5f
            androidx.customview.widget.c r4 = r6.mLeftDragger
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.t(r0, r7)
            if (r7 == 0) goto L5f
            boolean r7 = r6.isContentView(r7)
            if (r7 == 0) goto L5f
            r7 = r2
            goto L60
        L5f:
            r7 = r3
        L60:
            r6.mDisallowInterceptRequested = r3
            r6.mChildrenCanceledTouch = r3
        L64:
            if (r1 != 0) goto L74
            if (r7 != 0) goto L74
            boolean r7 = r6.d()
            if (r7 != 0) goto L74
            boolean r7 = r6.mChildrenCanceledTouch
            if (r7 == 0) goto L73
            goto L74
        L73:
            return r3
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.a.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (i6 != 4 || !e()) {
            return super.onKeyDown(i6, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (i6 != 4) {
            return super.onKeyUp(i6, keyEvent);
        }
        View viewFindVisibleDrawer = findVisibleDrawer();
        if (viewFindVisibleDrawer != null && getDrawerLockMode(viewFindVisibleDrawer) == 0) {
            closeDrawers();
        }
        return viewFindVisibleDrawer != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        float f6;
        int i10;
        boolean z7 = true;
        this.mInLayout = true;
        int i11 = i8 - i6;
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (isContentView(childAt)) {
                    int i13 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                    childAt.layout(i13, ((ViewGroup.MarginLayoutParams) eVar).topMargin, childAt.getMeasuredWidth() + i13, ((ViewGroup.MarginLayoutParams) eVar).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        float f7 = measuredWidth;
                        i10 = (-measuredWidth) + ((int) (eVar.f8631b * f7));
                        f6 = (measuredWidth + i10) / f7;
                    } else {
                        float f8 = measuredWidth;
                        f6 = (i11 - r11) / f8;
                        i10 = i11 - ((int) (eVar.f8631b * f8));
                    }
                    boolean z8 = f6 != eVar.f8631b ? z7 : false;
                    int i14 = eVar.f8630a & 112;
                    if (i14 == 16) {
                        int i15 = i9 - i7;
                        int i16 = (i15 - measuredHeight) / 2;
                        int i17 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        if (i16 < i17) {
                            i16 = i17;
                        } else {
                            int i18 = i16 + measuredHeight;
                            int i19 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                            if (i18 > i15 - i19) {
                                i16 = (i15 - i19) - measuredHeight;
                            }
                        }
                        childAt.layout(i10, i16, measuredWidth + i10, measuredHeight + i16);
                    } else if (i14 != 80) {
                        int i20 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        childAt.layout(i10, i20, measuredWidth + i10, measuredHeight + i20);
                    } else {
                        int i21 = i9 - i7;
                        childAt.layout(i10, (i21 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i10, i21 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    }
                    if (z8) {
                        setDrawerViewOffset(childAt, f6);
                    }
                    int i22 = eVar.f8631b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i22) {
                        childAt.setVisibility(i22);
                    }
                }
            }
            i12++;
            z7 = true;
        }
        this.mInLayout = false;
        this.mFirstLayout = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
            if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z6 = this.mLastInsets != null && X.q(this);
        int iS = X.s(this);
        int childCount = getChildCount();
        boolean z7 = false;
        boolean z8 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (z6) {
                    int iA = AbstractC0578s.a(eVar.f8630a, iS);
                    if (X.q(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.mLastInsets;
                        if (iA == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iA == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.mLastInsets;
                        if (iA == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iA == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) eVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) eVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (isContentView(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) eVar).leftMargin) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) eVar).topMargin) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, 1073741824));
                } else {
                    if (!isDrawerView(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i8 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
                        float fO = X.o(childAt);
                        float f6 = this.mDrawerElevation;
                        if (fO != f6) {
                            X.d0(childAt, f6);
                        }
                    }
                    int drawerViewAbsoluteGravity = getDrawerViewAbsoluteGravity(childAt) & 7;
                    boolean z9 = drawerViewAbsoluteGravity == 3;
                    if ((z9 && z7) || (!z9 && z8)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + gravityToString(drawerViewAbsoluteGravity) + " but this " + TAG + " already has a drawer view along that edge");
                    }
                    if (z9) {
                        z7 = true;
                    } else {
                        z8 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i6, this.mMinDrawerMargin + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin, ((ViewGroup.MarginLayoutParams) eVar).width), ViewGroup.getChildMeasureSpec(i7, ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, ((ViewGroup.MarginLayoutParams) eVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewFindDrawerWithGravity;
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.a());
        int i6 = fVar.f8634o;
        if (i6 != 0 && (viewFindDrawerWithGravity = findDrawerWithGravity(i6)) != null) {
            openDrawer(viewFindDrawerWithGravity);
        }
        int i7 = fVar.f8635p;
        if (i7 != 3) {
            setDrawerLockMode(i7, 3);
        }
        int i8 = fVar.f8636q;
        if (i8 != 3) {
            setDrawerLockMode(i8, 5);
        }
        int i9 = fVar.f8637r;
        if (i9 != 3) {
            setDrawerLockMode(i9, 8388611);
        }
        int i10 = fVar.f8638s;
        if (i10 != 3) {
            setDrawerLockMode(i10, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        j();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            e eVar = (e) getChildAt(i6).getLayoutParams();
            int i7 = eVar.f8633d;
            boolean z6 = i7 == 1;
            boolean z7 = i7 == 2;
            if (z6 || z7) {
                fVar.f8634o = eVar.f8630a;
                break;
            }
        }
        fVar.f8635p = this.mLockModeLeft;
        fVar.f8636q = this.mLockModeRight;
        fVar.f8637r = this.mLockModeStart;
        fVar.f8638s = this.mLockModeEnd;
        return fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            androidx.customview.widget.c r0 = r6.mLeftDragger
            r0.E(r7)
            androidx.customview.widget.c r0 = r6.mRightDragger
            r0.E(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L66
            if (r0 == r2) goto L22
            r7 = 3
            if (r0 == r7) goto L1a
            return r2
        L1a:
            r6.closeDrawers(r2)
            r6.mDisallowInterceptRequested = r1
            r6.mChildrenCanceledTouch = r1
            return r2
        L22:
            float r0 = r7.getX()
            float r7 = r7.getY()
            androidx.customview.widget.c r3 = r6.mLeftDragger
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.t(r4, r5)
            if (r3 == 0) goto L5f
            boolean r3 = r6.isContentView(r3)
            if (r3 == 0) goto L5f
            float r3 = r6.mInitialMotionX
            float r0 = r0 - r3
            float r3 = r6.mInitialMotionY
            float r7 = r7 - r3
            androidx.customview.widget.c r3 = r6.mLeftDragger
            int r3 = r3.y()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L5f
            android.view.View r7 = r6.findOpenDrawer()
            if (r7 == 0) goto L5f
            int r7 = r6.getDrawerLockMode(r7)
            r0 = 2
            if (r7 != r0) goto L5d
            goto L5f
        L5d:
            r7 = r1
            goto L60
        L5f:
            r7 = r2
        L60:
            r6.closeDrawers(r7)
            r6.mDisallowInterceptRequested = r1
            return r2
        L66:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.mInitialMotionX = r0
            r6.mInitialMotionY = r7
            r6.mDisallowInterceptRequested = r1
            r6.mChildrenCanceledTouch = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.a.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void openDrawer(View view) {
        openDrawer(view, true);
    }

    public void removeDrawerListener(d dVar) {
        List<d> list;
        if (dVar == null || (list = this.mListeners) == null) {
            return;
        }
        list.remove(dVar);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z6) {
        super.requestDisallowInterceptTouchEvent(z6);
        this.mDisallowInterceptRequested = z6;
        if (z6) {
            closeDrawers(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInLayout) {
            return;
        }
        super.requestLayout();
    }

    public void setChildInsets(Object obj, boolean z6) {
        this.mLastInsets = obj;
        this.mDrawStatusBarBackground = z6;
        setWillNotDraw(!z6 && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f6) {
        this.mDrawerElevation = f6;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (isDrawerView(childAt)) {
                X.d0(childAt, this.mDrawerElevation);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        d dVar2 = this.mListener;
        if (dVar2 != null) {
            removeDrawerListener(dVar2);
        }
        if (dVar != null) {
            addDrawerListener(dVar);
        }
        this.mListener = dVar;
    }

    public void setDrawerLockMode(int i6) {
        setDrawerLockMode(i6, 3);
        setDrawerLockMode(i6, 5);
    }

    public void setDrawerShadow(Drawable drawable, int i6) {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return;
        }
        if ((i6 & 8388611) == 8388611) {
            this.mShadowStart = drawable;
        } else if ((i6 & 8388613) == 8388613) {
            this.mShadowEnd = drawable;
        } else if ((i6 & 3) == 3) {
            this.mShadowLeft = drawable;
        } else if ((i6 & 5) != 5) {
            return;
        } else {
            this.mShadowRight = drawable;
        }
        j();
        invalidate();
    }

    public void setDrawerTitle(int i6, CharSequence charSequence) {
        int iA = AbstractC0578s.a(i6, X.s(this));
        if (iA == 3) {
            this.mTitleLeft = charSequence;
        } else if (iA == 5) {
            this.mTitleRight = charSequence;
        }
    }

    void setDrawerViewOffset(View view, float f6) {
        e eVar = (e) view.getLayoutParams();
        if (f6 == eVar.f8631b) {
            return;
        }
        eVar.f8631b = f6;
        dispatchOnDrawerSlide(view, f6);
    }

    public void setScrimColor(int i6) {
        this.mScrimColor = i6;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.mStatusBarBackground = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i6) {
        this.mStatusBarBackground = new ColorDrawable(i6);
        invalidate();
    }

    void updateDrawerState(int i6, int i7, View view) {
        int i8;
        int iZ = this.mLeftDragger.z();
        int iZ2 = this.mRightDragger.z();
        if (iZ == 1 || iZ2 == 1) {
            i8 = 1;
        } else {
            i8 = 2;
            if (iZ != 2 && iZ2 != 2) {
                i8 = 0;
            }
        }
        if (view != null && i7 == 0) {
            float f6 = ((e) view.getLayoutParams()).f8631b;
            if (f6 == 0.0f) {
                dispatchOnDrawerClosed(view);
            } else if (f6 == TOUCH_SLOP_SENSITIVITY) {
                dispatchOnDrawerOpened(view);
            }
        }
        if (i8 != this.mDrawerState) {
            this.mDrawerState = i8;
            List<d> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).onDrawerStateChanged(i8);
                }
            }
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void closeDrawer(View view, boolean z6) {
        if (!isDrawerView(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        e eVar = (e) view.getLayoutParams();
        if (this.mFirstLayout) {
            eVar.f8631b = 0.0f;
            eVar.f8633d = 0;
        } else if (z6) {
            eVar.f8633d |= 4;
            if (checkDrawerViewAbsoluteGravity(view, 3)) {
                this.mLeftDragger.O(view, -view.getWidth(), view.getTop());
            } else {
                this.mRightDragger.O(view, getWidth(), view.getTop());
            }
        } else {
            moveDrawerToOffset(view, 0.0f);
            updateDrawerState(eVar.f8630a, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    void closeDrawers(boolean z6) {
        int childCount = getChildCount();
        boolean zO = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            e eVar = (e) childAt.getLayoutParams();
            if (isDrawerView(childAt) && (!z6 || eVar.f8632c)) {
                zO |= checkDrawerViewAbsoluteGravity(childAt, 3) ? this.mLeftDragger.O(childAt, -childAt.getWidth(), childAt.getTop()) : this.mRightDragger.O(childAt, getWidth(), childAt.getTop());
                eVar.f8632c = false;
            }
        }
        this.mLeftCallback.p();
        this.mRightCallback.p();
        if (zO) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public void openDrawer(View view, boolean z6) {
        if (!isDrawerView(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        e eVar = (e) view.getLayoutParams();
        if (this.mFirstLayout) {
            eVar.f8631b = TOUCH_SLOP_SENSITIVITY;
            eVar.f8633d = 1;
            k(view, true);
        } else if (z6) {
            eVar.f8633d |= 2;
            if (checkDrawerViewAbsoluteGravity(view, 3)) {
                this.mLeftDragger.O(view, 0, view.getTop());
            } else {
                this.mRightDragger.O(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            moveDrawerToOffset(view, TOUCH_SLOP_SENSITIVITY);
            updateDrawerState(eVar.f8630a, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public a(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.mChildAccessibilityDelegate = new c();
        this.mScrimColor = DEFAULT_SCRIM_COLOR;
        this.mScrimPaint = new Paint();
        this.mFirstLayout = true;
        this.mLockModeLeft = 3;
        this.mLockModeRight = 3;
        this.mLockModeStart = 3;
        this.mLockModeEnd = 3;
        this.mShadowStart = null;
        this.mShadowEnd = null;
        this.mShadowLeft = null;
        this.mShadowRight = null;
        setDescendantFocusability(CodePushConstants.DOWNLOAD_BUFFER_SIZE);
        float f6 = getResources().getDisplayMetrics().density;
        this.mMinDrawerMargin = (int) ((64.0f * f6) + 0.5f);
        float f7 = 400.0f * f6;
        g gVar = new g(3);
        this.mLeftCallback = gVar;
        g gVar2 = new g(5);
        this.mRightCallback = gVar2;
        androidx.customview.widget.c cVarN = androidx.customview.widget.c.n(this, TOUCH_SLOP_SENSITIVITY, gVar);
        this.mLeftDragger = cVarN;
        cVarN.K(1);
        cVarN.L(f7);
        gVar.q(cVarN);
        androidx.customview.widget.c cVarN2 = androidx.customview.widget.c.n(this, TOUCH_SLOP_SENSITIVITY, gVar2);
        this.mRightDragger = cVarN2;
        cVarN2.K(2);
        cVarN2.L(f7);
        gVar2.q(cVarN2);
        setFocusableInTouchMode(true);
        X.e0(this, 1);
        X.W(this, new b());
        setMotionEventSplittingEnabled(false);
        if (X.q(this)) {
            setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0170a());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(THEME_ATTRS);
            try {
                this.mStatusBarBackground = typedArrayObtainStyledAttributes.getDrawable(0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.mDrawerElevation = f6 * 10.0f;
        this.mNonDrawerViews = new ArrayList<>();
    }

    public void setDrawerLockMode(int i6, int i7) {
        View viewFindDrawerWithGravity;
        int iA = AbstractC0578s.a(i7, X.s(this));
        if (i7 == 3) {
            this.mLockModeLeft = i6;
        } else if (i7 == 5) {
            this.mLockModeRight = i6;
        } else if (i7 == 8388611) {
            this.mLockModeStart = i6;
        } else if (i7 == 8388613) {
            this.mLockModeEnd = i6;
        }
        if (i6 != 0) {
            (iA == 3 ? this.mLeftDragger : this.mRightDragger).a();
        }
        if (i6 != 1) {
            if (i6 == 2 && (viewFindDrawerWithGravity = findDrawerWithGravity(iA)) != null) {
                openDrawer(viewFindDrawerWithGravity);
                return;
            }
            return;
        }
        View viewFindDrawerWithGravity2 = findDrawerWithGravity(iA);
        if (viewFindDrawerWithGravity2 != null) {
            closeDrawer(viewFindDrawerWithGravity2);
        }
    }

    public void setStatusBarBackground(int i6) {
        this.mStatusBarBackground = i6 != 0 ? androidx.core.content.a.e(getContext(), i6) : null;
        invalidate();
    }

    public boolean isDrawerVisible(int i6) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i6);
        if (viewFindDrawerWithGravity != null) {
            return isDrawerVisible(viewFindDrawerWithGravity);
        }
        return false;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f8630a;

        /* renamed from: b, reason: collision with root package name */
        float f8631b;

        /* renamed from: c, reason: collision with root package name */
        boolean f8632c;

        /* renamed from: d, reason: collision with root package name */
        int f8633d;

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8630a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.LAYOUT_ATTRS);
            this.f8630a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public e(int i6, int i7) {
            super(i6, i7);
            this.f8630a = 0;
        }

        public e(e eVar) {
            super((ViewGroup.MarginLayoutParams) eVar);
            this.f8630a = 0;
            this.f8630a = eVar.f8630a;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8630a = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f8630a = 0;
        }
    }

    public boolean isDrawerOpen(int i6) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i6);
        if (viewFindDrawerWithGravity != null) {
            return isDrawerOpen(viewFindDrawerWithGravity);
        }
        return false;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    protected static class f extends AbstractC2014a {
        public static final Parcelable.Creator<f> CREATOR = new C0171a();

        /* renamed from: o, reason: collision with root package name */
        int f8634o;

        /* renamed from: p, reason: collision with root package name */
        int f8635p;

        /* renamed from: q, reason: collision with root package name */
        int f8636q;

        /* renamed from: r, reason: collision with root package name */
        int f8637r;

        /* renamed from: s, reason: collision with root package name */
        int f8638s;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.drawerlayout.widget.a$f$a, reason: collision with other inner class name */
        static class C0171a implements Parcelable.ClassLoaderCreator {
            C0171a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i6) {
                return new f[i6];
            }
        }

        public f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8634o = 0;
            this.f8634o = parcel.readInt();
            this.f8635p = parcel.readInt();
            this.f8636q = parcel.readInt();
            this.f8637r = parcel.readInt();
            this.f8638s = parcel.readInt();
        }

        @Override // w.AbstractC2014a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f8634o);
            parcel.writeInt(this.f8635p);
            parcel.writeInt(this.f8636q);
            parcel.writeInt(this.f8637r);
            parcel.writeInt(this.f8638s);
        }

        public f(Parcelable parcelable) {
            super(parcelable);
            this.f8634o = 0;
        }
    }

    public void setDrawerShadow(int i6, int i7) {
        setDrawerShadow(androidx.core.content.a.e(getContext(), i6), i7);
    }

    public int getDrawerLockMode(View view) {
        if (isDrawerView(view)) {
            return getDrawerLockMode(((e) view.getLayoutParams()).f8630a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void setDrawerLockMode(int i6, View view) {
        if (isDrawerView(view)) {
            setDrawerLockMode(i6, ((e) view.getLayoutParams()).f8630a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void closeDrawer(int i6) {
        closeDrawer(i6, true);
    }

    public void closeDrawer(int i6, boolean z6) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i6);
        if (viewFindDrawerWithGravity != null) {
            closeDrawer(viewFindDrawerWithGravity, z6);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(i6));
    }

    public void openDrawer(int i6) {
        openDrawer(i6, true);
    }

    public void openDrawer(int i6, boolean z6) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i6);
        if (viewFindDrawerWithGravity != null) {
            openDrawer(viewFindDrawerWithGravity, z6);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(i6));
    }
}
