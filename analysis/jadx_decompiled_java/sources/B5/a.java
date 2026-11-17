package B5;

import D5.x;
import k5.InterfaceC1643c;
import kotlin.jvm.internal.m;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC1643c a(d dVar) {
        m.f(dVar, "<this>");
        if (dVar instanceof x) {
            return a(((x) dVar).k());
        }
        return null;
    }

    public static final d b(G5.b bVar, d descriptor) {
        InterfaceC2163b interfaceC2163bB;
        m.f(bVar, "<this>");
        m.f(descriptor, "descriptor");
        InterfaceC1643c interfaceC1643cA = a(descriptor);
        if (interfaceC1643cA == null || (interfaceC2163bB = G5.b.b(bVar, interfaceC1643cA, null, 2, null)) == null) {
            return null;
        }
        return interfaceC2163bB.a();
    }
}
