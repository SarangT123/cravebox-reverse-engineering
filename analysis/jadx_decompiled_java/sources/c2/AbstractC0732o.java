package c2;

import y2.AbstractC2124j;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0732o {

    /* renamed from: a, reason: collision with root package name */
    private static final InterfaceC0717L f9709a = new C0714I();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c2.o$a */
    public interface a {
        Object a(a2.e eVar);
    }

    public static AbstractC2124j a(a2.c cVar, a aVar) {
        InterfaceC0717L interfaceC0717L = f9709a;
        C2125k c2125k = new C2125k();
        cVar.a(new C0715J(cVar, c2125k, aVar, interfaceC0717L));
        return c2125k.a();
    }

    public static AbstractC2124j b(a2.c cVar) {
        return a(cVar, new C0716K());
    }
}
