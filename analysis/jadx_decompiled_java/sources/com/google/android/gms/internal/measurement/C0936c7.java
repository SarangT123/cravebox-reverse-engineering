package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.c7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0936c7 implements InterfaceC0927b7 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f11872a;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        f11872a = c0924b4B.d("measurement.add_first_launch_logging_timestamp.service", false);
        c0924b4B.c("measurement.id.add_first_launch_logging_timestamp.service", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927b7
    public final boolean a() {
        return ((Boolean) f11872a.d()).booleanValue();
    }
}
