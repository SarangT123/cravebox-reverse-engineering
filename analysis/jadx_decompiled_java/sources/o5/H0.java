package o5;

import S4.k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class H0 extends x0 {

    /* renamed from: q, reason: collision with root package name */
    private final C1777n f16753q;

    public H0(C1777n c1777n) {
        this.f16753q = c1777n;
    }

    @Override // o5.x0
    public boolean v() {
        return false;
    }

    @Override // o5.x0
    public void w(Throwable th) {
        Object objB0 = u().b0();
        if (objB0 instanceof C1749A) {
            C1777n c1777n = this.f16753q;
            k.a aVar = S4.k.f4417m;
            c1777n.resumeWith(S4.k.a(S4.l.a(((C1749A) objB0).f16746a)));
        } else {
            C1777n c1777n2 = this.f16753q;
            k.a aVar2 = S4.k.f4417m;
            c1777n2.resumeWith(S4.k.a(z0.h(objB0)));
        }
    }
}
