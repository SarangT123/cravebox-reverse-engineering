package Z3;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c implements Closeable, Flushable {

    /* renamed from: v, reason: collision with root package name */
    private static final Pattern f6503v = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: w, reason: collision with root package name */
    private static final String[] f6504w = new String[IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT];

    /* renamed from: x, reason: collision with root package name */
    private static final String[] f6505x;

    /* renamed from: m, reason: collision with root package name */
    private final Writer f6506m;

    /* renamed from: n, reason: collision with root package name */
    private int[] f6507n = new int[32];

    /* renamed from: o, reason: collision with root package name */
    private int f6508o = 0;

    /* renamed from: p, reason: collision with root package name */
    private String f6509p;

    /* renamed from: q, reason: collision with root package name */
    private String f6510q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f6511r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f6512s;

    /* renamed from: t, reason: collision with root package name */
    private String f6513t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f6514u;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f6504w[i6] = String.format("\\u%04x", Integer.valueOf(i6));
        }
        String[] strArr = f6504w;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f6505x = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        e0(6);
        this.f6510q = ":";
        this.f6514u = true;
        Objects.requireNonNull(writer, "out == null");
        this.f6506m = writer;
    }

    private void C0() throws IOException {
        if (this.f6513t != null) {
            f();
            p0(this.f6513t);
            this.f6513t = null;
        }
    }

    private static boolean R(Class cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void V() throws IOException {
        if (this.f6509p == null) {
            return;
        }
        this.f6506m.write(10);
        int i6 = this.f6508o;
        for (int i7 = 1; i7 < i6; i7++) {
            this.f6506m.write(this.f6509p);
        }
    }

    private c Y(int i6, char c6) throws IOException {
        h();
        e0(i6);
        this.f6506m.write(c6);
        return this;
    }

    private int Z() {
        int i6 = this.f6508o;
        if (i6 != 0) {
            return this.f6507n[i6 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void e0(int i6) {
        int i7 = this.f6508o;
        int[] iArr = this.f6507n;
        if (i7 == iArr.length) {
            this.f6507n = Arrays.copyOf(iArr, i7 * 2);
        }
        int[] iArr2 = this.f6507n;
        int i8 = this.f6508o;
        this.f6508o = i8 + 1;
        iArr2[i8] = i6;
    }

    private void f() throws IOException {
        int iZ = Z();
        if (iZ == 5) {
            this.f6506m.write(44);
        } else if (iZ != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        V();
        g0(4);
    }

    private void g0(int i6) {
        this.f6507n[this.f6508o - 1] = i6;
    }

    private void h() throws IOException {
        int iZ = Z();
        if (iZ == 1) {
            g0(2);
            V();
            return;
        }
        if (iZ == 2) {
            this.f6506m.append(',');
            V();
        } else {
            if (iZ == 4) {
                this.f6506m.append((CharSequence) this.f6510q);
                g0(5);
                return;
            }
            if (iZ != 6) {
                if (iZ != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f6511r) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            g0(7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void p0(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f6512s
            if (r0 == 0) goto L7
            java.lang.String[] r0 = Z3.c.f6505x
            goto L9
        L7:
            java.lang.String[] r0 = Z3.c.f6504w
        L9:
            java.io.Writer r1 = r8.f6506m
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f6506m
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f6506m
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f6506m
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f6506m
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z3.c.p0(java.lang.String):void");
    }

    private c t(int i6, int i7, char c6) throws IOException {
        int iZ = Z();
        if (iZ != i7 && iZ != i6) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f6513t != null) {
            throw new IllegalStateException("Dangling name: " + this.f6513t);
        }
        this.f6508o--;
        if (iZ == i7) {
            V();
        }
        this.f6506m.write(c6);
        return this;
    }

    public c A0(String str) throws IOException {
        if (str == null) {
            return W();
        }
        C0();
        h();
        p0(str);
        return this;
    }

    public c B0(boolean z6) throws IOException {
        C0();
        h();
        this.f6506m.write(z6 ? "true" : "false");
        return this;
    }

    public final boolean D() {
        return this.f6514u;
    }

    public final boolean F() {
        return this.f6512s;
    }

    public boolean M() {
        return this.f6511r;
    }

    public c T(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f6513t != null) {
            throw new IllegalStateException();
        }
        if (this.f6508o == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f6513t = str;
        return this;
    }

    public c W() throws IOException {
        if (this.f6513t != null) {
            if (!this.f6514u) {
                this.f6513t = null;
                return this;
            }
            C0();
        }
        h();
        this.f6506m.write("null");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6506m.close();
        int i6 = this.f6508o;
        if (i6 > 1 || (i6 == 1 && this.f6507n[i6 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f6508o = 0;
    }

    public void flush() throws IOException {
        if (this.f6508o == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f6506m.flush();
    }

    public final void h0(boolean z6) {
        this.f6512s = z6;
    }

    public c i() throws IOException {
        C0();
        return Y(1, '[');
    }

    public final void i0(String str) {
        if (str.length() == 0) {
            this.f6509p = null;
            this.f6510q = ":";
        } else {
            this.f6509p = str;
            this.f6510q = ": ";
        }
    }

    public final void j0(boolean z6) {
        this.f6511r = z6;
    }

    public c k() throws IOException {
        C0();
        return Y(3, '{');
    }

    public final void n0(boolean z6) {
        this.f6514u = z6;
    }

    public c w0(double d6) throws IOException {
        C0();
        if (this.f6511r || !(Double.isNaN(d6) || Double.isInfinite(d6))) {
            h();
            this.f6506m.append((CharSequence) Double.toString(d6));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d6);
    }

    public c x() {
        return t(1, 2, ']');
    }

    public c x0(long j6) throws IOException {
        C0();
        h();
        this.f6506m.write(Long.toString(j6));
        return this;
    }

    public c y() {
        return t(3, 5, '}');
    }

    public c y0(Boolean bool) throws IOException {
        if (bool == null) {
            return W();
        }
        C0();
        h();
        this.f6506m.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public c z0(Number number) throws IOException {
        if (number == null) {
            return W();
        }
        C0();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!R(cls) && !f6503v.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f6511r) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        h();
        this.f6506m.append((CharSequence) string);
        return this;
    }
}
