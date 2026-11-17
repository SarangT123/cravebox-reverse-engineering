package o5;

import S4.k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1750B {
    public static final Object a(Object obj, X4.e eVar) {
        if (!(obj instanceof C1749A)) {
            return S4.k.a(obj);
        }
        k.a aVar = S4.k.f4417m;
        return S4.k.a(S4.l.a(((C1749A) obj).f16746a));
    }

    public static final Object b(Object obj) {
        Throwable thB = S4.k.b(obj);
        return thB == null ? obj : new C1749A(thB, false, 2, null);
    }

    public static final Object c(Object obj, InterfaceC1773l interfaceC1773l) {
        Throwable thB = S4.k.b(obj);
        return thB == null ? obj : new C1749A(thB, false, 2, null);
    }
}
