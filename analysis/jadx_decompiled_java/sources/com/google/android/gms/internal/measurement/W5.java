package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class W5 {
    static /* synthetic */ boolean a(byte b6) {
        return b6 >= 0;
    }

    static /* synthetic */ void b(byte b6, byte b7, char[] cArr, int i6) throws zzmr {
        if (b6 < -62 || e(b7)) {
            throw new zzmr("Protocol message had invalid UTF-8.");
        }
        cArr[i6] = (char) (((b6 & 31) << 6) | (b7 & 63));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void c(byte r2, byte r3, byte r4, char[] r5, int r6) throws com.google.android.gms.internal.measurement.zzmr {
        /*
            boolean r0 = e(r3)
            if (r0 != 0) goto L2c
            r0 = -96
            r1 = -32
            if (r2 != r1) goto Lf
            if (r3 < r0) goto L2c
            r2 = r1
        Lf:
            r1 = -19
            if (r2 != r1) goto L16
            if (r3 >= r0) goto L2c
            r2 = r1
        L16:
            boolean r0 = e(r4)
            if (r0 != 0) goto L2c
            r2 = r2 & 15
            r3 = r3 & 63
            r4 = r4 & 63
            int r2 = r2 << 12
            int r3 = r3 << 6
            r2 = r2 | r3
            r2 = r2 | r4
            char r2 = (char) r2
            r5[r6] = r2
            return
        L2c:
            com.google.android.gms.internal.measurement.zzmr r2 = new com.google.android.gms.internal.measurement.zzmr
            java.lang.String r3 = "Protocol message had invalid UTF-8."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.W5.c(byte, byte, byte, char[], int):void");
    }

    static /* synthetic */ void d(byte b6, byte b7, byte b8, byte b9, char[] cArr, int i6) throws zzmr {
        if (e(b7) || (((b6 << 28) + (b7 + 112)) >> 30) != 0 || e(b8) || e(b9)) {
            throw new zzmr("Protocol message had invalid UTF-8.");
        }
        int i7 = ((b6 & 7) << 18) | ((b7 & 63) << 12) | ((b8 & 63) << 6) | (b9 & 63);
        cArr[i6] = (char) ((i7 >>> 10) + 55232);
        cArr[i6 + 1] = (char) ((i7 & 1023) + 56320);
    }

    private static boolean e(byte b6) {
        return b6 > -65;
    }
}
