package O1;

import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class N implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f3503a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f3504b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f3505c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f3506d;

    /* renamed from: e, reason: collision with root package name */
    private final Provider f3507e;

    public N(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f3503a = provider;
        this.f3504b = provider2;
        this.f3505c = provider3;
        this.f3506d = provider4;
        this.f3507e = provider5;
    }

    public static N a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new N(provider, provider2, provider3, provider4, provider5);
    }

    public static M c(Q1.a aVar, Q1.a aVar2, Object obj, Object obj2, Provider provider) {
        return new M(aVar, aVar2, (AbstractC0355e) obj, (W) obj2, provider);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public M get() {
        return c((Q1.a) this.f3503a.get(), (Q1.a) this.f3504b.get(), this.f3505c.get(), this.f3506d.get(), this.f3507e);
    }
}
