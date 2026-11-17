package N1;

import O1.InterfaceC0354d;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class w implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f3427a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f3428b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f3429c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f3430d;

    public w(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f3427a = provider;
        this.f3428b = provider2;
        this.f3429c = provider3;
        this.f3430d = provider4;
    }

    public static w a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new w(provider, provider2, provider3, provider4);
    }

    public static v c(Executor executor, InterfaceC0354d interfaceC0354d, x xVar, P1.a aVar) {
        return new v(executor, interfaceC0354d, xVar, aVar);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Executor) this.f3427a.get(), (InterfaceC0354d) this.f3428b.get(), (x) this.f3429c.get(), (P1.a) this.f3430d.get());
    }
}
