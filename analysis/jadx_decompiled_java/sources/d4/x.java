package d4;

import d4.InterfaceC1399a;
import k4.InterfaceC1630D;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class x implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15192a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15193b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15194c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f15195d;

    public x(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        this.f15192a = aVar;
        this.f15193b = aVar2;
        this.f15194c = aVar3;
        this.f15195d = aVar4;
    }

    public static x a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        return new x(aVar, aVar2, aVar3, aVar4);
    }

    public static InterfaceC1630D c(int i6, Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return (InterfaceC1630D) Y.e.d(InterfaceC1399a.c.w(i6, aVar, aVar2, aVar3));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1630D get() {
        return c(((Integer) this.f15192a.get()).intValue(), this.f15193b, this.f15194c, this.f15195d);
    }
}
