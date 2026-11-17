package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import e1.C1435j;
import f1.C1465a;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class F {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10314a;

    /* renamed from: b, reason: collision with root package name */
    private final d f10315b;

    /* renamed from: e, reason: collision with root package name */
    private final int f10318e;

    /* renamed from: c, reason: collision with root package name */
    private final Runnable f10316c = new a();

    /* renamed from: d, reason: collision with root package name */
    private final Runnable f10317d = new b();

    /* renamed from: f, reason: collision with root package name */
    C1435j f10319f = null;

    /* renamed from: g, reason: collision with root package name */
    int f10320g = 0;

    /* renamed from: h, reason: collision with root package name */
    f f10321h = f.IDLE;

    /* renamed from: i, reason: collision with root package name */
    long f10322i = 0;

    /* renamed from: j, reason: collision with root package name */
    long f10323j = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            F.this.d();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            F.this.j();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10326a;

        static {
            int[] iArr = new int[f.values().length];
            f10326a = iArr;
            try {
                iArr[f.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10326a[f.QUEUED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10326a[f.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10326a[f.RUNNING_AND_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface d {
        void a(C1435j c1435j, int i6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class e {

        /* renamed from: a, reason: collision with root package name */
        private static ScheduledExecutorService f10327a;

        static ScheduledExecutorService a() {
            if (f10327a == null) {
                f10327a = Executors.newSingleThreadScheduledExecutor();
            }
            return f10327a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    enum f {
        IDLE,
        QUEUED,
        RUNNING,
        RUNNING_AND_PENDING
    }

    public F(Executor executor, d dVar, int i6) {
        this.f10314a = executor;
        this.f10315b = dVar;
        this.f10318e = i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        C1435j c1435j;
        int i6;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            c1435j = this.f10319f;
            i6 = this.f10320g;
            this.f10319f = null;
            this.f10320g = 0;
            this.f10321h = f.RUNNING;
            this.f10323j = jUptimeMillis;
        }
        try {
            if (i(c1435j, i6)) {
                this.f10315b.a(c1435j, i6);
            }
        } finally {
            C1435j.i(c1435j);
            g();
        }
    }

    private void e(long j6) {
        Runnable runnableA = C1465a.a(this.f10317d, "JobScheduler_enqueueJob");
        if (j6 > 0) {
            e.a().schedule(runnableA, j6, TimeUnit.MILLISECONDS);
        } else {
            runnableA.run();
        }
    }

    private void g() {
        long jMax;
        boolean z6;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (this.f10321h == f.RUNNING_AND_PENDING) {
                    jMax = Math.max(this.f10323j + this.f10318e, jUptimeMillis);
                    this.f10322i = jUptimeMillis;
                    this.f10321h = f.QUEUED;
                    z6 = true;
                } else {
                    this.f10321h = f.IDLE;
                    jMax = 0;
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            e(jMax - jUptimeMillis);
        }
    }

    private static boolean i(C1435j c1435j, int i6) {
        return AbstractC0780c.a(i6) || AbstractC0780c.n(i6, 4) || C1435j.i0(c1435j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f10314a.execute(C1465a.a(this.f10316c, "JobScheduler_submitJob"));
    }

    public void c() {
        C1435j c1435j;
        synchronized (this) {
            c1435j = this.f10319f;
            this.f10319f = null;
            this.f10320g = 0;
        }
        C1435j.i(c1435j);
    }

    public synchronized long f() {
        return this.f10323j - this.f10322i;
    }

    public boolean h() {
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                boolean z6 = false;
                if (!i(this.f10319f, this.f10320g)) {
                    return false;
                }
                int i6 = c.f10326a[this.f10321h.ordinal()];
                if (i6 != 1) {
                    if (i6 == 3) {
                        this.f10321h = f.RUNNING_AND_PENDING;
                    }
                    jMax = 0;
                } else {
                    jMax = Math.max(this.f10323j + this.f10318e, jUptimeMillis);
                    this.f10322i = jUptimeMillis;
                    this.f10321h = f.QUEUED;
                    z6 = true;
                }
                if (z6) {
                    e(jMax - jUptimeMillis);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean k(C1435j c1435j, int i6) {
        C1435j c1435j2;
        if (!i(c1435j, i6)) {
            return false;
        }
        synchronized (this) {
            c1435j2 = this.f10319f;
            this.f10319f = C1435j.h(c1435j);
            this.f10320g = i6;
        }
        C1435j.i(c1435j2);
        return true;
    }
}
