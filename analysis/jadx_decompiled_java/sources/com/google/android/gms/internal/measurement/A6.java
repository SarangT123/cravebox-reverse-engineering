package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class A6 implements InterfaceC1126z6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f11434a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC0978h4 f11435b;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        c0924b4B.d("measurement.collection.event_safelist", true);
        f11434a = c0924b4B.d("measurement.service.store_null_safelist", true);
        f11435b = c0924b4B.d("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1126z6
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1126z6
    public final boolean b() {
        return ((Boolean) f11434a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1126z6
    public final boolean c() {
        return ((Boolean) f11435b.d()).booleanValue();
    }
}
