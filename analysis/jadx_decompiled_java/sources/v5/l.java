package v5;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.A;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17631b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "lastScheduledTask$volatile");

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f17632c = AtomicIntegerFieldUpdater.newUpdater(l.class, "producerIndex$volatile");

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f17633d = AtomicIntegerFieldUpdater.newUpdater(l.class, "consumerIndex$volatile");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f17634e = AtomicIntegerFieldUpdater.newUpdater(l.class, "blockingTasksInBuffer$volatile");

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f17635a = new AtomicReferenceArray(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final AbstractRunnableC2013h b(AbstractRunnableC2013h abstractRunnableC2013h) {
        if (e() == 127) {
            return abstractRunnableC2013h;
        }
        if (abstractRunnableC2013h.f17622n) {
            f17634e.incrementAndGet(this);
        }
        int i6 = f17632c.get(this) & 127;
        while (this.f17635a.get(i6) != null) {
            Thread.yield();
        }
        this.f17635a.lazySet(i6, abstractRunnableC2013h);
        f17632c.incrementAndGet(this);
        return null;
    }

    private final void c(AbstractRunnableC2013h abstractRunnableC2013h) {
        if (abstractRunnableC2013h == null || !abstractRunnableC2013h.f17622n) {
            return;
        }
        f17634e.decrementAndGet(this);
    }

    private final int e() {
        return f17632c.get(this) - f17633d.get(this);
    }

    private final AbstractRunnableC2013h m() {
        AbstractRunnableC2013h abstractRunnableC2013h;
        while (true) {
            int i6 = f17633d.get(this);
            if (i6 - f17632c.get(this) == 0) {
                return null;
            }
            int i7 = i6 & 127;
            if (f17633d.compareAndSet(this, i6, i6 + 1) && (abstractRunnableC2013h = (AbstractRunnableC2013h) this.f17635a.getAndSet(i7, null)) != null) {
                c(abstractRunnableC2013h);
                return abstractRunnableC2013h;
            }
        }
    }

    private final boolean n(C2009d c2009d) {
        AbstractRunnableC2013h abstractRunnableC2013hM = m();
        if (abstractRunnableC2013hM == null) {
            return false;
        }
        c2009d.a(abstractRunnableC2013hM);
        return true;
    }

    private final AbstractRunnableC2013h o(boolean z6) {
        AbstractRunnableC2013h abstractRunnableC2013h;
        do {
            abstractRunnableC2013h = (AbstractRunnableC2013h) f17631b.get(this);
            if (abstractRunnableC2013h == null || abstractRunnableC2013h.f17622n != z6) {
                int i6 = f17633d.get(this);
                int i7 = f17632c.get(this);
                while (i6 != i7) {
                    if (z6 && f17634e.get(this) == 0) {
                        return null;
                    }
                    i7--;
                    AbstractRunnableC2013h abstractRunnableC2013hQ = q(i7, z6);
                    if (abstractRunnableC2013hQ != null) {
                        return abstractRunnableC2013hQ;
                    }
                }
                return null;
            }
        } while (!androidx.concurrent.futures.b.a(f17631b, this, abstractRunnableC2013h, null));
        return abstractRunnableC2013h;
    }

    private final AbstractRunnableC2013h p(int i6) {
        int i7 = f17633d.get(this);
        int i8 = f17632c.get(this);
        boolean z6 = i6 == 1;
        while (i7 != i8) {
            if (z6 && f17634e.get(this) == 0) {
                return null;
            }
            int i9 = i7 + 1;
            AbstractRunnableC2013h abstractRunnableC2013hQ = q(i7, z6);
            if (abstractRunnableC2013hQ != null) {
                return abstractRunnableC2013hQ;
            }
            i7 = i9;
        }
        return null;
    }

    private final AbstractRunnableC2013h q(int i6, boolean z6) {
        int i7 = i6 & 127;
        AbstractRunnableC2013h abstractRunnableC2013h = (AbstractRunnableC2013h) this.f17635a.get(i7);
        if (abstractRunnableC2013h == null || abstractRunnableC2013h.f17622n != z6 || !q5.l.a(this.f17635a, i7, abstractRunnableC2013h, null)) {
            return null;
        }
        if (z6) {
            f17634e.decrementAndGet(this);
        }
        return abstractRunnableC2013h;
    }

    private final long s(int i6, A a6) {
        AbstractRunnableC2013h abstractRunnableC2013h;
        do {
            abstractRunnableC2013h = (AbstractRunnableC2013h) f17631b.get(this);
            if (abstractRunnableC2013h == null) {
                return -2L;
            }
            if (((abstractRunnableC2013h.f17622n ? 1 : 2) & i6) == 0) {
                return -2L;
            }
            long jA = j.f17629f.a() - abstractRunnableC2013h.f17621m;
            long j6 = j.f17625b;
            if (jA < j6) {
                return j6 - jA;
            }
        } while (!androidx.concurrent.futures.b.a(f17631b, this, abstractRunnableC2013h, null));
        a6.f16152m = abstractRunnableC2013h;
        return -1L;
    }

    public final AbstractRunnableC2013h a(AbstractRunnableC2013h abstractRunnableC2013h, boolean z6) {
        if (z6) {
            return b(abstractRunnableC2013h);
        }
        AbstractRunnableC2013h abstractRunnableC2013h2 = (AbstractRunnableC2013h) f17631b.getAndSet(this, abstractRunnableC2013h);
        if (abstractRunnableC2013h2 == null) {
            return null;
        }
        return b(abstractRunnableC2013h2);
    }

    public final int i() {
        return f17631b.get(this) != null ? e() + 1 : e();
    }

    public final void j(C2009d c2009d) {
        AbstractRunnableC2013h abstractRunnableC2013h = (AbstractRunnableC2013h) f17631b.getAndSet(this, null);
        if (abstractRunnableC2013h != null) {
            c2009d.a(abstractRunnableC2013h);
        }
        while (n(c2009d)) {
        }
    }

    public final AbstractRunnableC2013h k() {
        AbstractRunnableC2013h abstractRunnableC2013h = (AbstractRunnableC2013h) f17631b.getAndSet(this, null);
        return abstractRunnableC2013h == null ? m() : abstractRunnableC2013h;
    }

    public final AbstractRunnableC2013h l() {
        return o(true);
    }

    public final long r(int i6, A a6) {
        AbstractRunnableC2013h abstractRunnableC2013hM = i6 == 3 ? m() : p(i6);
        if (abstractRunnableC2013hM == null) {
            return s(i6, a6);
        }
        a6.f16152m = abstractRunnableC2013hM;
        return -1L;
    }
}
