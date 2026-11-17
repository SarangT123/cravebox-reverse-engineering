package a4;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0510b {
    private static int a(long j6) {
        int i6 = (int) j6;
        if (i6 == j6) {
            return i6;
        }
        throw new IllegalArgumentException(j6 + " cannot be cast to int without changing its value.");
    }

    static int b(int i6, boolean z6) {
        if (i6 == 0) {
            return 0;
        }
        if (!z6) {
            return (((i6 - 1) / 3) + 1) << 2;
        }
        int i7 = (i6 / 3) << 2;
        int i8 = i6 % 3;
        return i8 == 0 ? i7 : i7 + i8 + 1;
    }

    public static byte[] c(String str) {
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        byte[] bytes = str.getBytes(AbstractC0514f.f6560a);
        int length = bytes.length;
        byte[] bArr = new byte[a((length * 6) >> 3)];
        int i6 = 0;
        int i7 = 0;
        while (i6 < bytes.length) {
            int i8 = 0;
            int i9 = 0;
            while (i8 < 4 && i6 < length) {
                int i10 = i6 + 1;
                int iD = d(bytes[i6]);
                if (iD >= 0) {
                    i9 |= iD << (18 - (i8 * 6));
                    i8++;
                }
                i6 = i10;
            }
            if (i8 >= 2) {
                int i11 = i7 + 1;
                bArr[i7] = (byte) (i9 >> 16);
                if (i8 >= 3) {
                    int i12 = i7 + 2;
                    bArr[i11] = (byte) (i9 >> 8);
                    if (i8 >= 4) {
                        i7 += 3;
                        bArr[i12] = (byte) i9;
                    } else {
                        i7 = i12;
                    }
                } else {
                    i7 = i11;
                }
            }
        }
        return Arrays.copyOf(bArr, i7);
    }

    static int d(byte b6) {
        int i6 = i(b6, 64) & j(b6, 91);
        int i7 = i(b6, 96) & j(b6, 123);
        int i8 = i(b6, 47) & j(b6, 58);
        int iH = h(b6, 45) | h(b6, 43);
        int iH2 = h(b6, 47) | h(b6, 95);
        return k(i8, b6 + 4, 0) | k(i6, b6 - 65, 0) | k(i7, b6 - 71, 0) | k(iH, 62, 0) | k(iH2, 63, 0) | k(i6 | i7 | i8 | iH | iH2, 0, -1);
    }

    static byte e(int i6) {
        int iJ = j(i6, 26);
        int i7 = i(i6, 25) & j(i6, 52);
        return (byte) (k(i(i6, 51) & j(i6, 62), i6 - 4, 0) | k(iJ, i6 + 65, 0) | k(i7, i6 + 71, 0) | k(h(i6, 62), 43, 0) | k(h(i6, 63), 47, 0));
    }

    static byte f(int i6) {
        int iJ = j(i6, 26);
        int i7 = i(i6, 25) & j(i6, 52);
        return (byte) (k(i(i6, 51) & j(i6, 62), i6 - 4, 0) | k(iJ, i6 + 65, 0) | k(i7, i6 + 71, 0) | k(h(i6, 62), 45, 0) | k(h(i6, 63), 95, 0));
    }

    public static String g(byte[] bArr, boolean z6) {
        int length = bArr != null ? bArr.length : 0;
        if (length == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        int i6 = (length / 3) * 3;
        int iB = b(length, z6);
        byte[] bArr2 = new byte[iB];
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            int i9 = i7 + 2;
            int i10 = ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7] & 255) << 16);
            i7 += 3;
            int i11 = i10 | (bArr[i9] & 255);
            if (z6) {
                bArr2[i8] = f((i11 >>> 18) & 63);
                bArr2[i8 + 1] = f((i11 >>> 12) & 63);
                int i12 = i8 + 3;
                bArr2[i8 + 2] = f((i11 >>> 6) & 63);
                i8 += 4;
                bArr2[i12] = f(i11 & 63);
            } else {
                bArr2[i8] = e((i11 >>> 18) & 63);
                bArr2[i8 + 1] = e((i11 >>> 12) & 63);
                int i13 = i8 + 3;
                bArr2[i8 + 2] = e((i11 >>> 6) & 63);
                i8 += 4;
                bArr2[i13] = e(i11 & 63);
            }
        }
        int i14 = length - i6;
        if (i14 > 0) {
            int i15 = ((bArr[i6] & 255) << 10) | (i14 == 2 ? (bArr[length - 1] & 255) << 2 : 0);
            if (!z6) {
                bArr2[iB - 4] = e(i15 >> 12);
                bArr2[iB - 3] = e((i15 >>> 6) & 63);
                bArr2[iB - 2] = i14 == 2 ? e(i15 & 63) : (byte) 61;
                bArr2[iB - 1] = 61;
            } else if (i14 == 2) {
                bArr2[iB - 3] = f(i15 >> 12);
                bArr2[iB - 2] = f((i15 >>> 6) & 63);
                bArr2[iB - 1] = f(i15 & 63);
            } else {
                bArr2[iB - 2] = f(i15 >> 12);
                bArr2[iB - 1] = f((i15 >>> 6) & 63);
            }
        }
        return new String(bArr2, AbstractC0514f.f6560a);
    }

    static int h(int i6, int i7) {
        int i8 = i6 ^ i7;
        return ((~i8) & (i8 - 1)) >>> 63;
    }

    static int i(int i6, int i7) {
        return (int) ((i7 - i6) >>> 63);
    }

    static int j(int i6, int i7) {
        return (int) ((i6 - i7) >>> 63);
    }

    static int k(int i6, int i7, int i8) {
        return ((i6 - 1) & (i8 ^ i7)) ^ i7;
    }
}
