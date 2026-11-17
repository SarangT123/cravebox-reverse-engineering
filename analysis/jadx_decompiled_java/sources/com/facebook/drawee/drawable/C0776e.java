package com.facebook.drawee.drawable;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.drawee.drawable.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0776e {

    /* renamed from: a, reason: collision with root package name */
    public static final C0776e f9897a = new C0776e();

    private C0776e() {
    }

    public static final void a(Drawable drawable, Drawable drawable2) {
        if (drawable2 == null || drawable == null || drawable == drawable2) {
            return;
        }
        drawable.setBounds(drawable2.getBounds());
        drawable.setChangingConfigurations(drawable2.getChangingConfigurations());
        drawable.setLevel(drawable2.getLevel());
        drawable.setVisible(drawable2.isVisible(), false);
        drawable.setState(drawable2.getState());
    }

    public static final int b(int i6) {
        int i7 = i6 >>> 24;
        if (i7 != 0) {
            return i7 != 255 ? -3 : -1;
        }
        return -2;
    }

    public static final int c(int i6, int i7) {
        if (i7 == 255) {
            return i6;
        }
        if (i7 == 0) {
            return i6 & 16777215;
        }
        return (i6 & 16777215) | ((((i6 >>> 24) * (i7 + (i7 >> 7))) >> 8) << 24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(Drawable drawable, Drawable.Callback callback, D d6) {
        if (drawable == 0) {
            return;
        }
        drawable.setCallback(callback);
        C c6 = drawable instanceof C ? (C) drawable : null;
        if (c6 != null) {
            c6.setTransformCallback(d6);
        }
    }

    public static final void e(Drawable drawable, C0775d c0775d) {
        if (drawable == null || c0775d == null) {
            return;
        }
        c0775d.a(drawable);
    }
}
