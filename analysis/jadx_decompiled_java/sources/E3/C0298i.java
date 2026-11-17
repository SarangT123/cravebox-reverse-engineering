package E3;

import javax.inject.Provider;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0298i implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f830a;

    public C0298i(Provider provider) {
        this.f830a = provider;
    }

    public static C0298i a(Provider provider) {
        return new C0298i(provider);
    }

    public static C0296g c(InterfaceC1868b interfaceC1868b) {
        return new C0296g(interfaceC1868b);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0296g get() {
        return c((InterfaceC1868b) this.f830a.get());
    }
}
