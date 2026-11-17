package com.google.android.gms.measurement.internal;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.EnumC0986i3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class D4 extends AbstractC1170f2 {

    /* renamed from: c, reason: collision with root package name */
    private JobScheduler f12340c;

    public D4(X2 x22) {
        super(x22);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1170f2
    protected final boolean m() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1170f2
    protected final void n() {
        this.f12340c = (JobScheduler) this.f12243a.e().getSystemService("jobscheduler");
    }

    public final void o(long j6) {
        j();
        h();
        JobScheduler jobScheduler = this.f12340c;
        if (jobScheduler != null && jobScheduler.getPendingJob(p()) != null) {
            this.f12243a.a().w().a("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        EnumC0986i3 enumC0986i3Q = q();
        if (enumC0986i3Q != EnumC0986i3.CLIENT_UPLOAD_ELIGIBLE) {
            this.f12243a.a().w().b("[sgtm] Not eligible for Scion upload", enumC0986i3Q.name());
            return;
        }
        X2 x22 = this.f12243a;
        x22.a().w().b("[sgtm] Scheduling Scion upload, millis", Long.valueOf(j6));
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        x22.a().w().b("[sgtm] Scion upload job scheduled with result", ((JobScheduler) AbstractC0733p.l(this.f12340c)).schedule(new JobInfo.Builder(p(), new ComponentName(x22.e(), "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j6).setOverrideDeadline(j6 + j6).setExtras(persistableBundle).build()) == 1 ? "SUCCESS" : "FAILURE");
    }

    final int p() {
        return "measurement-client".concat(String.valueOf(this.f12243a.e().getPackageName())).hashCode();
    }

    final EnumC0986i3 q() {
        j();
        h();
        if (this.f12340c == null) {
            return EnumC0986i3.MISSING_JOB_SCHEDULER;
        }
        X2 x22 = this.f12243a;
        if (!x22.w().P()) {
            return EnumC0986i3.NOT_ENABLED_IN_MANIFEST;
        }
        X2 x23 = this.f12243a;
        return x23.L().u() >= 119000 ? !z6.F(x22.e(), "com.google.android.gms.measurement.AppMeasurementJobService") ? EnumC0986i3.MEASUREMENT_SERVICE_NOT_ENABLED : !x23.J().y() ? EnumC0986i3.NON_PLAY_MODE : EnumC0986i3.CLIENT_UPLOAD_ELIGIBLE : EnumC0986i3.SDK_TOO_OLD;
    }
}
