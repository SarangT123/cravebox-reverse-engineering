package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.m5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1227m5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC1255q5 f13067m;

    RunnableC1227m5(ServiceConnectionC1255q5 serviceConnectionC1255q5) {
        Objects.requireNonNull(serviceConnectionC1255q5);
        this.f13067m = serviceConnectionC1255q5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f13067m.f13158c;
        X2 x22 = c1296w5.f12243a;
        Context contextE = x22.e();
        x22.c();
        c1296w5.K(new ComponentName(contextE, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
