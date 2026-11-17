package m5;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class r extends q {
    public static Integer m(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        return n(str, 10);
    }

    public static final Integer n(String str, int i6) {
        boolean z6;
        int i7;
        int i8;
        kotlin.jvm.internal.m.f(str, "<this>");
        AbstractC1709b.a(i6);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i9 = 0;
        char cCharAt = str.charAt(0);
        int i10 = -2147483647;
        if (kotlin.jvm.internal.m.g(cCharAt, 48) < 0) {
            i7 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z6 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i10 = androidx.customview.widget.a.INVALID_ID;
                z6 = true;
            }
        } else {
            z6 = false;
            i7 = 0;
        }
        int i11 = -59652323;
        while (i7 < length) {
            int iB = AbstractC1709b.b(str.charAt(i7), i6);
            if (iB < 0) {
                return null;
            }
            if ((i9 < i11 && (i11 != -59652323 || i9 < (i11 = i10 / i6))) || (i8 = i9 * i6) < i10 + iB) {
                return null;
            }
            i9 = i8 - iB;
            i7++;
        }
        return z6 ? Integer.valueOf(i9) : Integer.valueOf(-i9);
    }

    public static Long o(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        return p(str, 10);
    }

    public static final Long p(String str, int i6) {
        boolean z6;
        kotlin.jvm.internal.m.f(str, "<this>");
        AbstractC1709b.a(i6);
        int length = str.length();
        Long l6 = null;
        if (length == 0) {
            return null;
        }
        int i7 = 0;
        char cCharAt = str.charAt(0);
        long j6 = -9223372036854775807L;
        if (kotlin.jvm.internal.m.g(cCharAt, 48) < 0) {
            z6 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z6 = false;
                i7 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j6 = Long.MIN_VALUE;
                i7 = 1;
            }
        } else {
            z6 = false;
        }
        long j7 = 0;
        long j8 = -256204778801521550L;
        while (i7 < length) {
            int iB = AbstractC1709b.b(str.charAt(i7), i6);
            if (iB < 0) {
                return l6;
            }
            if (j7 < j8) {
                if (j8 != -256204778801521550L) {
                    return l6;
                }
                j8 = j6 / i6;
                if (j7 < j8) {
                    return l6;
                }
            }
            Long l7 = l6;
            int i8 = i7;
            long j9 = j7 * i6;
            long j10 = iB;
            if (j9 < j6 + j10) {
                return l7;
            }
            j7 = j9 - j10;
            i7 = i8 + 1;
            l6 = l7;
        }
        return z6 ? Long.valueOf(j7) : Long.valueOf(-j7);
    }
}
