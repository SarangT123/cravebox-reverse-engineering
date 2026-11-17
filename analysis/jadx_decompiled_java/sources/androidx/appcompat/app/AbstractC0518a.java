package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.appcompat.view.b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.app.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0518a {
    public boolean f() {
        return false;
    }

    public abstract boolean g();

    public abstract void h(boolean z6);

    public abstract int i();

    public abstract Context j();

    public boolean k() {
        return false;
    }

    public abstract boolean n(int i6, KeyEvent keyEvent);

    public boolean o(KeyEvent keyEvent) {
        return false;
    }

    public boolean p() {
        return false;
    }

    public abstract void q(boolean z6);

    public abstract void r(boolean z6);

    public abstract void s(CharSequence charSequence);

    public androidx.appcompat.view.b t(b.a aVar) {
        return null;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    public static class C0140a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f6808a;

        public C0140a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6808a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.j.f14740t);
            this.f6808a = typedArrayObtainStyledAttributes.getInt(d.j.f14745u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0140a(int i6, int i7) {
            super(i6, i7);
            this.f6808a = 8388627;
        }

        public C0140a(C0140a c0140a) {
            super((ViewGroup.MarginLayoutParams) c0140a);
            this.f6808a = 0;
            this.f6808a = c0140a.f6808a;
        }

        public C0140a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6808a = 0;
        }
    }

    void m() {
    }

    public void l(Configuration configuration) {
    }
}
