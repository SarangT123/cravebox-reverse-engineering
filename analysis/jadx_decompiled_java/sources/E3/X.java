package E3;

import javax.inject.Provider;
import y.InterfaceC2072h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class X implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f754a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f755b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f756c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f757d;

    /* renamed from: e, reason: collision with root package name */
    private final Provider f758e;

    /* renamed from: f, reason: collision with root package name */
    private final Provider f759f;

    /* renamed from: g, reason: collision with root package name */
    private final Provider f760g;

    public X(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.f754a = provider;
        this.f755b = provider2;
        this.f756c = provider3;
        this.f757d = provider4;
        this.f758e = provider5;
        this.f759f = provider6;
        this.f760g = provider7;
    }

    public static X a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new X(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static W c(H3.j jVar, P p6, M m6, Z z6, InterfaceC2072h interfaceC2072h, InterfaceC0313y interfaceC0313y, X4.i iVar) {
        return new W(jVar, p6, m6, z6, interfaceC2072h, interfaceC0313y, iVar);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public W get() {
        return c((H3.j) this.f754a.get(), (P) this.f755b.get(), (M) this.f756c.get(), (Z) this.f757d.get(), (InterfaceC2072h) this.f758e.get(), (InterfaceC0313y) this.f759f.get(), (X4.i) this.f760g.get());
    }
}
