package i4;

import m4.C1706i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15793a;

    public d(Z.a aVar) {
        this.f15793a = aVar;
    }

    public static d a(Z.a aVar) {
        return new d(aVar);
    }

    public static C1588c c(C1706i c1706i) {
        return new C1588c(c1706i);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1588c get() {
        return c((C1706i) this.f15793a.get());
    }
}
