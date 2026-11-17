package Q2;

import java.util.Set;
import r3.InterfaceC1867a;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface d {
    default Object a(Class cls) {
        return e(A.b(cls));
    }

    InterfaceC1867a b(A a6);

    default InterfaceC1868b c(Class cls) {
        return f(A.b(cls));
    }

    default Set d(Class cls) {
        return h(A.b(cls));
    }

    default Object e(A a6) {
        InterfaceC1868b interfaceC1868bF = f(a6);
        if (interfaceC1868bF == null) {
            return null;
        }
        return interfaceC1868bF.get();
    }

    InterfaceC1868b f(A a6);

    default InterfaceC1867a g(Class cls) {
        return b(A.b(cls));
    }

    default Set h(A a6) {
        return (Set) i(a6).get();
    }

    InterfaceC1868b i(A a6);
}
