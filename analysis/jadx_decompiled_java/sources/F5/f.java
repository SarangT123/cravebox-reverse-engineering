package F5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f1213a;

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f1214b;

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f1215c;

    static {
        f fVar = new f();
        f1213a = fVar;
        f1214b = new char[117];
        f1215c = new byte[126];
        fVar.f();
        fVar.e();
    }

    private f() {
    }

    private final void a(char c6, char c7) {
        b(c6, c7);
    }

    private final void b(int i6, char c6) {
        if (c6 != 'u') {
            f1214b[c6] = (char) i6;
        }
    }

    private final void c(char c6, byte b6) {
        d(c6, b6);
    }

    private final void d(int i6, byte b6) {
        f1215c[i6] = b6;
    }

    private final void e() {
        for (int i6 = 0; i6 < 33; i6++) {
            d(i6, (byte) 127);
        }
        d(9, (byte) 3);
        d(10, (byte) 3);
        d(13, (byte) 3);
        d(32, (byte) 3);
        c(',', (byte) 4);
        c(':', (byte) 5);
        c('{', (byte) 6);
        c('}', (byte) 7);
        c('[', (byte) 8);
        c(']', (byte) 9);
        c('\"', (byte) 1);
        c('\\', (byte) 2);
    }

    private final void f() {
        for (int i6 = 0; i6 < 32; i6++) {
            b(i6, 'u');
        }
        b(8, 'b');
        b(9, 't');
        b(10, 'n');
        b(12, 'f');
        b(13, 'r');
        a('/', '/');
        a('\"', '\"');
        a('\\', '\\');
    }
}
