package X5;

import W5.AbstractC0429e;
import W5.C0432h;
import W5.H;
import W5.v;
import W5.z;
import java.io.EOFException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f5476a = H.a("0123456789abcdef");

    public static final C0432h.a a(C0432h c0432h, C0432h.a unsafeCursor) {
        m.f(c0432h, "<this>");
        m.f(unsafeCursor, "unsafeCursor");
        C0432h.a aVarG = AbstractC0429e.g(unsafeCursor);
        if (aVarG.f5295m != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarG.f5295m = c0432h;
        aVarG.f5296n = true;
        return aVarG;
    }

    public static final byte[] b() {
        return f5476a;
    }

    public static final boolean c(z segment, int i6, byte[] bytes, int i7, int i8) {
        m.f(segment, "segment");
        m.f(bytes, "bytes");
        int i9 = segment.f5342c;
        byte[] bArr = segment.f5340a;
        while (i7 < i8) {
            if (i6 == i9) {
                segment = segment.f5345f;
                m.c(segment);
                byte[] bArr2 = segment.f5340a;
                bArr = bArr2;
                i6 = segment.f5341b;
                i9 = segment.f5342c;
            }
            if (bArr[i6] != bytes[i7]) {
                return false;
            }
            i6++;
            i7++;
        }
        return true;
    }

    public static final String d(C0432h c0432h, long j6) throws EOFException {
        m.f(c0432h, "<this>");
        if (j6 > 0) {
            long j7 = j6 - 1;
            if (c0432h.Z(j7) == 13) {
                String strB0 = c0432h.B0(j7);
                c0432h.skip(2L);
                return strB0;
            }
        }
        String strB02 = c0432h.B0(j6);
        c0432h.skip(1L);
        return strB02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r19 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int e(W5.C0432h r17, W5.v r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X5.a.e(W5.h, W5.v, boolean):int");
    }

    public static /* synthetic */ int f(C0432h c0432h, v vVar, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return e(c0432h, vVar, z6);
    }
}
