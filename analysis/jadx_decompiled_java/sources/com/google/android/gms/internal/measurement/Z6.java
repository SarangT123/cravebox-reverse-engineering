package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Z6 implements Y6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f11824a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC0978h4 f11825b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC0978h4 f11826c;

    /* renamed from: d, reason: collision with root package name */
    public static final AbstractC0978h4 f11827d;

    /* renamed from: e, reason: collision with root package name */
    public static final AbstractC0978h4 f11828e;

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC0978h4 f11829f;

    /* renamed from: g, reason: collision with root package name */
    public static final AbstractC0978h4 f11830g;

    /* renamed from: h, reason: collision with root package name */
    public static final AbstractC0978h4 f11831h;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        c0924b4B.d("measurement.rb.attribution.ad_campaign_info", true);
        c0924b4B.d("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        f11824a = c0924b4B.d("measurement.rb.attribution.client2", true);
        f11825b = c0924b4B.d("measurement.rb.attribution.followup1.service", false);
        c0924b4B.d("measurement.rb.attribution.client.get_trigger_uris_async", true);
        f11826c = c0924b4B.d("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        c0924b4B.d("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f11827d = c0924b4B.d("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        f11828e = c0924b4B.d("measurement.rb.attribution.retry_disposition", false);
        f11829f = c0924b4B.d("measurement.rb.attribution.service", true);
        f11830g = c0924b4B.d("measurement.rb.attribution.enable_trigger_redaction", true);
        f11831h = c0924b4B.d("measurement.rb.attribution.uuid_generation", true);
        c0924b4B.c("measurement.id.rb.attribution.retry_disposition", 0L);
        c0924b4B.d("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.google.android.gms.internal.measurement.Y6
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.Y6
    public final boolean b() {
        return ((Boolean) f11824a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y6
    public final boolean c() {
        return ((Boolean) f11825b.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y6
    public final boolean d() {
        return ((Boolean) f11826c.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y6
    public final boolean e() {
        return ((Boolean) f11827d.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y6
    public final boolean f() {
        return ((Boolean) f11828e.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y6
    public final boolean g() {
        return ((Boolean) f11830g.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y6
    public final boolean h() {
        return ((Boolean) f11831h.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y6
    public final boolean i() {
        return ((Boolean) f11829f.d()).booleanValue();
    }
}
