package y4;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC2134c implements InterfaceC2005c {
    DISPOSED;

    public static boolean i(AtomicReference atomicReference) {
        InterfaceC2005c interfaceC2005c;
        InterfaceC2005c interfaceC2005c2 = (InterfaceC2005c) atomicReference.get();
        EnumC2134c enumC2134c = DISPOSED;
        if (interfaceC2005c2 == enumC2134c || (interfaceC2005c = (InterfaceC2005c) atomicReference.getAndSet(enumC2134c)) == enumC2134c) {
            return false;
        }
        if (interfaceC2005c == null) {
            return true;
        }
        interfaceC2005c.dispose();
        return true;
    }

    public static boolean j(InterfaceC2005c interfaceC2005c) {
        return interfaceC2005c == DISPOSED;
    }

    public static boolean m(AtomicReference atomicReference, InterfaceC2005c interfaceC2005c) {
        InterfaceC2005c interfaceC2005c2;
        do {
            interfaceC2005c2 = (InterfaceC2005c) atomicReference.get();
            if (interfaceC2005c2 == DISPOSED) {
                if (interfaceC2005c == null) {
                    return false;
                }
                interfaceC2005c.dispose();
                return false;
            }
        } while (!com.facebook.jni.a.a(atomicReference, interfaceC2005c2, interfaceC2005c));
        return true;
    }

    public static void n() {
        P4.a.q(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean o(AtomicReference atomicReference, InterfaceC2005c interfaceC2005c) {
        InterfaceC2005c interfaceC2005c2;
        do {
            interfaceC2005c2 = (InterfaceC2005c) atomicReference.get();
            if (interfaceC2005c2 == DISPOSED) {
                if (interfaceC2005c == null) {
                    return false;
                }
                interfaceC2005c.dispose();
                return false;
            }
        } while (!com.facebook.jni.a.a(atomicReference, interfaceC2005c2, interfaceC2005c));
        if (interfaceC2005c2 == null) {
            return true;
        }
        interfaceC2005c2.dispose();
        return true;
    }

    public static boolean p(AtomicReference atomicReference, InterfaceC2005c interfaceC2005c) {
        AbstractC2161b.e(interfaceC2005c, "d is null");
        if (com.facebook.jni.a.a(atomicReference, null, interfaceC2005c)) {
            return true;
        }
        interfaceC2005c.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        n();
        return false;
    }

    public static boolean q(AtomicReference atomicReference, InterfaceC2005c interfaceC2005c) {
        if (com.facebook.jni.a.a(atomicReference, null, interfaceC2005c)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        interfaceC2005c.dispose();
        return false;
    }

    public static boolean r(InterfaceC2005c interfaceC2005c, InterfaceC2005c interfaceC2005c2) {
        if (interfaceC2005c2 == null) {
            P4.a.q(new NullPointerException("next is null"));
            return false;
        }
        if (interfaceC2005c == null) {
            return true;
        }
        interfaceC2005c2.dispose();
        n();
        return false;
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return true;
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
    }
}
