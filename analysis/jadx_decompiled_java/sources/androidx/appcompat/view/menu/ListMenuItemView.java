package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.g0;
import d.AbstractC1343a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: A, reason: collision with root package name */
    private boolean f7058A;

    /* renamed from: B, reason: collision with root package name */
    private LayoutInflater f7059B;

    /* renamed from: C, reason: collision with root package name */
    private boolean f7060C;

    /* renamed from: m, reason: collision with root package name */
    private g f7061m;

    /* renamed from: n, reason: collision with root package name */
    private ImageView f7062n;

    /* renamed from: o, reason: collision with root package name */
    private RadioButton f7063o;

    /* renamed from: p, reason: collision with root package name */
    private TextView f7064p;

    /* renamed from: q, reason: collision with root package name */
    private CheckBox f7065q;

    /* renamed from: r, reason: collision with root package name */
    private TextView f7066r;

    /* renamed from: s, reason: collision with root package name */
    private ImageView f7067s;

    /* renamed from: t, reason: collision with root package name */
    private ImageView f7068t;

    /* renamed from: u, reason: collision with root package name */
    private LinearLayout f7069u;

    /* renamed from: v, reason: collision with root package name */
    private Drawable f7070v;

    /* renamed from: w, reason: collision with root package name */
    private int f7071w;

    /* renamed from: x, reason: collision with root package name */
    private Context f7072x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f7073y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f7074z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1343a.f14375A);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i6) {
        LinearLayout linearLayout = this.f7069u;
        if (linearLayout != null) {
            linearLayout.addView(view, i6);
        } else {
            addView(view, i6);
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(d.g.f14512h, (ViewGroup) this, false);
        this.f7065q = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(d.g.f14513i, (ViewGroup) this, false);
        this.f7062n = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(d.g.f14515k, (ViewGroup) this, false);
        this.f7063o = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f7059B == null) {
            this.f7059B = LayoutInflater.from(getContext());
        }
        return this.f7059B;
    }

    private void setSubMenuArrowVisible(boolean z6) {
        ImageView imageView = this.f7067s;
        if (imageView != null) {
            imageView.setVisibility(z6 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f7068t;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f7068t.getLayoutParams();
        rect.top += this.f7068t.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void d(g gVar, int i6) {
        this.f7061m = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        h(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f7061m;
    }

    public void h(boolean z6, char c6) {
        int i6 = (z6 && this.f7061m.A()) ? 0 : 8;
        if (i6 == 0) {
            this.f7066r.setText(this.f7061m.h());
        }
        if (this.f7066r.getVisibility() != i6) {
            this.f7066r.setVisibility(i6);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f7070v);
        TextView textView = (TextView) findViewById(d.f.f14475C);
        this.f7064p = textView;
        int i6 = this.f7071w;
        if (i6 != -1) {
            textView.setTextAppearance(this.f7072x, i6);
        }
        this.f7066r = (TextView) findViewById(d.f.f14501w);
        ImageView imageView = (ImageView) findViewById(d.f.f14504z);
        this.f7067s = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f7074z);
        }
        this.f7068t = (ImageView) findViewById(d.f.f14495q);
        this.f7069u = (LinearLayout) findViewById(d.f.f14490l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f7062n != null && this.f7073y) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f7062n.getLayoutParams();
            int i8 = layoutParams.height;
            if (i8 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i8;
            }
        }
        super.onMeasure(i6, i7);
    }

    public void setCheckable(boolean z6) {
        CompoundButton compoundButton;
        View view;
        if (!z6 && this.f7063o == null && this.f7065q == null) {
            return;
        }
        if (this.f7061m.m()) {
            if (this.f7063o == null) {
                g();
            }
            compoundButton = this.f7063o;
            view = this.f7065q;
        } else {
            if (this.f7065q == null) {
                e();
            }
            compoundButton = this.f7065q;
            view = this.f7063o;
        }
        if (z6) {
            compoundButton.setChecked(this.f7061m.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f7065q;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f7063o;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z6) {
        CompoundButton compoundButton;
        if (this.f7061m.m()) {
            if (this.f7063o == null) {
                g();
            }
            compoundButton = this.f7063o;
        } else {
            if (this.f7065q == null) {
                e();
            }
            compoundButton = this.f7065q;
        }
        compoundButton.setChecked(z6);
    }

    public void setForceShowIcon(boolean z6) {
        this.f7060C = z6;
        this.f7073y = z6;
    }

    public void setGroupDividerEnabled(boolean z6) {
        ImageView imageView = this.f7068t;
        if (imageView != null) {
            imageView.setVisibility((this.f7058A || !z6) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z6 = this.f7061m.z() || this.f7060C;
        if (z6 || this.f7073y) {
            ImageView imageView = this.f7062n;
            if (imageView == null && drawable == null && !this.f7073y) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f7073y) {
                this.f7062n.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f7062n;
            if (!z6) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f7062n.getVisibility() != 0) {
                this.f7062n.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f7064p.getVisibility() != 8) {
                this.f7064p.setVisibility(8);
            }
        } else {
            this.f7064p.setText(charSequence);
            if (this.f7064p.getVisibility() != 0) {
                this.f7064p.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet);
        g0 g0VarU = g0.u(getContext(), attributeSet, d.j.f14619T1, i6, 0);
        this.f7070v = g0VarU.f(d.j.f14627V1);
        this.f7071w = g0VarU.m(d.j.f14623U1, -1);
        this.f7073y = g0VarU.a(d.j.f14631W1, false);
        this.f7072x = context;
        this.f7074z = g0VarU.f(d.j.f14635X1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, AbstractC1343a.f14407x, 0);
        this.f7058A = typedArrayObtainStyledAttributes.hasValue(0);
        g0VarU.w();
        typedArrayObtainStyledAttributes.recycle();
    }
}
