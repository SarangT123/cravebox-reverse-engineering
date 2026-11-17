package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class J implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: m, reason: collision with root package name */
    private final View f8075m;

    /* renamed from: n, reason: collision with root package name */
    private ViewTreeObserver f8076n;

    /* renamed from: o, reason: collision with root package name */
    private final Runnable f8077o;

    private J(View view, Runnable runnable) {
        this.f8075m = view;
        this.f8076n = view.getViewTreeObserver();
        this.f8077o = runnable;
    }

    public static J a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        J j6 = new J(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(j6);
        view.addOnAttachStateChangeListener(j6);
        return j6;
    }

    public void b() {
        if (this.f8076n.isAlive()) {
            this.f8076n.removeOnPreDrawListener(this);
        } else {
            this.f8075m.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f8075m.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f8077o.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f8076n = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
