package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.C1073t1;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class D5 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f12341a;

    public D5(Context context) {
        AbstractC0733p.l(context);
        this.f12341a = context;
    }

    public static final void i(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    public static final boolean j(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }

    private final void k(q6 q6Var, Runnable runnable) {
        q6Var.b().t(new RunnableC1317z5(this, q6Var, runnable));
    }

    public final void a() {
        Log.v("FA", this.f12341a.getClass().getSimpleName().concat(" is starting up."));
    }

    public final void b() {
        Log.v("FA", this.f12341a.getClass().getSimpleName().concat(" is shutting down."));
    }

    public final int c(final Intent intent, int i6, final int i7) {
        if (intent == null) {
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Context context = this.f12341a;
        X2 x2O = X2.O(context, null, null);
        final C1252q2 c1252q2A = x2O.a();
        String action = intent.getAction();
        x2O.c();
        c1252q2A.w().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i7), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            k(q6.F(context), new Runnable() { // from class: com.google.android.gms.measurement.internal.C5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f12324m.f(i7, c1252q2A, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder d(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC1315z3(q6.F(this.f12341a), null);
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
    }

    public final boolean e(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            String str = (String) AbstractC0733p.l(string);
            q6 q6VarF = q6.F(this.f12341a);
            final C1252q2 c1252q2A = q6VarF.a();
            q6VarF.c();
            c1252q2A.w().b("Local AppMeasurementJobService called. action", str);
            k(q6VarF, new Runnable() { // from class: com.google.android.gms.measurement.internal.A5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f12250m.g(c1252q2A, jobParameters);
                }
            });
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        C1073t1.p(this.f12341a, null).B(new Runnable() { // from class: com.google.android.gms.measurement.internal.B5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f12271m.h(jobParameters);
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void f(int i6, C1252q2 c1252q2, Intent intent) {
        Context context = this.f12341a;
        u2.I i7 = (u2.I) context;
        if (i7.a(i6)) {
            c1252q2.w().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i6));
            X2.O(context, null, null).a().w().a("Completed wakeful intent.");
            i7.b(intent);
        }
    }

    final /* synthetic */ void g(C1252q2 c1252q2, JobParameters jobParameters) {
        c1252q2.w().a("AppMeasurementJobService processed last upload request.");
        ((u2.I) this.f12341a).c(jobParameters, false);
    }

    final /* synthetic */ void h(JobParameters jobParameters) {
        Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        ((u2.I) this.f12341a).c(jobParameters, false);
    }
}
