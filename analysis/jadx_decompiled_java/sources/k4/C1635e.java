package k4;

import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1635e implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16099a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16100b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f16101c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f16102d;

    public C1635e(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        this.f16099a = aVar;
        this.f16100b = aVar2;
        this.f16101c = aVar3;
        this.f16102d = aVar4;
    }

    public static C1635e a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        return new C1635e(aVar, aVar2, aVar3, aVar4);
    }

    public static C1634d c(C1694F c1694f, C1632b c1632b, C1637g c1637g, C1639i c1639i) {
        return new C1634d(c1694f, c1632b, c1637g, c1639i);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1634d get() {
        return c((C1694F) this.f16099a.get(), (C1632b) this.f16100b.get(), (C1637g) this.f16101c.get(), (C1639i) this.f16102d.get());
    }
}
