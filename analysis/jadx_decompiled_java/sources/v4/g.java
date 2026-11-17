package v4;

import java.util.concurrent.atomic.AtomicReference;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements InterfaceC2005c {

    /* renamed from: m, reason: collision with root package name */
    final AtomicReference f17582m = new AtomicReference();

    public boolean a(InterfaceC2005c interfaceC2005c) {
        return EnumC2134c.o(this.f17582m, interfaceC2005c);
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        EnumC2134c.i(this.f17582m);
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return EnumC2134c.j((InterfaceC2005c) this.f17582m.get());
    }
}
