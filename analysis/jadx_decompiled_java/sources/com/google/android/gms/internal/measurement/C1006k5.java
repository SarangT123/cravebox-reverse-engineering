package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.k5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1006k5 implements F5 {

    /* renamed from: b, reason: collision with root package name */
    private static final InterfaceC1061r5 f12004b = new C0988i5();

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1061r5 f12005a;

    public C1006k5() {
        S4 s4C = S4.c();
        int i6 = B5.f11443d;
        C0997j5 c0997j5 = new C0997j5(s4C, f12004b);
        byte[] bArr = AbstractC0934c5.f11869b;
        this.f12005a = c0997j5;
    }

    @Override // com.google.android.gms.internal.measurement.F5
    public final E5 a(Class cls) {
        int i6 = G5.f11503b;
        if (!V4.class.isAssignableFrom(cls)) {
            int i7 = B5.f11443d;
        }
        InterfaceC1054q5 interfaceC1054q5B = this.f12005a.b(cls);
        if (interfaceC1054q5B.a()) {
            int i8 = B5.f11443d;
            return C1109x5.j(G5.a(), M4.a(), interfaceC1054q5B.b());
        }
        int i9 = B5.f11443d;
        return C1101w5.B(cls, interfaceC1054q5B, AbstractC1125z5.a(), AbstractC0961f5.a(), G5.a(), interfaceC1054q5B.c() + (-1) != 1 ? M4.a() : null, AbstractC1046p5.a());
    }
}
