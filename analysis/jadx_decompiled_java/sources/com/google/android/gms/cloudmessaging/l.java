package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import h2.ThreadFactoryC1517a;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p2.AbstractC1803e;
import y2.AbstractC2124j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    private static l f11325e;

    /* renamed from: a, reason: collision with root package name */
    private final Context f11326a;

    /* renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f11327b;

    /* renamed from: c, reason: collision with root package name */
    private g f11328c = new g(this, null);

    /* renamed from: d, reason: collision with root package name */
    private int f11329d = 1;

    l(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f11327b = scheduledExecutorService;
        this.f11326a = context.getApplicationContext();
    }

    public static synchronized l b(Context context) {
        try {
            if (f11325e == null) {
                AbstractC1803e.a();
                f11325e = new l(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new ThreadFactoryC1517a("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11325e;
    }

    private final synchronized int f() {
        int i6;
        i6 = this.f11329d;
        this.f11329d = i6 + 1;
        return i6;
    }

    private final synchronized AbstractC2124j g(j jVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(jVar.toString()));
            }
            if (!this.f11328c.g(jVar)) {
                g gVar = new g(this, null);
                this.f11328c = gVar;
                gVar.g(jVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return jVar.f11322b.a();
    }

    public final AbstractC2124j c(int i6, Bundle bundle) {
        return g(new i(f(), i6, bundle));
    }

    public final AbstractC2124j d(int i6, Bundle bundle) {
        return g(new k(f(), i6, bundle));
    }
}
