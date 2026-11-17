package v4;

import x4.InterfaceC2049a;
import y4.EnumC2135d;
import z4.AbstractC2160a;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d {
    public static InterfaceC2005c a() {
        return EnumC2135d.INSTANCE;
    }

    public static InterfaceC2005c b() {
        return d(AbstractC2160a.f18206b);
    }

    public static InterfaceC2005c c(InterfaceC2049a interfaceC2049a) {
        AbstractC2161b.e(interfaceC2049a, "run is null");
        return new C2003a(interfaceC2049a);
    }

    public static InterfaceC2005c d(Runnable runnable) {
        AbstractC2161b.e(runnable, "run is null");
        return new f(runnable);
    }
}
