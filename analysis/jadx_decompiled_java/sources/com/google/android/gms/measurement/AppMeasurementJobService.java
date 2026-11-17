package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.facebook.react.views.text.TextAttributeProps;
import com.google.android.gms.measurement.internal.D5;
import u2.I;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@TargetApi(TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE)
/* loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements I {

    /* renamed from: m, reason: collision with root package name */
    private D5 f12229m;

    private final D5 d() {
        if (this.f12229m == null) {
            this.f12229m = new D5(this);
        }
        return this.f12229m;
    }

    @Override // u2.I
    public final boolean a(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // u2.I
    public final void c(JobParameters jobParameters, boolean z6) {
        jobFinished(jobParameters, false);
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

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        d().e(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        d();
        D5.j(intent);
        return true;
    }

    @Override // u2.I
    public final void b(Intent intent) {
    }
}
