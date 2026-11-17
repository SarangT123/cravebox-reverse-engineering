package k4;

import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class J implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16089a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16090b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f16091c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f16092d;

    public J(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        this.f16089a = aVar;
        this.f16090b = aVar2;
        this.f16091c = aVar3;
        this.f16092d = aVar4;
    }

    public static J a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        return new J(aVar, aVar2, aVar3, aVar4);
    }

    public static I c(C1694F c1694f, C1637g c1637g, C1627A c1627a, C1632b c1632b) {
        return new I(c1694f, c1637g, c1627a, c1632b);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public I get() {
        return c((C1694F) this.f16089a.get(), (C1637g) this.f16090b.get(), (C1627A) this.f16091c.get(), (C1632b) this.f16092d.get());
    }
}
