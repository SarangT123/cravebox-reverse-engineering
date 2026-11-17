package k4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class w implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16127a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16128b;

    public w(Z.a aVar, Z.a aVar2) {
        this.f16127a = aVar;
        this.f16128b = aVar2;
    }

    public static w a(Z.a aVar, Z.a aVar2) {
        return new w(aVar, aVar2);
    }

    public static v c(t tVar, u4.r rVar) {
        return new v(tVar, rVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((t) this.f16127a.get(), (u4.r) this.f16128b.get());
    }
}
