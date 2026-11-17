package androidx.datastore.preferences.protobuf;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    private static final b f8460a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static void h(byte b6, byte b7, byte b8, byte b9, char[] cArr, int i6) throws InvalidProtocolBufferException {
            if (m(b7) || (((b6 << 28) + (b7 + 112)) >> 30) != 0 || m(b8) || m(b9)) {
                throw InvalidProtocolBufferException.d();
            }
            int iR = ((b6 & 7) << 18) | (r(b7) << 12) | (r(b8) << 6) | r(b9);
            cArr[i6] = l(iR);
            cArr[i6 + 1] = q(iR);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void i(byte b6, char[] cArr, int i6) {
            cArr[i6] = (char) b6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void j(byte b6, byte b7, byte b8, char[] cArr, int i6) throws InvalidProtocolBufferException {
            if (m(b7) || ((b6 == -32 && b7 < -96) || ((b6 == -19 && b7 >= -96) || m(b8)))) {
                throw InvalidProtocolBufferException.d();
            }
            cArr[i6] = (char) (((b6 & 15) << 12) | (r(b7) << 6) | r(b8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte b6, byte b7, char[] cArr, int i6) throws InvalidProtocolBufferException {
            if (b6 < -62 || m(b7)) {
                throw InvalidProtocolBufferException.d();
            }
            cArr[i6] = (char) (((b6 & 31) << 6) | r(b7));
        }

        private static char l(int i6) {
            return (char) ((i6 >>> 10) + 55232);
        }

        private static boolean m(byte b6) {
            return b6 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(byte b6) {
            return b6 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean o(byte b6) {
            return b6 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean p(byte b6) {
            return b6 < -32;
        }

        private static char q(int i6) {
            return (char) ((i6 & 1023) + 56320);
        }

        private static int r(byte b6) {
            return b6 & 63;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static abstract class b {
        b() {
        }

        abstract String a(byte[] bArr, int i6, int i7);

        abstract int b(String str, byte[] bArr, int i6, int i7);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends b {
        c() {
        }

        @Override // androidx.datastore.preferences.protobuf.g0.b
        String a(byte[] bArr, int i6, int i7) throws InvalidProtocolBufferException {
            if ((i6 | i7 | ((bArr.length - i6) - i7)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i6), Integer.valueOf(i7)));
            }
            int i8 = i6 + i7;
            char[] cArr = new char[i7];
            int i9 = 0;
            while (i6 < i8) {
                byte b6 = bArr[i6];
                if (!a.n(b6)) {
                    break;
                }
                i6++;
                a.i(b6, cArr, i9);
                i9++;
            }
            int i10 = i9;
            while (i6 < i8) {
                int i11 = i6 + 1;
                byte b7 = bArr[i6];
                if (a.n(b7)) {
                    int i12 = i10 + 1;
                    a.i(b7, cArr, i10);
                    int i13 = i11;
                    while (i13 < i8) {
                        byte b8 = bArr[i13];
                        if (!a.n(b8)) {
                            break;
                        }
                        i13++;
                        a.i(b8, cArr, i12);
                        i12++;
                    }
                    i10 = i12;
                    i6 = i13;
                } else if (a.p(b7)) {
                    if (i11 >= i8) {
                        throw InvalidProtocolBufferException.d();
                    }
                    i6 += 2;
                    a.k(b7, bArr[i11], cArr, i10);
                    i10++;
                } else if (a.o(b7)) {
                    if (i11 >= i8 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int i14 = i6 + 2;
                    i6 += 3;
                    a.j(b7, bArr[i11], bArr[i14], cArr, i10);
                    i10++;
                } else {
                    if (i11 >= i8 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte b9 = bArr[i11];
                    int i15 = i6 + 3;
                    byte b10 = bArr[i6 + 2];
                    i6 += 4;
                    a.h(b7, b9, b10, bArr[i15], cArr, i10);
                    i10 += 2;
                }
            }
            return new String(cArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.g0.b
        int b(String str, byte[] bArr, int i6, int i7) {
            int i8;
            int i9;
            char cCharAt;
            int length = str.length();
            int i10 = i7 + i6;
            int i11 = 0;
            while (i11 < length && (i9 = i11 + i6) < i10 && (cCharAt = str.charAt(i11)) < 128) {
                bArr[i9] = (byte) cCharAt;
                i11++;
            }
            if (i11 == length) {
                return i6 + length;
            }
            int i12 = i6 + i11;
            while (i11 < length) {
                char cCharAt2 = str.charAt(i11);
                if (cCharAt2 < 128 && i12 < i10) {
                    bArr[i12] = (byte) cCharAt2;
                    i12++;
                } else if (cCharAt2 < 2048 && i12 <= i10 - 2) {
                    int i13 = i12 + 1;
                    bArr[i12] = (byte) ((cCharAt2 >>> 6) | 960);
                    i12 += 2;
                    bArr[i13] = (byte) ((cCharAt2 & '?') | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i12 > i10 - 3) {
                        if (i12 > i10 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i8 = i11 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i8)))) {
                                throw new d(i11, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i12);
                        }
                        int i14 = i11 + 1;
                        if (i14 != str.length()) {
                            char cCharAt3 = str.charAt(i14);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i12] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i12 + 1] = (byte) (((codePoint >>> 12) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                                int i15 = i12 + 3;
                                bArr[i12 + 2] = (byte) (((codePoint >>> 6) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                                i12 += 4;
                                bArr[i15] = (byte) ((codePoint & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                                i11 = i14;
                            } else {
                                i11 = i14;
                            }
                        }
                        throw new d(i11 - 1, length);
                    }
                    bArr[i12] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i16 = i12 + 2;
                    bArr[i12 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    i12 += 3;
                    bArr[i16] = (byte) ((cCharAt2 & '?') | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                }
                i11++;
            }
            return i12;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class d extends IllegalArgumentException {
        d(int i6, int i7) {
            super("Unpaired surrogate at index " + i6 + " of " + i7);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class e extends b {
        e() {
        }

        static boolean c() {
            return f0.B() && f0.C();
        }

        @Override // androidx.datastore.preferences.protobuf.g0.b
        String a(byte[] bArr, int i6, int i7) throws InvalidProtocolBufferException {
            Charset charset = AbstractC0604t.f8601b;
            String str = new String(bArr, i6, i7, charset);
            if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i6, i7 + i6))) {
                throw InvalidProtocolBufferException.d();
            }
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.g0.b
        int b(String str, byte[] bArr, int i6, int i7) {
            long j6;
            long j7;
            long j8;
            int i8;
            char cCharAt;
            long j9 = i6;
            long j10 = i7 + j9;
            int length = str.length();
            if (length > i7 || bArr.length - i7 < i6) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length - 1) + " at index " + (i6 + i7));
            }
            int i9 = 0;
            while (true) {
                j6 = 1;
                if (i9 >= length || (cCharAt = str.charAt(i9)) >= 128) {
                    break;
                }
                f0.H(bArr, j9, (byte) cCharAt);
                i9++;
                j9 = 1 + j9;
            }
            if (i9 == length) {
                return (int) j9;
            }
            while (i9 < length) {
                char cCharAt2 = str.charAt(i9);
                if (cCharAt2 < 128 && j9 < j10) {
                    f0.H(bArr, j9, (byte) cCharAt2);
                    j8 = j10;
                    j7 = j6;
                    j9 += j6;
                } else if (cCharAt2 >= 2048 || j9 > j10 - 2) {
                    j7 = j6;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j9 > j10 - 3) {
                        j8 = j10;
                        if (j9 > j8 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i8 = i9 + 1) == length || !Character.isSurrogatePair(cCharAt2, str.charAt(i8)))) {
                                throw new d(i9, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j9);
                        }
                        int i10 = i9 + 1;
                        if (i10 != length) {
                            char cCharAt3 = str.charAt(i10);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                f0.H(bArr, j9, (byte) ((codePoint >>> 18) | 240));
                                f0.H(bArr, j9 + j7, (byte) (((codePoint >>> 12) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT));
                                long j11 = j9 + 3;
                                f0.H(bArr, j9 + 2, (byte) (((codePoint >>> 6) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT));
                                j9 += 4;
                                f0.H(bArr, j11, (byte) ((codePoint & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT));
                                i9 = i10;
                            } else {
                                i9 = i10;
                            }
                        }
                        throw new d(i9 - 1, length);
                    }
                    f0.H(bArr, j9, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j12 = j9 + 2;
                    j8 = j10;
                    f0.H(bArr, j9 + j7, (byte) (((cCharAt2 >>> 6) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT));
                    j9 += 3;
                    f0.H(bArr, j12, (byte) ((cCharAt2 & '?') | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT));
                } else {
                    j7 = j6;
                    long j13 = j9 + j7;
                    f0.H(bArr, j9, (byte) ((cCharAt2 >>> 6) | 960));
                    j9 += 2;
                    f0.H(bArr, j13, (byte) ((cCharAt2 & '?') | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT));
                    j8 = j10;
                }
                i9++;
                j6 = j7;
                j10 = j8;
            }
            return (int) j9;
        }
    }

    static {
        f8460a = (!e.c() || AbstractC0589d.c()) ? new c() : new e();
    }

    static String a(byte[] bArr, int i6, int i7) {
        return f8460a.a(bArr, i6, i7);
    }

    static int b(String str, byte[] bArr, int i6, int i7) {
        return f8460a.b(str, bArr, i6, i7);
    }

    static int c(String str) {
        int length = str.length();
        int i6 = 0;
        while (i6 < length && str.charAt(i6) < 128) {
            i6++;
        }
        int iD = length;
        while (true) {
            if (i6 < length) {
                char cCharAt = str.charAt(i6);
                if (cCharAt >= 2048) {
                    iD += d(str, i6);
                    break;
                }
                iD += (127 - cCharAt) >>> 31;
                i6++;
            } else {
                break;
            }
        }
        if (iD >= length) {
            return iD;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (iD + 4294967296L));
    }

    private static int d(String str, int i6) {
        int length = str.length();
        int i7 = 0;
        while (i6 < length) {
            char cCharAt = str.charAt(i6);
            if (cCharAt < 2048) {
                i7 += (127 - cCharAt) >>> 31;
            } else {
                i7 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(str, i6) < 65536) {
                        throw new d(i6, length);
                    }
                    i6++;
                }
            }
            i6++;
        }
        return i7;
    }
}
