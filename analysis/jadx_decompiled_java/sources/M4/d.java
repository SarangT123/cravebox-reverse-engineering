package M4;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import y4.EnumC2134c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d {
    public static String a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    public static void b(Class cls) {
        P4.a.q(new ProtocolViolationException(a(cls.getName())));
    }

    public static boolean c(AtomicReference atomicReference, InterfaceC2005c interfaceC2005c, Class cls) {
        AbstractC2161b.e(interfaceC2005c, "next is null");
        if (com.facebook.jni.a.a(atomicReference, null, interfaceC2005c)) {
            return true;
        }
        interfaceC2005c.dispose();
        if (atomicReference.get() == EnumC2134c.DISPOSED) {
            return false;
        }
        b(cls);
        return false;
    }
}
