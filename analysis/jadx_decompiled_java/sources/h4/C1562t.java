package h4;

import h4.InterfaceC1545c;
import l4.InterfaceC1668a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1562t implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15708a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15709b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15710c;

    public C1562t(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        this.f15708a = aVar;
        this.f15709b = aVar2;
        this.f15710c = aVar3;
    }

    public static C1562t a(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return new C1562t(aVar, aVar2, aVar3);
    }

    public static C1561s c(InterfaceC1668a interfaceC1668a, InterfaceC1545c.a aVar, u4.r rVar) {
        return new C1561s(interfaceC1668a, aVar, rVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1561s get() {
        return c((InterfaceC1668a) this.f15708a.get(), (InterfaceC1545c.a) this.f15709b.get(), (u4.r) this.f15710c.get());
    }
}
