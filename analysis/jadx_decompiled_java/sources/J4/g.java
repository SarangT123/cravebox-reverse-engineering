package J4;

import java.util.concurrent.ThreadFactory;
import u4.r;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends r {

    /* renamed from: c, reason: collision with root package name */
    private static final i f2732c = new i("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* renamed from: b, reason: collision with root package name */
    final ThreadFactory f2733b;

    public g() {
        this(f2732c);
    }

    @Override // u4.r
    public r.c a() {
        return new h(this.f2733b);
    }

    public g(ThreadFactory threadFactory) {
        this.f2733b = threadFactory;
    }
}
