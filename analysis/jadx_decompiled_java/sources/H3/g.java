package H3;

import E3.C0291b;
import E3.Z;
import javax.inject.Provider;
import s3.InterfaceC1894e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f1883a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f1884b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f1885c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f1886d;

    /* renamed from: e, reason: collision with root package name */
    private final Provider f1887e;

    public g(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f1883a = provider;
        this.f1884b = provider2;
        this.f1885c = provider3;
        this.f1886d = provider4;
        this.f1887e = provider5;
    }

    public static g a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new g(provider, provider2, provider3, provider4, provider5);
    }

    public static d c(Z z6, InterfaceC1894e interfaceC1894e, C0291b c0291b, a aVar, l lVar) {
        return new d(z6, interfaceC1894e, c0291b, aVar, lVar);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((Z) this.f1883a.get(), (InterfaceC1894e) this.f1884b.get(), (C0291b) this.f1885c.get(), (a) this.f1886d.get(), (l) this.f1887e.get());
    }
}
