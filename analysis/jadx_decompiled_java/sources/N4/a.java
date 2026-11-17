package N4;

import G4.C0319c;
import G4.I;
import G4.J;
import G4.L;
import u4.l;
import x4.InterfaceC2052d;
import z4.AbstractC2160a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a extends l {
    /* JADX WARN: Multi-variable type inference failed */
    private a J0() {
        return this instanceof J ? P4.a.j(new I(((J) this).e())) : this;
    }

    public l G0(int i6) {
        return H0(i6, AbstractC2160a.d());
    }

    public l H0(int i6, InterfaceC2052d interfaceC2052d) {
        if (i6 > 0) {
            return P4.a.n(new C0319c(this, i6, interfaceC2052d));
        }
        I0(interfaceC2052d);
        return P4.a.j(this);
    }

    public abstract void I0(InterfaceC2052d interfaceC2052d);

    public l K0() {
        return P4.a.n(new L(J0()));
    }
}
