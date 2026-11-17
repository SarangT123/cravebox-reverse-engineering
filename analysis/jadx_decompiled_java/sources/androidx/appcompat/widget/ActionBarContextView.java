package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0559g0;
import d.AbstractC1343a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ActionBarContextView extends AbstractC0521a {

    /* renamed from: A, reason: collision with root package name */
    private TextView f7280A;

    /* renamed from: B, reason: collision with root package name */
    private TextView f7281B;

    /* renamed from: C, reason: collision with root package name */
    private int f7282C;

    /* renamed from: D, reason: collision with root package name */
    private int f7283D;

    /* renamed from: E, reason: collision with root package name */
    private boolean f7284E;

    /* renamed from: F, reason: collision with root package name */
    private int f7285F;

    /* renamed from: u, reason: collision with root package name */
    private CharSequence f7286u;

    /* renamed from: v, reason: collision with root package name */
    private CharSequence f7287v;

    /* renamed from: w, reason: collision with root package name */
    private View f7288w;

    /* renamed from: x, reason: collision with root package name */
    private View f7289x;

    /* renamed from: y, reason: collision with root package name */
    private View f7290y;

    /* renamed from: z, reason: collision with root package name */
    private LinearLayout f7291z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements View.OnClickListener {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f7292m;

        a(androidx.appcompat.view.b bVar) {
            this.f7292m = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f7292m.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f7291z == null) {
            LayoutInflater.from(getContext()).inflate(d.g.f14505a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f7291z = linearLayout;
            this.f7280A = (TextView) linearLayout.findViewById(d.f.f14483e);
            this.f7281B = (TextView) this.f7291z.findViewById(d.f.f14482d);
            if (this.f7282C != 0) {
                this.f7280A.setTextAppearance(getContext(), this.f7282C);
            }
            if (this.f7283D != 0) {
                this.f7281B.setTextAppearance(getContext(), this.f7283D);
            }
        }
        this.f7280A.setText(this.f7286u);
        this.f7281B.setText(this.f7287v);
        boolean zIsEmpty = TextUtils.isEmpty(this.f7286u);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f7287v);
        this.f7281B.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f7291z.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f7291z.getParent() == null) {
            addView(this.f7291z);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0521a
    public /* bridge */ /* synthetic */ C0559g0 f(int i6, long j6) {
        return super.f(i6, j6);
    }

    public void g() {
        if (this.f7288w == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC0521a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0521a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f7287v;
    }

    public CharSequence getTitle() {
        return this.f7286u;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f7288w;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f7285F, (ViewGroup) this, false);
            this.f7288w = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f7288w);
        }
        View viewFindViewById = this.f7288w.findViewById(d.f.f14487i);
        this.f7289x = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) bVar.e();
        C0523c c0523c = this.f7595p;
        if (c0523c != null) {
            c0523c.y();
        }
        C0523c c0523c2 = new C0523c(getContext());
        this.f7595p = c0523c2;
        c0523c2.J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        eVar.c(this.f7595p, this.f7593n);
        ActionMenuView actionMenuView = (ActionMenuView) this.f7595p.o(this);
        this.f7594o = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f7594o, layoutParams);
    }

    public boolean j() {
        return this.f7284E;
    }

    public void k() {
        removeAllViews();
        this.f7290y = null;
        this.f7594o = null;
        this.f7595p = null;
        View view = this.f7289x;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        C0523c c0523c = this.f7595p;
        if (c0523c != null) {
            return c0523c.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0523c c0523c = this.f7595p;
        if (c0523c != null) {
            c0523c.B();
            this.f7595p.C();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0521a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        boolean zB = r0.b(this);
        int paddingRight = zB ? (i8 - i6) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
        View view = this.f7288w;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f7288w.getLayoutParams();
            int i10 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i11 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = AbstractC0521a.d(paddingRight, i10, zB);
            paddingRight = AbstractC0521a.d(iD + e(this.f7288w, iD, paddingTop, paddingTop2, zB), i11, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f7291z;
        if (linearLayout != null && this.f7290y == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f7291z, iE, paddingTop, paddingTop2, zB);
        }
        View view2 = this.f7290y;
        if (view2 != null) {
            e(view2, iE, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i8 - i6) - getPaddingRight();
        ActionMenuView actionMenuView = this.f7594o;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (View.MeasureSpec.getMode(i6) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i7) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i6);
        int size2 = this.f7596q;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i7);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, androidx.customview.widget.a.INVALID_ID);
        View view = this.f7288w;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f7288w.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f7594o;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f7594o, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f7291z;
        if (linearLayout != null && this.f7290y == null) {
            if (this.f7284E) {
                this.f7291z.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f7291z.getMeasuredWidth();
                boolean z6 = measuredWidth <= paddingLeft;
                if (z6) {
                    paddingLeft -= measuredWidth;
                }
                this.f7291z.setVisibility(z6 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f7290y;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i8 = layoutParams.width;
            int i9 = i8 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i8 >= 0) {
                paddingLeft = Math.min(i8, paddingLeft);
            }
            int i10 = layoutParams.height;
            int i11 = i10 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i10 >= 0) {
                iMin = Math.min(i10, iMin);
            }
            this.f7290y.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i9), View.MeasureSpec.makeMeasureSpec(iMin, i11));
        }
        if (this.f7596q > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            int measuredHeight = getChildAt(i13).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i12) {
                i12 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i12);
    }

    @Override // androidx.appcompat.widget.AbstractC0521a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0521a
    public void setContentHeight(int i6) {
        this.f7596q = i6;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f7290y;
        if (view2 != null) {
            removeView(view2);
        }
        this.f7290y = view;
        if (view != null && (linearLayout = this.f7291z) != null) {
            removeView(linearLayout);
            this.f7291z = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f7287v = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f7286u = charSequence;
        i();
        androidx.core.view.X.Z(this, charSequence);
    }

    public void setTitleOptional(boolean z6) {
        if (z6 != this.f7284E) {
            requestLayout();
        }
        this.f7284E = z6;
    }

    @Override // androidx.appcompat.widget.AbstractC0521a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i6) {
        super.setVisibility(i6);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1343a.f14390g);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        g0 g0VarU = g0.u(context, attributeSet, d.j.f14765y, i6, 0);
        setBackground(g0VarU.f(d.j.f14770z));
        this.f7282C = g0VarU.m(d.j.f14553D, 0);
        this.f7283D = g0VarU.m(d.j.f14549C, 0);
        this.f7596q = g0VarU.l(d.j.f14545B, 0);
        this.f7285F = g0VarU.m(d.j.f14540A, d.g.f14508d);
        g0VarU.w();
    }
}
