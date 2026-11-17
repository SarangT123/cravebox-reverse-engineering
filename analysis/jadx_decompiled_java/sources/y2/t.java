package y2;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class t implements InterfaceC2107G {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f18146a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2117c f18147b;

    /* renamed from: c, reason: collision with root package name */
    private final C2112L f18148c;

    public t(Executor executor, InterfaceC2117c interfaceC2117c, C2112L c2112l) {
        this.f18146a = executor;
        this.f18147b = interfaceC2117c;
        this.f18148c = c2112l;
    }

    final /* synthetic */ InterfaceC2117c a() {
        return this.f18147b;
    }

    final /* synthetic */ C2112L b() {
        return this.f18148c;
    }

    @Override // y2.InterfaceC2107G
    public final void c(AbstractC2124j abstractC2124j) {
        this.f18146a.execute(new s(this, abstractC2124j));
    }
}
