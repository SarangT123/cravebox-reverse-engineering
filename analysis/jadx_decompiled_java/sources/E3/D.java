package E3;

import android.content.Context;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class D implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f649a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f650b;

    public D(Provider provider, Provider provider2) {
        this.f649a = provider;
        this.f650b = provider2;
    }

    public static D a(Provider provider, Provider provider2) {
        return new D(provider, provider2);
    }

    public static C c(Context context, b0 b0Var) {
        return new C(context, b0Var);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C get() {
        return c((Context) this.f649a.get(), (b0) this.f650b.get());
    }
}
