package H1;

import android.content.Context;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f1841a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f1842b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f1843c;

    public j(Provider provider, Provider provider2, Provider provider3) {
        this.f1841a = provider;
        this.f1842b = provider2;
        this.f1843c = provider3;
    }

    public static j a(Provider provider, Provider provider2, Provider provider3) {
        return new j(provider, provider2, provider3);
    }

    public static i c(Context context, Q1.a aVar, Q1.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.f1841a.get(), (Q1.a) this.f1842b.get(), (Q1.a) this.f1843c.get());
    }
}
