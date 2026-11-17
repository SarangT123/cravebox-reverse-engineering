package F5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f1255a;

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f1256b;

    static {
        String[] strArr = new String[93];
        for (int i6 = 0; i6 < 32; i6++) {
            strArr[i6] = "\\u" + c(i6 >> 12) + c(i6 >> 8) + c(i6 >> 4) + c(i6);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f1255a = strArr;
        byte[] bArr = new byte[93];
        for (int i7 = 0; i7 < 32; i7++) {
            bArr[i7] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        f1256b = bArr;
    }

    public static final byte[] a() {
        return f1256b;
    }

    public static final String[] b() {
        return f1255a;
    }

    private static final char c(int i6) {
        int i7 = i6 & 15;
        return (char) (i7 < 10 ? i7 + 48 : i7 + 87);
    }
}
