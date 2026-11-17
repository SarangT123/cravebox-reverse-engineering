package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.E;
import androidx.lifecycle.InterfaceC0630f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class J implements InterfaceC0630f, P.d, androidx.lifecycle.H {

    /* renamed from: m, reason: collision with root package name */
    private final Fragment f8872m;

    /* renamed from: n, reason: collision with root package name */
    private final androidx.lifecycle.G f8873n;

    /* renamed from: o, reason: collision with root package name */
    private androidx.lifecycle.m f8874o = null;

    /* renamed from: p, reason: collision with root package name */
    private P.c f8875p = null;

    J(Fragment fragment, androidx.lifecycle.G g6) {
        this.f8872m = fragment;
        this.f8873n = g6;
    }

    void a(AbstractC0631g.a aVar) {
        this.f8874o.h(aVar);
    }

    void b() {
        if (this.f8874o == null) {
            this.f8874o = new androidx.lifecycle.m(this);
            P.c cVarA = P.c.a(this);
            this.f8875p = cVarA;
            cVarA.c();
        }
    }

    boolean c() {
        return this.f8874o != null;
    }

    void d(Bundle bundle) {
        this.f8875p.d(bundle);
    }

    void e(Bundle bundle) {
        this.f8875p.e(bundle);
    }

    void f(AbstractC0631g.b bVar) {
        this.f8874o.m(bVar);
    }

    @Override // androidx.lifecycle.InterfaceC0630f
    public K.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f8872m.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        K.d dVar = new K.d();
        if (application != null) {
            dVar.c(E.a.f9109h, application);
        }
        dVar.c(androidx.lifecycle.y.f9205a, this.f8872m);
        dVar.c(androidx.lifecycle.y.f9206b, this);
        if (this.f8872m.getArguments() != null) {
            dVar.c(androidx.lifecycle.y.f9207c, this.f8872m.getArguments());
        }
        return dVar;
    }

    @Override // androidx.lifecycle.l
    public AbstractC0631g getLifecycle() {
        b();
        return this.f8874o;
    }

    @Override // P.d
    public androidx.savedstate.a getSavedStateRegistry() {
        b();
        return this.f8875p.b();
    }

    @Override // androidx.lifecycle.H
    public androidx.lifecycle.G getViewModelStore() {
        b();
        return this.f8873n;
    }
}
