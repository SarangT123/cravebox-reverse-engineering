package E3;

import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0309u implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f846a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f847b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f848c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f849d;

    public C0309u(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f846a = provider;
        this.f847b = provider2;
        this.f848c = provider3;
        this.f849d = provider4;
    }

    public static C0309u a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new C0309u(provider, provider2, provider3, provider4);
    }

    public static C0301l c(com.google.firebase.f fVar, H3.j jVar, X4.i iVar, T t6) {
        return new C0301l(fVar, jVar, iVar, t6);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0301l get() {
        return c((com.google.firebase.f) this.f846a.get(), (H3.j) this.f847b.get(), (X4.i) this.f848c.get(), (T) this.f849d.get());
    }
}
