package H3;

import E3.Z;
import javax.inject.Provider;
import y.InterfaceC2072h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f1919a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f1920b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f1921c;

    public n(Provider provider, Provider provider2, Provider provider3) {
        this.f1919a = provider;
        this.f1920b = provider2;
        this.f1921c = provider3;
    }

    public static n a(Provider provider, Provider provider2, Provider provider3) {
        return new n(provider, provider2, provider3);
    }

    public static m c(X4.i iVar, Z z6, InterfaceC2072h interfaceC2072h) {
        return new m(iVar, z6, interfaceC2072h);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((X4.i) this.f1919a.get(), (Z) this.f1920b.get(), (InterfaceC2072h) this.f1921c.get());
    }
}
