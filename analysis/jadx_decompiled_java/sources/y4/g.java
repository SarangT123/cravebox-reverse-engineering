package y4;

import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends AtomicReference implements InterfaceC2005c {
    public g() {
    }

    public boolean a(InterfaceC2005c interfaceC2005c) {
        return EnumC2134c.m(this, interfaceC2005c);
    }

    public boolean b(InterfaceC2005c interfaceC2005c) {
        return EnumC2134c.o(this, interfaceC2005c);
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        EnumC2134c.i(this);
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return EnumC2134c.j((InterfaceC2005c) get());
    }

    public g(InterfaceC2005c interfaceC2005c) {
        lazySet(interfaceC2005c);
    }
}
