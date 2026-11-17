package o5;

import t5.C1942g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1781p {
    public static final void a(InterfaceC1773l interfaceC1773l, InterfaceC1752a0 interfaceC1752a0) {
        c(interfaceC1773l, new C1754b0(interfaceC1752a0));
    }

    public static final C1777n b(X4.e eVar) {
        if (!(eVar instanceof C1942g)) {
            return new C1777n(eVar, 1);
        }
        C1777n c1777nK = ((C1942g) eVar).k();
        if (c1777nK != null) {
            if (!c1777nK.O()) {
                c1777nK = null;
            }
            if (c1777nK != null) {
                return c1777nK;
            }
        }
        return new C1777n(eVar, 2);
    }

    public static final void c(InterfaceC1773l interfaceC1773l, InterfaceC1771k interfaceC1771k) {
        if (!(interfaceC1773l instanceof C1777n)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C1777n) interfaceC1773l).H(interfaceC1771k);
    }
}
