package W5;

import T4.AbstractC0384i;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class k implements Serializable, Comparable {

    /* renamed from: p, reason: collision with root package name */
    public static final a f5304p = new a(null);

    /* renamed from: q, reason: collision with root package name */
    public static final k f5305q = new k(new byte[0]);

    /* renamed from: m, reason: collision with root package name */
    private final byte[] f5306m;

    /* renamed from: n, reason: collision with root package name */
    private transient int f5307n;

    /* renamed from: o, reason: collision with root package name */
    private transient String f5308o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ k j(a aVar, byte[] bArr, int i6, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i6 = 0;
            }
            if ((i8 & 2) != 0) {
                i7 = AbstractC0429e.c();
            }
            return aVar.i(bArr, i6, i7);
        }

        public final k a(String string) {
            kotlin.jvm.internal.m.f(string, "string");
            return d(string);
        }

        public final k b(String string) {
            kotlin.jvm.internal.m.f(string, "string");
            return g(string);
        }

        public final k c(ByteBuffer buffer) {
            kotlin.jvm.internal.m.f(buffer, "buffer");
            return h(buffer);
        }

        public final k d(String str) {
            kotlin.jvm.internal.m.f(str, "<this>");
            byte[] bArrA = AbstractC0425a.a(str);
            if (bArrA != null) {
                return new k(bArrA);
            }
            return null;
        }

        public final k e(String str) {
            kotlin.jvm.internal.m.f(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = i6 * 2;
                bArr[i6] = (byte) ((X5.b.e(str.charAt(i7)) << 4) + X5.b.e(str.charAt(i7 + 1)));
            }
            return new k(bArr);
        }

        public final k f(String str, Charset charset) {
            kotlin.jvm.internal.m.f(str, "<this>");
            kotlin.jvm.internal.m.f(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.m.e(bytes, "this as java.lang.String).getBytes(charset)");
            return new k(bytes);
        }

        public final k g(String str) {
            kotlin.jvm.internal.m.f(str, "<this>");
            k kVar = new k(H.a(str));
            kVar.z(str);
            return kVar;
        }

        public final k h(ByteBuffer byteBuffer) {
            kotlin.jvm.internal.m.f(byteBuffer, "<this>");
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new k(bArr);
        }

        public final k i(byte[] bArr, int i6, int i7) {
            kotlin.jvm.internal.m.f(bArr, "<this>");
            int iF = AbstractC0429e.f(bArr, i7);
            AbstractC0429e.b(bArr.length, i6, iF);
            return new k(AbstractC0384i.i(bArr, i6, iF + i6));
        }

        private a() {
        }
    }

    public k(byte[] data) {
        kotlin.jvm.internal.m.f(data, "data");
        this.f5306m = data;
    }

    public final k A() {
        return m("SHA-1");
    }

    public final k B() {
        return m("SHA-256");
    }

    public final int C() {
        return q();
    }

    public final boolean D(k prefix) {
        kotlin.jvm.internal.m.f(prefix, "prefix");
        return w(0, prefix, 0, prefix.C());
    }

    public k E() {
        for (int i6 = 0; i6 < o().length; i6++) {
            byte b6 = o()[i6];
            if (b6 >= 65 && b6 <= 90) {
                byte[] bArrO = o();
                byte[] bArrCopyOf = Arrays.copyOf(bArrO, bArrO.length);
                kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i6] = (byte) (b6 + 32);
                for (int i7 = i6 + 1; i7 < bArrCopyOf.length; i7++) {
                    byte b7 = bArrCopyOf[i7];
                    if (b7 >= 65 && b7 <= 90) {
                        bArrCopyOf[i7] = (byte) (b7 + 32);
                    }
                }
                return new k(bArrCopyOf);
            }
        }
        return this;
    }

    public byte[] F() {
        byte[] bArrO = o();
        byte[] bArrCopyOf = Arrays.copyOf(bArrO, bArrO.length);
        kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    public String G() {
        String strR = r();
        if (strR != null) {
            return strR;
        }
        String strB = H.b(t());
        z(strB);
        return strB;
    }

    public void H(C0432h buffer, int i6, int i7) {
        kotlin.jvm.internal.m.f(buffer, "buffer");
        X5.b.d(this, buffer, i6, i7);
    }

    public final int e() {
        return C();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (kVar.C() == o().length && kVar.x(0, o(), 0, o().length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iP = p();
        if (iP != 0) {
            return iP;
        }
        int iHashCode = Arrays.hashCode(o());
        y(iHashCode);
        return iHashCode;
    }

    public String i() {
        return AbstractC0425a.c(o(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(k other) {
        kotlin.jvm.internal.m.f(other, "other");
        int iC = C();
        int iC2 = other.C();
        int iMin = Math.min(iC, iC2);
        for (int i6 = 0; i6 < iMin; i6++) {
            int iN = n(i6) & 255;
            int iN2 = other.n(i6) & 255;
            if (iN != iN2) {
                return iN < iN2 ? -1 : 1;
            }
        }
        if (iC == iC2) {
            return 0;
        }
        return iC < iC2 ? -1 : 1;
    }

    public k m(String algorithm) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.m.f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.f5306m, 0, C());
        byte[] digestBytes = messageDigest.digest();
        kotlin.jvm.internal.m.e(digestBytes, "digestBytes");
        return new k(digestBytes);
    }

    public final byte n(int i6) {
        return u(i6);
    }

    public final byte[] o() {
        return this.f5306m;
    }

    public final int p() {
        return this.f5307n;
    }

    public int q() {
        return o().length;
    }

    public final String r() {
        return this.f5308o;
    }

    public String s() {
        char[] cArr = new char[o().length * 2];
        int i6 = 0;
        for (byte b6 : o()) {
            int i7 = i6 + 1;
            cArr[i6] = X5.b.f()[(b6 >> 4) & 15];
            i6 += 2;
            cArr[i7] = X5.b.f()[b6 & 15];
        }
        return AbstractC1715h.q(cArr);
    }

    public byte[] t() {
        return o();
    }

    public String toString() {
        if (o().length == 0) {
            return "[size=0]";
        }
        int iC = X5.b.c(o(), 64);
        if (iC != -1) {
            String strG = G();
            String strSubstring = strG.substring(0, iC);
            kotlin.jvm.internal.m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strD = AbstractC1715h.D(AbstractC1715h.D(AbstractC1715h.D(strSubstring, "\\", "\\\\", false, 4, null), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iC >= strG.length()) {
                return "[text=" + strD + ']';
            }
            return "[size=" + o().length + " text=" + strD + "…]";
        }
        if (o().length <= 64) {
            return "[hex=" + s() + ']';
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[size=");
        sb.append(o().length);
        sb.append(" hex=");
        int iE = AbstractC0429e.e(this, 64);
        if (iE <= o().length) {
            if (iE < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            sb.append((iE == o().length ? this : new k(AbstractC0384i.i(o(), 0, iE))).s());
            sb.append("…]");
            return sb.toString();
        }
        throw new IllegalArgumentException(("endIndex > length(" + o().length + ')').toString());
    }

    public byte u(int i6) {
        return o()[i6];
    }

    public final k v() {
        return m("MD5");
    }

    public boolean w(int i6, k other, int i7, int i8) {
        kotlin.jvm.internal.m.f(other, "other");
        return other.x(i7, o(), i6, i8);
    }

    public boolean x(int i6, byte[] other, int i7, int i8) {
        kotlin.jvm.internal.m.f(other, "other");
        return i6 >= 0 && i6 <= o().length - i8 && i7 >= 0 && i7 <= other.length - i8 && AbstractC0429e.a(o(), i6, other, i7, i8);
    }

    public final void y(int i6) {
        this.f5307n = i6;
    }

    public final void z(String str) {
        this.f5308o = str;
    }
}
