package v0;

import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import q0.p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: v0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1997a {

    /* renamed from: h, reason: collision with root package name */
    private static C1997a f17545h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f17546i = TimeUnit.MINUTES.toMillis(2);

    /* renamed from: b, reason: collision with root package name */
    private volatile File f17548b;

    /* renamed from: d, reason: collision with root package name */
    private volatile File f17550d;

    /* renamed from: e, reason: collision with root package name */
    private long f17551e;

    /* renamed from: a, reason: collision with root package name */
    private volatile StatFs f17547a = null;

    /* renamed from: c, reason: collision with root package name */
    private volatile StatFs f17549c = null;

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f17553g = false;

    /* renamed from: f, reason: collision with root package name */
    private final Lock f17552f = new ReentrantLock();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: v0.a$a, reason: collision with other inner class name */
    public enum EnumC0263a {
        INTERNAL,
        EXTERNAL
    }

    protected C1997a() {
    }

    protected static StatFs a(String str) {
        return new StatFs(str);
    }

    private void b() {
        if (this.f17553g) {
            return;
        }
        this.f17552f.lock();
        try {
            if (!this.f17553g) {
                this.f17548b = Environment.getDataDirectory();
                this.f17550d = Environment.getExternalStorageDirectory();
                g();
                this.f17553g = true;
            }
        } finally {
            this.f17552f.unlock();
        }
    }

    public static synchronized C1997a d() {
        try {
            if (f17545h == null) {
                f17545h = new C1997a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f17545h;
    }

    private void e() {
        if (this.f17552f.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - this.f17551e > f17546i) {
                    g();
                }
            } finally {
                this.f17552f.unlock();
            }
        }
    }

    private void g() {
        this.f17547a = h(this.f17547a, this.f17548b);
        this.f17549c = h(this.f17549c, this.f17550d);
        this.f17551e = SystemClock.uptimeMillis();
    }

    private StatFs h(StatFs statFs, File file) {
        if (file != null && file.exists()) {
            try {
                if (statFs == null) {
                    return a(file.getAbsolutePath());
                }
                statFs.restat(file.getAbsolutePath());
                return statFs;
            } catch (IllegalArgumentException unused) {
            } catch (Throwable th) {
                throw p.a(th);
            }
        }
        return null;
    }

    public long c(EnumC0263a enumC0263a) {
        b();
        e();
        StatFs statFs = enumC0263a == EnumC0263a.INTERNAL ? this.f17547a : this.f17549c;
        if (statFs != null) {
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        }
        return 0L;
    }

    public boolean f(EnumC0263a enumC0263a, long j6) {
        b();
        long jC = c(enumC0263a);
        return jC <= 0 || jC < j6;
    }
}
