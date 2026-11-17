package M1;

import N1.x;
import O1.InterfaceC0354d;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f3212a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f3213b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f3214c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f3215d;

    /* renamed from: e, reason: collision with root package name */
    private final Provider f3216e;

    public d(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f3212a = provider;
        this.f3213b = provider2;
        this.f3214c = provider3;
        this.f3215d = provider4;
        this.f3216e = provider5;
    }

    public static d a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new d(provider, provider2, provider3, provider4, provider5);
    }

    public static c c(Executor executor, H1.e eVar, x xVar, InterfaceC0354d interfaceC0354d, P1.a aVar) {
        return new c(executor, eVar, xVar, interfaceC0354d, aVar);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Executor) this.f3212a.get(), (H1.e) this.f3213b.get(), (x) this.f3214c.get(), (InterfaceC0354d) this.f3215d.get(), (P1.a) this.f3216e.get());
    }
}
