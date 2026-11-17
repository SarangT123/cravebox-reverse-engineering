package J4;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import x4.InterfaceC2053e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f2744a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f2745b;

    /* renamed from: c, reason: collision with root package name */
    static final AtomicReference f2746c = new AtomicReference();

    /* renamed from: d, reason: collision with root package name */
    static final Map f2747d = new ConcurrentHashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList(m.f2747d.keySet());
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) obj;
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    m.f2747d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b implements InterfaceC2053e {
        b() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(String str) {
            return System.getProperty(str);
        }
    }

    static {
        b bVar = new b();
        boolean zB = b(true, "rx2.purge-enabled", true, true, bVar);
        f2744a = zB;
        f2745b = c(zB, "rx2.purge-period-seconds", 1, 1, bVar);
        d();
    }

    public static ScheduledExecutorService a(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        e(f2744a, scheduledExecutorServiceNewScheduledThreadPool);
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    static boolean b(boolean z6, String str, boolean z7, boolean z8, InterfaceC2053e interfaceC2053e) {
        String str2;
        if (!z6) {
            return z8;
        }
        try {
            str2 = (String) interfaceC2053e.apply(str);
        } catch (Throwable unused) {
        }
        return str2 == null ? z7 : "true".equals(str2);
    }

    static int c(boolean z6, String str, int i6, int i7, InterfaceC2053e interfaceC2053e) {
        String str2;
        if (!z6) {
            return i7;
        }
        try {
            str2 = (String) interfaceC2053e.apply(str);
        } catch (Throwable unused) {
        }
        return str2 == null ? i6 : Integer.parseInt(str2);
    }

    public static void d() {
        f(f2744a);
    }

    static void e(boolean z6, ScheduledExecutorService scheduledExecutorService) {
        if (z6 && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f2747d.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }

    static void f(boolean z6) {
        if (!z6) {
            return;
        }
        while (true) {
            AtomicReference atomicReference = f2746c;
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) atomicReference.get();
            if (scheduledExecutorService != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new i("RxSchedulerPurge"));
            if (com.facebook.jni.a.a(atomicReference, scheduledExecutorService, scheduledExecutorServiceNewScheduledThreadPool)) {
                a aVar = new a();
                int i6 = f2745b;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(aVar, i6, i6, TimeUnit.SECONDS);
                return;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
    }
}
