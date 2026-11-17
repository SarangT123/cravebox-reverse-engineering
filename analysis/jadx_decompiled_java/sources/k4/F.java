package k4;

import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class F implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16074a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16075b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f16076c;

    public F(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        this.f16074a = aVar;
        this.f16075b = aVar2;
        this.f16076c = aVar3;
    }

    public static F a(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return new F(aVar, aVar2, aVar3);
    }

    public static E c(C1694F c1694f, C1637g c1637g, C1627A c1627a) {
        return new E(c1694f, c1637g, c1627a);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public E get() {
        return c((C1694F) this.f16074a.get(), (C1637g) this.f16075b.get(), (C1627A) this.f16076c.get());
    }
}
