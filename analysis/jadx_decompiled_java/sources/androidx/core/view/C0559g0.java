package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.core.view.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0559g0 {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference f8143a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.g0$a */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0561h0 f8144a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f8145b;

        a(InterfaceC0561h0 interfaceC0561h0, View view) {
            this.f8144a = interfaceC0561h0;
            this.f8145b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f8144a.a(this.f8145b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8144a.b(this.f8145b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f8144a.c(this.f8145b);
        }
    }

    C0559g0(View view) {
        this.f8143a = new WeakReference(view);
    }

    private void h(View view, InterfaceC0561h0 interfaceC0561h0) {
        if (interfaceC0561h0 != null) {
            view.animate().setListener(new a(interfaceC0561h0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public C0559g0 b(float f6) {
        View view = (View) this.f8143a.get();
        if (view != null) {
            view.animate().alpha(f6);
        }
        return this;
    }

    public void c() {
        View view = (View) this.f8143a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = (View) this.f8143a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public C0559g0 e(long j6) {
        View view = (View) this.f8143a.get();
        if (view != null) {
            view.animate().setDuration(j6);
        }
        return this;
    }

    public C0559g0 f(Interpolator interpolator) {
        View view = (View) this.f8143a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public C0559g0 g(InterfaceC0561h0 interfaceC0561h0) {
        View view = (View) this.f8143a.get();
        if (view != null) {
            h(view, interfaceC0561h0);
        }
        return this;
    }

    public C0559g0 i(long j6) {
        View view = (View) this.f8143a.get();
        if (view != null) {
            view.animate().setStartDelay(j6);
        }
        return this;
    }

    public C0559g0 j(final InterfaceC0565j0 interfaceC0565j0) {
        final View view = (View) this.f8143a.get();
        if (view != null) {
            view.animate().setUpdateListener(interfaceC0565j0 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.f0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    interfaceC0565j0.a(view);
                }
            } : null);
        }
        return this;
    }

    public void k() {
        View view = (View) this.f8143a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public C0559g0 l(float f6) {
        View view = (View) this.f8143a.get();
        if (view != null) {
            view.animate().translationY(f6);
        }
        return this;
    }
}
