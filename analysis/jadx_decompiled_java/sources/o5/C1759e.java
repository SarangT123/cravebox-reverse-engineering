package o5;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1759e extends AbstractC1751a {

    /* renamed from: p, reason: collision with root package name */
    private final Thread f16787p;

    /* renamed from: q, reason: collision with root package name */
    private final AbstractC1758d0 f16788q;

    public C1759e(X4.i iVar, Thread thread, AbstractC1758d0 abstractC1758d0) {
        super(iVar, true, true);
        this.f16787p = thread;
        this.f16788q = abstractC1758d0;
    }

    public final Object R0() throws Throwable {
        AbstractC1755c.a();
        try {
            AbstractC1758d0 abstractC1758d0 = this.f16788q;
            if (abstractC1758d0 != null) {
                AbstractC1758d0.G0(abstractC1758d0, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC1758d0 abstractC1758d02 = this.f16788q;
                    long jJ0 = abstractC1758d02 != null ? abstractC1758d02.J0() : Long.MAX_VALUE;
                    if (isCompleted()) {
                        AbstractC1758d0 abstractC1758d03 = this.f16788q;
                        if (abstractC1758d03 != null) {
                            AbstractC1758d0.B0(abstractC1758d03, false, 1, null);
                        }
                        AbstractC1755c.a();
                        Object objH = z0.h(b0());
                        C1749A c1749a = objH instanceof C1749A ? (C1749A) objH : null;
                        if (c1749a == null) {
                            return objH;
                        }
                        throw c1749a.f16746a;
                    }
                    AbstractC1755c.a();
                    LockSupport.parkNanos(this, jJ0);
                } catch (Throwable th) {
                    AbstractC1758d0 abstractC1758d04 = this.f16788q;
                    if (abstractC1758d04 != null) {
                        AbstractC1758d0.B0(abstractC1758d04, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            A(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            AbstractC1755c.a();
            throw th2;
        }
    }

    @Override // o5.y0
    protected boolean n0() {
        return true;
    }

    @Override // o5.y0
    protected void v(Object obj) {
        if (kotlin.jvm.internal.m.b(Thread.currentThread(), this.f16787p)) {
            return;
        }
        Thread thread = this.f16787p;
        AbstractC1755c.a();
        LockSupport.unpark(thread);
    }
}
