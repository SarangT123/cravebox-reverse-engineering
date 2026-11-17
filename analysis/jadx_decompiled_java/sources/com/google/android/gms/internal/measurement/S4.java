package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class S4 implements InterfaceC1061r5 {

    /* renamed from: a, reason: collision with root package name */
    private static final S4 f11747a = new S4();

    private S4() {
    }

    public static S4 c() {
        return f11747a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1061r5
    public final boolean a(Class cls) {
        return V4.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1061r5
    public final InterfaceC1054q5 b(Class cls) {
        if (!V4.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC1054q5) V4.r(cls.asSubclass(V4.class)).D(3, null, null);
        } catch (Exception e6) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e6);
        }
    }
}
