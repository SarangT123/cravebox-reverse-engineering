package b2;

import Z1.C0460b;
import Z1.C0468j;
import android.app.Activity;
import c2.AbstractC0733p;
import m.C1680b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0684t extends d0 {

    /* renamed from: r, reason: collision with root package name */
    private final C1680b f9501r;

    /* renamed from: s, reason: collision with root package name */
    private final C0669e f9502s;

    C0684t(InterfaceC0672h interfaceC0672h, C0669e c0669e, C0468j c0468j) {
        super(interfaceC0672h, c0468j);
        this.f9501r = new C1680b();
        this.f9502s = c0669e;
        this.f9482m.a("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, C0669e c0669e, C0666b c0666b) {
        InterfaceC0672h interfaceC0672hC = AbstractC0671g.c(activity);
        C0684t c0684t = (C0684t) interfaceC0672hC.b("ConnectionlessLifecycleHelper", C0684t.class);
        if (c0684t == null) {
            c0684t = new C0684t(interfaceC0672hC, c0669e, C0468j.n());
        }
        AbstractC0733p.m(c0666b, "ApiKey cannot be null");
        c0684t.f9501r.add(c0666b);
        c0669e.b(c0684t);
    }

    private final void v() {
        if (this.f9501r.isEmpty()) {
            return;
        }
        this.f9502s.b(this);
    }

    @Override // b2.AbstractC0671g
    public final void h() {
        super.h();
        v();
    }

    @Override // b2.d0, b2.AbstractC0671g
    public final void j() {
        super.j();
        v();
    }

    @Override // b2.d0, b2.AbstractC0671g
    public final void k() {
        super.k();
        this.f9502s.c(this);
    }

    @Override // b2.d0
    protected final void m(C0460b c0460b, int i6) {
        this.f9502s.D(c0460b, i6);
    }

    @Override // b2.d0
    protected final void n() {
        this.f9502s.E();
    }

    final C1680b t() {
        return this.f9501r;
    }
}
