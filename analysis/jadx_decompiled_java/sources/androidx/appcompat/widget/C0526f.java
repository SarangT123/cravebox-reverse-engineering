package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import d.AbstractC1343a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0526f extends Button {

    /* renamed from: m, reason: collision with root package name */
    private final C0525e f7662m;

    /* renamed from: n, reason: collision with root package name */
    private final C f7663n;

    /* renamed from: o, reason: collision with root package name */
    private C0534n f7664o;

    public C0526f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1343a.f14397n);
    }

    private C0534n getEmojiTextViewHelper() {
        if (this.f7664o == null) {
            this.f7664o = new C0534n(this);
        }
        return this.f7664o;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0525e c0525e = this.f7662m;
        if (c0525e != null) {
            c0525e.b();
        }
        C c6 = this.f7663n;
        if (c6 != null) {
            c6.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (r0.f7764c) {
            return super.getAutoSizeMaxTextSize();
        }
        C c6 = this.f7663n;
        if (c6 != null) {
            return c6.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (r0.f7764c) {
            return super.getAutoSizeMinTextSize();
        }
        C c6 = this.f7663n;
        if (c6 != null) {
            return c6.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (r0.f7764c) {
            return super.getAutoSizeStepGranularity();
        }
        C c6 = this.f7663n;
        if (c6 != null) {
            return c6.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (r0.f7764c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C c6 = this.f7663n;
        return c6 != null ? c6.h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (r0.f7764c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C c6 = this.f7663n;
        if (c6 != null) {
            return c6.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.n(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0525e c0525e = this.f7662m;
        if (c0525e != null) {
            return c0525e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0525e c0525e = this.f7662m;
        if (c0525e != null) {
            return c0525e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f7663n.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f7663n.k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        C c6 = this.f7663n;
        if (c6 != null) {
            c6.o(z6, i6, i7, i8, i9);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        C c6 = this.f7663n;
        if (c6 == null || r0.f7764c || !c6.l()) {
            return;
        }
        this.f7663n.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z6) {
        super.setAllCaps(z6);
        getEmojiTextViewHelper().d(z6);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i6, int i7, int i8, int i9) {
        if (r0.f7764c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
            return;
        }
        C c6 = this.f7663n;
        if (c6 != null) {
            c6.t(i6, i7, i8, i9);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i6) {
        if (r0.f7764c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
            return;
        }
        C c6 = this.f7663n;
        if (c6 != null) {
            c6.u(iArr, i6);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i6) {
        if (r0.f7764c) {
            super.setAutoSizeTextTypeWithDefaults(i6);
            return;
        }
        C c6 = this.f7663n;
        if (c6 != null) {
            c6.v(i6);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0525e c0525e = this.f7662m;
        if (c0525e != null) {
            c0525e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0525e c0525e = this.f7662m;
        if (c0525e != null) {
            c0525e.g(i6);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.o(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z6) {
        getEmojiTextViewHelper().e(z6);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z6) {
        C c6 = this.f7663n;
        if (c6 != null) {
            c6.s(z6);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0525e c0525e = this.f7662m;
        if (c0525e != null) {
            c0525e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0525e c0525e = this.f7662m;
        if (c0525e != null) {
            c0525e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f7663n.w(colorStateList);
        this.f7663n.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f7663n.x(mode);
        this.f7663n.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        C c6 = this.f7663n;
        if (c6 != null) {
            c6.q(context, i6);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i6, float f6) {
        if (r0.f7764c) {
            super.setTextSize(i6, f6);
            return;
        }
        C c6 = this.f7663n;
        if (c6 != null) {
            c6.A(i6, f6);
        }
    }

    public C0526f(Context context, AttributeSet attributeSet, int i6) {
        super(d0.b(context), attributeSet, i6);
        c0.a(this, getContext());
        C0525e c0525e = new C0525e(this);
        this.f7662m = c0525e;
        c0525e.e(attributeSet, i6);
        C c6 = new C(this);
        this.f7663n = c6;
        c6.m(attributeSet, i6);
        c6.b();
        getEmojiTextViewHelper().c(attributeSet, i6);
    }
}
