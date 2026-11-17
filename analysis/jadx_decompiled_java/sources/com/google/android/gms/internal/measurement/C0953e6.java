package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.e6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0953e6 implements InterfaceC0944d6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f11901a;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        f11901a = c0924b4B.d("measurement.service.ad_impression.convert_value_to_double", true);
        c0924b4B.d("measurement.service.separate_public_internal_event_blacklisting", true);
        c0924b4B.d("measurement.service.ad_impression", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0944d6
    public final boolean a() {
        return ((Boolean) f11901a.d()).booleanValue();
    }
}
