package y2;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class v implements InterfaceC2121g, InterfaceC2120f, InterfaceC2118d, InterfaceC2107G {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f18151a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2117c f18152b;

    /* renamed from: c, reason: collision with root package name */
    private final C2112L f18153c;

    public v(Executor executor, InterfaceC2117c interfaceC2117c, C2112L c2112l) {
        this.f18151a = executor;
        this.f18152b = interfaceC2117c;
        this.f18153c = c2112l;
    }

    @Override // y2.InterfaceC2121g
    public final void a(Object obj) {
        this.f18153c.q(obj);
    }

    @Override // y2.InterfaceC2118d
    public final void b() {
        this.f18153c.u();
    }

    @Override // y2.InterfaceC2107G
    public final void c(AbstractC2124j abstractC2124j) {
        this.f18151a.execute(new u(this, abstractC2124j));
    }

    final /* synthetic */ InterfaceC2117c d() {
        return this.f18152b;
    }

    final /* synthetic */ C2112L e() {
        return this.f18153c;
    }

    @Override // y2.InterfaceC2120f
    public final void onFailure(Exception exc) {
        this.f18153c.s(exc);
    }
}
