package y2;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C2106F implements InterfaceC2121g, InterfaceC2120f, InterfaceC2118d, InterfaceC2107G {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f18112a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2123i f18113b;

    /* renamed from: c, reason: collision with root package name */
    private final C2112L f18114c;

    public C2106F(Executor executor, InterfaceC2123i interfaceC2123i, C2112L c2112l) {
        this.f18112a = executor;
        this.f18113b = interfaceC2123i;
        this.f18114c = c2112l;
    }

    @Override // y2.InterfaceC2121g
    public final void a(Object obj) {
        this.f18114c.q(obj);
    }

    @Override // y2.InterfaceC2118d
    public final void b() {
        this.f18114c.u();
    }

    @Override // y2.InterfaceC2107G
    public final void c(AbstractC2124j abstractC2124j) {
        this.f18112a.execute(new RunnableC2105E(this, abstractC2124j));
    }

    final /* synthetic */ InterfaceC2123i d() {
        return this.f18113b;
    }

    @Override // y2.InterfaceC2120f
    public final void onFailure(Exception exc) {
        this.f18114c.s(exc);
    }
}
