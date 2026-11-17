package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class W6 implements V6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f11781a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC0978h4 f11782b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC0978h4 f11783c;

    /* renamed from: d, reason: collision with root package name */
    public static final AbstractC0978h4 f11784d;

    /* renamed from: e, reason: collision with root package name */
    public static final AbstractC0978h4 f11785e;

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC0978h4 f11786f;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        f11781a = c0924b4B.d("measurement.test.boolean_flag", false);
        f11782b = c0924b4B.c("measurement.test.cached_long_flag", -1L);
        f11783c = c0924b4B.e("measurement.test.double_flag", -3.0d);
        f11784d = c0924b4B.c("measurement.test.int_flag", -2L);
        f11785e = c0924b4B.c("measurement.test.long_flag", -1L);
        f11786f = c0924b4B.f("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.V6
    public final boolean a() {
        return ((Boolean) f11781a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.V6
    public final long b() {
        return ((Long) f11782b.d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.V6
    public final double c() {
        return ((Double) f11783c.d()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.V6
    public final long d() {
        return ((Long) f11784d.d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.V6
    public final long e() {
        return ((Long) f11785e.d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.V6
    public final String f() {
        return (String) f11786f.d();
    }
}
