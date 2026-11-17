package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class j0 implements Runnable {

    /* renamed from: r, reason: collision with root package name */
    private static final Object f13876r = new Object();

    /* renamed from: s, reason: collision with root package name */
    private static Boolean f13877s;

    /* renamed from: t, reason: collision with root package name */
    private static Boolean f13878t;

    /* renamed from: m, reason: collision with root package name */
    private final Context f13879m;

    /* renamed from: n, reason: collision with root package name */
    private final M f13880n;

    /* renamed from: o, reason: collision with root package name */
    private final PowerManager.WakeLock f13881o;

    /* renamed from: p, reason: collision with root package name */
    private final i0 f13882p;

    /* renamed from: q, reason: collision with root package name */
    private final long f13883q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private j0 f13884a;

        public a(j0 j0Var) {
            this.f13884a = j0Var;
        }

        public void a() {
            if (j0.j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            j0.this.f13879m.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            try {
                j0 j0Var = this.f13884a;
                if (j0Var == null) {
                    return;
                }
                if (j0Var.i()) {
                    if (j0.j()) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.f13884a.f13882p.l(this.f13884a, 0L);
                    context.unregisterReceiver(this);
                    this.f13884a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    j0(i0 i0Var, Context context, M m6, long j6) {
        this.f13882p = i0Var;
        this.f13879m = context;
        this.f13883q = j6;
        this.f13880n = m6;
        this.f13881o = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    private static String e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    private static boolean f(Context context) {
        boolean zBooleanValue;
        synchronized (f13876r) {
            try {
                Boolean bool = f13878t;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f13878t = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    private static boolean g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z6 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z6 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", e(str));
        }
        return z6;
    }

    private static boolean h(Context context) {
        boolean zBooleanValue;
        synchronized (f13876r) {
            try {
                Boolean bool = f13877s;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f13877s = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean i() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.content.Context r0 = r2.f13879m     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.lang.Throwable -> L12
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L12
            goto L15
        L12:
            r0 = move-exception
            goto L22
        L14:
            r0 = 0
        L15:
            if (r0 == 0) goto L1f
            boolean r0 = r0.isConnected()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            monitor-exit(r2)
            return r0
        L22:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.j0.i():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (h(this.f13879m)) {
            this.f13881o.acquire(AbstractC1322e.f13831a);
        }
        try {
            try {
                try {
                    this.f13882p.n(true);
                    if (!this.f13880n.g()) {
                        this.f13882p.n(false);
                        if (h(this.f13879m)) {
                            try {
                                this.f13881o.release();
                                return;
                            } catch (RuntimeException unused) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (!f(this.f13879m) || i()) {
                        if (this.f13882p.r()) {
                            this.f13882p.n(false);
                        } else {
                            this.f13882p.s(this.f13883q);
                        }
                        if (h(this.f13879m)) {
                            this.f13881o.release();
                            return;
                        }
                        return;
                    }
                    new a(this).a();
                    if (h(this.f13879m)) {
                        try {
                            this.f13881o.release();
                        } catch (RuntimeException unused2) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                } catch (Throwable th) {
                    if (h(this.f13879m)) {
                        try {
                            this.f13881o.release();
                        } catch (RuntimeException unused3) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                    throw th;
                }
            } catch (IOException e6) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e6.getMessage());
                this.f13882p.n(false);
                if (h(this.f13879m)) {
                    this.f13881o.release();
                }
            }
        } catch (RuntimeException unused4) {
            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        }
    }
}
