package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class T6 implements S6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0978h4 f11752a;

    static {
        C0924b4 c0924b4B = new C0924b4(W3.a("com.google.android.gms.measurement")).a().b();
        c0924b4B.d("measurement.sdk.collection.enable_extend_user_property_size", true);
        f11752a = c0924b4B.d("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        c0924b4B.c("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.S6
    public final boolean a() {
        return ((Boolean) f11752a.d()).booleanValue();
    }
}
