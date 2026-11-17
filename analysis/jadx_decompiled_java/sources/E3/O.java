package E3;

import javax.inject.Provider;
import s3.InterfaceC1894e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class O implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f693a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f694b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f695c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f696d;

    /* renamed from: e, reason: collision with root package name */
    private final Provider f697e;

    public O(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f693a = provider;
        this.f694b = provider2;
        this.f695c = provider3;
        this.f696d = provider4;
        this.f697e = provider5;
    }

    public static O a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new O(provider, provider2, provider3, provider4, provider5);
    }

    public static N c(com.google.firebase.f fVar, InterfaceC1894e interfaceC1894e, H3.j jVar, InterfaceC0297h interfaceC0297h, X4.i iVar) {
        return new N(fVar, interfaceC1894e, jVar, interfaceC0297h, iVar);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public N get() {
        return c((com.google.firebase.f) this.f693a.get(), (InterfaceC1894e) this.f694b.get(), (H3.j) this.f695c.get(), (InterfaceC0297h) this.f696d.get(), (X4.i) this.f697e.get());
    }
}
