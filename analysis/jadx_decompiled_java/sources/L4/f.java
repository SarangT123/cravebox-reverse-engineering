package L4;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum f implements Z5.c {
    CANCELLED;

    public static boolean e(AtomicReference atomicReference) {
        Z5.c cVar;
        Z5.c cVar2 = (Z5.c) atomicReference.get();
        f fVar = CANCELLED;
        if (cVar2 == fVar || (cVar = (Z5.c) atomicReference.getAndSet(fVar)) == fVar) {
            return false;
        }
        if (cVar == null) {
            return true;
        }
        cVar.cancel();
        return true;
    }

    public static void j(AtomicReference atomicReference, AtomicLong atomicLong, long j6) {
        Z5.c cVar = (Z5.c) atomicReference.get();
        if (cVar != null) {
            cVar.i(j6);
            return;
        }
        if (p(j6)) {
            M4.c.a(atomicLong, j6);
            Z5.c cVar2 = (Z5.c) atomicReference.get();
            if (cVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    cVar2.i(andSet);
                }
            }
        }
    }

    public static boolean m(AtomicReference atomicReference, AtomicLong atomicLong, Z5.c cVar) {
        if (!o(atomicReference, cVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        cVar.i(andSet);
        return true;
    }

    public static void n() {
        P4.a.q(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean o(AtomicReference atomicReference, Z5.c cVar) {
        AbstractC2161b.e(cVar, "s is null");
        if (com.facebook.jni.a.a(atomicReference, null, cVar)) {
            return true;
        }
        cVar.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        n();
        return false;
    }

    public static boolean p(long j6) {
        if (j6 > 0) {
            return true;
        }
        P4.a.q(new IllegalArgumentException("n > 0 required but it was " + j6));
        return false;
    }

    public static boolean q(Z5.c cVar, Z5.c cVar2) {
        if (cVar2 == null) {
            P4.a.q(new NullPointerException("next is null"));
            return false;
        }
        if (cVar == null) {
            return true;
        }
        cVar2.cancel();
        n();
        return false;
    }

    @Override // Z5.c
    public void cancel() {
    }

    @Override // Z5.c
    public void i(long j6) {
    }
}
