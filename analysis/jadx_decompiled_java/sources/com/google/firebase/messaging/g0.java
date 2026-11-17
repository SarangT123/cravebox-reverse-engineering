package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class g0 {

    /* renamed from: d, reason: collision with root package name */
    private static WeakReference f13847d;

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f13848a;

    /* renamed from: b, reason: collision with root package name */
    private c0 f13849b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f13850c;

    private g0(SharedPreferences sharedPreferences, Executor executor) {
        this.f13850c = executor;
        this.f13848a = sharedPreferences;
    }

    public static synchronized g0 b(Context context, Executor executor) {
        g0 g0Var;
        try {
            WeakReference weakReference = f13847d;
            g0Var = weakReference != null ? (g0) weakReference.get() : null;
            if (g0Var == null) {
                g0Var = new g0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                g0Var.d();
                f13847d = new WeakReference(g0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return g0Var;
    }

    private synchronized void d() {
        this.f13849b = c0.d(this.f13848a, "topic_operation_queue", ",", this.f13850c);
    }

    synchronized boolean a(f0 f0Var) {
        return this.f13849b.b(f0Var.e());
    }

    synchronized f0 c() {
        return f0.a(this.f13849b.f());
    }

    synchronized boolean e(f0 f0Var) {
        return this.f13849b.g(f0Var.e());
    }
}
