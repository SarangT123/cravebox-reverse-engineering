package com.google.android.gms.measurement.internal;

import android.os.Handler;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.HandlerC1056r0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC1297x {

    /* renamed from: d, reason: collision with root package name */
    private static volatile Handler f13369d;

    /* renamed from: a, reason: collision with root package name */
    private final C3 f13370a;

    /* renamed from: b, reason: collision with root package name */
    private final Runnable f13371b;

    /* renamed from: c, reason: collision with root package name */
    private volatile long f13372c;

    AbstractC1297x(C3 c32) {
        AbstractC0733p.l(c32);
        this.f13370a = c32;
        this.f13371b = new RunnableC1290w(this, c32);
    }

    private final Handler f() {
        Handler handler;
        if (f13369d != null) {
            return f13369d;
        }
        synchronized (AbstractC1297x.class) {
            try {
                if (f13369d == null) {
                    f13369d = new HandlerC1056r0(this.f13370a.e().getMainLooper());
                }
                handler = f13369d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public abstract void a();

    public final void b(long j6) {
        d();
        if (j6 >= 0) {
            C3 c32 = this.f13370a;
            this.f13372c = c32.f().a();
            if (f().postDelayed(this.f13371b, j6)) {
                return;
            }
            c32.a().o().b("Failed to schedule delayed post. time", Long.valueOf(j6));
        }
    }

    public final boolean c() {
        return this.f13372c != 0;
    }

    final void d() {
        this.f13372c = 0L;
        f().removeCallbacks(this.f13371b);
    }

    final /* synthetic */ void e(long j6) {
        this.f13372c = 0L;
    }
}
