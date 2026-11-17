package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import d.AbstractC1343a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0536p extends ImageButton {

    /* renamed from: m, reason: collision with root package name */
    private final C0525e f7742m;

    /* renamed from: n, reason: collision with root package name */
    private final C0537q f7743n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f7744o;

    public C0536p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1343a.f14409z);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0525e c0525e = this.f7742m;
        if (c0525e != null) {
            c0525e.b();
        }
        C0537q c0537q = this.f7743n;
        if (c0537q != null) {
            c0537q.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0525e c0525e = this.f7742m;
        if (c0525e != null) {
            return c0525e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0525e c0525e = this.f7742m;
        if (c0525e != null) {
            return c0525e.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0537q c0537q = this.f7743n;
        if (c0537q != null) {
            return c0537q.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0537q c0537q = this.f7743n;
        if (c0537q != null) {
            return c0537q.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f7743n.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0525e c0525e = this.f7742m;
        if (c0525e != null) {
            c0525e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0525e c0525e = this.f7742m;
        if (c0525e != null) {
            c0525e.g(i6);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0537q c0537q = this.f7743n;
        if (c0537q != null) {
            c0537q.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0537q c0537q = this.f7743n;
        if (c0537q != null && drawable != null && !this.f7744o) {
            c0537q.h(drawable);
        }
        super.setImageDrawable(drawable);
        C0537q c0537q2 = this.f7743n;
        if (c0537q2 != null) {
            c0537q2.c();
            if (this.f7744o) {
                return;
            }
            this.f7743n.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i6) {
        super.setImageLevel(i6);
        this.f7744o = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i6) {
        this.f7743n.i(i6);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0537q c0537q = this.f7743n;
        if (c0537q != null) {
            c0537q.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0525e c0525e = this.f7742m;
        if (c0525e != null) {
            c0525e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0525e c0525e = this.f7742m;
        if (c0525e != null) {
            c0525e.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0537q c0537q = this.f7743n;
        if (c0537q != null) {
            c0537q.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0537q c0537q = this.f7743n;
        if (c0537q != null) {
            c0537q.k(mode);
        }
    }

    public C0536p(Context context, AttributeSet attributeSet, int i6) {
        super(d0.b(context), attributeSet, i6);
        this.f7744o = false;
        c0.a(this, getContext());
        C0525e c0525e = new C0525e(this);
        this.f7742m = c0525e;
        c0525e.e(attributeSet, i6);
        C0537q c0537q = new C0537q(this);
        this.f7743n = c0537q;
        c0537q.g(attributeSet, i6);
    }
}
