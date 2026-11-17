package o5;

import java.util.concurrent.locks.LockSupport;
import o5.AbstractC1760e0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1762f0 extends AbstractC1758d0 {
    protected abstract Thread M0();

    protected void N0(long j6, AbstractC1760e0.b bVar) {
        P.f16768u.b1(j6, bVar);
    }

    protected final void O0() {
        Thread threadM0 = M0();
        if (Thread.currentThread() != threadM0) {
            AbstractC1755c.a();
            LockSupport.unpark(threadM0);
        }
    }
}
