package L2;

import c2.AbstractC0733p;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import y2.InterfaceC2120f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private final h f2984a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f2985b;

    /* renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f2986c;

    /* renamed from: d, reason: collision with root package name */
    private volatile ScheduledFuture f2987d;

    /* renamed from: e, reason: collision with root package name */
    private volatile long f2988e = -1;

    k(h hVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f2984a = (h) AbstractC0733p.l(hVar);
        this.f2985b = executor;
        this.f2986c = scheduledExecutorService;
    }

    private long d() {
        if (this.f2988e == -1) {
            return 30L;
        }
        if (this.f2988e * 2 < 960) {
            return this.f2988e * 2;
        }
        return 960L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f2984a.m().d(this.f2985b, new InterfaceC2120f() { // from class: L2.j
            @Override // y2.InterfaceC2120f
            public final void onFailure(Exception exc) {
                this.f2983a.g();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        c();
        this.f2988e = d();
        this.f2987d = this.f2986c.schedule(new i(this), this.f2988e, TimeUnit.SECONDS);
    }

    public void c() {
        if (this.f2987d == null || this.f2987d.isDone()) {
            return;
        }
        this.f2987d.cancel(false);
    }

    public void f(long j6) {
        c();
        this.f2988e = -1L;
        this.f2987d = this.f2986c.schedule(new i(this), Math.max(0L, j6), TimeUnit.MILLISECONDS);
    }
}
