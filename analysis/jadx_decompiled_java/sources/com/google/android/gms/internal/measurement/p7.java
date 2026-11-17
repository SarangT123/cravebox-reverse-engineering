package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p7 implements o7 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f12130a;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        f12130a = c0924b4B.d("measurement.client.sessions.enable_fix_background_engagement", false);
        c0924b4B.d("measurement.client.sessions.enable_pause_engagement_in_background", true);
        c0924b4B.c("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final boolean a() {
        return ((Boolean) f12130a.d()).booleanValue();
    }
}
