package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.r6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1062r6 implements InterfaceC1055q6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f12159a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC0978h4 f12160b;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        c0924b4B.d("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        c0924b4B.d("measurement.set_default_event_parameters_with_backfill.service", true);
        c0924b4B.c("measurement.id.set_default_event_parameters.fix_service_request_ordering", 0L);
        f12159a = c0924b4B.d("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f12160b = c0924b4B.d("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        c0924b4B.d("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1055q6
    public final boolean a() {
        return ((Boolean) f12159a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1055q6
    public final boolean b() {
        return ((Boolean) f12160b.d()).booleanValue();
    }
}
