package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.react.views.view.ReactViewGroup;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: m, reason: collision with root package name */
    private g5.o f14340m;

    /* renamed from: n, reason: collision with root package name */
    private a f14341n;

    /* renamed from: o, reason: collision with root package name */
    private c f14342o;

    public f(Context context) {
        super(context);
    }

    private final void b() {
        a aVarE;
        g5.o oVar = this.f14340m;
        if (oVar == null || (aVarE = h.e(this)) == null) {
            return;
        }
        View rootView = getRootView();
        kotlin.jvm.internal.m.d(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        c cVarA = h.a((ViewGroup) rootView, this);
        if (cVarA == null) {
            return;
        }
        if (kotlin.jvm.internal.m.b(this.f14341n, aVarE) && kotlin.jvm.internal.m.b(this.f14342o, cVarA)) {
            return;
        }
        oVar.c(this, aVarE, cVarA);
        this.f14341n = aVarE;
        this.f14342o = cVarA;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        return true;
    }

    public final void setOnInsetsChangeHandler(g5.o oVar) {
        this.f14340m = oVar;
        b();
    }
}
