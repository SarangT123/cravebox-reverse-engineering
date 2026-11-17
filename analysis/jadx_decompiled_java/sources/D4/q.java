package D4;

import java.util.concurrent.Callable;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class q {
    public static boolean a(Z5.a aVar, Z5.b bVar, InterfaceC2053e interfaceC2053e) {
        if (!(aVar instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) aVar).call();
            if (objCall == null) {
                L4.d.e(bVar);
                return true;
            }
            try {
                Z5.a aVar2 = (Z5.a) AbstractC2161b.e(interfaceC2053e.apply(objCall), "The mapper returned a null Publisher");
                if (aVar2 instanceof Callable) {
                    try {
                        Object objCall2 = ((Callable) aVar2).call();
                        if (objCall2 == null) {
                            L4.d.e(bVar);
                            return true;
                        }
                        bVar.f(new L4.e(bVar, objCall2));
                    } catch (Throwable th) {
                        AbstractC2033a.a(th);
                        L4.d.m(th, bVar);
                        return true;
                    }
                } else {
                    aVar2.a(bVar);
                }
                return true;
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                L4.d.m(th2, bVar);
                return true;
            }
        } catch (Throwable th3) {
            AbstractC2033a.a(th3);
            L4.d.m(th3, bVar);
            return true;
        }
    }
}
