package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.w4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1100w4 extends A4 {

    /* renamed from: p, reason: collision with root package name */
    private final int f12196p;

    C1100w4(byte[] bArr, int i6, int i7) {
        super(bArr);
        B4.o(0, i7, bArr.length);
        this.f12196p = i7;
    }

    @Override // com.google.android.gms.internal.measurement.A4, com.google.android.gms.internal.measurement.B4
    public final byte c(int i6) {
        int i7 = this.f12196p;
        if (((i7 - (i6 + 1)) | i6) >= 0) {
            return this.f11433o[i6];
        }
        if (i6 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 11);
            sb.append("Index < 0: ");
            sb.append(i6);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 18 + String.valueOf(i7).length());
        sb2.append("Index > length: ");
        sb2.append(i6);
        sb2.append(", ");
        sb2.append(i7);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.measurement.A4, com.google.android.gms.internal.measurement.B4
    final byte d(int i6) {
        return this.f11433o[i6];
    }

    @Override // com.google.android.gms.internal.measurement.A4, com.google.android.gms.internal.measurement.B4
    public final int e() {
        return this.f12196p;
    }

    @Override // com.google.android.gms.internal.measurement.A4
    protected final int q() {
        return 0;
    }
}
