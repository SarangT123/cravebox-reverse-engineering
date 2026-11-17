package t5;

import o5.AbstractC1750B;
import o5.AbstractC1751a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class y extends AbstractC1751a implements kotlin.coroutines.jvm.internal.e {

    /* renamed from: p, reason: collision with root package name */
    public final X4.e f17426p;

    public y(X4.i iVar, X4.e eVar) {
        super(iVar, true, true);
        this.f17426p = eVar;
    }

    @Override // o5.AbstractC1751a
    protected void N0(Object obj) {
        X4.e eVar = this.f17426p;
        eVar.resumeWith(AbstractC1750B.a(obj, eVar));
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public final kotlin.coroutines.jvm.internal.e getCallerFrame() {
        X4.e eVar = this.f17426p;
        if (eVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // o5.y0
    protected final boolean n0() {
        return true;
    }

    @Override // o5.y0
    protected void v(Object obj) {
        AbstractC1943h.b(Y4.b.c(this.f17426p), AbstractC1750B.a(obj, this.f17426p));
    }
}
