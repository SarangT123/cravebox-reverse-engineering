package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.j6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1206j6 implements u2.z {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.E0 f13023a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f13024b;

    C1206j6(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.E0 e02) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f13024b = appMeasurementDynamiteService;
        this.f13023a = e02;
    }

    @Override // u2.z
    public final void a(String str, String str2, Bundle bundle, long j6) {
        try {
            this.f13023a.k(str, str2, bundle, j6);
        } catch (RemoteException e6) {
            X2 x22 = this.f13024b.f12255a;
            if (x22 != null) {
                x22.a().r().b("Event interceptor threw exception", e6);
            }
        }
    }
}
