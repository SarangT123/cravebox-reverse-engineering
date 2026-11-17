package W5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class G {
    public static final long a(String str, int i6, int i7) {
        int i8;
        kotlin.jvm.internal.m.f(str, "<this>");
        if (i6 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i6).toString());
        }
        if (i7 < i6) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i7 + " < " + i6).toString());
        }
        if (i7 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i7 + " > " + str.length()).toString());
        }
        long j6 = 0;
        while (i6 < i7) {
            char cCharAt = str.charAt(i6);
            if (cCharAt < 128) {
                j6++;
            } else {
                if (cCharAt < 2048) {
                    i8 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i8 = 3;
                } else {
                    int i9 = i6 + 1;
                    char cCharAt2 = i9 < i7 ? str.charAt(i9) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j6++;
                        i6 = i9;
                    } else {
                        j6 += 4;
                        i6 += 2;
                    }
                }
                j6 += i8;
            }
            i6++;
        }
        return j6;
    }

    public static /* synthetic */ long b(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return a(str, i6, i7);
    }
}
