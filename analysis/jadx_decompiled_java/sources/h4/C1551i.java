package h4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1551i implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15639a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15640b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15641c;

    public C1551i(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        this.f15639a = aVar;
        this.f15640b = aVar2;
        this.f15641c = aVar3;
    }

    public static C1551i a(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return new C1551i(aVar, aVar2, aVar3);
    }

    public static AbstractC1526D c(boolean z6, Z.a aVar, Z.a aVar2) {
        return (AbstractC1526D) Y.e.d(AbstractC1546d.e(z6, aVar, aVar2));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC1526D get() {
        return c(((Boolean) this.f15639a.get()).booleanValue(), this.f15640b, this.f15641c);
    }
}
