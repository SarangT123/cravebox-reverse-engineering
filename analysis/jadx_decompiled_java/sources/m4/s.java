package m4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class s implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16481a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16482b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f16483c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f16484d;

    /* renamed from: e, reason: collision with root package name */
    private final Z.a f16485e;

    public s(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5) {
        this.f16481a = aVar;
        this.f16482b = aVar2;
        this.f16483c = aVar3;
        this.f16484d = aVar4;
        this.f16485e = aVar5;
    }

    public static s a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5) {
        return new s(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static r c(C1694F c1694f, u4.l lVar, u4.l lVar2, w wVar, u4.r rVar) {
        return new r(c1694f, lVar, lVar2, wVar, rVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((C1694F) this.f16481a.get(), (u4.l) this.f16482b.get(), (u4.l) this.f16483c.get(), (w) this.f16484d.get(), (u4.r) this.f16485e.get());
    }
}
