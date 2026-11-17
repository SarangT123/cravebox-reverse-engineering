package d4;

import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class t implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15180a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15181b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15182c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f15183d;

    public t(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        this.f15180a = aVar;
        this.f15181b = aVar2;
        this.f15182c = aVar3;
        this.f15183d = aVar4;
    }

    public static t a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        return new t(aVar, aVar2, aVar3, aVar4);
    }

    public static m4.w c(int i6, Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return (m4.w) Y.e.d(InterfaceC1399a.c.s(i6, aVar, aVar2, aVar3));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m4.w get() {
        return c(((Integer) this.f15180a.get()).intValue(), this.f15181b, this.f15182c, this.f15183d);
    }
}
