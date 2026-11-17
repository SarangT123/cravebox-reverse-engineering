package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class A4 extends AbstractC1124z4 {

    /* renamed from: o, reason: collision with root package name */
    protected final byte[] f11433o;

    A4(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f11433o = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.B4
    public byte c(int i6) {
        return this.f11433o[i6];
    }

    @Override // com.google.android.gms.internal.measurement.B4
    byte d(int i6) {
        return this.f11433o[i6];
    }

    @Override // com.google.android.gms.internal.measurement.B4
    public int e() {
        return this.f11433o.length;
    }

    @Override // com.google.android.gms.internal.measurement.B4
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof B4) || e() != ((B4) obj).e()) {
            return false;
        }
        if (e() == 0) {
            return true;
        }
        if (!(obj instanceof A4)) {
            return obj.equals(this);
        }
        A4 a42 = (A4) obj;
        int iN = n();
        int iN2 = a42.n();
        if (iN != 0 && iN2 != 0 && iN != iN2) {
            return false;
        }
        int iE = e();
        if (iE > a42.e()) {
            int iE2 = e();
            StringBuilder sb = new StringBuilder(String.valueOf(iE).length() + 18 + String.valueOf(iE2).length());
            sb.append("Length too large: ");
            sb.append(iE);
            sb.append(iE2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iE > a42.e()) {
            int iE3 = a42.e();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iE).length() + 27 + String.valueOf(iE3).length());
            sb2.append("Ran off end of other: 0, ");
            sb2.append(iE);
            sb2.append(", ");
            sb2.append(iE3);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.f11433o;
        byte[] bArr2 = a42.f11433o;
        a42.q();
        int i6 = 0;
        int i7 = 0;
        while (i6 < iE) {
            if (bArr[i6] != bArr2[i7]) {
                return false;
            }
            i6++;
            i7++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.B4
    public final B4 f(int i6, int i7) {
        int iO = B4.o(0, i7, e());
        return iO == 0 ? B4.f11440n : new C1100w4(this.f11433o, 0, iO);
    }

    @Override // com.google.android.gms.internal.measurement.B4
    final void i(AbstractC1068s4 abstractC1068s4) {
        ((E4) abstractC1068s4).F(this.f11433o, 0, e());
    }

    @Override // com.google.android.gms.internal.measurement.B4
    protected final int l(int i6, int i7, int i8) {
        return AbstractC0934c5.c(i6, this.f11433o, 0, i8);
    }

    protected int q() {
        return 0;
    }
}
