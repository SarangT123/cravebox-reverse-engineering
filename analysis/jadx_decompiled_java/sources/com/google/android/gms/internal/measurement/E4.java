package com.google.android.gms.internal.measurement;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class E4 extends F4 {

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f11475e;

    /* renamed from: f, reason: collision with root package name */
    private final int f11476f;

    /* renamed from: g, reason: collision with root package name */
    private int f11477g;

    E4(byte[] bArr, int i6, int i7) {
        super(null);
        int length = bArr.length;
        if (((length - i7) | i7) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i7)));
        }
        this.f11475e = bArr;
        this.f11477g = 0;
        this.f11476f = i7;
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void A(long j6) throws zzll {
        int i6 = this.f11477g;
        try {
            byte[] bArr = this.f11475e;
            bArr[i6] = (byte) j6;
            bArr[i6 + 1] = (byte) (j6 >> 8);
            bArr[i6 + 2] = (byte) (j6 >> 16);
            bArr[i6 + 3] = (byte) (j6 >> 24);
            bArr[i6 + 4] = (byte) (j6 >> 32);
            bArr[i6 + 5] = (byte) (j6 >> 40);
            bArr[i6 + 6] = (byte) (j6 >> 48);
            bArr[i6 + 7] = (byte) (j6 >> 56);
            this.f11477g = i6 + 8;
        } catch (IndexOutOfBoundsException e6) {
            throw new zzll(i6, this.f11476f, 8, e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void B(byte[] bArr, int i6, int i7) {
        F(bArr, 0, i7);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void C(String str) throws zzll {
        int i6 = this.f11477g;
        try {
            int iE = F4.E(str.length() * 3);
            int iE2 = F4.E(str.length());
            if (iE2 != iE) {
                x(Y5.b(str));
                byte[] bArr = this.f11475e;
                int i7 = this.f11477g;
                this.f11477g = Y5.c(str, bArr, i7, this.f11476f - i7);
                return;
            }
            int i8 = i6 + iE2;
            this.f11477g = i8;
            int iC = Y5.c(str, this.f11475e, i8, this.f11476f - i8);
            this.f11477g = i6;
            x((iC - i6) - iE2);
            this.f11477g = iC;
        } catch (X5 e6) {
            this.f11477g = i6;
            f(str, e6);
        } catch (IndexOutOfBoundsException e7) {
            throw new zzll(e7);
        }
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final int D() {
        return this.f11476f - this.f11477g;
    }

    public final void F(byte[] bArr, int i6, int i7) {
        try {
            System.arraycopy(bArr, 0, this.f11475e, this.f11477g, i7);
            this.f11477g += i7;
        } catch (IndexOutOfBoundsException e6) {
            throw new zzll(this.f11477g, this.f11476f, i7, e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void i(int i6, int i7) throws zzll {
        x((i6 << 3) | i7);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void j(int i6, int i7) throws zzll {
        x(i6 << 3);
        w(i7);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void k(int i6, int i7) throws zzll {
        x(i6 << 3);
        x(i7);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void l(int i6, int i7) throws zzll {
        x((i6 << 3) | 5);
        y(i7);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void m(int i6, long j6) throws zzll {
        x(i6 << 3);
        z(j6);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void n(int i6, long j6) throws zzll {
        x((i6 << 3) | 1);
        A(j6);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void o(int i6, boolean z6) throws zzll {
        x(i6 << 3);
        v(z6 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void p(int i6, String str) throws zzll {
        x((i6 << 3) | 2);
        C(str);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void q(int i6, B4 b42) throws zzll {
        x((i6 << 3) | 2);
        r(b42);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void r(B4 b42) throws zzll {
        x(b42.e());
        b42.i(this);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void s(byte[] bArr, int i6, int i7) throws zzll {
        x(i7);
        F(bArr, 0, i7);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    final void t(int i6, InterfaceC1077t5 interfaceC1077t5, E5 e52) throws zzll {
        x((i6 << 3) | 2);
        x(((AbstractC1029n4) interfaceC1077t5).f(e52));
        e52.h(interfaceC1077t5, this.f11487a);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void u(InterfaceC1077t5 interfaceC1077t5) throws zzll {
        x(interfaceC1077t5.a());
        interfaceC1077t5.c(this);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void v(byte b6) throws zzll {
        int i6 = this.f11477g;
        try {
            int i7 = i6 + 1;
            try {
                this.f11475e[i6] = b6;
                this.f11477g = i7;
            } catch (IndexOutOfBoundsException e6) {
                e = e6;
                i6 = i7;
                throw new zzll(i6, this.f11476f, 1, e);
            }
        } catch (IndexOutOfBoundsException e7) {
            e = e7;
        }
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void w(int i6) throws zzll {
        if (i6 >= 0) {
            x(i6);
        } else {
            z(i6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void x(int i6) throws zzll {
        int i7;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i8 = this.f11477g;
        while ((i6 & (-128)) != 0) {
            try {
                i7 = i8 + 1;
                try {
                    this.f11475e[i8] = (byte) (i6 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    i6 >>>= 7;
                    i8 = i7;
                } catch (IndexOutOfBoundsException e6) {
                    indexOutOfBoundsException = e6;
                    i8 = i7;
                    throw new zzll(i8, this.f11476f, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e7) {
                indexOutOfBoundsException = e7;
                throw new zzll(i8, this.f11476f, 1, indexOutOfBoundsException);
            }
        }
        i7 = i8 + 1;
        this.f11475e[i8] = (byte) i6;
        this.f11477g = i7;
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void y(int i6) throws zzll {
        int i7 = this.f11477g;
        try {
            byte[] bArr = this.f11475e;
            bArr[i7] = (byte) i6;
            bArr[i7 + 1] = (byte) (i6 >> 8);
            bArr[i7 + 2] = (byte) (i6 >> 16);
            bArr[i7 + 3] = (byte) (i6 >> 24);
            this.f11477g = i7 + 4;
        } catch (IndexOutOfBoundsException e6) {
            throw new zzll(i7, this.f11476f, 4, e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final void z(long j6) throws zzll {
        int i6;
        IndexOutOfBoundsException indexOutOfBoundsException;
        boolean z6 = F4.f11485c;
        int i7 = this.f11477g;
        if (!z6 || this.f11476f - i7 < 10) {
            while ((j6 & (-128)) != 0) {
                try {
                    int i8 = i7 + 1;
                    try {
                        this.f11475e[i7] = (byte) (((int) j6) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                        j6 >>>= 7;
                        i7 = i8;
                    } catch (IndexOutOfBoundsException e6) {
                        indexOutOfBoundsException = e6;
                        i7 = i8;
                        throw new zzll(i7, this.f11476f, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e7) {
                    indexOutOfBoundsException = e7;
                }
            }
            i6 = i7 + 1;
            try {
                this.f11475e[i7] = (byte) j6;
            } catch (IndexOutOfBoundsException e8) {
                indexOutOfBoundsException = e8;
                i7 = i6;
                throw new zzll(i7, this.f11476f, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j6 & (-128)) != 0) {
                V5.u(this.f11475e, i7, (byte) (((int) j6) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT));
                j6 >>>= 7;
                i7++;
            }
            i6 = i7 + 1;
            V5.u(this.f11475e, i7, (byte) j6);
        }
        this.f11477g = i6;
    }
}
