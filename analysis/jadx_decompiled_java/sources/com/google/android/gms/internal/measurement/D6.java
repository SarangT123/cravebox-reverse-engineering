package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class D6 implements C6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f11470a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC0978h4 f11471b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC0978h4 f11472c;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        c0924b4B.d("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f11470a = c0924b4B.d("measurement.audience.refresh_event_count_filters_timestamp", false);
        f11471b = c0924b4B.d("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f11472c = c0924b4B.d("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.C6
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.C6
    public final boolean b() {
        return ((Boolean) f11470a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.C6
    public final boolean c() {
        return ((Boolean) f11471b.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.C6
    public final boolean d() {
        return ((Boolean) f11472c.d()).booleanValue();
    }
}
