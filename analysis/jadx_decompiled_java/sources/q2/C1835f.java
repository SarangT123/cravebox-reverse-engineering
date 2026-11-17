package q2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1835f extends AbstractC1850u {

    /* renamed from: o, reason: collision with root package name */
    private final AbstractC1838i f16994o;

    C1835f(AbstractC1838i abstractC1838i, int i6) {
        super(abstractC1838i.size(), i6);
        this.f16994o = abstractC1838i;
    }

    @Override // q2.AbstractC1850u
    protected final Object c(int i6) {
        return this.f16994o.get(i6);
    }
}
