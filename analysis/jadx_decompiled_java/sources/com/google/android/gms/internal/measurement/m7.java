package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m7 implements l7 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f12106a;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        f12106a = c0924b4B.d("measurement.session_stitching_token_enabled", false);
        c0924b4B.d("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.l7
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.l7
    public final boolean b() {
        return ((Boolean) f12106a.d()).booleanValue();
    }
}
