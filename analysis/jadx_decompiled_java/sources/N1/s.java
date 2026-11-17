package N1;

import O1.InterfaceC0353c;
import O1.InterfaceC0354d;
import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class s implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f3412a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f3413b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f3414c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f3415d;

    /* renamed from: e, reason: collision with root package name */
    private final Provider f3416e;

    /* renamed from: f, reason: collision with root package name */
    private final Provider f3417f;

    /* renamed from: g, reason: collision with root package name */
    private final Provider f3418g;

    /* renamed from: h, reason: collision with root package name */
    private final Provider f3419h;

    /* renamed from: i, reason: collision with root package name */
    private final Provider f3420i;

    public s(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.f3412a = provider;
        this.f3413b = provider2;
        this.f3414c = provider3;
        this.f3415d = provider4;
        this.f3416e = provider5;
        this.f3417f = provider6;
        this.f3418g = provider7;
        this.f3419h = provider8;
        this.f3420i = provider9;
    }

    public static s a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new s(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static r c(Context context, H1.e eVar, InterfaceC0354d interfaceC0354d, x xVar, Executor executor, P1.a aVar, Q1.a aVar2, Q1.a aVar3, InterfaceC0353c interfaceC0353c) {
        return new r(context, eVar, interfaceC0354d, xVar, executor, aVar, aVar2, aVar3, interfaceC0353c);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.f3412a.get(), (H1.e) this.f3413b.get(), (InterfaceC0354d) this.f3414c.get(), (x) this.f3415d.get(), (Executor) this.f3416e.get(), (P1.a) this.f3417f.get(), (Q1.a) this.f3418g.get(), (Q1.a) this.f3419h.get(), (InterfaceC0353c) this.f3420i.get());
    }
}
