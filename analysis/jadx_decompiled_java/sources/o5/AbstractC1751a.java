package o5;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1751a extends y0 implements t0, X4.e, K {

    /* renamed from: o, reason: collision with root package name */
    private final X4.i f16780o;

    public AbstractC1751a(X4.i iVar, boolean z6, boolean z7) {
        super(z7);
        if (z6) {
            l0((t0) iVar.f(t0.f16820k));
        }
        this.f16780o = iVar.Z(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // o5.y0
    public String H() {
        return O.a(this) + " was cancelled";
    }

    protected void N0(Object obj) {
        v(obj);
    }

    public final void Q0(M m6, Object obj, Function2 function2) {
        m6.i(function2, obj, this);
    }

    @Override // o5.K
    public X4.i g() {
        return this.f16780o;
    }

    @Override // X4.e
    public final X4.i getContext() {
        return this.f16780o;
    }

    @Override // o5.y0, o5.t0
    public boolean h() {
        return super.h();
    }

    @Override // o5.y0
    public final void k0(Throwable th) {
        J.a(this.f16780o, th);
    }

    @Override // X4.e
    public final void resumeWith(Object obj) {
        Object objR0 = r0(AbstractC1750B.b(obj));
        if (objR0 == z0.f16841b) {
            return;
        }
        N0(objR0);
    }

    @Override // o5.y0
    public String s0() {
        String strG = F.g(this.f16780o);
        if (strG == null) {
            return super.s0();
        }
        return '\"' + strG + "\":" + super.s0();
    }

    @Override // o5.y0
    protected final void x0(Object obj) {
        if (!(obj instanceof C1749A)) {
            P0(obj);
        } else {
            C1749A c1749a = (C1749A) obj;
            O0(c1749a.f16746a, c1749a.a());
        }
    }

    protected void P0(Object obj) {
    }

    protected void O0(Throwable th, boolean z6) {
    }
}
