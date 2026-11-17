package h4;

import j4.InterfaceC1611l;
import l4.InterfaceC1671d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1564v implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15713a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15714b;

    public C1564v(Z.a aVar, Z.a aVar2) {
        this.f15713a = aVar;
        this.f15714b = aVar2;
    }

    public static C1564v a(Z.a aVar, Z.a aVar2) {
        return new C1564v(aVar, aVar2);
    }

    public static C1563u c(InterfaceC1671d interfaceC1671d, InterfaceC1611l interfaceC1611l) {
        return new C1563u(interfaceC1671d, interfaceC1611l);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1563u get() {
        return c((InterfaceC1671d) this.f15713a.get(), (InterfaceC1611l) this.f15714b.get());
    }
}
