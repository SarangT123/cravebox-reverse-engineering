package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.facebook.react.uimanager.ViewDefaults;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class U implements i.e {

    /* renamed from: S, reason: collision with root package name */
    private static Method f7522S;

    /* renamed from: T, reason: collision with root package name */
    private static Method f7523T;

    /* renamed from: A, reason: collision with root package name */
    int f7524A;

    /* renamed from: B, reason: collision with root package name */
    private View f7525B;

    /* renamed from: C, reason: collision with root package name */
    private int f7526C;

    /* renamed from: D, reason: collision with root package name */
    private DataSetObserver f7527D;

    /* renamed from: E, reason: collision with root package name */
    private View f7528E;

    /* renamed from: F, reason: collision with root package name */
    private Drawable f7529F;

    /* renamed from: G, reason: collision with root package name */
    private AdapterView.OnItemClickListener f7530G;

    /* renamed from: H, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f7531H;

    /* renamed from: I, reason: collision with root package name */
    final i f7532I;

    /* renamed from: J, reason: collision with root package name */
    private final h f7533J;

    /* renamed from: K, reason: collision with root package name */
    private final g f7534K;

    /* renamed from: L, reason: collision with root package name */
    private final e f7535L;

    /* renamed from: M, reason: collision with root package name */
    private Runnable f7536M;

    /* renamed from: N, reason: collision with root package name */
    final Handler f7537N;

    /* renamed from: O, reason: collision with root package name */
    private final Rect f7538O;

    /* renamed from: P, reason: collision with root package name */
    private Rect f7539P;

    /* renamed from: Q, reason: collision with root package name */
    private boolean f7540Q;

    /* renamed from: R, reason: collision with root package name */
    PopupWindow f7541R;

    /* renamed from: m, reason: collision with root package name */
    private Context f7542m;

    /* renamed from: n, reason: collision with root package name */
    private ListAdapter f7543n;

    /* renamed from: o, reason: collision with root package name */
    P f7544o;

    /* renamed from: p, reason: collision with root package name */
    private int f7545p;

    /* renamed from: q, reason: collision with root package name */
    private int f7546q;

    /* renamed from: r, reason: collision with root package name */
    private int f7547r;

    /* renamed from: s, reason: collision with root package name */
    private int f7548s;

    /* renamed from: t, reason: collision with root package name */
    private int f7549t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f7550u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f7551v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f7552w;

    /* renamed from: x, reason: collision with root package name */
    private int f7553x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f7554y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f7555z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            View viewR = U.this.r();
            if (viewR == null || viewR.getWindowToken() == null) {
                return;
            }
            U.this.show();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class c {
        static int a(PopupWindow popupWindow, View view, int i6, boolean z6) {
            return popupWindow.getMaxAvailableHeight(view, i6, z6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z6) {
            popupWindow.setIsClippedToScreen(z6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            U.this.p();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (U.this.isShowing()) {
                U.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            U.this.dismiss();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x6 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = U.this.f7541R) != null && popupWindow.isShowing() && x6 >= 0 && x6 < U.this.f7541R.getWidth() && y6 >= 0 && y6 < U.this.f7541R.getHeight()) {
                U u6 = U.this;
                u6.f7537N.postDelayed(u6.f7532I, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            U u7 = U.this;
            u7.f7537N.removeCallbacks(u7.f7532I);
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            P p6 = U.this.f7544o;
            if (p6 == null || !p6.isAttachedToWindow() || U.this.f7544o.getCount() <= U.this.f7544o.getChildCount()) {
                return;
            }
            int childCount = U.this.f7544o.getChildCount();
            U u6 = U.this;
            if (childCount <= u6.f7524A) {
                u6.f7541R.setInputMethodMode(2);
                U.this.show();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f7522S = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f7523T = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public U(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, 0);
    }

    private void H(boolean z6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT > 28) {
            d.b(this.f7541R, z6);
            return;
        }
        Method method = f7522S;
        if (method != null) {
            try {
                method.invoke(this.f7541R, Boolean.valueOf(z6));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int o() {
        int measuredHeight;
        int i6;
        int iMakeMeasureSpec;
        int i7;
        if (this.f7544o == null) {
            Context context = this.f7542m;
            this.f7536M = new a();
            P pQ = q(context, !this.f7540Q);
            this.f7544o = pQ;
            Drawable drawable = this.f7529F;
            if (drawable != null) {
                pQ.setSelector(drawable);
            }
            this.f7544o.setAdapter(this.f7543n);
            this.f7544o.setOnItemClickListener(this.f7530G);
            this.f7544o.setFocusable(true);
            this.f7544o.setFocusableInTouchMode(true);
            this.f7544o.setOnItemSelectedListener(new b());
            this.f7544o.setOnScrollListener(this.f7534K);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f7531H;
            if (onItemSelectedListener != null) {
                this.f7544o.setOnItemSelectedListener(onItemSelectedListener);
            }
            View view = this.f7544o;
            View view2 = this.f7525B;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i8 = this.f7526C;
                if (i8 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(view, layoutParams);
                } else if (i8 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f7526C);
                } else {
                    linearLayout.addView(view, layoutParams);
                    linearLayout.addView(view2);
                }
                int i9 = this.f7546q;
                if (i9 >= 0) {
                    i7 = Integer.MIN_VALUE;
                } else {
                    i9 = 0;
                    i7 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i9, i7), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
            }
            this.f7541R.setContentView(view);
        } else {
            View view3 = this.f7525B;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f7541R.getBackground();
        if (background != null) {
            background.getPadding(this.f7538O);
            Rect rect = this.f7538O;
            int i10 = rect.top;
            i6 = rect.bottom + i10;
            if (!this.f7550u) {
                this.f7548s = -i10;
            }
        } else {
            this.f7538O.setEmpty();
            i6 = 0;
        }
        int iS = s(r(), this.f7548s, this.f7541R.getInputMethodMode() == 2);
        if (this.f7554y || this.f7545p == -1) {
            return iS + i6;
        }
        int i11 = this.f7546q;
        if (i11 == -2) {
            int i12 = this.f7542m.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f7538O;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12 - (rect2.left + rect2.right), androidx.customview.widget.a.INVALID_ID);
        } else if (i11 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            int i13 = this.f7542m.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f7538O;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - (rect3.left + rect3.right), 1073741824);
        }
        int iD = this.f7544o.d(iMakeMeasureSpec, 0, -1, iS - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i6 + this.f7544o.getPaddingTop() + this.f7544o.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int s(View view, int i6, boolean z6) {
        return c.a(this.f7541R, view, i6, z6);
    }

    private void w() {
        View view = this.f7525B;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f7525B);
            }
        }
    }

    public void A(int i6) {
        this.f7553x = i6;
    }

    public void B(Rect rect) {
        this.f7539P = rect != null ? new Rect(rect) : null;
    }

    public void C(int i6) {
        this.f7541R.setInputMethodMode(i6);
    }

    public void D(boolean z6) {
        this.f7540Q = z6;
        this.f7541R.setFocusable(z6);
    }

    public void E(PopupWindow.OnDismissListener onDismissListener) {
        this.f7541R.setOnDismissListener(onDismissListener);
    }

    public void F(AdapterView.OnItemClickListener onItemClickListener) {
        this.f7530G = onItemClickListener;
    }

    public void G(boolean z6) {
        this.f7552w = true;
        this.f7551v = z6;
    }

    public void I(int i6) {
        this.f7526C = i6;
    }

    public void J(int i6) {
        P p6 = this.f7544o;
        if (!isShowing() || p6 == null) {
            return;
        }
        p6.setListSelectionHidden(false);
        p6.setSelection(i6);
        if (p6.getChoiceMode() != 0) {
            p6.setItemChecked(i6, true);
        }
    }

    public void K(int i6) {
        this.f7546q = i6;
    }

    public int a() {
        return this.f7547r;
    }

    public void c(int i6) {
        this.f7547r = i6;
    }

    @Override // i.e
    public void dismiss() {
        this.f7541R.dismiss();
        w();
        this.f7541R.setContentView(null);
        this.f7544o = null;
        this.f7537N.removeCallbacks(this.f7532I);
    }

    public Drawable f() {
        return this.f7541R.getBackground();
    }

    @Override // i.e
    public ListView h() {
        return this.f7544o;
    }

    public void i(Drawable drawable) {
        this.f7541R.setBackgroundDrawable(drawable);
    }

    @Override // i.e
    public boolean isShowing() {
        return this.f7541R.isShowing();
    }

    public void j(int i6) {
        this.f7548s = i6;
        this.f7550u = true;
    }

    public int m() {
        if (this.f7550u) {
            return this.f7548s;
        }
        return 0;
    }

    public void n(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f7527D;
        if (dataSetObserver == null) {
            this.f7527D = new f();
        } else {
            ListAdapter listAdapter2 = this.f7543n;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f7543n = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f7527D);
        }
        P p6 = this.f7544o;
        if (p6 != null) {
            p6.setAdapter(this.f7543n);
        }
    }

    public void p() {
        P p6 = this.f7544o;
        if (p6 != null) {
            p6.setListSelectionHidden(true);
            p6.requestLayout();
        }
    }

    P q(Context context, boolean z6) {
        return new P(context, z6);
    }

    public View r() {
        return this.f7528E;
    }

    @Override // i.e
    public void show() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iO = o();
        boolean zU = u();
        androidx.core.widget.h.b(this.f7541R, this.f7549t);
        if (this.f7541R.isShowing()) {
            if (r().isAttachedToWindow()) {
                int width = this.f7546q;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = r().getWidth();
                }
                int i6 = this.f7545p;
                if (i6 == -1) {
                    if (!zU) {
                        iO = -1;
                    }
                    if (zU) {
                        this.f7541R.setWidth(this.f7546q == -1 ? -1 : 0);
                        this.f7541R.setHeight(0);
                    } else {
                        this.f7541R.setWidth(this.f7546q == -1 ? -1 : 0);
                        this.f7541R.setHeight(-1);
                    }
                } else if (i6 != -2) {
                    iO = i6;
                }
                this.f7541R.setOutsideTouchable((this.f7555z || this.f7554y) ? false : true);
                this.f7541R.update(r(), this.f7547r, this.f7548s, width < 0 ? -1 : width, iO < 0 ? -1 : iO);
                return;
            }
            return;
        }
        int width2 = this.f7546q;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = r().getWidth();
        }
        int i7 = this.f7545p;
        if (i7 == -1) {
            iO = -1;
        } else if (i7 != -2) {
            iO = i7;
        }
        this.f7541R.setWidth(width2);
        this.f7541R.setHeight(iO);
        H(true);
        this.f7541R.setOutsideTouchable((this.f7555z || this.f7554y) ? false : true);
        this.f7541R.setTouchInterceptor(this.f7533J);
        if (this.f7552w) {
            androidx.core.widget.h.a(this.f7541R, this.f7551v);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f7523T;
            if (method != null) {
                try {
                    method.invoke(this.f7541R, this.f7539P);
                } catch (Exception e6) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e6);
                }
            }
        } else {
            d.a(this.f7541R, this.f7539P);
        }
        androidx.core.widget.h.c(this.f7541R, r(), this.f7547r, this.f7548s, this.f7553x);
        this.f7544o.setSelection(-1);
        if (!this.f7540Q || this.f7544o.isInTouchMode()) {
            p();
        }
        if (this.f7540Q) {
            return;
        }
        this.f7537N.post(this.f7535L);
    }

    public int t() {
        return this.f7546q;
    }

    public boolean u() {
        return this.f7541R.getInputMethodMode() == 2;
    }

    public boolean v() {
        return this.f7540Q;
    }

    public void x(View view) {
        this.f7528E = view;
    }

    public void y(int i6) {
        this.f7541R.setAnimationStyle(i6);
    }

    public void z(int i6) {
        Drawable background = this.f7541R.getBackground();
        if (background == null) {
            K(i6);
            return;
        }
        background.getPadding(this.f7538O);
        Rect rect = this.f7538O;
        this.f7546q = rect.left + rect.right + i6;
    }

    public U(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f7545p = -2;
        this.f7546q = -2;
        this.f7549t = 1002;
        this.f7553x = 0;
        this.f7554y = false;
        this.f7555z = false;
        this.f7524A = ViewDefaults.NUMBER_OF_LINES;
        this.f7526C = 0;
        this.f7532I = new i();
        this.f7533J = new h();
        this.f7534K = new g();
        this.f7535L = new e();
        this.f7538O = new Rect();
        this.f7542m = context;
        this.f7537N = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.j.f14702l1, i6, i7);
        this.f7547r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.j.f14707m1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.j.f14712n1, 0);
        this.f7548s = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f7550u = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0539t c0539t = new C0539t(context, attributeSet, i6, i7);
        this.f7541R = c0539t;
        c0539t.setInputMethodMode(1);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i6, long j6) {
            P p6;
            if (i6 == -1 || (p6 = U.this.f7544o) == null) {
                return;
            }
            p6.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (i6 != 1 || U.this.u() || U.this.f7541R.getContentView() == null) {
                return;
            }
            U u6 = U.this;
            u6.f7537N.removeCallbacks(u6.f7532I);
            U.this.f7532I.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i6, int i7, int i8) {
        }
    }
}
