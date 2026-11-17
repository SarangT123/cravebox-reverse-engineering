package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.r4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC1060r4 {

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f12157a = 100;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f12158b = 0;

    static int a(byte[] bArr, int i6, C1053q4 c1053q4) {
        int i7 = i6 + 1;
        byte b6 = bArr[i6];
        if (b6 < 0) {
            return b(b6, bArr, i7, c1053q4);
        }
        c1053q4.f12143a = b6;
        return i7;
    }

    static int b(int i6, byte[] bArr, int i7, C1053q4 c1053q4) {
        byte b6 = bArr[i7];
        int i8 = i7 + 1;
        int i9 = i6 & 127;
        if (b6 >= 0) {
            c1053q4.f12143a = i9 | (b6 << 7);
            return i8;
        }
        int i10 = i9 | ((b6 & 127) << 7);
        int i11 = i7 + 2;
        byte b7 = bArr[i8];
        if (b7 >= 0) {
            c1053q4.f12143a = i10 | (b7 << 14);
            return i11;
        }
        int i12 = i10 | ((b7 & 127) << 14);
        int i13 = i7 + 3;
        byte b8 = bArr[i11];
        if (b8 >= 0) {
            c1053q4.f12143a = i12 | (b8 << 21);
            return i13;
        }
        int i14 = i12 | ((b8 & 127) << 21);
        int i15 = i7 + 4;
        byte b9 = bArr[i13];
        if (b9 >= 0) {
            c1053q4.f12143a = i14 | (b9 << 28);
            return i15;
        }
        int i16 = i14 | ((b9 & 127) << 28);
        while (true) {
            int i17 = i15 + 1;
            if (bArr[i15] >= 0) {
                c1053q4.f12143a = i16;
                return i17;
            }
            i15 = i17;
        }
    }

    static int c(byte[] bArr, int i6, C1053q4 c1053q4) {
        long j6 = bArr[i6];
        int i7 = i6 + 1;
        if (j6 >= 0) {
            c1053q4.f12144b = j6;
            return i7;
        }
        int i8 = i6 + 2;
        byte b6 = bArr[i7];
        long j7 = (j6 & 127) | ((b6 & 127) << 7);
        int i9 = 7;
        while (b6 < 0) {
            int i10 = i8 + 1;
            i9 += 7;
            j7 |= (r10 & 127) << i9;
            b6 = bArr[i8];
            i8 = i10;
        }
        c1053q4.f12144b = j7;
        return i8;
    }

    static int d(byte[] bArr, int i6) {
        int i7 = bArr[i6] & 255;
        int i8 = bArr[i6 + 1] & 255;
        int i9 = bArr[i6 + 2] & 255;
        return ((bArr[i6 + 3] & 255) << 24) | (i8 << 8) | i7 | (i9 << 16);
    }

    static long e(byte[] bArr, int i6) {
        return (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48) | ((bArr[i6 + 7] & 255) << 56);
    }

    static int f(byte[] bArr, int i6, C1053q4 c1053q4) throws zzmr {
        int i7;
        int iA = a(bArr, i6, c1053q4);
        int i8 = c1053q4.f12143a;
        if (i8 < 0) {
            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i8 == 0) {
            c1053q4.f12145c = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            return iA;
        }
        int i9 = Y5.f11800a;
        int length = bArr.length;
        if ((((length - iA) - i8) | iA | i8) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iA), Integer.valueOf(i8)));
        }
        int i10 = iA + i8;
        char[] cArr = new char[i8];
        int i11 = 0;
        while (iA < i10) {
            byte b6 = bArr[iA];
            if (!W5.a(b6)) {
                break;
            }
            iA++;
            cArr[i11] = (char) b6;
            i11++;
        }
        int i12 = i11;
        while (iA < i10) {
            int i13 = iA + 1;
            byte b7 = bArr[iA];
            if (W5.a(b7)) {
                cArr[i12] = (char) b7;
                i12++;
                iA = i13;
                while (iA < i10) {
                    byte b8 = bArr[iA];
                    if (W5.a(b8)) {
                        iA++;
                        cArr[i12] = (char) b8;
                        i12++;
                    }
                }
            } else {
                if (b7 < -32) {
                    if (i13 >= i10) {
                        throw new zzmr("Protocol message had invalid UTF-8.");
                    }
                    i7 = i12 + 1;
                    iA += 2;
                    W5.b(b7, bArr[i13], cArr, i12);
                } else if (b7 < -16) {
                    if (i13 >= i10 - 1) {
                        throw new zzmr("Protocol message had invalid UTF-8.");
                    }
                    i7 = i12 + 1;
                    int i14 = iA + 2;
                    iA += 3;
                    W5.c(b7, bArr[i13], bArr[i14], cArr, i12);
                } else {
                    if (i13 >= i10 - 2) {
                        throw new zzmr("Protocol message had invalid UTF-8.");
                    }
                    byte b9 = bArr[i13];
                    int i15 = iA + 3;
                    byte b10 = bArr[iA + 2];
                    iA += 4;
                    W5.d(b7, b9, b10, bArr[i15], cArr, i12);
                    i12 += 2;
                }
                i12 = i7;
            }
        }
        c1053q4.f12145c = new String(cArr, 0, i12);
        return i10;
    }

    static int g(byte[] bArr, int i6, C1053q4 c1053q4) throws zzmr {
        int iA = a(bArr, i6, c1053q4);
        int i7 = c1053q4.f12143a;
        if (i7 < 0) {
            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i7 > bArr.length - iA) {
            throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i7 == 0) {
            c1053q4.f12145c = B4.f11440n;
            return iA;
        }
        c1053q4.f12145c = B4.m(bArr, iA, i7);
        return iA + i7;
    }

    static int h(E5 e52, byte[] bArr, int i6, int i7, C1053q4 c1053q4) throws zzmr {
        Object objA = e52.a();
        int iJ = j(objA, e52, bArr, i6, i7, c1053q4);
        e52.f(objA);
        c1053q4.f12145c = objA;
        return iJ;
    }

    static int i(E5 e52, byte[] bArr, int i6, int i7, int i8, C1053q4 c1053q4) throws zzmr {
        Object objA = e52.a();
        int iK = k(objA, e52, bArr, i6, i7, i8, c1053q4);
        e52.f(objA);
        c1053q4.f12145c = objA;
        return iK;
    }

    static int j(Object obj, E5 e52, byte[] bArr, int i6, int i7, C1053q4 c1053q4) throws zzmr {
        int iB = i6 + 1;
        int i8 = bArr[i6];
        if (i8 < 0) {
            iB = b(i8, bArr, iB, c1053q4);
            i8 = c1053q4.f12143a;
        }
        int i9 = iB;
        if (i8 < 0 || i8 > i7 - i9) {
            throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i10 = c1053q4.f12147e + 1;
        c1053q4.f12147e = i10;
        q(i10);
        int i11 = i9 + i8;
        e52.g(obj, bArr, i9, i11, c1053q4);
        c1053q4.f12147e--;
        c1053q4.f12145c = obj;
        return i11;
    }

    static int k(Object obj, E5 e52, byte[] bArr, int i6, int i7, int i8, C1053q4 c1053q4) throws zzmr {
        int i9 = c1053q4.f12147e + 1;
        c1053q4.f12147e = i9;
        q(i9);
        int iA = ((C1101w5) e52).A(obj, bArr, i6, i7, i8, c1053q4);
        c1053q4.f12147e--;
        c1053q4.f12145c = obj;
        return iA;
    }

    static int l(int i6, byte[] bArr, int i7, int i8, InterfaceC0925b5 interfaceC0925b5, C1053q4 c1053q4) {
        W4 w42 = (W4) interfaceC0925b5;
        int iA = a(bArr, i7, c1053q4);
        w42.f(c1053q4.f12143a);
        while (iA < i8) {
            int iA2 = a(bArr, iA, c1053q4);
            if (i6 != c1053q4.f12143a) {
                break;
            }
            iA = a(bArr, iA2, c1053q4);
            w42.f(c1053q4.f12143a);
        }
        return iA;
    }

    static int m(byte[] bArr, int i6, InterfaceC0925b5 interfaceC0925b5, C1053q4 c1053q4) throws zzmr {
        W4 w42 = (W4) interfaceC0925b5;
        int iA = a(bArr, i6, c1053q4);
        int i7 = c1053q4.f12143a + iA;
        while (iA < i7) {
            iA = a(bArr, iA, c1053q4);
            w42.f(c1053q4.f12143a);
        }
        if (iA == i7) {
            return iA;
        }
        throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int n(E5 e52, int i6, byte[] bArr, int i7, int i8, InterfaceC0925b5 interfaceC0925b5, C1053q4 c1053q4) throws zzmr {
        int iH = h(e52, bArr, i7, i8, c1053q4);
        interfaceC0925b5.add(c1053q4.f12145c);
        while (iH < i8) {
            int iA = a(bArr, iH, c1053q4);
            if (i6 != c1053q4.f12143a) {
                break;
            }
            iH = h(e52, bArr, iA, i8, c1053q4);
            interfaceC0925b5.add(c1053q4.f12145c);
        }
        return iH;
    }

    static int o(int i6, byte[] bArr, int i7, int i8, P5 p52, C1053q4 c1053q4) throws zzmr {
        if ((i6 >>> 3) == 0) {
            throw new zzmr("Protocol message contained an invalid tag (zero).");
        }
        int i9 = i6 & 7;
        if (i9 == 0) {
            int iC = c(bArr, i7, c1053q4);
            p52.j(i6, Long.valueOf(c1053q4.f12144b));
            return iC;
        }
        if (i9 == 1) {
            p52.j(i6, Long.valueOf(e(bArr, i7)));
            return i7 + 8;
        }
        if (i9 == 2) {
            int iA = a(bArr, i7, c1053q4);
            int i10 = c1053q4.f12143a;
            if (i10 < 0) {
                throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i10 > bArr.length - iA) {
                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i10 == 0) {
                p52.j(i6, B4.f11440n);
            } else {
                p52.j(i6, B4.m(bArr, iA, i10));
            }
            return iA + i10;
        }
        if (i9 != 3) {
            if (i9 != 5) {
                throw new zzmr("Protocol message contained an invalid tag (zero).");
            }
            p52.j(i6, Integer.valueOf(d(bArr, i7)));
            return i7 + 4;
        }
        int i11 = (i6 & (-8)) | 4;
        P5 p5B = P5.b();
        int i12 = c1053q4.f12147e + 1;
        c1053q4.f12147e = i12;
        q(i12);
        int i13 = 0;
        while (true) {
            if (i7 >= i8) {
                break;
            }
            int iA2 = a(bArr, i7, c1053q4);
            int i14 = c1053q4.f12143a;
            if (i14 == i11) {
                i13 = i14;
                i7 = iA2;
                break;
            }
            i7 = o(i14, bArr, iA2, i8, p5B, c1053q4);
            i13 = i14;
        }
        c1053q4.f12147e--;
        if (i7 > i8 || i13 != i11) {
            throw new zzmr("Failed to parse the message.");
        }
        p52.j(i6, p5B);
        return i7;
    }

    static int p(int i6, byte[] bArr, int i7, int i8, C1053q4 c1053q4) throws zzmr {
        if ((i6 >>> 3) == 0) {
            throw new zzmr("Protocol message contained an invalid tag (zero).");
        }
        int i9 = i6 & 7;
        if (i9 == 0) {
            return c(bArr, i7, c1053q4);
        }
        if (i9 == 1) {
            return i7 + 8;
        }
        if (i9 == 2) {
            return a(bArr, i7, c1053q4) + c1053q4.f12143a;
        }
        if (i9 != 3) {
            if (i9 == 5) {
                return i7 + 4;
            }
            throw new zzmr("Protocol message contained an invalid tag (zero).");
        }
        int i10 = (i6 & (-8)) | 4;
        int i11 = 0;
        while (i7 < i8) {
            i7 = a(bArr, i7, c1053q4);
            i11 = c1053q4.f12143a;
            if (i11 == i10) {
                break;
            }
            i7 = p(i11, bArr, i7, i8, c1053q4);
        }
        if (i7 > i8 || i11 != i10) {
            throw new zzmr("Failed to parse the message.");
        }
        return i7;
    }

    private static void q(int i6) throws zzmr {
        if (i6 >= f12157a) {
            throw new zzmr("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
