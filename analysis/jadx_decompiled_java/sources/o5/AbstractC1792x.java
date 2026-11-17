package o5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1792x {
    public static final InterfaceC1790v a(t0 t0Var) {
        return new C1791w(t0Var);
    }

    public static /* synthetic */ InterfaceC1790v b(t0 t0Var, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            t0Var = null;
        }
        return a(t0Var);
    }

    public static final boolean c(InterfaceC1790v interfaceC1790v, Object obj) {
        Throwable thB = S4.k.b(obj);
        return thB == null ? interfaceC1790v.Y(obj) : interfaceC1790v.W(thB);
    }
}
