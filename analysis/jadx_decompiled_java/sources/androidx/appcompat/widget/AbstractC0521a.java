package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0559g0;
import androidx.core.view.InterfaceC0561h0;
import d.AbstractC1343a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0521a extends ViewGroup {

    /* renamed from: m, reason: collision with root package name */
    protected final C0143a f7592m;

    /* renamed from: n, reason: collision with root package name */
    protected final Context f7593n;

    /* renamed from: o, reason: collision with root package name */
    protected ActionMenuView f7594o;

    /* renamed from: p, reason: collision with root package name */
    protected C0523c f7595p;

    /* renamed from: q, reason: collision with root package name */
    protected int f7596q;

    /* renamed from: r, reason: collision with root package name */
    protected C0559g0 f7597r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f7598s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f7599t;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0143a implements InterfaceC0561h0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7600a = false;

        /* renamed from: b, reason: collision with root package name */
        int f7601b;

        protected C0143a() {
        }

        @Override // androidx.core.view.InterfaceC0561h0
        public void a(View view) {
            this.f7600a = true;
        }

        @Override // androidx.core.view.InterfaceC0561h0
        public void b(View view) {
            if (this.f7600a) {
                return;
            }
            AbstractC0521a abstractC0521a = AbstractC0521a.this;
            abstractC0521a.f7597r = null;
            AbstractC0521a.super.setVisibility(this.f7601b);
        }

        @Override // androidx.core.view.InterfaceC0561h0
        public void c(View view) {
            AbstractC0521a.super.setVisibility(0);
            this.f7600a = false;
        }

        public C0143a d(C0559g0 c0559g0, int i6) {
            AbstractC0521a.this.f7597r = c0559g0;
            this.f7601b = i6;
            return this;
        }
    }

    AbstractC0521a(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f7592m = new C0143a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(AbstractC1343a.f14384a, typedValue, true) || typedValue.resourceId == 0) {
            this.f7593n = context;
        } else {
            this.f7593n = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected static int d(int i6, int i7, boolean z6) {
        return z6 ? i6 - i7 : i6 + i7;
    }

    protected int c(View view, int i6, int i7, int i8) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i6, androidx.customview.widget.a.INVALID_ID), i7);
        return Math.max(0, (i6 - view.getMeasuredWidth()) - i8);
    }

    protected int e(View view, int i6, int i7, int i8, boolean z6) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = i7 + ((i8 - measuredHeight) / 2);
        if (z6) {
            view.layout(i6 - measuredWidth, i9, i6, measuredHeight + i9);
        } else {
            view.layout(i6, i9, i6 + measuredWidth, measuredHeight + i9);
        }
        return z6 ? -measuredWidth : measuredWidth;
    }

    public C0559g0 f(int i6, long j6) {
        C0559g0 c0559g0 = this.f7597r;
        if (c0559g0 != null) {
            c0559g0.c();
        }
        if (i6 != 0) {
            C0559g0 c0559g0B = androidx.core.view.X.c(this).b(0.0f);
            c0559g0B.e(j6);
            c0559g0B.g(this.f7592m.d(c0559g0B, i6));
            return c0559g0B;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C0559g0 c0559g0B2 = androidx.core.view.X.c(this).b(1.0f);
        c0559g0B2.e(j6);
        c0559g0B2.g(this.f7592m.d(c0559g0B2, i6));
        return c0559g0B2;
    }

    public int getAnimatedVisibility() {
        return this.f7597r != null ? this.f7592m.f7601b : getVisibility();
    }

    public int getContentHeight() {
        return this.f7596q;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, d.j.f14645a, AbstractC1343a.f14386c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(d.j.f14690j, 0));
        typedArrayObtainStyledAttributes.recycle();
        C0523c c0523c = this.f7595p;
        if (c0523c != null) {
            c0523c.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f7599t = false;
        }
        if (!this.f7599t) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f7599t = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f7599t = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f7598s = false;
        }
        if (!this.f7598s) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f7598s = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f7598s = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i6);

    @Override // android.view.View
    public void setVisibility(int i6) {
        if (i6 != getVisibility()) {
            C0559g0 c0559g0 = this.f7597r;
            if (c0559g0 != null) {
                c0559g0.c();
            }
            super.setVisibility(i6);
        }
    }
}
