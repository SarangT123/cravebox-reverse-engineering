package y4;

import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2051c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2132a extends AtomicReference implements InterfaceC2005c {
    public C2132a(InterfaceC2051c interfaceC2051c) {
        super(interfaceC2051c);
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        InterfaceC2051c interfaceC2051c;
        if (get() == null || (interfaceC2051c = (InterfaceC2051c) getAndSet(null)) == null) {
            return;
        }
        try {
            interfaceC2051c.cancel();
        } catch (Exception e6) {
            AbstractC2033a.a(e6);
            P4.a.q(e6);
        }
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return get() == null;
    }
}
