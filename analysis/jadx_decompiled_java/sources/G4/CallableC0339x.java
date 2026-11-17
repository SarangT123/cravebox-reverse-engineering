package G4;

import java.util.concurrent.Callable;
import w4.AbstractC2033a;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC0339x extends u4.l implements Callable {

    /* renamed from: m, reason: collision with root package name */
    final Callable f1781m;

    public CallableC0339x(Callable callable) {
        this.f1781m = callable;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return AbstractC2161b.e(this.f1781m.call(), "The callable returned a null value");
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        B4.f fVar = new B4.f(qVar);
        qVar.c(fVar);
        if (fVar.e()) {
            return;
        }
        try {
            fVar.g(AbstractC2161b.e(this.f1781m.call(), "Callable returned null"));
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            if (fVar.e()) {
                P4.a.q(th);
            } else {
                qVar.onError(th);
            }
        }
    }
}
