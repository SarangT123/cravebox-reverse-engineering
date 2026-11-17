package H3;

import E3.C0291b;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f1881a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f1882b;

    public f(Provider provider, Provider provider2) {
        this.f1881a = provider;
        this.f1882b = provider2;
    }

    public static f a(Provider provider, Provider provider2) {
        return new f(provider, provider2);
    }

    public static e c(C0291b c0291b, X4.i iVar) {
        return new e(c0291b, iVar);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((C0291b) this.f1881a.get(), (X4.i) this.f1882b.get());
    }
}
