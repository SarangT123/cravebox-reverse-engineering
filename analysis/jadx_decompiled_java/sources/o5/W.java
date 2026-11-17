package o5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import t5.AbstractC1943h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class W extends t5.y {

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f16775q = AtomicIntegerFieldUpdater.newUpdater(W.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public W(X4.i iVar, X4.e eVar) {
        super(iVar, eVar);
    }

    private final boolean T0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f16775q;
        do {
            int i6 = atomicIntegerFieldUpdater.get(this);
            if (i6 != 0) {
                if (i6 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f16775q.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean U0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f16775q;
        do {
            int i6 = atomicIntegerFieldUpdater.get(this);
            if (i6 != 0) {
                if (i6 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f16775q.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // t5.y, o5.AbstractC1751a
    protected void N0(Object obj) {
        if (T0()) {
            return;
        }
        AbstractC1943h.b(Y4.b.c(this.f17426p), AbstractC1750B.a(obj, this.f17426p));
    }

    public final Object R0() {
        if (U0()) {
            return Y4.b.e();
        }
        Object objH = z0.h(b0());
        if (objH instanceof C1749A) {
            throw ((C1749A) objH).f16746a;
        }
        return objH;
    }

    @Override // t5.y, o5.y0
    protected void v(Object obj) {
        N0(obj);
    }
}
