package d4;

import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class u implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15184a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15185b;

    public u(Z.a aVar, Z.a aVar2) {
        this.f15184a = aVar;
        this.f15185b = aVar2;
    }

    public static u a(Z.a aVar, Z.a aVar2) {
        return new u(aVar, aVar2);
    }

    public static String[][] c(int i6, int i7) {
        return (String[][]) Y.e.d(InterfaceC1399a.c.t(i6, i7));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String[][] get() {
        return c(((Integer) this.f15184a.get()).intValue(), ((Integer) this.f15185b.get()).intValue());
    }
}
