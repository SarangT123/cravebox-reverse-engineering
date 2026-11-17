package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import m.C1679a;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class i0 {

    /* renamed from: i, reason: collision with root package name */
    private static final long f13865i = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: a, reason: collision with root package name */
    private final Context f13866a;

    /* renamed from: b, reason: collision with root package name */
    private final M f13867b;

    /* renamed from: c, reason: collision with root package name */
    private final H f13868c;

    /* renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f13869d;

    /* renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f13871f;

    /* renamed from: h, reason: collision with root package name */
    private final g0 f13873h;

    /* renamed from: e, reason: collision with root package name */
    private final Map f13870e = new C1679a();

    /* renamed from: g, reason: collision with root package name */
    private boolean f13872g = false;

    private i0(FirebaseMessaging firebaseMessaging, M m6, g0 g0Var, H h6, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f13869d = firebaseMessaging;
        this.f13867b = m6;
        this.f13873h = g0Var;
        this.f13868c = h6;
        this.f13866a = context;
        this.f13871f = scheduledExecutorService;
    }

    public static /* synthetic */ i0 a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, M m6, H h6) {
        return new i0(firebaseMessaging, m6, g0.b(context, scheduledExecutorService), h6, context, scheduledExecutorService);
    }

    private void b(f0 f0Var, C2125k c2125k) {
        ArrayDeque arrayDeque;
        synchronized (this.f13870e) {
            try {
                String strE = f0Var.e();
                if (this.f13870e.containsKey(strE)) {
                    arrayDeque = (ArrayDeque) this.f13870e.get(strE);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.f13870e.put(strE, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(c2125k);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void c(AbstractC2124j abstractC2124j) throws IOException {
        try {
            AbstractC2127m.b(abstractC2124j, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e6) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e6);
        } catch (ExecutionException e7) {
            Throwable cause = e7.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e7);
            }
            throw ((RuntimeException) cause);
        }
    }

    private void d(String str) throws IOException {
        c(this.f13868c.m(this.f13869d.o(), str));
    }

    private void e(String str) throws IOException {
        c(this.f13868c.n(this.f13869d.o(), str));
    }

    static AbstractC2124j f(final FirebaseMessaging firebaseMessaging, final M m6, final H h6, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return AbstractC2127m.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.h0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return i0.a(context, scheduledExecutorService, firebaseMessaging, m6, h6);
            }
        });
    }

    static boolean h() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    private void j(f0 f0Var) {
        synchronized (this.f13870e) {
            try {
                String strE = f0Var.e();
                if (this.f13870e.containsKey(strE)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f13870e.get(strE);
                    C2125k c2125k = (C2125k) arrayDeque.poll();
                    if (c2125k != null) {
                        c2125k.c(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f13870e.remove(strE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o() {
        if (i()) {
            return;
        }
        s(0L);
    }

    boolean g() {
        return this.f13873h.c() != null;
    }

    synchronized boolean i() {
        return this.f13872g;
    }

    boolean k(f0 f0Var) throws IOException {
        try {
            String strB = f0Var.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    e(f0Var.c());
                    if (!h()) {
                        return true;
                    }
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + f0Var.c() + " succeeded.");
                    return true;
                }
            } else if (strB.equals("S")) {
                d(f0Var.c());
                if (!h()) {
                    return true;
                }
                Log.d("FirebaseMessaging", "Subscribe to topic: " + f0Var.c() + " succeeded.");
                return true;
            }
            if (!h()) {
                return true;
            }
            Log.d("FirebaseMessaging", "Unknown topic operation" + f0Var + ".");
            return true;
        } catch (IOException e6) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e6.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e6.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e6.getMessage())) {
                if (e6.getMessage() != null) {
                    throw e6;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e6.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    void l(Runnable runnable, long j6) {
        this.f13871f.schedule(runnable, j6, TimeUnit.SECONDS);
    }

    AbstractC2124j m(f0 f0Var) {
        this.f13873h.a(f0Var);
        C2125k c2125k = new C2125k();
        b(f0Var, c2125k);
        return c2125k.a();
    }

    synchronized void n(boolean z6) {
        this.f13872g = z6;
    }

    void p() {
        if (g()) {
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2124j q(String str) {
        AbstractC2124j abstractC2124jM = m(f0.f(str));
        p();
        return abstractC2124jM;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (h() == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        android.util.Log.d("FirebaseMessaging", "topic sync succeeded");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean r() {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            com.google.firebase.messaging.g0 r0 = r2.f13873h     // Catch: java.lang.Throwable -> L17
            com.google.firebase.messaging.f0 r0 = r0.c()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L1c
            boolean r0 = h()     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L19
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r1 = "topic sync succeeded"
            android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = move-exception
            goto L2e
        L19:
            r0 = 1
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return r0
        L1c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            boolean r1 = r2.k(r0)
            if (r1 != 0) goto L25
            r0 = 0
            return r0
        L25:
            com.google.firebase.messaging.g0 r1 = r2.f13873h
            r1.e(r0)
            r2.j(r0)
            goto L0
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.i0.r():boolean");
    }

    void s(long j6) {
        l(new j0(this, this.f13866a, this.f13867b, Math.min(Math.max(30L, 2 * j6), f13865i)), j6);
        n(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2124j t(String str) {
        AbstractC2124j abstractC2124jM = m(f0.g(str));
        p();
        return abstractC2124jM;
    }
}
