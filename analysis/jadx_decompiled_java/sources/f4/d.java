package f4;

import h4.InterfaceC1554l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15380a;

    public d(Z.a aVar) {
        this.f15380a = aVar;
    }

    public static d a(Z.a aVar) {
        return new d(aVar);
    }

    public static InterfaceC1554l c(J3.b bVar) {
        return (InterfaceC1554l) Y.e.d(AbstractC1471b.b(bVar));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1554l get() {
        return c((J3.b) this.f15380a.get());
    }
}
