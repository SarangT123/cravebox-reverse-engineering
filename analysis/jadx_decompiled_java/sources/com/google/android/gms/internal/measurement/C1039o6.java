package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.o6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1039o6 implements InterfaceC1031n6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f12118a;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        c0924b4B.d("measurement.client.3p_consent_state_v1", true);
        f12118a = c0924b4B.c("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1031n6
    public final long a() {
        return ((Long) f12118a.d()).longValue();
    }
}
