package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class O3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ InterfaceC1112y0 f12519m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12520n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f12521o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ boolean f12522p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f12523q;

    O3(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1112y0 interfaceC1112y0, String str, String str2, boolean z6) {
        this.f12519m = interfaceC1112y0;
        this.f12520n = str;
        this.f12521o = str2;
        this.f12522p = z6;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f12523q = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12523q.f12255a.J().h0(this.f12519m, this.f12520n, this.f12521o, this.f12522p);
    }
}
