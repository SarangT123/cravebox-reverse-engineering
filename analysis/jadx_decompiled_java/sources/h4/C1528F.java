package h4;

import m4.C1706i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1528F implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15553a;

    public C1528F(Z.a aVar) {
        this.f15553a = aVar;
    }

    public static C1528F a(Z.a aVar) {
        return new C1528F(aVar);
    }

    public static C1527E c(C1706i c1706i) {
        return new C1527E(c1706i);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1527E get() {
        return c((C1706i) this.f15553a.get());
    }
}
