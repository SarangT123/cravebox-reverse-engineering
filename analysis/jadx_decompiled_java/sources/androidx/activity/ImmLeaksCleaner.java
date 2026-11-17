package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.InterfaceC0634j;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class ImmLeaksCleaner implements InterfaceC0634j {

    /* renamed from: n, reason: collision with root package name */
    private static int f6583n;

    /* renamed from: o, reason: collision with root package name */
    private static Field f6584o;

    /* renamed from: p, reason: collision with root package name */
    private static Field f6585p;

    /* renamed from: q, reason: collision with root package name */
    private static Field f6586q;

    /* renamed from: m, reason: collision with root package name */
    private Activity f6587m;

    private static void g() throws NoSuchFieldException, SecurityException {
        try {
            f6583n = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f6585p = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f6586q = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f6584o = declaredField3;
            declaredField3.setAccessible(true);
            f6583n = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.InterfaceC0634j
    public void c(androidx.lifecycle.l lVar, AbstractC0631g.a aVar) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (aVar != AbstractC0631g.a.ON_DESTROY) {
            return;
        }
        if (f6583n == 0) {
            g();
        }
        if (f6583n == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f6587m.getSystemService("input_method");
            try {
                Object obj = f6584o.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) f6585p.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    f6586q.set(inputMethodManager, null);
                                    inputMethodManager.isActive();
                                } catch (IllegalAccessException unused) {
                                }
                            } catch (ClassCastException unused2) {
                            }
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
