package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;
import u2.InterfaceC1958A;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class A6 implements InterfaceC1958A {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.E0 f12253a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f12254b;

    A6(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.E0 e02) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f12254b = appMeasurementDynamiteService;
        this.f12253a = e02;
    }

    @Override // u2.InterfaceC1958A
    public final void a(String str, String str2, Bundle bundle, long j6) {
        try {
            this.f12253a.k(str, str2, bundle, j6);
        } catch (RemoteException e6) {
            X2 x22 = this.f12254b.f12255a;
            if (x22 != null) {
                x22.a().r().b("Event listener threw exception", e6);
            }
        }
    }
}
