package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import h2.ThreadFactoryC1517a;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class e0 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    private final long f13832m;

    /* renamed from: n, reason: collision with root package name */
    private final PowerManager.WakeLock f13833n;

    /* renamed from: o, reason: collision with root package name */
    private final FirebaseMessaging f13834o;

    /* renamed from: p, reason: collision with root package name */
    ExecutorService f13835p = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1517a("firebase-iid-executor"));

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private e0 f13836a;

        /* renamed from: b, reason: collision with root package name */
        private Context f13837b;

        public a(e0 e0Var) {
            this.f13836a = e0Var;
        }

        public void a() {
            if (e0.c()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            e0 e0Var = this.f13836a;
            if (e0Var != null) {
                Context contextB = e0Var.b();
                this.f13837b = contextB;
                contextB.registerReceiver(this, intentFilter);
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            e0 e0Var = this.f13836a;
            if (e0Var != null && e0Var.d()) {
                if (e0.c()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.f13836a.f13834o.r(this.f13836a, 0L);
                Context context2 = this.f13837b;
                if (context2 != null) {
                    context2.unregisterReceiver(this);
                }
                this.f13836a = null;
            }
        }
    }

    public e0(FirebaseMessaging firebaseMessaging, long j6) {
        this.f13834o = firebaseMessaging;
        this.f13832m = j6;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f13833n = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    static boolean c() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    Context b() {
        return this.f13834o.s();
    }

    boolean d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    boolean e() throws IOException {
        try {
            if (this.f13834o.o() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e6) {
            if (!H.i(e6.getMessage())) {
                if (e6.getMessage() != null) {
                    throw e6;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e6.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a0.b().e(b())) {
            this.f13833n.acquire();
        }
        try {
            try {
                this.f13834o.J(true);
                if (!this.f13834o.D()) {
                    this.f13834o.J(false);
                    if (!a0.b().e(b())) {
                        return;
                    }
                } else if (!a0.b().d(b()) || d()) {
                    if (e()) {
                        this.f13834o.J(false);
                    } else {
                        this.f13834o.O(this.f13832m);
                    }
                    if (!a0.b().e(b())) {
                        return;
                    }
                } else {
                    new a(this).a();
                    if (!a0.b().e(b())) {
                        return;
                    }
                }
                this.f13833n.release();
            } catch (IOException e6) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e6.getMessage() + ". Won't retry the operation.");
                this.f13834o.J(false);
                if (a0.b().e(b())) {
                    this.f13833n.release();
                }
            }
        } catch (Throwable th) {
            if (a0.b().e(b())) {
                this.f13833n.release();
            }
            throw th;
        }
    }
}
