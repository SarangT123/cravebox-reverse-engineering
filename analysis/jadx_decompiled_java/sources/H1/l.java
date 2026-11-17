package H1;

import android.content.Context;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f1849a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f1850b;

    public l(Provider provider, Provider provider2) {
        this.f1849a = provider;
        this.f1850b = provider2;
    }

    public static l a(Provider provider, Provider provider2) {
        return new l(provider, provider2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((Context) this.f1849a.get(), this.f1850b.get());
    }
}
