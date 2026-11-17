package E3;

import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class U implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f711a;

    public U(Provider provider) {
        this.f711a = provider;
    }

    public static U a(Provider provider) {
        return new U(provider);
    }

    public static T c(V v6) {
        return new T(v6);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public T get() {
        return c((V) this.f711a.get());
    }
}
