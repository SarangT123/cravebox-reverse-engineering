package d4;

import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class v implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15186a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15187b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15188c;

    public v(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        this.f15186a = aVar;
        this.f15187b = aVar2;
        this.f15188c = aVar3;
    }

    public static v a(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return new v(aVar, aVar2, aVar3);
    }

    public static String[][] c(int i6, int i7, boolean z6) {
        return (String[][]) Y.e.d(InterfaceC1399a.c.u(i6, i7, z6));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String[][] get() {
        return c(((Integer) this.f15186a.get()).intValue(), ((Integer) this.f15187b.get()).intValue(), ((Boolean) this.f15188c.get()).booleanValue());
    }
}
