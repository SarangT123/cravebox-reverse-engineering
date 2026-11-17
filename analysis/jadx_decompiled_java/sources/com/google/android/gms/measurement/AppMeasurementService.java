package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.measurement.internal.D5;
import u2.I;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class AppMeasurementService extends Service implements I {

    /* renamed from: m, reason: collision with root package name */
    private D5 f12231m;

    private final D5 d() {
        if (this.f12231m == null) {
            this.f12231m = new D5(this);
        }
        return this.f12231m;
    }

    @Override // u2.I
    public final boolean a(int i6) {
        return stopSelfResult(i6);
    }

    @Override // u2.I
    public final void b(Intent intent) {
        I.a.b(intent);
    }

    @Override // u2.I
    public final void c(JobParameters jobParameters, boolean z6) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return d().d(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        d().a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        d().b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        d();
        D5.i(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        d().c(intent, i6, i7);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        d();
        D5.j(intent);
        return true;
    }
}
