package W5;

import W5.C0432h;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0429e {

    /* renamed from: a, reason: collision with root package name */
    private static final C0432h.a f5278a = new C0432h.a();

    /* renamed from: b, reason: collision with root package name */
    private static final int f5279b = -1234567890;

    public static final boolean a(byte[] a6, int i6, byte[] b6, int i7, int i8) {
        kotlin.jvm.internal.m.f(a6, "a");
        kotlin.jvm.internal.m.f(b6, "b");
        for (int i9 = 0; i9 < i8; i9++) {
            if (a6[i9 + i6] != b6[i9 + i7]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j6, long j7, long j8) {
        if ((j7 | j8) < 0 || j7 > j6 || j6 - j7 < j8) {
            throw new ArrayIndexOutOfBoundsException("size=" + j6 + " offset=" + j7 + " byteCount=" + j8);
        }
    }

    public static final int c() {
        return f5279b;
    }

    public static final C0432h.a d() {
        return f5278a;
    }

    public static final int e(k kVar, int i6) {
        kotlin.jvm.internal.m.f(kVar, "<this>");
        return i6 == f5279b ? kVar.C() : i6;
    }

    public static final int f(byte[] bArr, int i6) {
        kotlin.jvm.internal.m.f(bArr, "<this>");
        return i6 == f5279b ? bArr.length : i6;
    }

    public static final C0432h.a g(C0432h.a unsafeCursor) {
        kotlin.jvm.internal.m.f(unsafeCursor, "unsafeCursor");
        return unsafeCursor == f5278a ? new C0432h.a() : unsafeCursor;
    }

    public static final int h(int i6) {
        return ((i6 & 255) << 24) | (((-16777216) & i6) >>> 24) | ((16711680 & i6) >>> 8) | ((65280 & i6) << 8);
    }

    public static final short i(short s6) {
        return (short) (((s6 & 255) << 8) | ((65280 & s6) >>> 8));
    }

    public static final String j(byte b6) {
        return AbstractC1715h.q(new char[]{X5.b.f()[(b6 >> 4) & 15], X5.b.f()[b6 & 15]});
    }

    public static final String k(int i6) {
        if (i6 == 0) {
            return "0";
        }
        int i7 = 0;
        char[] cArr = {X5.b.f()[(i6 >> 28) & 15], X5.b.f()[(i6 >> 24) & 15], X5.b.f()[(i6 >> 20) & 15], X5.b.f()[(i6 >> 16) & 15], X5.b.f()[(i6 >> 12) & 15], X5.b.f()[(i6 >> 8) & 15], X5.b.f()[(i6 >> 4) & 15], X5.b.f()[i6 & 15]};
        while (i7 < 8 && cArr[i7] == '0') {
            i7++;
        }
        return AbstractC1715h.r(cArr, i7, 8);
    }
}
