package com.google.firebase.messaging;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.firebase.messaging.n0;
import java.util.concurrent.ExecutorService;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;
import y2.InterfaceC2119e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.firebase.messaging.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractServiceC1326i extends Service {

    /* renamed from: n, reason: collision with root package name */
    private Binder f13860n;

    /* renamed from: p, reason: collision with root package name */
    private int f13862p;

    /* renamed from: m, reason: collision with root package name */
    final ExecutorService f13859m = AbstractC1332o.d();

    /* renamed from: o, reason: collision with root package name */
    private final Object f13861o = new Object();

    /* renamed from: q, reason: collision with root package name */
    private int f13863q = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.google.firebase.messaging.i$a */
    class a implements n0.a {
        a() {
        }

        @Override // com.google.firebase.messaging.n0.a
        public AbstractC2124j a(Intent intent) {
            return AbstractServiceC1326i.this.h(intent);
        }
    }

    public static /* synthetic */ void a(AbstractServiceC1326i abstractServiceC1326i, Intent intent, C2125k c2125k) {
        abstractServiceC1326i.getClass();
        try {
            abstractServiceC1326i.f(intent);
        } finally {
            c2125k.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Intent intent) {
        if (intent != null) {
            l0.c(intent);
        }
        synchronized (this.f13861o) {
            try {
                int i6 = this.f13863q - 1;
                this.f13863q = i6;
                if (i6 == 0) {
                    i(this.f13862p);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC2124j h(final Intent intent) {
        if (g(intent)) {
            return AbstractC2127m.e(null);
        }
        final C2125k c2125k = new C2125k();
        this.f13859m.execute(new Runnable() { // from class: com.google.firebase.messaging.h
            @Override // java.lang.Runnable
            public final void run() {
                AbstractServiceC1326i.a(this.f13851m, intent, c2125k);
            }
        });
        return c2125k.a();
    }

    protected abstract Intent e(Intent intent);

    public abstract void f(Intent intent);

    public boolean g(Intent intent) {
        return false;
    }

    boolean i(int i6) {
        return stopSelfResult(i6);
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.f13860n == null) {
                this.f13860n = new n0(new a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f13860n;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f13859m.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i6, int i7) {
        synchronized (this.f13861o) {
            this.f13862p = i7;
            this.f13863q++;
        }
        Intent intentE = e(intent);
        if (intentE == null) {
            d(intent);
            return 2;
        }
        AbstractC2124j abstractC2124jH = h(intentE);
        if (abstractC2124jH.m()) {
            d(intent);
            return 2;
        }
        abstractC2124jH.b(new androidx.privacysandbox.ads.adservices.measurement.k(), new InterfaceC2119e() { // from class: com.google.firebase.messaging.g
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f13845a.d(intent);
            }
        });
        return 3;
    }
}
