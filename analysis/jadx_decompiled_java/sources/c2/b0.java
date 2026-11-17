package c2;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b0 extends t0 {

    /* renamed from: a, reason: collision with root package name */
    private AbstractC0720c f9586a;

    /* renamed from: b, reason: collision with root package name */
    private final int f9587b;

    public b0(AbstractC0720c abstractC0720c, int i6) {
        this.f9586a = abstractC0720c;
        this.f9587b = i6;
    }

    @Override // c2.InterfaceC0728k
    public final void G(int i6, IBinder iBinder, Bundle bundle) {
        AbstractC0733p.m(this.f9586a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f9586a.N(i6, iBinder, bundle, this.f9587b);
        this.f9586a = null;
    }

    @Override // c2.InterfaceC0728k
    public final void L(int i6, IBinder iBinder, f0 f0Var) {
        AbstractC0720c abstractC0720c = this.f9586a;
        AbstractC0733p.m(abstractC0720c, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        AbstractC0733p.l(f0Var);
        abstractC0720c.V(f0Var);
        G(i6, iBinder, f0Var.f9662m);
    }

    @Override // c2.InterfaceC0728k
    public final void x(int i6, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
