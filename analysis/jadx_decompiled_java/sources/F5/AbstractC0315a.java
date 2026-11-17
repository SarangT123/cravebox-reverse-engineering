package F5;

import T4.AbstractC0390o;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: F5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0315a {

    /* renamed from: a, reason: collision with root package name */
    public int f1205a;

    /* renamed from: c, reason: collision with root package name */
    private String f1207c;

    /* renamed from: b, reason: collision with root package name */
    public final q f1206b = new q();

    /* renamed from: d, reason: collision with root package name */
    private StringBuilder f1208d = new StringBuilder();

    private final String I() {
        String str = this.f1207c;
        kotlin.jvm.internal.m.c(str);
        this.f1207c = null;
        return str;
    }

    public static /* synthetic */ boolean L(AbstractC0315a abstractC0315a, boolean z6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        return abstractC0315a.K(z6);
    }

    private final boolean N() {
        return A().charAt(this.f1205a - 1) != '\"';
    }

    private final int a(int i6) {
        int iE = E(i6);
        if (iE == -1) {
            v(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i7 = iE + 1;
        char cCharAt = A().charAt(iE);
        if (cCharAt == 'u') {
            return c(A(), i7);
        }
        char cB = AbstractC0316b.b(cCharAt);
        if (cB != 0) {
            this.f1208d.append(cB);
            return i7;
        }
        v(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final int b(int i6, int i7) {
        d(i6, i7);
        return a(i7 + 1);
    }

    private final int c(CharSequence charSequence, int i6) {
        int i7 = i6 + 4;
        if (i7 < charSequence.length()) {
            this.f1208d.append((char) ((z(charSequence, i6) << 12) + (z(charSequence, i6 + 1) << 8) + (z(charSequence, i6 + 2) << 4) + z(charSequence, i6 + 3)));
            return i7;
        }
        this.f1205a = i6;
        s();
        if (this.f1205a + 4 < charSequence.length()) {
            return c(charSequence, this.f1205a);
        }
        v(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean f(int i6) {
        int iE = E(i6);
        if (iE >= A().length() || iE == -1) {
            v(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i7 = iE + 1;
        int iCharAt = A().charAt(iE) | ' ';
        if (iCharAt == 102) {
            h("alse", i7);
            return false;
        }
        if (iCharAt == 116) {
            h("rue", i7);
            return true;
        }
        v(this, "Expected valid boolean literal prefix, but had '" + p() + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final void h(String str, int i6) {
        if (A().length() - i6 < str.length()) {
            v(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (str.charAt(i7) != (A().charAt(i6 + i7) | ' ')) {
                v(this, "Expected valid boolean literal prefix, but had '" + p() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        this.f1205a = i6 + str.length();
    }

    private static final double m(long j6, boolean z6) {
        if (!z6) {
            return Math.pow(10.0d, -j6);
        }
        if (z6) {
            return Math.pow(10.0d, j6);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String r(int i6, int i7) {
        d(i6, i7);
        String string = this.f1208d.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        this.f1208d.setLength(0);
        return string;
    }

    public static /* synthetic */ Void v(AbstractC0315a abstractC0315a, String str, int i6, String str2, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i7 & 2) != 0) {
            i6 = abstractC0315a.f1205a;
        }
        if ((i7 & 4) != 0) {
            str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        return abstractC0315a.u(str, i6, str2);
    }

    public static /* synthetic */ Void x(AbstractC0315a abstractC0315a, byte b6, boolean z6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i6 & 2) != 0) {
            z6 = true;
        }
        return abstractC0315a.w(b6, z6);
    }

    private final int z(CharSequence charSequence, int i6) {
        char cCharAt = charSequence.charAt(i6);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        v(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    protected abstract CharSequence A();

    protected final boolean B(char c6) {
        return (c6 == ',' || c6 == ':' || c6 == ']' || c6 == '}') ? false : true;
    }

    public byte C() {
        CharSequence charSequenceA = A();
        int i6 = this.f1205a;
        while (true) {
            int iE = E(i6);
            if (iE == -1) {
                this.f1205a = iE;
                return (byte) 10;
            }
            char cCharAt = charSequenceA.charAt(iE);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f1205a = iE;
                return AbstractC0316b.a(cCharAt);
            }
            i6 = iE + 1;
        }
    }

    public final String D(boolean z6) {
        String strN;
        byte bC = C();
        if (z6) {
            if (bC != 1 && bC != 0) {
                return null;
            }
            strN = p();
        } else {
            if (bC != 1) {
                return null;
            }
            strN = n();
        }
        this.f1207c = strN;
        return strN;
    }

    public abstract int E(int i6);

    public final void F(boolean z6) {
        ArrayList arrayList = new ArrayList();
        byte bC = C();
        if (bC != 8 && bC != 6) {
            p();
            return;
        }
        while (true) {
            byte bC2 = C();
            if (bC2 != 1) {
                if (bC2 == 8 || bC2 == 6) {
                    arrayList.add(Byte.valueOf(bC2));
                } else if (bC2 == 9) {
                    if (((Number) AbstractC0390o.U(arrayList)).byteValue() != 8) {
                        throw n.d(this.f1205a, "found ] instead of } at path: " + this.f1206b, A());
                    }
                    AbstractC0390o.y(arrayList);
                } else if (bC2 == 7) {
                    if (((Number) AbstractC0390o.U(arrayList)).byteValue() != 6) {
                        throw n.d(this.f1205a, "found } instead of ] at path: " + this.f1206b, A());
                    }
                    AbstractC0390o.y(arrayList);
                } else if (bC2 == 10) {
                    v(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                j();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z6) {
                p();
            } else {
                i();
            }
        }
    }

    public abstract int G();

    public String H(int i6, int i7) {
        return A().subSequence(i6, i7).toString();
    }

    public final boolean J() {
        int iG = G();
        CharSequence charSequenceA = A();
        if (iG >= charSequenceA.length() || iG == -1 || charSequenceA.charAt(iG) != ',') {
            return false;
        }
        this.f1205a++;
        return true;
    }

    public final boolean K(boolean z6) {
        int iE = E(G());
        int length = A().length() - iE;
        if (length < 4 || iE == -1) {
            return false;
        }
        for (int i6 = 0; i6 < 4; i6++) {
            if ("null".charAt(i6) != A().charAt(iE + i6)) {
                return false;
            }
        }
        if (length > 4 && AbstractC0316b.a(A().charAt(iE + 4)) == 0) {
            return false;
        }
        if (!z6) {
            return true;
        }
        this.f1205a = iE + 4;
        return true;
    }

    protected final void M(char c6) {
        int i6 = this.f1205a;
        if (i6 > 0 && c6 == '\"') {
            try {
                this.f1205a = i6 - 1;
                String strP = p();
                this.f1205a = i6;
                if (kotlin.jvm.internal.m.b(strP, "null")) {
                    u("Expected string literal but 'null' literal was found", this.f1205a - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new KotlinNothingValueException();
                }
            } catch (Throwable th) {
                this.f1205a = i6;
                throw th;
            }
        }
        x(this, AbstractC0316b.a(c6), false, 2, null);
        throw new KotlinNothingValueException();
    }

    protected void d(int i6, int i7) {
        this.f1208d.append(A(), i6, i7);
    }

    public abstract boolean e();

    public final boolean g() {
        boolean z6;
        int iG = G();
        if (iG == A().length()) {
            v(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (A().charAt(iG) == '\"') {
            iG++;
            z6 = true;
        } else {
            z6 = false;
        }
        boolean zF = f(iG);
        if (!z6) {
            return zF;
        }
        if (this.f1205a == A().length()) {
            v(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (A().charAt(this.f1205a) == '\"') {
            this.f1205a++;
            return zF;
        }
        v(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public abstract String i();

    public abstract byte j();

    public abstract void k(char c6);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f1, code lost:
    
        v(r18, "Expected numeric literal", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0201, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x011a, code lost:
    
        v(r18, "Unexpected symbol '" + r15 + "' in numeric literal", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013e, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013f, code lost:
    
        if (r2 == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0141, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0143, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0144, code lost:
    
        if (r1 == r2) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0146, code lost:
    
        if (r9 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014a, code lost:
    
        if (r1 == (r2 - 1)) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014c, code lost:
    
        if (r0 == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x014e, code lost:
    
        if (r4 == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0158, code lost:
    
        if (A().charAt(r2) != '\"') goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015a, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015f, code lost:
    
        v(r18, "Expected closing quotation mark", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x016f, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0170, code lost:
    
        v(r18, "EOF", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0180, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0181, code lost:
    
        r18.f1205a = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0183, code lost:
    
        if (r8 == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0185, code lost:
    
        r1 = r10 * m(r12, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x018f, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0195, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x019d, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019f, code lost:
    
        r10 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a1, code lost:
    
        v(r18, "Can't convert " + r1 + " to Long", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c3, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01c4, code lost:
    
        v(r18, "Numeric value overflow", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d4, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01d5, code lost:
    
        if (r9 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d7, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01dc, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01df, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e0, code lost:
    
        v(r18, "Numeric value overflow", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01f0, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long l() {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F5.AbstractC0315a.l():long");
    }

    public final String n() {
        return this.f1207c != null ? I() : i();
    }

    protected final String o(CharSequence source, int i6, int i7) {
        kotlin.jvm.internal.m.f(source, "source");
        char cCharAt = source.charAt(i7);
        boolean z6 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                int iE = E(b(i6, i7));
                if (iE == -1) {
                    v(this, "Unexpected EOF", iE, null, 4, null);
                    throw new KotlinNothingValueException();
                }
                z6 = true;
                i6 = iE;
                i7 = i6;
            } else {
                i7++;
                if (i7 >= source.length()) {
                    d(i6, i7);
                    int iE2 = E(i7);
                    if (iE2 == -1) {
                        v(this, "Unexpected EOF", iE2, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                    i6 = iE2;
                    i7 = i6;
                    z6 = true;
                } else {
                    continue;
                }
            }
            cCharAt = source.charAt(i7);
        }
        String strH = !z6 ? H(i6, i7) : r(i6, i7);
        this.f1205a = i7 + 1;
        return strH;
    }

    public final String p() {
        if (this.f1207c != null) {
            return I();
        }
        int iG = G();
        if (iG >= A().length() || iG == -1) {
            v(this, "EOF", iG, null, 4, null);
            throw new KotlinNothingValueException();
        }
        byte bA = AbstractC0316b.a(A().charAt(iG));
        if (bA == 1) {
            return n();
        }
        if (bA != 0) {
            v(this, "Expected beginning of the string, but got " + A().charAt(iG), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        boolean z6 = false;
        while (AbstractC0316b.a(A().charAt(iG)) == 0) {
            iG++;
            if (iG >= A().length()) {
                d(this.f1205a, iG);
                int iE = E(iG);
                if (iE == -1) {
                    this.f1205a = iG;
                    return r(0, 0);
                }
                iG = iE;
                z6 = true;
            }
        }
        String strH = !z6 ? H(this.f1205a, iG) : r(this.f1205a, iG);
        this.f1205a = iG;
        return strH;
    }

    public final String q() {
        String strP = p();
        if (!kotlin.jvm.internal.m.b(strP, "null") || !N()) {
            return strP;
        }
        v(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final void t() {
        if (j() == 10) {
            return;
        }
        v(this, "Expected EOF after parsing, but had " + A().charAt(this.f1205a - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) A()) + "', currentPosition=" + this.f1205a + ')';
    }

    public final Void u(String message, int i6, String hint) {
        String str;
        kotlin.jvm.internal.m.f(message, "message");
        kotlin.jvm.internal.m.f(hint, "hint");
        if (hint.length() == 0) {
            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        } else {
            str = '\n' + hint;
        }
        throw n.d(i6, message + " at path: " + this.f1206b.a() + str, A());
    }

    public final Void w(byte b6, boolean z6) {
        String strC = AbstractC0316b.c(b6);
        int i6 = z6 ? this.f1205a - 1 : this.f1205a;
        v(this, "Expected " + strC + ", but had '" + ((this.f1205a == A().length() || i6 < 0) ? "EOF" : String.valueOf(A().charAt(i6))) + "' instead", i6, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public final void y(String key) {
        kotlin.jvm.internal.m.f(key, "key");
        u("Encountered an unknown key '" + key + '\'', AbstractC1715h.d0(H(0, this.f1205a), key, 0, false, 6, null), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    public void s() {
    }
}
