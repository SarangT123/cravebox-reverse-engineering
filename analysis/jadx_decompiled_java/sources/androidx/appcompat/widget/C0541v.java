package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import d.AbstractC1343a;
import e.AbstractC1424a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0541v extends RadioButton {

    /* renamed from: m, reason: collision with root package name */
    private final C0530j f7774m;

    /* renamed from: n, reason: collision with root package name */
    private final C0525e f7775n;

    /* renamed from: o, reason: collision with root package name */
    private final C f7776o;

    /* renamed from: p, reason: collision with root package name */
    private C0534n f7777p;

    public C0541v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1343a.f14377C);
    }

    private C0534n getEmojiTextViewHelper() {
        if (this.f7777p == null) {
            this.f7777p = new C0534n(this);
        }
        return this.f7777p;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0525e c0525e = this.f7775n;
        if (c0525e != null) {
            c0525e.b();
        }
        C c6 = this.f7776o;
        if (c6 != null) {
            c6.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0525e c0525e = this.f7775n;
        if (c0525e != null) {
            return c0525e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0525e c0525e = this.f7775n;
        if (c0525e != null) {
            return c0525e.d();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        C0530j c0530j = this.f7774m;
        if (c0530j != null) {
            return c0530j.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0530j c0530j = this.f7774m;
        if (c0530j != null) {
            return c0530j.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f7776o.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f7776o.k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z6) {
        super.setAllCaps(z6);
        getEmojiTextViewHelper().d(z6);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0525e c0525e = this.f7775n;
        if (c0525e != null) {
            c0525e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0525e c0525e = this.f7775n;
        if (c0525e != null) {
            c0525e.g(i6);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0530j c0530j = this.f7774m;
        if (c0530j != null) {
            c0530j.e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C c6 = this.f7776o;
        if (c6 != null) {
            c6.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C c6 = this.f7776o;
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
        C0525e c0525e = this.f7775n;
        if (c0525e != null) {
            c0525e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0525e c0525e = this.f7775n;
        if (c0525e != null) {
            c0525e.j(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0530j c0530j = this.f7774m;
        if (c0530j != null) {
            c0530j.f(colorStateList);
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0530j c0530j = this.f7774m;
        if (c0530j != null) {
            c0530j.g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f7776o.w(colorStateList);
        this.f7776o.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f7776o.x(mode);
        this.f7776o.b();
    }

    public C0541v(Context context, AttributeSet attributeSet, int i6) {
        super(d0.b(context), attributeSet, i6);
        c0.a(this, getContext());
        C0530j c0530j = new C0530j(this);
        this.f7774m = c0530j;
        c0530j.d(attributeSet, i6);
        C0525e c0525e = new C0525e(this);
        this.f7775n = c0525e;
        c0525e.e(attributeSet, i6);
        C c6 = new C(this);
        this.f7776o = c6;
        c6.m(attributeSet, i6);
        getEmojiTextViewHelper().c(attributeSet, i6);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i6) {
        setButtonDrawable(AbstractC1424a.b(getContext(), i6));
    }
}
