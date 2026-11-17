package M1;

import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f3217a;

    public g(Provider provider) {
        this.f3217a = provider;
    }

    public static N1.f a(Q1.a aVar) {
        return (N1.f) I1.d.d(f.a(aVar));
    }

    public static g b(Provider provider) {
        return new g(provider);
    }

    @Override // javax.inject.Provider
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public N1.f get() {
        return a((Q1.a) this.f3217a.get());
    }
}
