package J4;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import u4.r;
import v4.InterfaceC2005c;
import y4.EnumC2135d;
import y4.InterfaceC2133b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h extends r.c implements InterfaceC2005c {

    /* renamed from: m, reason: collision with root package name */
    private final ScheduledExecutorService f2734m;

    /* renamed from: n, reason: collision with root package name */
    volatile boolean f2735n;

    public h(ThreadFactory threadFactory) {
        this.f2734m = m.a(threadFactory);
    }

    @Override // u4.r.c
    public InterfaceC2005c b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    @Override // u4.r.c
    public InterfaceC2005c c(Runnable runnable, long j6, TimeUnit timeUnit) {
        return this.f2735n ? EnumC2135d.INSTANCE : f(runnable, j6, timeUnit, null);
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        if (this.f2735n) {
            return;
        }
        this.f2735n = true;
        this.f2734m.shutdownNow();
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return this.f2735n;
    }

    public l f(Runnable runnable, long j6, TimeUnit timeUnit, InterfaceC2133b interfaceC2133b) {
        l lVar = new l(P4.a.r(runnable), interfaceC2133b);
        if (interfaceC2133b != null && !interfaceC2133b.b(lVar)) {
            return lVar;
        }
        try {
            lVar.a(j6 <= 0 ? this.f2734m.submit((Callable) lVar) : this.f2734m.schedule((Callable) lVar, j6, timeUnit));
            return lVar;
        } catch (RejectedExecutionException e6) {
            if (interfaceC2133b != null) {
                interfaceC2133b.c(lVar);
            }
            P4.a.q(e6);
            return lVar;
        }
    }

    public InterfaceC2005c g(Runnable runnable, long j6, TimeUnit timeUnit) {
        k kVar = new k(P4.a.r(runnable));
        try {
            kVar.a(j6 <= 0 ? this.f2734m.submit(kVar) : this.f2734m.schedule(kVar, j6, timeUnit));
            return kVar;
        } catch (RejectedExecutionException e6) {
            P4.a.q(e6);
            return EnumC2135d.INSTANCE;
        }
    }

    public InterfaceC2005c h(Runnable runnable, long j6, long j7, TimeUnit timeUnit) {
        Runnable runnableR = P4.a.r(runnable);
        if (j7 <= 0) {
            e eVar = new e(runnableR, this.f2734m);
            try {
                eVar.b(j6 <= 0 ? this.f2734m.submit(eVar) : this.f2734m.schedule(eVar, j6, timeUnit));
                return eVar;
            } catch (RejectedExecutionException e6) {
                P4.a.q(e6);
                return EnumC2135d.INSTANCE;
            }
        }
        j jVar = new j(runnableR);
        try {
            jVar.a(this.f2734m.scheduleAtFixedRate(jVar, j6, j7, timeUnit));
            return jVar;
        } catch (RejectedExecutionException e7) {
            P4.a.q(e7);
            return EnumC2135d.INSTANCE;
        }
    }

    public void i() {
        if (this.f2735n) {
            return;
        }
        this.f2735n = true;
        this.f2734m.shutdown();
    }
}
