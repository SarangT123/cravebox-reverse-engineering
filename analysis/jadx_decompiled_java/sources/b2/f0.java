package b2;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class f0 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AbstractC0671g f9479m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f9480n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ g0 f9481o;

    f0(g0 g0Var, AbstractC0671g abstractC0671g, String str) {
        this.f9479m = abstractC0671g;
        this.f9480n = str;
        Objects.requireNonNull(g0Var);
        this.f9481o = g0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        g0 g0Var = this.f9481o;
        if (g0Var.k() > 0) {
            AbstractC0671g abstractC0671g = this.f9479m;
            if (g0Var.l() != null) {
                bundle = g0Var.l().getBundle(this.f9480n);
            } else {
                bundle = null;
            }
            abstractC0671g.f(bundle);
        }
        if (g0Var.k() >= 2) {
            this.f9479m.j();
        }
        if (g0Var.k() >= 3) {
            this.f9479m.h();
        }
        if (g0Var.k() >= 4) {
            this.f9479m.k();
        }
        if (g0Var.k() >= 5) {
            this.f9479m.g();
        }
    }
}
