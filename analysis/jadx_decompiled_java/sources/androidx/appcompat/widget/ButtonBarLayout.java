package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: m, reason: collision with root package name */
    private boolean f7354m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f7355n;

    /* renamed from: o, reason: collision with root package name */
    private int f7356o;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7356o = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.j.f14594N0);
        androidx.core.view.X.U(this, context, d.j.f14594N0, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.f7354m = typedArrayObtainStyledAttributes.getBoolean(d.j.f14598O0, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f7354m);
        }
    }

    private int a(int i6) {
        int childCount = getChildCount();
        while (i6 < childCount) {
            if (getChildAt(i6).getVisibility() == 0) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    private boolean b() {
        return this.f7355n;
    }

    private void setStacked(boolean z6) {
        if (this.f7355n != z6) {
            if (!z6 || this.f7354m) {
                this.f7355n = z6;
                setOrientation(z6 ? 1 : 0);
                setGravity(z6 ? 8388613 : 80);
                View viewFindViewById = findViewById(d.f.f14502x);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z6 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        int iMakeMeasureSpec;
        boolean z6;
        int size = View.MeasureSpec.getSize(i6);
        int paddingBottom = 0;
        if (this.f7354m) {
            if (size > this.f7356o && b()) {
                setStacked(false);
            }
            this.f7356o = size;
        }
        if (b() || View.MeasureSpec.getMode(i6) != 1073741824) {
            iMakeMeasureSpec = i6;
            z6 = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, androidx.customview.widget.a.INVALID_ID);
            z6 = true;
        }
        super.onMeasure(iMakeMeasureSpec, i7);
        if (this.f7354m && !b() && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            setStacked(true);
            z6 = true;
        }
        if (z6) {
            super.onMeasure(i6, i7);
        }
        int iA = a(0);
        if (iA >= 0) {
            View childAt = getChildAt(iA);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (b()) {
                int iA2 = a(iA + 1);
                if (iA2 >= 0) {
                    paddingTop += getChildAt(iA2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                paddingBottom = paddingTop;
            } else {
                paddingBottom = paddingTop + getPaddingBottom();
            }
        }
        if (androidx.core.view.X.t(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
            if (i7 == 0) {
                super.onMeasure(i6, i7);
            }
        }
    }

    public void setAllowStacking(boolean z6) {
        if (this.f7354m != z6) {
            this.f7354m = z6;
            if (!z6 && b()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
