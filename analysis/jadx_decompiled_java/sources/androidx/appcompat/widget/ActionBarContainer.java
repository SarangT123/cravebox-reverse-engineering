package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.uimanager.ViewDefaults;
import com.microsoft.codepush.react.CodePushConstants;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: m, reason: collision with root package name */
    private boolean f7270m;

    /* renamed from: n, reason: collision with root package name */
    private View f7271n;

    /* renamed from: o, reason: collision with root package name */
    private View f7272o;

    /* renamed from: p, reason: collision with root package name */
    private View f7273p;

    /* renamed from: q, reason: collision with root package name */
    Drawable f7274q;

    /* renamed from: r, reason: collision with root package name */
    Drawable f7275r;

    /* renamed from: s, reason: collision with root package name */
    Drawable f7276s;

    /* renamed from: t, reason: collision with root package name */
    boolean f7277t;

    /* renamed from: u, reason: collision with root package name */
    boolean f7278u;

    /* renamed from: v, reason: collision with root package name */
    private int f7279v;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C0522b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.j.f14645a);
        this.f7274q = typedArrayObtainStyledAttributes.getDrawable(d.j.f14650b);
        this.f7275r = typedArrayObtainStyledAttributes.getDrawable(d.j.f14660d);
        this.f7279v = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.j.f14690j, -1);
        boolean z6 = true;
        if (getId() == d.f.f14503y) {
            this.f7277t = true;
            this.f7276s = typedArrayObtainStyledAttributes.getDrawable(d.j.f14655c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f7277t ? this.f7274q != null || this.f7275r != null : this.f7276s != null) {
            z6 = false;
        }
        setWillNotDraw(z6);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f7274q;
        if (drawable != null && drawable.isStateful()) {
            this.f7274q.setState(getDrawableState());
        }
        Drawable drawable2 = this.f7275r;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f7275r.setState(getDrawableState());
        }
        Drawable drawable3 = this.f7276s;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f7276s.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f7271n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f7274q;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f7275r;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f7276s;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f7272o = findViewById(d.f.f14479a);
        this.f7273p = findViewById(d.f.f14484f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f7270m || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[PHI: r1
      0x0049: PHI (r1v8 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x00a6, B:33:0x00aa, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        /*
            r5 = this;
            super.onLayout(r6, r7, r8, r9, r10)
            r6 = r5
            android.view.View r8 = r6.f7271n
            r10 = 8
            r0 = 1
            r1 = 0
            if (r8 == 0) goto L14
            int r2 = r8.getVisibility()
            if (r2 == r10) goto L14
            r2 = r0
            goto L15
        L14:
            r2 = r1
        L15:
            if (r8 == 0) goto L34
            int r3 = r8.getVisibility()
            if (r3 == r10) goto L34
            int r10 = r5.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r3 = r8.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r3 = (android.widget.FrameLayout.LayoutParams) r3
            int r4 = r8.getMeasuredHeight()
            int r4 = r10 - r4
            int r3 = r3.bottomMargin
            int r4 = r4 - r3
            int r10 = r10 - r3
            r8.layout(r7, r4, r9, r10)
        L34:
            boolean r7 = r6.f7277t
            if (r7 == 0) goto L4c
            android.graphics.drawable.Drawable r7 = r6.f7276s
            if (r7 == 0) goto L49
            int r8 = r5.getMeasuredWidth()
            int r9 = r5.getMeasuredHeight()
            r7.setBounds(r1, r1, r8, r9)
            goto Lbf
        L49:
            r0 = r1
            goto Lbf
        L4c:
            android.graphics.drawable.Drawable r7 = r6.f7274q
            if (r7 == 0) goto La4
            android.view.View r7 = r6.f7272o
            int r7 = r7.getVisibility()
            if (r7 != 0) goto L76
            android.graphics.drawable.Drawable r7 = r6.f7274q
            android.view.View r9 = r6.f7272o
            int r9 = r9.getLeft()
            android.view.View r10 = r6.f7272o
            int r10 = r10.getTop()
            android.view.View r1 = r6.f7272o
            int r1 = r1.getRight()
            android.view.View r3 = r6.f7272o
            int r3 = r3.getBottom()
            r7.setBounds(r9, r10, r1, r3)
            goto La3
        L76:
            android.view.View r7 = r6.f7273p
            if (r7 == 0) goto L9e
            int r7 = r7.getVisibility()
            if (r7 != 0) goto L9e
            android.graphics.drawable.Drawable r7 = r6.f7274q
            android.view.View r9 = r6.f7273p
            int r9 = r9.getLeft()
            android.view.View r10 = r6.f7273p
            int r10 = r10.getTop()
            android.view.View r1 = r6.f7273p
            int r1 = r1.getRight()
            android.view.View r3 = r6.f7273p
            int r3 = r3.getBottom()
            r7.setBounds(r9, r10, r1, r3)
            goto La3
        L9e:
            android.graphics.drawable.Drawable r7 = r6.f7274q
            r7.setBounds(r1, r1, r1, r1)
        La3:
            r1 = r0
        La4:
            r6.f7278u = r2
            if (r2 == 0) goto L49
            android.graphics.drawable.Drawable r7 = r6.f7275r
            if (r7 == 0) goto L49
            int r9 = r8.getLeft()
            int r10 = r8.getTop()
            int r1 = r8.getRight()
            int r8 = r8.getBottom()
            r7.setBounds(r9, r10, r1, r8)
        Lbf:
            if (r0 == 0) goto Lc4
            r5.invalidate()
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i6, int i7) {
        int i8;
        if (this.f7272o == null && View.MeasureSpec.getMode(i7) == Integer.MIN_VALUE && (i8 = this.f7279v) >= 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i8, View.MeasureSpec.getSize(i7)), androidx.customview.widget.a.INVALID_ID);
        }
        super.onMeasure(i6, i7);
        if (this.f7272o == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i7);
        View view = this.f7271n;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min((!b(this.f7272o) ? a(this.f7272o) : !b(this.f7273p) ? a(this.f7273p) : 0) + a(this.f7271n), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i7) : ViewDefaults.NUMBER_OF_LINES));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f7274q;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f7274q);
        }
        this.f7274q = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f7272o;
            if (view != null) {
                this.f7274q.setBounds(view.getLeft(), this.f7272o.getTop(), this.f7272o.getRight(), this.f7272o.getBottom());
            }
        }
        boolean z6 = false;
        if (!this.f7277t ? !(this.f7274q != null || this.f7275r != null) : this.f7276s == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f7276s;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f7276s);
        }
        this.f7276s = drawable;
        boolean z6 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f7277t && (drawable2 = this.f7276s) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f7277t ? !(this.f7274q != null || this.f7275r != null) : this.f7276s == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f7275r;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f7275r);
        }
        this.f7275r = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f7278u && (drawable2 = this.f7275r) != null) {
                drawable2.setBounds(this.f7271n.getLeft(), this.f7271n.getTop(), this.f7271n.getRight(), this.f7271n.getBottom());
            }
        }
        boolean z6 = false;
        if (!this.f7277t ? !(this.f7274q != null || this.f7275r != null) : this.f7276s == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(a0 a0Var) {
        View view = this.f7271n;
        if (view != null) {
            removeView(view);
        }
        this.f7271n = a0Var;
    }

    public void setTransitioning(boolean z6) {
        this.f7270m = z6;
        setDescendantFocusability(z6 ? 393216 : CodePushConstants.DOWNLOAD_BUFFER_SIZE);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        boolean z6 = i6 == 0;
        Drawable drawable = this.f7274q;
        if (drawable != null) {
            drawable.setVisible(z6, false);
        }
        Drawable drawable2 = this.f7275r;
        if (drawable2 != null) {
            drawable2.setVisible(z6, false);
        }
        Drawable drawable3 = this.f7276s;
        if (drawable3 != null) {
            drawable3.setVisible(z6, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f7274q && !this.f7277t) {
            return true;
        }
        if (drawable == this.f7275r && this.f7278u) {
            return true;
        }
        return (drawable == this.f7276s && this.f7277t) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i6) {
        if (i6 != 0) {
            return super.startActionModeForChild(view, callback, i6);
        }
        return null;
    }
}
