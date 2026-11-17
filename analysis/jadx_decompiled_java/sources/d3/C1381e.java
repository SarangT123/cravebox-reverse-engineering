package d3;

import E1.f;
import E1.i;
import E1.k;
import G1.l;
import T2.g;
import W2.E;
import W2.S;
import W2.j0;
import android.os.SystemClock;
import e3.C1442d;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1381e {

    /* renamed from: a, reason: collision with root package name */
    private final double f14959a;

    /* renamed from: b, reason: collision with root package name */
    private final double f14960b;

    /* renamed from: c, reason: collision with root package name */
    private final long f14961c;

    /* renamed from: d, reason: collision with root package name */
    private final long f14962d;

    /* renamed from: e, reason: collision with root package name */
    private final int f14963e;

    /* renamed from: f, reason: collision with root package name */
    private final BlockingQueue f14964f;

    /* renamed from: g, reason: collision with root package name */
    private final ThreadPoolExecutor f14965g;

    /* renamed from: h, reason: collision with root package name */
    private final i f14966h;

    /* renamed from: i, reason: collision with root package name */
    private final S f14967i;

    /* renamed from: j, reason: collision with root package name */
    private int f14968j;

    /* renamed from: k, reason: collision with root package name */
    private long f14969k;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d3.e$b */
    private final class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private final E f14970m;

        /* renamed from: n, reason: collision with root package name */
        private final C2125k f14971n;

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            C1381e.this.n(this.f14970m, this.f14971n);
            C1381e.this.f14967i.c();
            double dG = C1381e.this.g();
            g.f().b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dG / 1000.0d)) + " s for report: " + this.f14970m.d());
            C1381e.o(dG);
        }

        private b(E e6, C2125k c2125k) {
            this.f14970m = e6;
            this.f14971n = c2125k;
        }
    }

    C1381e(i iVar, C1442d c1442d, S s6) {
        this(c1442d.f15301f, c1442d.f15302g, c1442d.f15303h * 1000, iVar, s6);
    }

    public static /* synthetic */ void a(C1381e c1381e, C2125k c2125k, boolean z6, E e6, Exception exc) {
        c1381e.getClass();
        if (exc != null) {
            c2125k.d(exc);
            return;
        }
        if (z6) {
            c1381e.j();
        }
        c2125k.e(e6);
    }

    public static /* synthetic */ void b(C1381e c1381e, CountDownLatch countDownLatch) {
        c1381e.getClass();
        try {
            l.a(c1381e.f14966h, f.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double g() {
        return Math.min(3600000.0d, (60000.0d / this.f14959a) * Math.pow(this.f14960b, h()));
    }

    private int h() {
        if (this.f14969k == 0) {
            this.f14969k = m();
        }
        int iM = (int) ((m() - this.f14969k) / this.f14961c);
        int iMin = l() ? Math.min(100, this.f14968j + iM) : Math.max(0, this.f14968j - iM);
        if (this.f14968j != iMin) {
            this.f14968j = iMin;
            this.f14969k = m();
        }
        return iMin;
    }

    private boolean k() {
        return this.f14964f.size() < this.f14963e;
    }

    private boolean l() {
        return this.f14964f.size() == this.f14963e;
    }

    private long m() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(final E e6, final C2125k c2125k) {
        g.f().b("Sending report through Google DataTransport: " + e6.d());
        final boolean z6 = SystemClock.elapsedRealtime() - this.f14962d < 2000;
        this.f14966h.a(E1.d.h(e6.b()), new k() { // from class: d3.c
            @Override // E1.k
            public final void a(Exception exc) {
                C1381e.a(this.f14953a, c2125k, z6, e6, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(double d6) throws InterruptedException {
        try {
            Thread.sleep((long) d6);
        } catch (InterruptedException unused) {
        }
    }

    C2125k i(E e6, boolean z6) {
        synchronized (this.f14964f) {
            try {
                C2125k c2125k = new C2125k();
                if (!z6) {
                    n(e6, c2125k);
                    return c2125k;
                }
                this.f14967i.b();
                if (!k()) {
                    h();
                    g.f().b("Dropping report due to queue being full: " + e6.d());
                    this.f14967i.a();
                    c2125k.e(e6);
                    return c2125k;
                }
                g.f().b("Enqueueing report: " + e6.d());
                g.f().b("Queue size: " + this.f14964f.size());
                this.f14965g.execute(new b(e6, c2125k));
                g.f().b("Closing task for report: " + e6.d());
                c2125k.e(e6);
                return c2125k;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: d3.d
            @Override // java.lang.Runnable
            public final void run() {
                C1381e.b(this.f14957m, countDownLatch);
            }
        }).start();
        j0.c(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    C1381e(double d6, double d7, long j6, i iVar, S s6) {
        this.f14959a = d6;
        this.f14960b = d7;
        this.f14961c = j6;
        this.f14966h = iVar;
        this.f14967i = s6;
        this.f14962d = SystemClock.elapsedRealtime();
        int i6 = (int) d6;
        this.f14963e = i6;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i6);
        this.f14964f = arrayBlockingQueue;
        this.f14965g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f14968j = 0;
        this.f14969k = 0L;
    }
}
