package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import com.google.android.gms.internal.measurement.AbstractC1009l0;
import com.google.android.gms.internal.measurement.AbstractC1017m0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class V5 extends AbstractC1142b6 {

    /* renamed from: d, reason: collision with root package name */
    private final AlarmManager f12632d;

    /* renamed from: e, reason: collision with root package name */
    private AbstractC1297x f12633e;

    /* renamed from: f, reason: collision with root package name */
    private Integer f12634f;

    protected V5(q6 q6Var) {
        super(q6Var);
        this.f12632d = (AlarmManager) this.f12243a.e().getSystemService("alarm");
    }

    private final AbstractC1297x o() {
        if (this.f12633e == null) {
            this.f12633e = new U5(this, this.f12642b.g0());
        }
        return this.f12633e;
    }

    private final void p() {
        JobScheduler jobScheduler = (JobScheduler) this.f12243a.e().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(q());
        }
    }

    private final int q() {
        if (this.f12634f == null) {
            this.f12634f = Integer.valueOf("measurement".concat(String.valueOf(this.f12243a.e().getPackageName())).hashCode());
        }
        return this.f12634f.intValue();
    }

    private final PendingIntent r() {
        Context contextE = this.f12243a.e();
        return PendingIntent.getBroadcast(contextE, 0, new Intent().setClassName(contextE, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), AbstractC1009l0.f12009a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1142b6
    protected final boolean l() {
        AlarmManager alarmManager = this.f12632d;
        if (alarmManager != null) {
            alarmManager.cancel(r());
        }
        p();
        return false;
    }

    public final void m(long j6) {
        j();
        X2 x22 = this.f12243a;
        x22.c();
        Context contextE = x22.e();
        if (!z6.j0(contextE)) {
            x22.a().v().a("Receiver not registered/enabled");
        }
        if (!z6.E(contextE, false)) {
            x22.a().v().a("Service not registered/enabled");
        }
        n();
        x22.a().w().b("Scheduling upload, millis", Long.valueOf(j6));
        x22.f().c();
        x22.w();
        if (j6 < Math.max(0L, ((Long) AbstractC1154d2.f12797M.b(null)).longValue()) && !o().c()) {
            o().b(j6);
        }
        x22.c();
        Context contextE2 = x22.e();
        ComponentName componentName = new ComponentName(contextE2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iQ = q();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        AbstractC1017m0.a(contextE2, new JobInfo.Builder(iQ, componentName).setMinimumLatency(j6).setOverrideDeadline(j6 + j6).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }

    public final void n() {
        j();
        this.f12243a.a().w().a("Unscheduling upload");
        AlarmManager alarmManager = this.f12632d;
        if (alarmManager != null) {
            alarmManager.cancel(r());
        }
        o().d();
        p();
    }
}
