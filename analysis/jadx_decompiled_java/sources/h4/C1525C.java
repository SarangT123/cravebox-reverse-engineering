package h4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1525C implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15550a;

    public C1525C(Z.a aVar) {
        this.f15550a = aVar;
    }

    public static C1525C a(Z.a aVar) {
        return new C1525C(aVar);
    }

    public static C1524B c(AbstractC1526D abstractC1526D) {
        return new C1524B(abstractC1526D);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1524B get() {
        return c((AbstractC1526D) this.f15550a.get());
    }
}
