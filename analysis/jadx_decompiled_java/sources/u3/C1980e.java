package u3;

import com.google.firebase.installations.h;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1980e {

    /* renamed from: d, reason: collision with root package name */
    private static final long f17505d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e, reason: collision with root package name */
    private static final long f17506e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    private final h f17507a = h.c();

    /* renamed from: b, reason: collision with root package name */
    private long f17508b;

    /* renamed from: c, reason: collision with root package name */
    private int f17509c;

    C1980e() {
    }

    private synchronized long a(int i6) {
        if (c(i6)) {
            return (long) Math.min(Math.pow(2.0d, this.f17509c) + this.f17507a.e(), f17506e);
        }
        return f17505d;
    }

    private static boolean c(int i6) {
        if (i6 != 429) {
            return i6 >= 500 && i6 < 600;
        }
        return true;
    }

    private static boolean d(int i6) {
        return (i6 >= 200 && i6 < 300) || i6 == 401 || i6 == 404;
    }

    private synchronized void e() {
        this.f17509c = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean b() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f17509c     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L16
            com.google.firebase.installations.h r0 = r4.f17507a     // Catch: java.lang.Throwable -> L14
            long r0 = r0.a()     // Catch: java.lang.Throwable -> L14
            long r2 = r4.f17508b     // Catch: java.lang.Throwable -> L14
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L12
            goto L16
        L12:
            r0 = 0
            goto L17
        L14:
            r0 = move-exception
            goto L19
        L16:
            r0 = 1
        L17:
            monitor-exit(r4)
            return r0
        L19:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.C1980e.b():boolean");
    }

    public synchronized void f(int i6) {
        if (d(i6)) {
            e();
            return;
        }
        this.f17509c++;
        this.f17508b = this.f17507a.a() + a(i6);
    }
}
