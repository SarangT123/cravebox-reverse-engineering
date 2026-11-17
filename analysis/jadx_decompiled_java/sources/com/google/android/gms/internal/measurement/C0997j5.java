package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.j5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0997j5 implements InterfaceC1061r5 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1061r5[] f11979a;

    C0997j5(InterfaceC1061r5... interfaceC1061r5Arr) {
        this.f11979a = interfaceC1061r5Arr;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1061r5
    public final boolean a(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            if (this.f11979a[i6].a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1061r5
    public final InterfaceC1054q5 b(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            InterfaceC1061r5 interfaceC1061r5 = this.f11979a[i6];
            if (interfaceC1061r5.a(cls)) {
                return interfaceC1061r5.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
