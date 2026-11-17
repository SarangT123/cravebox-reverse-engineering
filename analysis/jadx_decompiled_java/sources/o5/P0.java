package o5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class P0 extends t5.y {

    /* renamed from: q, reason: collision with root package name */
    private final ThreadLocal f16770q;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public P0(X4.i iVar, X4.e eVar) {
        Q0 q02 = Q0.f16773m;
        super(iVar.f(q02) == null ? iVar.Z(q02) : iVar, eVar);
        this.f16770q = new ThreadLocal();
        if (eVar.getContext().f(X4.f.f5473a) instanceof H) {
            return;
        }
        Object objI = t5.J.i(iVar, null);
        t5.J.f(iVar, objI);
        S0(iVar, objI);
    }

    @Override // t5.y, o5.AbstractC1751a
    protected void N0(Object obj) {
        if (this.threadLocalIsSet) {
            S4.j jVar = (S4.j) this.f16770q.get();
            if (jVar != null) {
                t5.J.f((X4.i) jVar.a(), jVar.b());
            }
            this.f16770q.remove();
        }
        Object objA = AbstractC1750B.a(obj, this.f17426p);
        X4.e eVar = this.f17426p;
        X4.i context = eVar.getContext();
        Object objI = t5.J.i(context, null);
        P0 p0M = objI != t5.J.f17375a ? F.m(eVar, context, objI) : null;
        try {
            this.f17426p.resumeWith(objA);
            S4.v vVar = S4.v.f4429a;
            if (p0M == null || p0M.R0()) {
                t5.J.f(context, objI);
            }
        } catch (Throwable th) {
            if (p0M == null || p0M.R0()) {
                t5.J.f(context, objI);
            }
            throw th;
        }
    }

    public final boolean R0() {
        boolean z6 = this.threadLocalIsSet && this.f16770q.get() == null;
        this.f16770q.remove();
        return !z6;
    }

    public final void S0(X4.i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f16770q.set(S4.o.a(iVar, obj));
    }
}
