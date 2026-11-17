package o5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1788t extends x0 implements InterfaceC1786s {

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1789u f16819q;

    public C1788t(InterfaceC1789u interfaceC1789u) {
        this.f16819q = interfaceC1789u;
    }

    @Override // o5.InterfaceC1786s
    public boolean e(Throwable th) {
        return u().I(th);
    }

    @Override // o5.InterfaceC1786s
    public t0 getParent() {
        return u();
    }

    @Override // o5.x0
    public boolean v() {
        return true;
    }

    @Override // o5.x0
    public void w(Throwable th) {
        this.f16819q.h0(u());
    }
}
