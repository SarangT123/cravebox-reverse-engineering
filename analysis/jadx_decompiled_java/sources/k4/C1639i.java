package k4;

import x4.InterfaceC2053e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1639i implements InterfaceC2053e {

    /* renamed from: m, reason: collision with root package name */
    private final f4.n f16109m;

    public C1639i(f4.n nVar) {
        this.f16109m = nVar;
    }

    @Override // x4.InterfaceC2053e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public n4.f apply(q qVar) {
        return new n4.f(this.f16109m.a(qVar.d().getAddress()), qVar.e(), qVar.g(), qVar.f(), qVar.c(), qVar.h());
    }
}
