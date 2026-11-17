package h4;

import d4.InterfaceC1395N;
import j4.InterfaceC1611l;
import l4.InterfaceC1671d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1533K implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15561a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15562b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15563c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f15564d;

    public C1533K(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        this.f15561a = aVar;
        this.f15562b = aVar2;
        this.f15563c = aVar3;
        this.f15564d = aVar4;
    }

    public static C1533K a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        return new C1533K(aVar, aVar2, aVar3, aVar4);
    }

    public static C1532J c(InterfaceC1671d interfaceC1671d, Object obj, InterfaceC1395N interfaceC1395N, InterfaceC1611l interfaceC1611l) {
        return new C1532J(interfaceC1671d, (C1534L) obj, interfaceC1395N, interfaceC1611l);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1532J get() {
        return c((InterfaceC1671d) this.f15561a.get(), this.f15562b.get(), (InterfaceC1395N) this.f15563c.get(), (InterfaceC1611l) this.f15564d.get());
    }
}
