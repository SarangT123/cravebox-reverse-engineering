package H3;

import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f1903a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f1904b;

    public k(Provider provider, Provider provider2) {
        this.f1903a = provider;
        this.f1904b = provider2;
    }

    public static k a(Provider provider, Provider provider2) {
        return new k(provider, provider2);
    }

    public static j c(o oVar, o oVar2) {
        return new j(oVar, oVar2);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((o) this.f1903a.get(), (o) this.f1904b.get());
    }
}
