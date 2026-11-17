package o5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class u0 extends y0 implements InterfaceC1793y {

    /* renamed from: o, reason: collision with root package name */
    private final boolean f16822o;

    public u0(t0 t0Var) {
        super(true);
        l0(t0Var);
        this.f16822o = N0();
    }

    private final boolean N0() {
        y0 y0VarU;
        InterfaceC1786s interfaceC1786sA0 = a0();
        C1788t c1788t = interfaceC1786sA0 instanceof C1788t ? (C1788t) interfaceC1786sA0 : null;
        if (c1788t != null && (y0VarU = c1788t.u()) != null) {
            while (!y0VarU.S()) {
                InterfaceC1786s interfaceC1786sA02 = y0VarU.a0();
                C1788t c1788t2 = interfaceC1786sA02 instanceof C1788t ? (C1788t) interfaceC1786sA02 : null;
                if (c1788t2 == null || (y0VarU = c1788t2.u()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // o5.y0
    public boolean S() {
        return this.f16822o;
    }

    @Override // o5.y0
    public boolean T() {
        return true;
    }
}
