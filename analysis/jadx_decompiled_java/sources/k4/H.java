package k4;

import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class H implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16081a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16082b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f16083c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f16084d;

    public H(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        this.f16081a = aVar;
        this.f16082b = aVar2;
        this.f16083c = aVar3;
        this.f16084d = aVar4;
    }

    public static H a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        return new H(aVar, aVar2, aVar3, aVar4);
    }

    public static G c(C1694F c1694f, C1637g c1637g, C1627A c1627a, C1632b c1632b) {
        return new G(c1694f, c1637g, c1627a, c1632b);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public G get() {
        return c((C1694F) this.f16081a.get(), (C1637g) this.f16082b.get(), (C1627A) this.f16083c.get(), (C1632b) this.f16084d.get());
    }
}
