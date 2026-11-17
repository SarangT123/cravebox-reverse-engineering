package l4;

import u4.r;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1670c implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16303a;

    public C1670c(Z.a aVar) {
        this.f16303a = aVar;
    }

    public static C1670c a(Z.a aVar) {
        return new C1670c(aVar);
    }

    public static C1669b c(r rVar) {
        return new C1669b(rVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1669b get() {
        return c((r) this.f16303a.get());
    }
}
