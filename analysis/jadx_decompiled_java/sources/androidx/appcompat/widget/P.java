package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.C0559g0;
import d.AbstractC1343a;
import f.AbstractC1456a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class P extends ListView {

    /* renamed from: m, reason: collision with root package name */
    private final Rect f7416m;

    /* renamed from: n, reason: collision with root package name */
    private int f7417n;

    /* renamed from: o, reason: collision with root package name */
    private int f7418o;

    /* renamed from: p, reason: collision with root package name */
    private int f7419p;

    /* renamed from: q, reason: collision with root package name */
    private int f7420q;

    /* renamed from: r, reason: collision with root package name */
    private int f7421r;

    /* renamed from: s, reason: collision with root package name */
    private d f7422s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f7423t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f7424u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f7425v;

    /* renamed from: w, reason: collision with root package name */
    private C0559g0 f7426w;

    /* renamed from: x, reason: collision with root package name */
    private androidx.core.widget.f f7427x;

    /* renamed from: y, reason: collision with root package name */
    f f7428y;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {
        static void a(View view, float f6, float f7) {
            view.drawableHotspotChanged(f6, f7);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        private static Method f7429a;

        /* renamed from: b, reason: collision with root package name */
        private static Method f7430b;

        /* renamed from: c, reason: collision with root package name */
        private static Method f7431c;

        /* renamed from: d, reason: collision with root package name */
        private static boolean f7432d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f7429a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f7430b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f7431c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f7432d = true;
            } catch (NoSuchMethodException e6) {
                e6.printStackTrace();
            }
        }

        static boolean a() {
            return f7432d;
        }

        static void b(P p6, int i6, View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                f7429a.invoke(p6, Integer.valueOf(i6), view, Boolean.FALSE, -1, -1);
                f7430b.invoke(p6, Integer.valueOf(i6));
                f7431c.invoke(p6, Integer.valueOf(i6));
            } catch (IllegalAccessException e6) {
                e6.printStackTrace();
            } catch (InvocationTargetException e7) {
                e7.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class c {
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        static void b(AbsListView absListView, boolean z6) {
            absListView.setSelectedChildViewEnabled(z6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class d extends AbstractC1456a {

        /* renamed from: n, reason: collision with root package name */
        private boolean f7433n;

        d(Drawable drawable) {
            super(drawable);
            this.f7433n = true;
        }

        void b(boolean z6) {
            this.f7433n = z6;
        }

        @Override // f.AbstractC1456a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f7433n) {
                super.draw(canvas);
            }
        }

        @Override // f.AbstractC1456a, android.graphics.drawable.Drawable
        public void setHotspot(float f6, float f7) {
            if (this.f7433n) {
                super.setHotspot(f6, f7);
            }
        }

        @Override // f.AbstractC1456a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i6, int i7, int i8, int i9) {
            if (this.f7433n) {
                super.setHotspotBounds(i6, i7, i8, i9);
            }
        }

        @Override // f.AbstractC1456a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f7433n) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // f.AbstractC1456a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z6, boolean z7) {
            if (this.f7433n) {
                return super.setVisible(z6, z7);
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class e {

        /* renamed from: a, reason: collision with root package name */
        private static final Field f7434a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                e6.printStackTrace();
            }
            f7434a = declaredField;
        }

        static boolean a(AbsListView absListView) {
            Field field = f7434a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e6) {
                e6.printStackTrace();
                return false;
            }
        }

        static void b(AbsListView absListView, boolean z6) throws IllegalAccessException, IllegalArgumentException {
            Field field = f7434a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z6));
                } catch (IllegalAccessException e6) {
                    e6.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class f implements Runnable {
        f() {
        }

        public void a() {
            P p6 = P.this;
            p6.f7428y = null;
            p6.removeCallbacks(this);
        }

        public void b() {
            P.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            P p6 = P.this;
            p6.f7428y = null;
            p6.drawableStateChanged();
        }
    }

    P(Context context, boolean z6) {
        super(context, null, AbstractC1343a.f14407x);
        this.f7416m = new Rect();
        this.f7417n = 0;
        this.f7418o = 0;
        this.f7419p = 0;
        this.f7420q = 0;
        this.f7424u = z6;
        setCacheColorHint(0);
    }

    private void a() {
        this.f7425v = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f7421r - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C0559g0 c0559g0 = this.f7426w;
        if (c0559g0 != null) {
            c0559g0.c();
            this.f7426w = null;
        }
    }

    private void b(View view, int i6) {
        performItemClick(view, i6, getItemIdAtPosition(i6));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (this.f7416m.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f7416m);
        selector.draw(canvas);
    }

    private void f(int i6, View view) throws IllegalAccessException, IllegalArgumentException {
        Rect rect = this.f7416m;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f7417n;
        rect.top -= this.f7418o;
        rect.right += this.f7419p;
        rect.bottom += this.f7420q;
        boolean zK = k();
        if (view.isEnabled() != zK) {
            l(!zK);
            if (i6 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void g(int i6, View view) throws IllegalAccessException, IllegalArgumentException {
        Drawable selector = getSelector();
        boolean z6 = (selector == null || i6 == -1) ? false : true;
        if (z6) {
            selector.setVisible(false, false);
        }
        f(i6, view);
        if (z6) {
            Rect rect = this.f7416m;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            androidx.core.graphics.drawable.a.c(selector, fExactCenterX, fExactCenterY);
        }
    }

    private void h(int i6, View view, float f6, float f7) throws IllegalAccessException, IllegalArgumentException {
        g(i6, view);
        Drawable selector = getSelector();
        if (selector == null || i6 == -1) {
            return;
        }
        androidx.core.graphics.drawable.a.c(selector, f6, f7);
    }

    private void i(View view, int i6, float f6, float f7) throws IllegalAccessException, IllegalArgumentException {
        View childAt;
        this.f7425v = true;
        a.a(this, f6, f7);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i7 = this.f7421r;
        if (i7 != -1 && (childAt = getChildAt(i7 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f7421r = i6;
        a.a(view, f6 - view.getLeft(), f7 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i6, view, f6, f7);
        j(false);
        refreshDrawableState();
    }

    private void j(boolean z6) {
        d dVar = this.f7422s;
        if (dVar != null) {
            dVar.b(z6);
        }
    }

    private boolean k() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this) : e.a(this);
    }

    private void l(boolean z6) throws IllegalAccessException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 33) {
            c.b(this, z6);
        } else {
            e.b(this, z6);
        }
    }

    private boolean m() {
        return this.f7425v;
    }

    private void n() {
        Drawable selector = getSelector();
        if (selector != null && m() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    public int d(int i6, int i7, int i8, int i9, int i10) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        View view = null;
        while (i11 < count) {
            int itemViewType = adapter.getItemViewType(i11);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            view = adapter.getView(i11, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i14 = layoutParams.height;
            view.measure(i6, i14 > 0 ? View.MeasureSpec.makeMeasureSpec(i14, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i11 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i9) {
                return (i10 < 0 || i11 <= i10 || i13 <= 0 || measuredHeight == i9) ? i9 : i13;
            }
            if (i10 >= 0 && i11 >= i10) {
                i13 = measuredHeight;
            }
            i11++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f7428y != null) {
            return;
        }
        super.drawableStateChanged();
        j(true);
        n();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(android.view.MotionEvent r8, int r9) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L16
            r3 = 2
            if (r0 == r3) goto L14
            r9 = 3
            if (r0 == r9) goto L11
        Le:
            r3 = r1
            r9 = r2
            goto L46
        L11:
            r9 = r2
            r3 = r9
            goto L46
        L14:
            r3 = r1
            goto L17
        L16:
            r3 = r2
        L17:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L1e
            goto L11
        L1e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L31
            r9 = r1
            goto L46
        L31:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.i(r3, r5, r4, r9)
            if (r0 != r1) goto Le
            r7.b(r3, r5)
            goto Le
        L46:
            if (r3 == 0) goto L4a
            if (r9 == 0) goto L4d
        L4a:
            r7.a()
        L4d:
            if (r3 == 0) goto L65
            androidx.core.widget.f r9 = r7.f7427x
            if (r9 != 0) goto L5a
            androidx.core.widget.f r9 = new androidx.core.widget.f
            r9.<init>(r7)
            r7.f7427x = r9
        L5a:
            androidx.core.widget.f r9 = r7.f7427x
            r9.m(r1)
            androidx.core.widget.f r9 = r7.f7427x
            r9.onTouch(r7, r8)
            return r3
        L65:
            androidx.core.widget.f r8 = r7.f7427x
            if (r8 == 0) goto L6c
            r8.m(r2)
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.P.e(android.view.MotionEvent, int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f7424u || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f7424u || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f7424u || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f7424u && this.f7423t) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f7428y = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f7428y == null) {
            f fVar = new f();
            this.f7428y = fVar;
            fVar.b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i6 < 30 || !b.a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    b.b(this, iPointToPosition, childAt);
                }
            }
            n();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f7421r = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f7428y;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z6) {
        this.f7423t = z6;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f7422s = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f7417n = rect.left;
        this.f7418o = rect.top;
        this.f7419p = rect.right;
        this.f7420q = rect.bottom;
    }
}
