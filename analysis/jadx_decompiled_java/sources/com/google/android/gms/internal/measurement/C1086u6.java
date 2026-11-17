package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.u6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1086u6 implements InterfaceC1078t6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f12189a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC0978h4 f12190b;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        f12189a = c0924b4B.d("measurement.set_default_event_parameters_propagate_clear.client.dev", true);
        f12190b = c0924b4B.d("measurement.set_default_event_parameters_propagate_clear.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1078t6
    public final boolean a() {
        return ((Boolean) f12189a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1078t6
    public final boolean b() {
        return ((Boolean) f12190b.d()).booleanValue();
    }
}
