package H4;

import java.util.concurrent.Callable;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final Callable f1968m;

    public l(Callable callable) {
        this.f1968m = callable;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        InterfaceC2005c interfaceC2005cB = v4.d.b();
        uVar.c(interfaceC2005cB);
        if (interfaceC2005cB.e()) {
            return;
        }
        try {
            Object objE = AbstractC2161b.e(this.f1968m.call(), "The callable returned a null value");
            if (interfaceC2005cB.e()) {
                return;
            }
            uVar.a(objE);
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            if (interfaceC2005cB.e()) {
                P4.a.q(th);
            } else {
                uVar.onError(th);
            }
        }
    }
}
