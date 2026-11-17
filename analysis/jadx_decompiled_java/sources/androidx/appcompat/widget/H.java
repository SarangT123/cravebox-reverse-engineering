package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class H extends ToggleButton {

    /* renamed from: m, reason: collision with root package name */
    private final C0525e f7404m;

    /* renamed from: n, reason: collision with root package name */
    private final C f7405n;

    /* renamed from: o, reason: collision with root package name */
    private C0534n f7406o;

    public H(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    private C0534n getEmojiTextViewHelper() {
        if (this.f7406o == null) {
            this.f7406o = new C0534n(this);
        }
        return this.f7406o;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0525e c0525e = this.f7404m;
        if (c0525e != null) {
            c0525e.b();
        }
        C c6 = this.f7405n;
        if (c6 != null) {
            c6.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0525e c0525e = this.f7404m;
        if (c0525e != null) {
            return c0525e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0525e c0525e = this.f7404m;
        if (c0525e != null) {
            return c0525e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f7405n.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f7405n.k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z6) {
        super.setAllCaps(z6);
        getEmojiTextViewHelper().d(z6);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0525e c0525e = this.f7404m;
        if (c0525e != null) {
            c0525e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0525e c0525e = this.f7404m;
        if (c0525e != null) {
            c0525e.g(i6);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C c6 = this.f7405n;
        if (c6 != null) {
            c6.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C c6 = this.f7405n;
        if (c6 != null) {
            c6.p();
        }
    }

    public void setEmojiCompatEnabled(boolean z6) {
        getEmojiTextViewHelper().e(z6);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0525e c0525e = this.f7404m;
        if (c0525e != null) {
            c0525e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0525e c0525e = this.f7404m;
        if (c0525e != null) {
            c0525e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f7405n.w(colorStateList);
        this.f7405n.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f7405n.x(mode);
        this.f7405n.b();
    }

    public H(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        c0.a(this, getContext());
        C0525e c0525e = new C0525e(this);
        this.f7404m = c0525e;
        c0525e.e(attributeSet, i6);
        C c6 = new C(this);
        this.f7405n = c6;
        c6.m(attributeSet, i6);
        getEmojiTextViewHelper().c(attributeSet, i6);
    }
}
