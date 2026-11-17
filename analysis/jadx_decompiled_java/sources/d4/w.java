package d4;

import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class w implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15189a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15190b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15191c;

    public w(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        this.f15189a = aVar;
        this.f15190b = aVar2;
        this.f15191c = aVar3;
    }

    public static w a(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return new w(aVar, aVar2, aVar3);
    }

    public static k4.s c(int i6, Z.a aVar, Z.a aVar2) {
        return (k4.s) Y.e.d(InterfaceC1399a.c.v(i6, aVar, aVar2));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k4.s get() {
        return c(((Integer) this.f15189a.get()).intValue(), this.f15190b, this.f15191c);
    }
}
