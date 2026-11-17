package Z3;

import T3.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.views.text.TextAttributeProps;
import com.nimbusds.jose.shaded.gson.stream.MalformedJsonException;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a implements Closeable {

    /* renamed from: A, reason: collision with root package name */
    private int[] f6477A;

    /* renamed from: m, reason: collision with root package name */
    private final Reader f6478m;

    /* renamed from: u, reason: collision with root package name */
    private long f6486u;

    /* renamed from: v, reason: collision with root package name */
    private int f6487v;

    /* renamed from: w, reason: collision with root package name */
    private String f6488w;

    /* renamed from: x, reason: collision with root package name */
    private int[] f6489x;

    /* renamed from: z, reason: collision with root package name */
    private String[] f6491z;

    /* renamed from: n, reason: collision with root package name */
    private boolean f6479n = false;

    /* renamed from: o, reason: collision with root package name */
    private final char[] f6480o = new char[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];

    /* renamed from: p, reason: collision with root package name */
    private int f6481p = 0;

    /* renamed from: q, reason: collision with root package name */
    private int f6482q = 0;

    /* renamed from: r, reason: collision with root package name */
    private int f6483r = 0;

    /* renamed from: s, reason: collision with root package name */
    private int f6484s = 0;

    /* renamed from: t, reason: collision with root package name */
    int f6485t = 0;

    /* renamed from: y, reason: collision with root package name */
    private int f6490y = 1;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z3.a$a, reason: collision with other inner class name */
    class C0132a extends f {
        C0132a() {
        }

        @Override // T3.f
        public void a(a aVar) throws IOException {
            int iT = aVar.f6485t;
            if (iT == 0) {
                iT = aVar.t();
            }
            if (iT == 13) {
                aVar.f6485t = 9;
                return;
            }
            if (iT == 12) {
                aVar.f6485t = 8;
                return;
            }
            if (iT == 14) {
                aVar.f6485t = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + aVar.y0() + aVar.Y());
        }
    }

    static {
        f.f4538a = new C0132a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f6489x = iArr;
        iArr[0] = 6;
        this.f6491z = new String[32];
        this.f6477A = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f6478m = reader;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
    
        if (W(r14) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
    
        if (r9 != 2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0097, code lost:
    
        if (r10 == 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x009d, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x009f, code lost:
    
        if (r13 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a3, code lost:
    
        if (r11 != 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a5, code lost:
    
        if (r13 != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a7, code lost:
    
        if (r13 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00aa, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ab, code lost:
    
        r19.f6486u = r11;
        r19.f6481p += r8;
        r19.f6485t = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b6, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00b7, code lost:
    
        if (r9 == 2) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ba, code lost:
    
        if (r9 == 4) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bd, code lost:
    
        if (r9 != 7) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c0, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c1, code lost:
    
        r19.f6487v = r8;
        r19.f6485t = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00c7, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c8, code lost:
    
        return r18;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int A0() {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Z3.a.A0():int");
    }

    private void B0(int i6) {
        int i7 = this.f6490y;
        int[] iArr = this.f6489x;
        if (i7 == iArr.length) {
            int i8 = i7 * 2;
            this.f6489x = Arrays.copyOf(iArr, i8);
            this.f6477A = Arrays.copyOf(this.f6477A, i8);
            this.f6491z = (String[]) Arrays.copyOf(this.f6491z, i8);
        }
        int[] iArr2 = this.f6489x;
        int i9 = this.f6490y;
        this.f6490y = i9 + 1;
        iArr2[i9] = i6;
    }

    private char C0() throws IOException {
        int i6;
        if (this.f6481p == this.f6482q && !D(1)) {
            throw J0("Unterminated escape sequence");
        }
        char[] cArr = this.f6480o;
        int i7 = this.f6481p;
        int i8 = i7 + 1;
        this.f6481p = i8;
        char c6 = cArr[i7];
        if (c6 == '\n') {
            this.f6483r++;
            this.f6484s = i8;
            return c6;
        }
        if (c6 == '\"' || c6 == '\'' || c6 == '/' || c6 == '\\') {
            return c6;
        }
        if (c6 == 'b') {
            return '\b';
        }
        if (c6 == 'f') {
            return '\f';
        }
        if (c6 == 'n') {
            return '\n';
        }
        if (c6 == 'r') {
            return '\r';
        }
        if (c6 == 't') {
            return '\t';
        }
        if (c6 != 'u') {
            throw J0("Invalid escape sequence");
        }
        if (i7 + 5 > this.f6482q && !D(4)) {
            throw J0("Unterminated escape sequence");
        }
        int i9 = this.f6481p;
        int i10 = i9 + 4;
        char c7 = 0;
        while (i9 < i10) {
            char c8 = this.f6480o[i9];
            char c9 = (char) (c7 << 4);
            if (c8 >= '0' && c8 <= '9') {
                i6 = c8 - '0';
            } else if (c8 >= 'a' && c8 <= 'f') {
                i6 = c8 - 'W';
            } else {
                if (c8 < 'A' || c8 > 'F') {
                    throw new NumberFormatException("\\u" + new String(this.f6480o, this.f6481p, 4));
                }
                i6 = c8 - '7';
            }
            c7 = (char) (c9 + i6);
            i9++;
        }
        this.f6481p += 4;
        return c7;
    }

    private boolean D(int i6) throws IOException {
        int i7;
        int i8;
        char[] cArr = this.f6480o;
        int i9 = this.f6484s;
        int i10 = this.f6481p;
        this.f6484s = i9 - i10;
        int i11 = this.f6482q;
        if (i11 != i10) {
            int i12 = i11 - i10;
            this.f6482q = i12;
            System.arraycopy(cArr, i10, cArr, 0, i12);
        } else {
            this.f6482q = 0;
        }
        this.f6481p = 0;
        do {
            Reader reader = this.f6478m;
            int i13 = this.f6482q;
            int i14 = reader.read(cArr, i13, cArr.length - i13);
            if (i14 == -1) {
                return false;
            }
            i7 = this.f6482q + i14;
            this.f6482q = i7;
            if (this.f6483r == 0 && (i8 = this.f6484s) == 0 && i7 > 0 && cArr[0] == 65279) {
                this.f6481p++;
                this.f6484s = i8 + 1;
                i6++;
            }
        } while (i7 < i6);
        return true;
    }

    private void E0(char c6) throws IOException {
        char[] cArr = this.f6480o;
        do {
            int i6 = this.f6481p;
            int i7 = this.f6482q;
            while (i6 < i7) {
                int i8 = i6 + 1;
                char c7 = cArr[i6];
                if (c7 == c6) {
                    this.f6481p = i8;
                    return;
                }
                if (c7 == '\\') {
                    this.f6481p = i8;
                    C0();
                    i6 = this.f6481p;
                    i7 = this.f6482q;
                } else {
                    if (c7 == '\n') {
                        this.f6483r++;
                        this.f6484s = i8;
                    }
                    i6 = i8;
                }
            }
            this.f6481p = i6;
        } while (D(1));
        throw J0("Unterminated string");
    }

    private boolean F0(String str) {
        int length = str.length();
        while (true) {
            if (this.f6481p + length > this.f6482q && !D(length)) {
                return false;
            }
            char[] cArr = this.f6480o;
            int i6 = this.f6481p;
            if (cArr[i6] != '\n') {
                for (int i7 = 0; i7 < length; i7++) {
                    if (this.f6480o[this.f6481p + i7] != str.charAt(i7)) {
                        break;
                    }
                }
                return true;
            }
            this.f6483r++;
            this.f6484s = i6 + 1;
            this.f6481p++;
        }
    }

    private void G0() {
        char c6;
        do {
            if (this.f6481p >= this.f6482q && !D(1)) {
                return;
            }
            char[] cArr = this.f6480o;
            int i6 = this.f6481p;
            int i7 = i6 + 1;
            this.f6481p = i7;
            c6 = cArr[i6];
            if (c6 == '\n') {
                this.f6483r++;
                this.f6484s = i7;
                return;
            }
        } while (c6 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        i();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void H0() throws java.io.IOException {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f6481p
            int r2 = r1 + r0
            int r3 = r4.f6482q
            if (r2 >= r3) goto L51
            char[] r2 = r4.f6480o
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.i()
        L4b:
            int r1 = r4.f6481p
            int r1 = r1 + r0
            r4.f6481p = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f6481p = r1
            r0 = 1
            boolean r0 = r4.D(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z3.a.H0():void");
    }

    private IOException J0(String str) throws MalformedJsonException {
        throw new MalformedJsonException(str + Y());
    }

    private String M(boolean z6) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i6 = 0;
        while (true) {
            int i7 = this.f6490y;
            if (i6 >= i7) {
                return sb.toString();
            }
            int i8 = this.f6489x[i6];
            if (i8 == 1 || i8 == 2) {
                int i9 = this.f6477A[i6];
                if (z6 && i9 > 0 && i6 == i7 - 1) {
                    i9--;
                }
                sb.append('[');
                sb.append(i9);
                sb.append(']');
            } else if (i8 == 3 || i8 == 4 || i8 == 5) {
                sb.append('.');
                String str = this.f6491z[i6];
                if (str != null) {
                    sb.append(str);
                }
            }
            i6++;
        }
    }

    private boolean W(char c6) throws IOException {
        if (c6 == '\t' || c6 == '\n' || c6 == '\f' || c6 == '\r' || c6 == ' ') {
            return false;
        }
        if (c6 != '#') {
            if (c6 == ',') {
                return false;
            }
            if (c6 != '/' && c6 != '=') {
                if (c6 == '{' || c6 == '}' || c6 == ':') {
                    return false;
                }
                if (c6 != ';') {
                    switch (c6) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        i();
        return false;
    }

    private void i() throws IOException {
        if (!this.f6479n) {
            throw J0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int j0(boolean r9) throws java.io.IOException {
        /*
            r8 = this;
            char[] r0 = r8.f6480o
            int r1 = r8.f6481p
            int r2 = r8.f6482q
        L6:
            r3 = 1
            if (r1 != r2) goto L34
            r8.f6481p = r1
            boolean r1 = r8.D(r3)
            if (r1 != 0) goto L30
            if (r9 != 0) goto L15
            r9 = -1
            return r9
        L15:
            java.io.EOFException r9 = new java.io.EOFException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "End of input"
            r0.append(r1)
            java.lang.String r1 = r8.Y()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L30:
            int r1 = r8.f6481p
            int r2 = r8.f6482q
        L34:
            int r4 = r1 + 1
            char r5 = r0[r1]
            r6 = 10
            if (r5 != r6) goto L45
            int r1 = r8.f6483r
            int r1 = r1 + r3
            r8.f6483r = r1
            r8.f6484s = r4
            goto Lb2
        L45:
            r6 = 32
            if (r5 == r6) goto Lb2
            r6 = 13
            if (r5 == r6) goto Lb2
            r6 = 9
            if (r5 != r6) goto L52
            goto Lb2
        L52:
            r6 = 47
            if (r5 != r6) goto L9d
            r8.f6481p = r4
            r7 = 2
            if (r4 != r2) goto L69
            r8.f6481p = r1
            boolean r1 = r8.D(r7)
            int r2 = r8.f6481p
            int r2 = r2 + r3
            r8.f6481p = r2
            if (r1 != 0) goto L69
            goto L76
        L69:
            r8.i()
            int r1 = r8.f6481p
            char r2 = r0[r1]
            r3 = 42
            if (r2 == r3) goto L83
            if (r2 == r6) goto L77
        L76:
            return r5
        L77:
            int r1 = r1 + 1
            r8.f6481p = r1
            r8.G0()
            int r1 = r8.f6481p
            int r2 = r8.f6482q
            goto L6
        L83:
            int r1 = r1 + 1
            r8.f6481p = r1
        */
        //  java.lang.String r1 = "*/"
        /*
            boolean r1 = r8.F0(r1)
            if (r1 == 0) goto L96
            int r1 = r8.f6481p
            int r1 = r1 + r7
            int r2 = r8.f6482q
            goto L6
        L96:
            java.lang.String r9 = "Unterminated comment"
            java.io.IOException r9 = r8.J0(r9)
            throw r9
        L9d:
            r1 = 35
            if (r5 != r1) goto Laf
            r8.f6481p = r4
            r8.i()
            r8.G0()
            int r1 = r8.f6481p
            int r2 = r8.f6482q
            goto L6
        Laf:
            r8.f6481p = r4
            return r5
        Lb2:
            r1 = r4
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: Z3.a.j0(boolean):int");
    }

    private void k() throws IOException {
        j0(true);
        int i6 = this.f6481p;
        this.f6481p = i6 - 1;
        if (i6 + 4 <= this.f6482q || D(5)) {
            int i7 = this.f6481p;
            char[] cArr = this.f6480o;
            if (cArr[i7] == ')' && cArr[i7 + 1] == ']' && cArr[i7 + 2] == '}' && cArr[i7 + 3] == '\'' && cArr[i7 + 4] == '\n') {
                this.f6481p = i7 + 5;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        r1.append(r0, r3, r2 - r3);
        r9.f6481p = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String p0(char r10) throws java.io.IOException {
        /*
            r9 = this;
            char[] r0 = r9.f6480o
            r1 = 0
        L3:
            int r2 = r9.f6481p
            int r3 = r9.f6482q
        L7:
            r4 = r3
            r3 = r2
        L9:
            r5 = 16
            r6 = 1
            if (r2 >= r4) goto L5a
            int r7 = r2 + 1
            char r2 = r0[r2]
            if (r2 != r10) goto L28
            r9.f6481p = r7
            int r7 = r7 - r3
            int r7 = r7 - r6
            if (r1 != 0) goto L20
            java.lang.String r10 = new java.lang.String
            r10.<init>(r0, r3, r7)
            return r10
        L20:
            r1.append(r0, r3, r7)
            java.lang.String r10 = r1.toString()
            return r10
        L28:
            r8 = 92
            if (r2 != r8) goto L4d
            r9.f6481p = r7
            int r7 = r7 - r3
            int r2 = r7 + (-1)
            if (r1 != 0) goto L3e
            int r7 = r7 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r7, r5)
            r1.<init>(r4)
        L3e:
            r1.append(r0, r3, r2)
            char r2 = r9.C0()
            r1.append(r2)
            int r2 = r9.f6481p
            int r3 = r9.f6482q
            goto L7
        L4d:
            r5 = 10
            if (r2 != r5) goto L58
            int r2 = r9.f6483r
            int r2 = r2 + r6
            r9.f6483r = r2
            r9.f6484s = r7
        L58:
            r2 = r7
            goto L9
        L5a:
            if (r1 != 0) goto L6a
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r4.<init>(r1)
            r1 = r4
        L6a:
            int r4 = r2 - r3
            r1.append(r0, r3, r4)
            r9.f6481p = r2
            boolean r2 = r9.D(r6)
            if (r2 == 0) goto L78
            goto L3
        L78:
            java.lang.String r10 = "Unterminated string"
            java.io.IOException r10 = r9.J0(r10)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: Z3.a.p0(char):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        i();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String x0() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r6.f6481p
            int r4 = r3 + r2
            int r5 = r6.f6482q
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f6480o
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.i()
            goto L5c
        L4e:
            char[] r3 = r6.f6480o
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.D(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r1 = r2
            goto L7e
        L5e:
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L6b:
            char[] r3 = r6.f6480o
            int r4 = r6.f6481p
            r0.append(r3, r4, r2)
            int r3 = r6.f6481p
            int r3 = r3 + r2
            r6.f6481p = r3
            r2 = 1
            boolean r2 = r6.D(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.f6480o
            int r3 = r6.f6481p
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.f6480o
            int r3 = r6.f6481p
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.f6481p
            int r2 = r2 + r1
            r6.f6481p = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Z3.a.x0():java.lang.String");
    }

    private int z0() {
        String str;
        String str2;
        int i6;
        char c6 = this.f6480o[this.f6481p];
        if (c6 == 't' || c6 == 'T') {
            str = "true";
            str2 = "TRUE";
            i6 = 5;
        } else if (c6 == 'f' || c6 == 'F') {
            str = "false";
            str2 = "FALSE";
            i6 = 6;
        } else {
            if (c6 != 'n' && c6 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i6 = 7;
        }
        int length = str.length();
        for (int i7 = 1; i7 < length; i7++) {
            if (this.f6481p + i7 >= this.f6482q && !D(i7 + 1)) {
                return 0;
            }
            char c7 = this.f6480o[this.f6481p + i7];
            if (c7 != str.charAt(i7) && c7 != str2.charAt(i7)) {
                return 0;
            }
        }
        if ((this.f6481p + length < this.f6482q || D(length + 1)) && W(this.f6480o[this.f6481p + length])) {
            return 0;
        }
        this.f6481p += length;
        this.f6485t = i6;
        return i6;
    }

    public final void D0(boolean z6) {
        this.f6479n = z6;
    }

    public String F() {
        return M(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void I0() throws IOException {
        int i6 = 0;
        do {
            int iT = this.f6485t;
            if (iT == 0) {
                iT = t();
            }
            switch (iT) {
                case 1:
                    B0(3);
                    i6++;
                    this.f6485t = 0;
                    break;
                case 2:
                    if (i6 == 0) {
                        this.f6491z[this.f6490y - 1] = null;
                    }
                    this.f6490y--;
                    i6--;
                    this.f6485t = 0;
                    break;
                case 3:
                    B0(1);
                    i6++;
                    this.f6485t = 0;
                    break;
                case 4:
                    this.f6490y--;
                    i6--;
                    this.f6485t = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                default:
                    this.f6485t = 0;
                    break;
                case 8:
                    E0('\'');
                    this.f6485t = 0;
                    break;
                case 9:
                    E0('\"');
                    this.f6485t = 0;
                    break;
                case 10:
                    H0();
                    this.f6485t = 0;
                    break;
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    E0('\'');
                    if (i6 == 0) {
                        this.f6491z[this.f6490y - 1] = "<skipped>";
                    }
                    this.f6485t = 0;
                    break;
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                    E0('\"');
                    if (i6 == 0) {
                        this.f6491z[this.f6490y - 1] = "<skipped>";
                    }
                    this.f6485t = 0;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                    H0();
                    if (i6 == 0) {
                        this.f6491z[this.f6490y - 1] = "<skipped>";
                    }
                    this.f6485t = 0;
                    break;
                case 16:
                    this.f6481p += this.f6487v;
                    this.f6485t = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i6 > 0);
        int[] iArr = this.f6477A;
        int i7 = this.f6490y - 1;
        iArr[i7] = iArr[i7] + 1;
    }

    public String R() {
        return M(true);
    }

    public boolean T() throws IOException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        return (iT == 2 || iT == 4 || iT == 17) ? false : true;
    }

    public final boolean V() {
        return this.f6479n;
    }

    String Y() {
        return " at line " + (this.f6483r + 1) + " column " + ((this.f6481p - this.f6484s) + 1) + " path " + F();
    }

    public boolean Z() throws IOException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 5) {
            this.f6485t = 0;
            int[] iArr = this.f6477A;
            int i6 = this.f6490y - 1;
            iArr[i6] = iArr[i6] + 1;
            return true;
        }
        if (iT == 6) {
            this.f6485t = 0;
            int[] iArr2 = this.f6477A;
            int i7 = this.f6490y - 1;
            iArr2[i7] = iArr2[i7] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + y0() + Y());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6485t = 0;
        this.f6489x[0] = 8;
        this.f6490y = 1;
        this.f6478m.close();
    }

    public double e0() throws IOException, NumberFormatException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 15) {
            this.f6485t = 0;
            int[] iArr = this.f6477A;
            int i6 = this.f6490y - 1;
            iArr[i6] = iArr[i6] + 1;
            return this.f6486u;
        }
        if (iT == 16) {
            this.f6488w = new String(this.f6480o, this.f6481p, this.f6487v);
            this.f6481p += this.f6487v;
        } else if (iT == 8 || iT == 9) {
            this.f6488w = p0(iT == 8 ? '\'' : '\"');
        } else if (iT == 10) {
            this.f6488w = x0();
        } else if (iT != 11) {
            throw new IllegalStateException("Expected a double but was " + y0() + Y());
        }
        this.f6485t = 11;
        double d6 = Double.parseDouble(this.f6488w);
        if (!this.f6479n && (Double.isNaN(d6) || Double.isInfinite(d6))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d6 + Y());
        }
        this.f6488w = null;
        this.f6485t = 0;
        int[] iArr2 = this.f6477A;
        int i7 = this.f6490y - 1;
        iArr2[i7] = iArr2[i7] + 1;
        return d6;
    }

    public void f() throws IOException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 3) {
            B0(1);
            this.f6477A[this.f6490y - 1] = 0;
            this.f6485t = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + y0() + Y());
        }
    }

    public int g0() throws IOException, NumberFormatException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 15) {
            long j6 = this.f6486u;
            int i6 = (int) j6;
            if (j6 == i6) {
                this.f6485t = 0;
                int[] iArr = this.f6477A;
                int i7 = this.f6490y - 1;
                iArr[i7] = iArr[i7] + 1;
                return i6;
            }
            throw new NumberFormatException("Expected an int but was " + this.f6486u + Y());
        }
        if (iT == 16) {
            this.f6488w = new String(this.f6480o, this.f6481p, this.f6487v);
            this.f6481p += this.f6487v;
        } else {
            if (iT != 8 && iT != 9 && iT != 10) {
                throw new IllegalStateException("Expected an int but was " + y0() + Y());
            }
            if (iT == 10) {
                this.f6488w = x0();
            } else {
                this.f6488w = p0(iT == 8 ? '\'' : '\"');
            }
            try {
                int i8 = Integer.parseInt(this.f6488w);
                this.f6485t = 0;
                int[] iArr2 = this.f6477A;
                int i9 = this.f6490y - 1;
                iArr2[i9] = iArr2[i9] + 1;
                return i8;
            } catch (NumberFormatException unused) {
            }
        }
        this.f6485t = 11;
        double d6 = Double.parseDouble(this.f6488w);
        int i10 = (int) d6;
        if (i10 != d6) {
            throw new NumberFormatException("Expected an int but was " + this.f6488w + Y());
        }
        this.f6488w = null;
        this.f6485t = 0;
        int[] iArr3 = this.f6477A;
        int i11 = this.f6490y - 1;
        iArr3[i11] = iArr3[i11] + 1;
        return i10;
    }

    public void h() throws IOException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 1) {
            B0(3);
            this.f6485t = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + y0() + Y());
        }
    }

    public long h0() throws IOException, NumberFormatException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 15) {
            this.f6485t = 0;
            int[] iArr = this.f6477A;
            int i6 = this.f6490y - 1;
            iArr[i6] = iArr[i6] + 1;
            return this.f6486u;
        }
        if (iT == 16) {
            this.f6488w = new String(this.f6480o, this.f6481p, this.f6487v);
            this.f6481p += this.f6487v;
        } else {
            if (iT != 8 && iT != 9 && iT != 10) {
                throw new IllegalStateException("Expected a long but was " + y0() + Y());
            }
            if (iT == 10) {
                this.f6488w = x0();
            } else {
                this.f6488w = p0(iT == 8 ? '\'' : '\"');
            }
            try {
                long j6 = Long.parseLong(this.f6488w);
                this.f6485t = 0;
                int[] iArr2 = this.f6477A;
                int i7 = this.f6490y - 1;
                iArr2[i7] = iArr2[i7] + 1;
                return j6;
            } catch (NumberFormatException unused) {
            }
        }
        this.f6485t = 11;
        double d6 = Double.parseDouble(this.f6488w);
        long j7 = (long) d6;
        if (j7 != d6) {
            throw new NumberFormatException("Expected a long but was " + this.f6488w + Y());
        }
        this.f6488w = null;
        this.f6485t = 0;
        int[] iArr3 = this.f6477A;
        int i8 = this.f6490y - 1;
        iArr3[i8] = iArr3[i8] + 1;
        return j7;
    }

    public String i0() throws IOException {
        String strP0;
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 14) {
            strP0 = x0();
        } else if (iT == 12) {
            strP0 = p0('\'');
        } else {
            if (iT != 13) {
                throw new IllegalStateException("Expected a name but was " + y0() + Y());
            }
            strP0 = p0('\"');
        }
        this.f6485t = 0;
        this.f6491z[this.f6490y - 1] = strP0;
        return strP0;
    }

    public void n0() throws IOException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 7) {
            this.f6485t = 0;
            int[] iArr = this.f6477A;
            int i6 = this.f6490y - 1;
            iArr[i6] = iArr[i6] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + y0() + Y());
    }

    int t() throws IOException {
        int iJ0;
        int[] iArr = this.f6489x;
        int i6 = this.f6490y;
        int i7 = iArr[i6 - 1];
        if (i7 == 1) {
            iArr[i6 - 1] = 2;
        } else if (i7 == 2) {
            int iJ02 = j0(true);
            if (iJ02 != 44) {
                if (iJ02 != 59) {
                    if (iJ02 != 93) {
                        throw J0("Unterminated array");
                    }
                    this.f6485t = 4;
                    return 4;
                }
                i();
            }
        } else {
            if (i7 == 3 || i7 == 5) {
                iArr[i6 - 1] = 4;
                if (i7 == 5 && (iJ0 = j0(true)) != 44) {
                    if (iJ0 != 59) {
                        if (iJ0 != 125) {
                            throw J0("Unterminated object");
                        }
                        this.f6485t = 2;
                        return 2;
                    }
                    i();
                }
                int iJ03 = j0(true);
                if (iJ03 == 34) {
                    this.f6485t = 13;
                    return 13;
                }
                if (iJ03 == 39) {
                    i();
                    this.f6485t = 12;
                    return 12;
                }
                if (iJ03 == 125) {
                    if (i7 == 5) {
                        throw J0("Expected name");
                    }
                    this.f6485t = 2;
                    return 2;
                }
                i();
                this.f6481p--;
                if (!W((char) iJ03)) {
                    throw J0("Expected name");
                }
                this.f6485t = 14;
                return 14;
            }
            if (i7 == 4) {
                iArr[i6 - 1] = 5;
                int iJ04 = j0(true);
                if (iJ04 != 58) {
                    if (iJ04 != 61) {
                        throw J0("Expected ':'");
                    }
                    i();
                    if (this.f6481p < this.f6482q || D(1)) {
                        char[] cArr = this.f6480o;
                        int i8 = this.f6481p;
                        if (cArr[i8] == '>') {
                            this.f6481p = i8 + 1;
                        }
                    }
                }
            } else if (i7 == 6) {
                if (this.f6479n) {
                    k();
                }
                this.f6489x[this.f6490y - 1] = 7;
            } else if (i7 == 7) {
                if (j0(false) == -1) {
                    this.f6485t = 17;
                    return 17;
                }
                i();
                this.f6481p--;
            } else if (i7 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iJ05 = j0(true);
        if (iJ05 == 34) {
            this.f6485t = 9;
            return 9;
        }
        if (iJ05 == 39) {
            i();
            this.f6485t = 8;
            return 8;
        }
        if (iJ05 != 44 && iJ05 != 59) {
            if (iJ05 == 91) {
                this.f6485t = 3;
                return 3;
            }
            if (iJ05 != 93) {
                if (iJ05 == 123) {
                    this.f6485t = 1;
                    return 1;
                }
                this.f6481p--;
                int iZ0 = z0();
                if (iZ0 != 0) {
                    return iZ0;
                }
                int iA0 = A0();
                if (iA0 != 0) {
                    return iA0;
                }
                if (!W(this.f6480o[this.f6481p])) {
                    throw J0("Expected value");
                }
                i();
                this.f6485t = 10;
                return 10;
            }
            if (i7 == 1) {
                this.f6485t = 4;
                return 4;
            }
        }
        if (i7 != 1 && i7 != 2) {
            throw J0("Unexpected value");
        }
        i();
        this.f6481p--;
        this.f6485t = 7;
        return 7;
    }

    public String toString() {
        return getClass().getSimpleName() + Y();
    }

    public String w0() throws IOException {
        String str;
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT == 10) {
            str = x0();
        } else if (iT == 8) {
            str = p0('\'');
        } else if (iT == 9) {
            str = p0('\"');
        } else if (iT == 11) {
            str = this.f6488w;
            this.f6488w = null;
        } else if (iT == 15) {
            str = Long.toString(this.f6486u);
        } else {
            if (iT != 16) {
                throw new IllegalStateException("Expected a string but was " + y0() + Y());
            }
            str = new String(this.f6480o, this.f6481p, this.f6487v);
            this.f6481p += this.f6487v;
        }
        this.f6485t = 0;
        int[] iArr = this.f6477A;
        int i6 = this.f6490y - 1;
        iArr[i6] = iArr[i6] + 1;
        return str;
    }

    public void x() throws IOException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + y0() + Y());
        }
        int i6 = this.f6490y;
        this.f6490y = i6 - 1;
        int[] iArr = this.f6477A;
        int i7 = i6 - 2;
        iArr[i7] = iArr[i7] + 1;
        this.f6485t = 0;
    }

    public void y() throws IOException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        if (iT != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + y0() + Y());
        }
        int i6 = this.f6490y;
        int i7 = i6 - 1;
        this.f6490y = i7;
        this.f6491z[i7] = null;
        int[] iArr = this.f6477A;
        int i8 = i6 - 2;
        iArr[i8] = iArr[i8] + 1;
        this.f6485t = 0;
    }

    public b y0() throws IOException {
        int iT = this.f6485t;
        if (iT == 0) {
            iT = t();
        }
        switch (iT) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                return b.NAME;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }
}
