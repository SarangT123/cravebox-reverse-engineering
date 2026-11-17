package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Q6 implements P6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f11728a;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        c0924b4B.d("measurement.gmscore_feature_tracking", true);
        f11728a = c0924b4B.d("measurement.gmscore_client_telemetry", false);
    }

    @Override // com.google.android.gms.internal.measurement.P6
    public final boolean a() {
        return ((Boolean) f11728a.d()).booleanValue();
    }
}
