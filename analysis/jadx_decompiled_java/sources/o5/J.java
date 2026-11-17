package o5;

import t5.AbstractC1941f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class J {
    public static final void a(X4.i iVar, Throwable th) {
        try {
            I i6 = (I) iVar.f(I.f16754j);
            if (i6 != null) {
                i6.y(iVar, th);
            } else {
                AbstractC1941f.a(iVar, th);
            }
        } catch (Throwable th2) {
            AbstractC1941f.a(iVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        S4.a.a(runtimeException, th);
        return runtimeException;
    }
}
