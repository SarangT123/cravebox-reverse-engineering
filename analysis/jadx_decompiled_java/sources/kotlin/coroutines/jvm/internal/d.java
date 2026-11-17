package kotlin.coroutines.jvm.internal;

import X4.i;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d extends a {
    private final X4.i _context;
    private transient X4.e intercepted;

    public d(X4.e eVar, X4.i iVar) {
        super(eVar);
        this._context = iVar;
    }

    @Override // X4.e
    public X4.i getContext() {
        X4.i iVar = this._context;
        m.c(iVar);
        return iVar;
    }

    public final X4.e intercepted() {
        X4.e eVarM = this.intercepted;
        if (eVarM == null) {
            X4.f fVar = (X4.f) getContext().f(X4.f.f5473a);
            if (fVar == null || (eVarM = fVar.M(this)) == null) {
                eVarM = this;
            }
            this.intercepted = eVarM;
        }
        return eVarM;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    protected void releaseIntercepted() {
        X4.e eVar = this.intercepted;
        if (eVar != null && eVar != this) {
            i.b bVarF = getContext().f(X4.f.f5473a);
            m.c(bVarF);
            ((X4.f) bVarF).p0(eVar);
        }
        this.intercepted = c.f16145m;
    }

    public d(X4.e eVar) {
        this(eVar, eVar != null ? eVar.getContext() : null);
    }
}
