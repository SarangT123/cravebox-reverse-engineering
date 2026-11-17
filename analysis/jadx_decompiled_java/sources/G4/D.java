package G4;

import G4.P;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class D extends u4.l implements A4.f {

    /* renamed from: m, reason: collision with root package name */
    private final Object f1417m;

    public D(Object obj) {
        this.f1417m = obj;
    }

    @Override // A4.f, java.util.concurrent.Callable
    public Object call() {
        return this.f1417m;
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        P.a aVar = new P.a(qVar, this.f1417m);
        qVar.c(aVar);
        aVar.run();
    }
}
