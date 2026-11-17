package t5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import o5.F0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class z extends AbstractC1937b implements F0 {

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f17427d = AtomicIntegerFieldUpdater.newUpdater(z.class, "cleanedAndPointers$volatile");

    /* renamed from: c, reason: collision with root package name */
    public final long f17428c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public z(long j6, z zVar, int i6) {
        super(zVar);
        this.f17428c = j6;
        this.cleanedAndPointers$volatile = i6 << 16;
    }

    @Override // t5.AbstractC1937b
    public boolean k() {
        return f17427d.get(this) == r() && !l();
    }

    public final boolean p() {
        return f17427d.addAndGet(this, -65536) == r() && !l();
    }

    public abstract int r();

    public abstract void s(int i6, Throwable th, X4.i iVar);

    public final void t() {
        if (f17427d.incrementAndGet(this) == r()) {
            n();
        }
    }

    public final boolean u() {
        int i6;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f17427d;
        do {
            i6 = atomicIntegerFieldUpdater.get(this);
            if (i6 == r() && !l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 65536 + i6));
        return true;
    }
}
