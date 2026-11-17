package F5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: F5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0316b {
    public static final byte a(char c6) {
        if (c6 < '~') {
            return f.f1215c[c6];
        }
        return (byte) 0;
    }

    public static final char b(int i6) {
        if (i6 < 117) {
            return f.f1214b[i6];
        }
        return (char) 0;
    }

    public static final String c(byte b6) {
        return b6 == 1 ? "quotation mark '\"'" : b6 == 2 ? "string escape sequence '\\'" : b6 == 4 ? "comma ','" : b6 == 5 ? "colon ':'" : b6 == 6 ? "start of the object '{'" : b6 == 7 ? "end of the object '}'" : b6 == 8 ? "start of the array '['" : b6 == 9 ? "end of the array ']'" : b6 == 10 ? "end of the input" : b6 == 127 ? "invalid token" : "valid token";
    }
}
