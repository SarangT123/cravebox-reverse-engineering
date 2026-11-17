package t5;

import o5.InterfaceC1773l;
import o5.Q;
import o5.U;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class u extends o5.H implements U {

    /* renamed from: o, reason: collision with root package name */
    private final /* synthetic */ U f17422o;

    /* renamed from: p, reason: collision with root package name */
    private final o5.H f17423p;

    /* renamed from: q, reason: collision with root package name */
    private final String f17424q;

    /* JADX WARN: Multi-variable type inference failed */
    public u(o5.H h6, String str) {
        U u6 = h6 instanceof U ? (U) h6 : null;
        this.f17422o = u6 == null ? Q.a() : u6;
        this.f17423p = h6;
        this.f17424q = str;
    }

    @Override // o5.U
    public void n0(long j6, InterfaceC1773l interfaceC1773l) {
        this.f17422o.n0(j6, interfaceC1773l);
    }

    @Override // o5.H
    public String toString() {
        return this.f17424q;
    }

    @Override // o5.H
    public void w0(X4.i iVar, Runnable runnable) {
        this.f17423p.w0(iVar, runnable);
    }

    @Override // o5.H
    public boolean x0(X4.i iVar) {
        return this.f17423p.x0(iVar);
    }
}
