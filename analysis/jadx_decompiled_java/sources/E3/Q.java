package E3;

import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Q implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f700a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f701b;

    public Q(Provider provider, Provider provider2) {
        this.f700a = provider;
        this.f701b = provider2;
    }

    public static Q a(Provider provider, Provider provider2) {
        return new Q(provider, provider2);
    }

    public static P c(Z z6, b0 b0Var) {
        return new P(z6, b0Var);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public P get() {
        return c((Z) this.f700a.get(), (b0) this.f701b.get());
    }
}
