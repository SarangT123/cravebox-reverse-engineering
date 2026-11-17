package v5;

import java.util.concurrent.TimeUnit;
import t5.D;
import t5.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final String f17624a = D.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* renamed from: b, reason: collision with root package name */
    public static final long f17625b = F.f("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* renamed from: c, reason: collision with root package name */
    public static final int f17626c = F.e("kotlinx.coroutines.scheduler.core.pool.size", j5.d.c(D.a(), 2), 1, 0, 8, null);

    /* renamed from: d, reason: collision with root package name */
    public static final int f17627d = F.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);

    /* renamed from: e, reason: collision with root package name */
    public static final long f17628e = TimeUnit.SECONDS.toNanos(F.f("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* renamed from: f, reason: collision with root package name */
    public static AbstractC2012g f17629f = C2010e.f17615a;

    public static final AbstractRunnableC2013h b(Runnable runnable, long j6, boolean z6) {
        return new i(runnable, j6, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(boolean z6) {
        return z6 ? "Blocking" : "Non-blocking";
    }
}
