package o5;

import t5.C1949n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class x0 extends C1949n implements InterfaceC1752a0, InterfaceC1782p0 {

    /* renamed from: p, reason: collision with root package name */
    public y0 f16823p;

    @Override // o5.InterfaceC1752a0
    public void dispose() {
        u().B0(this);
    }

    @Override // o5.InterfaceC1782p0
    public boolean h() {
        return true;
    }

    @Override // o5.InterfaceC1782p0
    public D0 i() {
        return null;
    }

    @Override // t5.C1949n
    public String toString() {
        return O.a(this) + '@' + O.b(this) + "[job@" + O.b(u()) + ']';
    }

    public final y0 u() {
        y0 y0Var = this.f16823p;
        if (y0Var != null) {
            return y0Var;
        }
        kotlin.jvm.internal.m.t("job");
        return null;
    }

    public abstract boolean v();

    public abstract void w(Throwable th);

    public final void x(y0 y0Var) {
        this.f16823p = y0Var;
    }
}
