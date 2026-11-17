package h4;

import j4.C1607h;
import l4.InterfaceC1668a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1566x implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15717a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15718b;

    public C1566x(Z.a aVar, Z.a aVar2) {
        this.f15717a = aVar;
        this.f15718b = aVar2;
    }

    public static C1566x a(Z.a aVar, Z.a aVar2) {
        return new C1566x(aVar, aVar2);
    }

    public static C1565w c(InterfaceC1668a interfaceC1668a, C1607h c1607h) {
        return new C1565w(interfaceC1668a, c1607h);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1565w get() {
        return c((InterfaceC1668a) this.f15717a.get(), (C1607h) this.f15718b.get());
    }
}
