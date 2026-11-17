package D4;

import u4.AbstractC1988g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k extends AbstractC1988g implements A4.f {

    /* renamed from: n, reason: collision with root package name */
    private final Object f463n;

    public k(Object obj) {
        this.f463n = obj;
    }

    @Override // A4.f, java.util.concurrent.Callable
    public Object call() {
        return this.f463n;
    }

    @Override // u4.AbstractC1988g
    protected void u(Z5.b bVar) {
        bVar.f(new L4.e(bVar, this.f463n));
    }
}
