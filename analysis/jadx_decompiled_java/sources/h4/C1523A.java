package h4;

import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1523A implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15543a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15544b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15545c;

    public C1523A(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        this.f15543a = aVar;
        this.f15544b = aVar2;
        this.f15545c = aVar3;
    }

    public static C1523A a(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return new C1523A(aVar, aVar2, aVar3);
    }

    public static C1567y c(String str, C1694F c1694f, u4.l lVar) {
        return new C1567y(str, c1694f, lVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1567y get() {
        return c((String) this.f15543a.get(), (C1694F) this.f15544b.get(), (u4.l) this.f15545c.get());
    }
}
