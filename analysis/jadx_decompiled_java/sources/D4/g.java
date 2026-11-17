package D4;

import u4.AbstractC1988g;
import x4.InterfaceC2053e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends AbstractC1988g {

    /* renamed from: n, reason: collision with root package name */
    final Z5.a f447n;

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2053e f448o;

    /* renamed from: p, reason: collision with root package name */
    final boolean f449p;

    /* renamed from: q, reason: collision with root package name */
    final int f450q;

    /* renamed from: r, reason: collision with root package name */
    final int f451r;

    public g(Z5.a aVar, InterfaceC2053e interfaceC2053e, boolean z6, int i6, int i7) {
        this.f447n = aVar;
        this.f448o = interfaceC2053e;
        this.f449p = z6;
        this.f450q = i6;
        this.f451r = i7;
    }

    @Override // u4.AbstractC1988g
    protected void u(Z5.b bVar) {
        if (q.a(this.f447n, bVar, this.f448o)) {
            return;
        }
        this.f447n.a(f.v(bVar, this.f448o, this.f449p, this.f450q, this.f451r));
    }
}
