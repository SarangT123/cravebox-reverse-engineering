package M1;

import N1.x;
import O1.InterfaceC0354d;
import android.content.Context;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f3218a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f3219b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f3220c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f3221d;

    public i(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f3218a = provider;
        this.f3219b = provider2;
        this.f3220c = provider3;
        this.f3221d = provider4;
    }

    public static i a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new i(provider, provider2, provider3, provider4);
    }

    public static x c(Context context, InterfaceC0354d interfaceC0354d, N1.f fVar, Q1.a aVar) {
        return (x) I1.d.d(h.a(context, interfaceC0354d, fVar, aVar));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.f3218a.get(), (InterfaceC0354d) this.f3219b.get(), (N1.f) this.f3220c.get(), (Q1.a) this.f3221d.get());
    }
}
