package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.g0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class CodedOutputStream extends AbstractC0590e {

    /* renamed from: c, reason: collision with root package name */
    private static final Logger f8314c = Logger.getLogger(CodedOutputStream.class.getName());

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f8315d = f0.B();

    /* renamed from: a, reason: collision with root package name */
    C0594i f8316a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f8317b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class OutOfSpaceException extends IOException {
        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static abstract class b extends CodedOutputStream {

        /* renamed from: e, reason: collision with root package name */
        final byte[] f8318e;

        /* renamed from: f, reason: collision with root package name */
        final int f8319f;

        /* renamed from: g, reason: collision with root package name */
        int f8320g;

        /* renamed from: h, reason: collision with root package name */
        int f8321h;

        b(int i6) {
            super();
            if (i6 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i6, 20)];
            this.f8318e = bArr;
            this.f8319f = bArr.length;
        }

        final void R0(byte b6) {
            byte[] bArr = this.f8318e;
            int i6 = this.f8320g;
            this.f8320g = i6 + 1;
            bArr[i6] = b6;
            this.f8321h++;
        }

        final void S0(int i6) {
            byte[] bArr = this.f8318e;
            int i7 = this.f8320g;
            int i8 = i7 + 1;
            this.f8320g = i8;
            bArr[i7] = (byte) (i6 & 255);
            int i9 = i7 + 2;
            this.f8320g = i9;
            bArr[i8] = (byte) ((i6 >> 8) & 255);
            int i10 = i7 + 3;
            this.f8320g = i10;
            bArr[i9] = (byte) ((i6 >> 16) & 255);
            this.f8320g = i7 + 4;
            bArr[i10] = (byte) ((i6 >> 24) & 255);
            this.f8321h += 4;
        }

        final void T0(long j6) {
            byte[] bArr = this.f8318e;
            int i6 = this.f8320g;
            int i7 = i6 + 1;
            this.f8320g = i7;
            bArr[i6] = (byte) (j6 & 255);
            int i8 = i6 + 2;
            this.f8320g = i8;
            bArr[i7] = (byte) ((j6 >> 8) & 255);
            int i9 = i6 + 3;
            this.f8320g = i9;
            bArr[i8] = (byte) ((j6 >> 16) & 255);
            int i10 = i6 + 4;
            this.f8320g = i10;
            bArr[i9] = (byte) (255 & (j6 >> 24));
            int i11 = i6 + 5;
            this.f8320g = i11;
            bArr[i10] = (byte) (((int) (j6 >> 32)) & 255);
            int i12 = i6 + 6;
            this.f8320g = i12;
            bArr[i11] = (byte) (((int) (j6 >> 40)) & 255);
            int i13 = i6 + 7;
            this.f8320g = i13;
            bArr[i12] = (byte) (((int) (j6 >> 48)) & 255);
            this.f8320g = i6 + 8;
            bArr[i13] = (byte) (((int) (j6 >> 56)) & 255);
            this.f8321h += 8;
        }

        final void U0(int i6) {
            if (i6 >= 0) {
                W0(i6);
            } else {
                X0(i6);
            }
        }

        final void V0(int i6, int i7) {
            W0(h0.c(i6, i7));
        }

        final void W0(int i6) {
            if (!CodedOutputStream.f8315d) {
                while ((i6 & (-128)) != 0) {
                    byte[] bArr = this.f8318e;
                    int i7 = this.f8320g;
                    this.f8320g = i7 + 1;
                    bArr[i7] = (byte) ((i6 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) & 255);
                    this.f8321h++;
                    i6 >>>= 7;
                }
                byte[] bArr2 = this.f8318e;
                int i8 = this.f8320g;
                this.f8320g = i8 + 1;
                bArr2[i8] = (byte) i6;
                this.f8321h++;
                return;
            }
            long j6 = this.f8320g;
            while ((i6 & (-128)) != 0) {
                byte[] bArr3 = this.f8318e;
                int i9 = this.f8320g;
                this.f8320g = i9 + 1;
                f0.H(bArr3, i9, (byte) ((i6 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) & 255));
                i6 >>>= 7;
            }
            byte[] bArr4 = this.f8318e;
            int i10 = this.f8320g;
            this.f8320g = i10 + 1;
            f0.H(bArr4, i10, (byte) i6);
            this.f8321h += (int) (this.f8320g - j6);
        }

        final void X0(long j6) {
            if (!CodedOutputStream.f8315d) {
                while ((j6 & (-128)) != 0) {
                    byte[] bArr = this.f8318e;
                    int i6 = this.f8320g;
                    this.f8320g = i6 + 1;
                    bArr[i6] = (byte) ((((int) j6) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) & 255);
                    this.f8321h++;
                    j6 >>>= 7;
                }
                byte[] bArr2 = this.f8318e;
                int i7 = this.f8320g;
                this.f8320g = i7 + 1;
                bArr2[i7] = (byte) j6;
                this.f8321h++;
                return;
            }
            long j7 = this.f8320g;
            while ((j6 & (-128)) != 0) {
                byte[] bArr3 = this.f8318e;
                int i8 = this.f8320g;
                this.f8320g = i8 + 1;
                f0.H(bArr3, i8, (byte) ((((int) j6) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) & 255));
                j6 >>>= 7;
            }
            byte[] bArr4 = this.f8318e;
            int i9 = this.f8320g;
            this.f8320g = i9 + 1;
            f0.H(bArr4, i9, (byte) j6);
            this.f8321h += (int) (this.f8320g - j7);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c extends b {

        /* renamed from: i, reason: collision with root package name */
        private final OutputStream f8322i;

        c(OutputStream outputStream, int i6) {
            super(i6);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f8322i = outputStream;
        }

        private void Y0() throws IOException {
            this.f8322i.write(this.f8318e, 0, this.f8320g);
            this.f8320g = 0;
        }

        private void Z0(int i6) throws IOException {
            if (this.f8319f - this.f8320g < i6) {
                Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void A0(int i6, H h6) throws IOException {
            M0(1, 3);
            N0(2, i6);
            b1(3, h6);
            M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void B0(int i6, AbstractC0591f abstractC0591f) throws IOException {
            M0(1, 3);
            N0(2, i6);
            e0(3, abstractC0591f);
            M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void K0(int i6, String str) throws IOException {
            M0(i6, 2);
            L0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void L0(String str) throws IOException {
            int iC;
            try {
                int length = str.length() * 3;
                int iQ = CodedOutputStream.Q(length);
                int i6 = iQ + length;
                int i7 = this.f8319f;
                if (i6 > i7) {
                    byte[] bArr = new byte[length];
                    int iB = g0.b(str, bArr, 0, length);
                    O0(iB);
                    a(bArr, 0, iB);
                    return;
                }
                if (i6 > i7 - this.f8320g) {
                    Y0();
                }
                int iQ2 = CodedOutputStream.Q(str.length());
                int i8 = this.f8320g;
                try {
                    if (iQ2 == iQ) {
                        int i9 = i8 + iQ2;
                        this.f8320g = i9;
                        int iB2 = g0.b(str, this.f8318e, i9, this.f8319f - i9);
                        this.f8320g = i8;
                        iC = (iB2 - i8) - iQ2;
                        W0(iC);
                        this.f8320g = iB2;
                    } else {
                        iC = g0.c(str);
                        W0(iC);
                        this.f8320g = g0.b(str, this.f8318e, this.f8320g, iC);
                    }
                    this.f8321h += iC;
                } catch (g0.d e6) {
                    this.f8321h -= this.f8320g - i8;
                    this.f8320g = i8;
                    throw e6;
                } catch (ArrayIndexOutOfBoundsException e7) {
                    throw new OutOfSpaceException(e7);
                }
            } catch (g0.d e8) {
                W(str, e8);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void M0(int i6, int i7) throws IOException {
            O0(h0.c(i6, i7));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void N0(int i6, int i7) throws IOException {
            Z0(20);
            V0(i6, 0);
            W0(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void O0(int i6) throws IOException {
            Z0(5);
            W0(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void P0(int i6, long j6) throws IOException {
            Z0(20);
            V0(i6, 0);
            X0(j6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Q0(long j6) throws IOException {
            Z0(10);
            X0(j6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void V() throws IOException {
            if (this.f8320g > 0) {
                Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Z(byte b6) throws IOException {
            if (this.f8320g == this.f8319f) {
                Y0();
            }
            R0(b6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.AbstractC0590e
        public void a(byte[] bArr, int i6, int i7) throws IOException {
            a1(bArr, i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void a0(int i6, boolean z6) throws IOException {
            Z0(11);
            V0(i6, 0);
            R0(z6 ? (byte) 1 : (byte) 0);
        }

        public void a1(byte[] bArr, int i6, int i7) throws IOException {
            int i8 = this.f8319f;
            int i9 = this.f8320g;
            if (i8 - i9 >= i7) {
                System.arraycopy(bArr, i6, this.f8318e, i9, i7);
                this.f8320g += i7;
                this.f8321h += i7;
                return;
            }
            int i10 = i8 - i9;
            System.arraycopy(bArr, i6, this.f8318e, i9, i10);
            int i11 = i6 + i10;
            int i12 = i7 - i10;
            this.f8320g = this.f8319f;
            this.f8321h += i10;
            Y0();
            if (i12 <= this.f8319f) {
                System.arraycopy(bArr, i11, this.f8318e, 0, i12);
                this.f8320g = i12;
            } else {
                this.f8322i.write(bArr, i11, i12);
            }
            this.f8321h += i12;
        }

        public void b1(int i6, H h6) throws IOException {
            M0(i6, 2);
            z0(h6);
        }

        void c1(H h6, W w6) throws IOException {
            O0(((AbstractC0586a) h6).f(w6));
            w6.e(h6, this.f8316a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void d0(byte[] bArr, int i6, int i7) throws IOException {
            O0(i7);
            a1(bArr, i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e0(int i6, AbstractC0591f abstractC0591f) throws IOException {
            M0(i6, 2);
            f0(abstractC0591f);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void f0(AbstractC0591f abstractC0591f) throws IOException {
            O0(abstractC0591f.size());
            abstractC0591f.B(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void k0(int i6, int i7) throws IOException {
            Z0(14);
            V0(i6, 5);
            S0(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void l0(int i6) throws IOException {
            Z0(4);
            S0(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void m0(int i6, long j6) throws IOException {
            Z0(18);
            V0(i6, 1);
            T0(j6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n0(long j6) throws IOException {
            Z0(8);
            T0(j6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void u0(int i6, int i7) throws IOException {
            Z0(20);
            V0(i6, 0);
            U0(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void v0(int i6) throws IOException {
            if (i6 >= 0) {
                O0(i6);
            } else {
                Q0(i6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void y0(int i6, H h6, W w6) throws IOException {
            M0(i6, 2);
            c1(h6, w6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void z0(H h6) throws IOException {
            O0(h6.b());
            h6.c(this);
        }
    }

    public static int A(H h6) {
        return y(h6.b());
    }

    static int B(H h6, W w6) {
        return y(((AbstractC0586a) h6).f(w6));
    }

    static int C(int i6) {
        if (i6 > 4096) {
            return 4096;
        }
        return i6;
    }

    public static int D(int i6, AbstractC0591f abstractC0591f) {
        return (O(1) * 2) + P(2, i6) + f(3, abstractC0591f);
    }

    public static int E(int i6, int i7) {
        return O(i6) + F(i7);
    }

    public static int F(int i6) {
        return 4;
    }

    public static int G(int i6, long j6) {
        return O(i6) + H(j6);
    }

    public static int H(long j6) {
        return 8;
    }

    public static int I(int i6, int i7) {
        return O(i6) + J(i7);
    }

    public static int J(int i6) {
        return Q(T(i6));
    }

    public static int K(int i6, long j6) {
        return O(i6) + L(j6);
    }

    public static int L(long j6) {
        return S(U(j6));
    }

    public static int M(int i6, String str) {
        return O(i6) + N(str);
    }

    public static int N(String str) {
        int length;
        try {
            length = g0.c(str);
        } catch (g0.d unused) {
            length = str.getBytes(AbstractC0604t.f8601b).length;
        }
        return y(length);
    }

    public static int O(int i6) {
        return Q(h0.c(i6, 0));
    }

    public static int P(int i6, int i7) {
        return O(i6) + Q(i7);
    }

    public static int Q(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int R(int i6, long j6) {
        return O(i6) + S(j6);
    }

    public static int S(long j6) {
        return (640 - (Long.numberOfLeadingZeros(j6) * 9)) >>> 6;
    }

    public static int T(int i6) {
        return (i6 >> 31) ^ (i6 << 1);
    }

    public static long U(long j6) {
        return (j6 >> 63) ^ (j6 << 1);
    }

    public static CodedOutputStream Y(OutputStream outputStream, int i6) {
        return new c(outputStream, i6);
    }

    public static int c(int i6, boolean z6) {
        return O(i6) + d(z6);
    }

    public static int d(boolean z6) {
        return 1;
    }

    public static int e(byte[] bArr) {
        return y(bArr.length);
    }

    public static int f(int i6, AbstractC0591f abstractC0591f) {
        return O(i6) + g(abstractC0591f);
    }

    public static int g(AbstractC0591f abstractC0591f) {
        return y(abstractC0591f.size());
    }

    public static int h(int i6, double d6) {
        return O(i6) + i(d6);
    }

    public static int i(double d6) {
        return 8;
    }

    public static int j(int i6, int i7) {
        return O(i6) + k(i7);
    }

    public static int k(int i6) {
        return v(i6);
    }

    public static int l(int i6, int i7) {
        return O(i6) + m(i7);
    }

    public static int m(int i6) {
        return 4;
    }

    public static int n(int i6, long j6) {
        return O(i6) + o(j6);
    }

    public static int o(long j6) {
        return 8;
    }

    public static int p(int i6, float f6) {
        return O(i6) + q(f6);
    }

    public static int q(float f6) {
        return 4;
    }

    static int r(int i6, H h6, W w6) {
        return (O(i6) * 2) + t(h6, w6);
    }

    public static int s(H h6) {
        return h6.b();
    }

    static int t(H h6, W w6) {
        return ((AbstractC0586a) h6).f(w6);
    }

    public static int u(int i6, int i7) {
        return O(i6) + v(i7);
    }

    public static int v(int i6) {
        return S(i6);
    }

    public static int w(int i6, long j6) {
        return O(i6) + x(j6);
    }

    public static int x(long j6) {
        return S(j6);
    }

    static int y(int i6) {
        return Q(i6) + i6;
    }

    static int z(int i6, H h6, W w6) {
        return O(i6) + B(h6, w6);
    }

    public abstract void A0(int i6, H h6);

    public abstract void B0(int i6, AbstractC0591f abstractC0591f);

    public final void C0(int i6, int i7) {
        k0(i6, i7);
    }

    public final void D0(int i6) {
        l0(i6);
    }

    public final void E0(int i6, long j6) {
        m0(i6, j6);
    }

    public final void F0(long j6) {
        n0(j6);
    }

    public final void G0(int i6, int i7) {
        N0(i6, T(i7));
    }

    public final void H0(int i6) {
        O0(T(i6));
    }

    public final void I0(int i6, long j6) {
        P0(i6, U(j6));
    }

    public final void J0(long j6) {
        Q0(U(j6));
    }

    public abstract void K0(int i6, String str);

    public abstract void L0(String str);

    public abstract void M0(int i6, int i7);

    public abstract void N0(int i6, int i7);

    public abstract void O0(int i6);

    public abstract void P0(int i6, long j6);

    public abstract void Q0(long j6);

    public abstract void V();

    final void W(String str, g0.d dVar) throws OutOfSpaceException {
        f8314c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(AbstractC0604t.f8601b);
        try {
            O0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e6) {
            throw new OutOfSpaceException(e6);
        }
    }

    boolean X() {
        return this.f8317b;
    }

    public abstract void Z(byte b6);

    @Override // androidx.datastore.preferences.protobuf.AbstractC0590e
    public abstract void a(byte[] bArr, int i6, int i7);

    public abstract void a0(int i6, boolean z6);

    public final void b0(boolean z6) {
        Z(z6 ? (byte) 1 : (byte) 0);
    }

    public final void c0(byte[] bArr) {
        d0(bArr, 0, bArr.length);
    }

    abstract void d0(byte[] bArr, int i6, int i7);

    public abstract void e0(int i6, AbstractC0591f abstractC0591f);

    public abstract void f0(AbstractC0591f abstractC0591f);

    public final void g0(int i6, double d6) {
        m0(i6, Double.doubleToRawLongBits(d6));
    }

    public final void h0(double d6) {
        n0(Double.doubleToRawLongBits(d6));
    }

    public final void i0(int i6, int i7) {
        u0(i6, i7);
    }

    public final void j0(int i6) {
        v0(i6);
    }

    public abstract void k0(int i6, int i7);

    public abstract void l0(int i6);

    public abstract void m0(int i6, long j6);

    public abstract void n0(long j6);

    public final void o0(int i6, float f6) {
        k0(i6, Float.floatToRawIntBits(f6));
    }

    public final void p0(float f6) {
        l0(Float.floatToRawIntBits(f6));
    }

    public final void q0(int i6, H h6) {
        M0(i6, 3);
        s0(h6);
        M0(i6, 4);
    }

    final void r0(int i6, H h6, W w6) {
        M0(i6, 3);
        t0(h6, w6);
        M0(i6, 4);
    }

    public final void s0(H h6) {
        h6.c(this);
    }

    final void t0(H h6, W w6) {
        w6.e(h6, this.f8316a);
    }

    public abstract void u0(int i6, int i7);

    public abstract void v0(int i6);

    public final void w0(int i6, long j6) {
        P0(i6, j6);
    }

    public final void x0(long j6) {
        Q0(j6);
    }

    abstract void y0(int i6, H h6, W w6);

    public abstract void z0(H h6);

    private CodedOutputStream() {
    }
}
