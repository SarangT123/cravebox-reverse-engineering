package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class P5 {

    /* renamed from: f, reason: collision with root package name */
    private static final P5 f11717f = new P5(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f11718a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f11719b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f11720c;

    /* renamed from: d, reason: collision with root package name */
    private int f11721d = -1;

    /* renamed from: e, reason: collision with root package name */
    private boolean f11722e;

    private P5(int i6, int[] iArr, Object[] objArr, boolean z6) {
        this.f11718a = i6;
        this.f11719b = iArr;
        this.f11720c = objArr;
        this.f11722e = z6;
    }

    public static P5 a() {
        return f11717f;
    }

    static P5 b() {
        return new P5(0, new int[8], new Object[8], true);
    }

    static P5 c(P5 p52, P5 p53) {
        int i6 = p52.f11718a + p53.f11718a;
        int[] iArrCopyOf = Arrays.copyOf(p52.f11719b, i6);
        System.arraycopy(p53.f11719b, 0, iArrCopyOf, p52.f11718a, p53.f11718a);
        Object[] objArrCopyOf = Arrays.copyOf(p52.f11720c, i6);
        System.arraycopy(p53.f11720c, 0, objArrCopyOf, p52.f11718a, p53.f11718a);
        return new P5(i6, iArrCopyOf, objArrCopyOf, true);
    }

    private final void l(int i6) {
        int[] iArr = this.f11719b;
        if (i6 > iArr.length) {
            int i7 = this.f11718a;
            int i8 = i7 + (i7 / 2);
            if (i8 >= i6) {
                i6 = i8;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f11719b = Arrays.copyOf(iArr, i6);
            this.f11720c = Arrays.copyOf(this.f11720c, i6);
        }
    }

    public final void d() {
        if (this.f11722e) {
            this.f11722e = false;
        }
    }

    final void e() {
        if (!this.f11722e) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof P5)) {
            return false;
        }
        P5 p52 = (P5) obj;
        int i6 = this.f11718a;
        if (i6 == p52.f11718a) {
            int[] iArr = this.f11719b;
            int[] iArr2 = p52.f11719b;
            int i7 = 0;
            while (true) {
                if (i7 >= i6) {
                    Object[] objArr = this.f11720c;
                    Object[] objArr2 = p52.f11720c;
                    int i8 = this.f11718a;
                    for (int i9 = 0; i9 < i8; i9++) {
                        if (objArr[i9].equals(objArr2[i9])) {
                        }
                    }
                    return true;
                }
                if (iArr[i7] != iArr2[i7]) {
                    break;
                }
                i7++;
            }
        }
        return false;
    }

    public final void f(InterfaceC0926b6 interfaceC0926b6) {
        if (this.f11718a != 0) {
            for (int i6 = 0; i6 < this.f11718a; i6++) {
                int i7 = this.f11719b[i6];
                Object obj = this.f11720c[i6];
                int i8 = i7 & 7;
                int i9 = i7 >>> 3;
                if (i8 == 0) {
                    interfaceC0926b6.i(i9, ((Long) obj).longValue());
                } else if (i8 == 1) {
                    interfaceC0926b6.b(i9, ((Long) obj).longValue());
                } else if (i8 == 2) {
                    interfaceC0926b6.a(i9, (B4) obj);
                } else if (i8 == 3) {
                    interfaceC0926b6.o(i9);
                    ((P5) obj).f(interfaceC0926b6);
                    interfaceC0926b6.r(i9);
                } else {
                    if (i8 != 5) {
                        throw new RuntimeException(new zzmq("Protocol message tag had invalid wire type."));
                    }
                    interfaceC0926b6.f(i9, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int g() {
        int i6 = this.f11721d;
        if (i6 != -1) {
            return i6;
        }
        int iE = 0;
        for (int i7 = 0; i7 < this.f11718a; i7++) {
            int i8 = this.f11719b[i7] >>> 3;
            B4 b42 = (B4) this.f11720c[i7];
            int iE2 = F4.E(8);
            int iE3 = F4.E(16) + F4.E(i8);
            int iE4 = F4.E(24);
            int iE5 = b42.e();
            iE += iE2 + iE2 + iE3 + iE4 + F4.E(iE5) + iE5;
        }
        this.f11721d = iE;
        return iE;
    }

    public final int h() {
        int iE;
        int iA;
        int iE2;
        int i6 = this.f11721d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f11718a; i8++) {
            int i9 = this.f11719b[i8];
            int i10 = i9 >>> 3;
            int i11 = i9 & 7;
            if (i11 != 0) {
                if (i11 == 1) {
                    ((Long) this.f11720c[i8]).getClass();
                    iE2 = F4.E(i10 << 3) + 8;
                } else if (i11 == 2) {
                    int i12 = i10 << 3;
                    B4 b42 = (B4) this.f11720c[i8];
                    int iE3 = F4.E(i12);
                    int iE4 = b42.e();
                    iE2 = iE3 + F4.E(iE4) + iE4;
                } else if (i11 == 3) {
                    int iE5 = F4.E(i10 << 3);
                    iE = iE5 + iE5;
                    iA = ((P5) this.f11720c[i8]).h();
                } else {
                    if (i11 != 5) {
                        throw new IllegalStateException(new zzmq("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f11720c[i8]).getClass();
                    iE2 = F4.E(i10 << 3) + 4;
                }
                i7 += iE2;
            } else {
                int i13 = i10 << 3;
                long jLongValue = ((Long) this.f11720c[i8]).longValue();
                iE = F4.E(i13);
                iA = F4.a(jLongValue);
            }
            iE2 = iE + iA;
            i7 += iE2;
        }
        this.f11721d = i7;
        return i7;
    }

    public final int hashCode() {
        int i6 = this.f11718a;
        int i7 = i6 + 527;
        int[] iArr = this.f11719b;
        int iHashCode = 17;
        int i8 = 17;
        for (int i9 = 0; i9 < i6; i9++) {
            i8 = (i8 * 31) + iArr[i9];
        }
        int i10 = ((i7 * 31) + i8) * 31;
        Object[] objArr = this.f11720c;
        int i11 = this.f11718a;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode = (iHashCode * 31) + objArr[i12].hashCode();
        }
        return i10 + iHashCode;
    }

    final void i(StringBuilder sb, int i6) {
        for (int i7 = 0; i7 < this.f11718a; i7++) {
            AbstractC1093v5.b(sb, i6, String.valueOf(this.f11719b[i7] >>> 3), this.f11720c[i7]);
        }
    }

    final void j(int i6, Object obj) {
        e();
        l(this.f11718a + 1);
        int[] iArr = this.f11719b;
        int i7 = this.f11718a;
        iArr[i7] = i6;
        this.f11720c[i7] = obj;
        this.f11718a = i7 + 1;
    }

    final P5 k(P5 p52) {
        if (p52.equals(f11717f)) {
            return this;
        }
        e();
        int i6 = this.f11718a + p52.f11718a;
        l(i6);
        System.arraycopy(p52.f11719b, 0, this.f11719b, this.f11718a, p52.f11718a);
        System.arraycopy(p52.f11720c, 0, this.f11720c, this.f11718a, p52.f11718a);
        this.f11718a = i6;
        return this;
    }
}
