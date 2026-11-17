package x2;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.y;
import c2.AbstractC0733p;
import com.google.android.gms.common.util.h;
import com.google.android.gms.common.util.p;
import com.google.android.gms.common.util.r;
import com.google.android.gms.internal.stats.zzi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import r2.AbstractC1866h;
import r2.C1860b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: x2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2042a {

    /* renamed from: r, reason: collision with root package name */
    private static final long f17668r = TimeUnit.DAYS.toMillis(366);

    /* renamed from: s, reason: collision with root package name */
    private static volatile ScheduledExecutorService f17669s = null;

    /* renamed from: t, reason: collision with root package name */
    private static final Object f17670t = new Object();

    /* renamed from: u, reason: collision with root package name */
    private static volatile InterfaceC2046e f17671u = new C2044c();

    /* renamed from: a, reason: collision with root package name */
    private final Object f17672a;

    /* renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f17673b;

    /* renamed from: c, reason: collision with root package name */
    private int f17674c;

    /* renamed from: d, reason: collision with root package name */
    private Future f17675d;

    /* renamed from: e, reason: collision with root package name */
    private long f17676e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f17677f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f17678g;

    /* renamed from: h, reason: collision with root package name */
    private int f17679h;

    /* renamed from: i, reason: collision with root package name */
    C1860b f17680i;

    /* renamed from: j, reason: collision with root package name */
    private com.google.android.gms.common.util.e f17681j;

    /* renamed from: k, reason: collision with root package name */
    private WorkSource f17682k;

    /* renamed from: l, reason: collision with root package name */
    private final String f17683l;

    /* renamed from: m, reason: collision with root package name */
    private final String f17684m;

    /* renamed from: n, reason: collision with root package name */
    private final Context f17685n;

    /* renamed from: o, reason: collision with root package name */
    private final Map f17686o;

    /* renamed from: p, reason: collision with root package name */
    private AtomicInteger f17687p;

    /* renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f17688q;

    public C2042a(Context context, int i6, String str) {
        String packageName = context.getPackageName();
        this.f17672a = new Object();
        this.f17674c = 0;
        this.f17677f = new HashSet();
        this.f17678g = true;
        this.f17681j = h.d();
        this.f17686o = new HashMap();
        this.f17687p = new AtomicInteger(0);
        AbstractC0733p.m(context, "WakeLock: context must not be null");
        AbstractC0733p.g(str, "WakeLock: wakeLockName must not be empty");
        this.f17685n = context.getApplicationContext();
        this.f17684m = str;
        this.f17680i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f17683l = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f17683l = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new zzi(sb.toString());
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i6, str);
        this.f17673b = wakeLockNewWakeLock;
        if (r.c(context)) {
            WorkSource workSourceB = r.b(context, p.b(packageName) ? context.getPackageName() : packageName);
            this.f17682k = workSourceB;
            if (workSourceB != null) {
                i(wakeLockNewWakeLock, workSourceB);
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f17669s;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f17670t) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f17669s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        AbstractC1866h.a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f17669s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } finally {
                }
            }
        }
        this.f17688q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public static /* synthetic */ void e(C2042a c2042a) {
        synchronized (c2042a.f17672a) {
            try {
                if (c2042a.b()) {
                    Log.e("WakeLock", String.valueOf(c2042a.f17683l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    c2042a.g();
                    if (c2042a.b()) {
                        c2042a.f17674c = 1;
                        c2042a.h(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String f(String str) {
        if (this.f17678g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (this.f17677f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f17677f);
        this.f17677f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        y.a(arrayList.get(0));
        throw null;
    }

    private final void h(int i6) {
        synchronized (this.f17672a) {
            try {
                if (b()) {
                    if (this.f17678g) {
                        int i7 = this.f17674c - 1;
                        this.f17674c = i7;
                        if (i7 > 0) {
                            return;
                        }
                    } else {
                        this.f17674c = 0;
                    }
                    g();
                    Iterator it = this.f17686o.values().iterator();
                    while (it.hasNext()) {
                        ((C2045d) it.next()).f17690a = 0;
                    }
                    this.f17686o.clear();
                    Future future = this.f17675d;
                    if (future != null) {
                        future.cancel(false);
                        this.f17675d = null;
                        this.f17676e = 0L;
                    }
                    this.f17679h = 0;
                    if (this.f17673b.isHeld()) {
                        try {
                            try {
                                this.f17673b.release();
                                if (this.f17680i != null) {
                                    this.f17680i = null;
                                }
                            } catch (RuntimeException e6) {
                                if (!e6.getClass().equals(RuntimeException.class)) {
                                    throw e6;
                                }
                                Log.e("WakeLock", String.valueOf(this.f17683l).concat(" failed to release!"), e6);
                                if (this.f17680i != null) {
                                    this.f17680i = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f17680i != null) {
                                this.f17680i = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f17683l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e6) {
            Log.wtf("WakeLock", e6.toString());
        }
    }

    public void a(long j6) {
        this.f17687p.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f17668r), 1L);
        if (j6 > 0) {
            jMax = Math.min(j6, jMax);
        }
        synchronized (this.f17672a) {
            try {
                if (!b()) {
                    this.f17680i = C1860b.f(false, null);
                    this.f17673b.acquire();
                    this.f17681j.c();
                }
                this.f17674c++;
                this.f17679h++;
                f(null);
                C2045d c2045d = (C2045d) this.f17686o.get(null);
                if (c2045d == null) {
                    c2045d = new C2045d(null);
                    this.f17686o.put(null, c2045d);
                }
                c2045d.f17690a++;
                long jC = this.f17681j.c();
                long j7 = Long.MAX_VALUE - jC > jMax ? jC + jMax : Long.MAX_VALUE;
                if (j7 > this.f17676e) {
                    this.f17676e = j7;
                    Future future = this.f17675d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f17675d = this.f17688q.schedule(new Runnable() { // from class: x2.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2042a.e(this.f17689m);
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b() {
        boolean z6;
        synchronized (this.f17672a) {
            z6 = this.f17674c > 0;
        }
        return z6;
    }

    public void c() {
        if (this.f17687p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f17683l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f17672a) {
            try {
                f(null);
                if (this.f17686o.containsKey(null)) {
                    C2045d c2045d = (C2045d) this.f17686o.get(null);
                    if (c2045d != null) {
                        int i6 = c2045d.f17690a - 1;
                        c2045d.f17690a = i6;
                        if (i6 == 0) {
                            this.f17686o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f17683l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z6) {
        synchronized (this.f17672a) {
            this.f17678g = z6;
        }
    }
}
