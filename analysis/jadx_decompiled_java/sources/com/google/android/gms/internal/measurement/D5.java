package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class D5 implements InterfaceC1054q5 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1077t5 f11466a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11467b;

    /* renamed from: c, reason: collision with root package name */
    private final Object[] f11468c;

    /* renamed from: d, reason: collision with root package name */
    private final int f11469d;

    D5(InterfaceC1077t5 interfaceC1077t5, String str, Object[] objArr) {
        this.f11466a = interfaceC1077t5;
        this.f11467b = str;
        this.f11468c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f11469d = cCharAt;
            return;
        }
        int i6 = cCharAt & 8191;
        int i7 = 1;
        int i8 = 13;
        while (true) {
            int i9 = i7 + 1;
            char cCharAt2 = str.charAt(i7);
            if (cCharAt2 < 55296) {
                this.f11469d = i6 | (cCharAt2 << i8);
                return;
            } else {
                i6 |= (cCharAt2 & 8191) << i8;
                i8 += 13;
                i7 = i9;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1054q5
    public final boolean a() {
        return (this.f11469d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1054q5
    public final InterfaceC1077t5 b() {
        return this.f11466a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1054q5
    public final int c() {
        int i6 = this.f11469d;
        if ((i6 & 1) != 0) {
            return 1;
        }
        return (i6 & 4) == 4 ? 3 : 2;
    }

    final String d() {
        return this.f11467b;
    }

    final Object[] e() {
        return this.f11468c;
    }
}
