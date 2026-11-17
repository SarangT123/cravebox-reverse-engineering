package C4;

import u4.AbstractC1983b;
import u4.InterfaceC1984c;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c extends AbstractC1983b {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC2049a f262m;

    public c(InterfaceC2049a interfaceC2049a) {
        this.f262m = interfaceC2049a;
    }

    @Override // u4.AbstractC1983b
    protected void n(InterfaceC1984c interfaceC1984c) {
        InterfaceC2005c interfaceC2005cB = v4.d.b();
        interfaceC1984c.c(interfaceC2005cB);
        try {
            this.f262m.run();
            if (interfaceC2005cB.e()) {
                return;
            }
            interfaceC1984c.b();
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            if (interfaceC2005cB.e()) {
                P4.a.q(th);
            } else {
                interfaceC1984c.onError(th);
            }
        }
    }
}
