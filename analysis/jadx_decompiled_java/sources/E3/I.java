package E3;

import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class I implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f662a;

    public I(Provider provider) {
        this.f662a = provider;
    }

    public static I a(Provider provider) {
        return new I(provider);
    }

    public static H c(P p6) {
        return new H(p6);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public H get() {
        return c((P) this.f662a.get());
    }
}
