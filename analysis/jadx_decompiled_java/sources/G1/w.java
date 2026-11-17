package G1;

import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class w implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f1374a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f1375b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f1376c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f1377d;

    /* renamed from: e, reason: collision with root package name */
    private final Provider f1378e;

    public w(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f1374a = provider;
        this.f1375b = provider2;
        this.f1376c = provider3;
        this.f1377d = provider4;
        this.f1378e = provider5;
    }

    public static w a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new w(provider, provider2, provider3, provider4, provider5);
    }

    public static u c(Q1.a aVar, Q1.a aVar2, M1.e eVar, N1.r rVar, N1.v vVar) {
        return new u(aVar, aVar2, eVar, rVar, vVar);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((Q1.a) this.f1374a.get(), (Q1.a) this.f1375b.get(), (M1.e) this.f1376c.get(), (N1.r) this.f1377d.get(), (N1.v) this.f1378e.get());
    }
}
