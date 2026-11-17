package o5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class O0 extends H {

    /* renamed from: o, reason: collision with root package name */
    public static final O0 f16767o = new O0();

    private O0() {
    }

    @Override // o5.H
    public String toString() {
        return "Dispatchers.Unconfined";
    }

    @Override // o5.H
    public void w0(X4.i iVar, Runnable runnable) {
        androidx.appcompat.app.y.a(iVar.f(S0.f16774n));
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // o5.H
    public boolean x0(X4.i iVar) {
        return false;
    }

    @Override // o5.H
    public H y0(int i6, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }
}
