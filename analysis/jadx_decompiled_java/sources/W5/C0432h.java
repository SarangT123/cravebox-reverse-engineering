package W5;

import T4.AbstractC0384i;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import m5.C1711d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0432h implements j, i, Cloneable, ByteChannel {

    /* renamed from: m, reason: collision with root package name */
    public z f5293m;

    /* renamed from: n, reason: collision with root package name */
    private long f5294n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: W5.h$a */
    public static final class a implements Closeable {

        /* renamed from: m, reason: collision with root package name */
        public C0432h f5295m;

        /* renamed from: n, reason: collision with root package name */
        public boolean f5296n;

        /* renamed from: o, reason: collision with root package name */
        private z f5297o;

        /* renamed from: q, reason: collision with root package name */
        public byte[] f5299q;

        /* renamed from: p, reason: collision with root package name */
        public long f5298p = -1;

        /* renamed from: r, reason: collision with root package name */
        public int f5300r = -1;

        /* renamed from: s, reason: collision with root package name */
        public int f5301s = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f5295m == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f5295m = null;
            t(null);
            this.f5298p = -1L;
            this.f5299q = null;
            this.f5300r = -1;
            this.f5301s = -1;
        }

        public final z f() {
            return this.f5297o;
        }

        public final int h() {
            long j6 = this.f5298p;
            C0432h c0432h = this.f5295m;
            kotlin.jvm.internal.m.c(c0432h);
            if (j6 == c0432h.size()) {
                throw new IllegalStateException("no more bytes");
            }
            long j7 = this.f5298p;
            return k(j7 == -1 ? 0L : j7 + (this.f5301s - this.f5300r));
        }

        public final long i(long j6) {
            C0432h c0432h = this.f5295m;
            if (c0432h == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f5296n) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = c0432h.size();
            if (j6 <= size) {
                if (j6 < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + j6).toString());
                }
                long j7 = size - j6;
                while (true) {
                    if (j7 <= 0) {
                        break;
                    }
                    z zVar = c0432h.f5293m;
                    kotlin.jvm.internal.m.c(zVar);
                    z zVar2 = zVar.f5346g;
                    kotlin.jvm.internal.m.c(zVar2);
                    int i6 = zVar2.f5342c;
                    long j8 = i6 - zVar2.f5341b;
                    if (j8 > j7) {
                        zVar2.f5342c = i6 - ((int) j7);
                        break;
                    }
                    c0432h.f5293m = zVar2.b();
                    A.b(zVar2);
                    j7 -= j8;
                }
                t(null);
                this.f5298p = j6;
                this.f5299q = null;
                this.f5300r = -1;
                this.f5301s = -1;
            } else if (j6 > size) {
                long j9 = j6 - size;
                boolean z6 = true;
                while (j9 > 0) {
                    z zVarF0 = c0432h.F0(1);
                    int iMin = (int) Math.min(j9, 8192 - zVarF0.f5342c);
                    zVarF0.f5342c += iMin;
                    j9 -= iMin;
                    if (z6) {
                        t(zVarF0);
                        this.f5298p = size;
                        this.f5299q = zVarF0.f5340a;
                        int i7 = zVarF0.f5342c;
                        this.f5300r = i7 - iMin;
                        this.f5301s = i7;
                        z6 = false;
                    }
                }
            }
            c0432h.C0(j6);
            return size;
        }

        public final int k(long j6) {
            z zVarC;
            C0432h c0432h = this.f5295m;
            if (c0432h == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j6 < -1 || j6 > c0432h.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j6 + " > size=" + c0432h.size());
            }
            if (j6 == -1 || j6 == c0432h.size()) {
                t(null);
                this.f5298p = j6;
                this.f5299q = null;
                this.f5300r = -1;
                this.f5301s = -1;
                return -1;
            }
            long size = c0432h.size();
            z zVarF = c0432h.f5293m;
            long j7 = 0;
            if (f() != null) {
                long j8 = this.f5298p;
                int i6 = this.f5300r;
                kotlin.jvm.internal.m.c(f());
                long j9 = j8 - (i6 - r9.f5341b);
                if (j9 > j6) {
                    zVarC = zVarF;
                    zVarF = f();
                    size = j9;
                } else {
                    zVarC = f();
                    j7 = j9;
                }
            } else {
                zVarC = zVarF;
            }
            if (size - j6 > j6 - j7) {
                while (true) {
                    kotlin.jvm.internal.m.c(zVarC);
                    int i7 = zVarC.f5342c;
                    int i8 = zVarC.f5341b;
                    if (j6 < (i7 - i8) + j7) {
                        break;
                    }
                    j7 += i7 - i8;
                    zVarC = zVarC.f5345f;
                }
            } else {
                while (size > j6) {
                    kotlin.jvm.internal.m.c(zVarF);
                    zVarF = zVarF.f5346g;
                    kotlin.jvm.internal.m.c(zVarF);
                    size -= zVarF.f5342c - zVarF.f5341b;
                }
                j7 = size;
                zVarC = zVarF;
            }
            if (this.f5296n) {
                kotlin.jvm.internal.m.c(zVarC);
                if (zVarC.f5343d) {
                    z zVarF2 = zVarC.f();
                    if (c0432h.f5293m == zVarC) {
                        c0432h.f5293m = zVarF2;
                    }
                    zVarC = zVarC.c(zVarF2);
                    z zVar = zVarC.f5346g;
                    kotlin.jvm.internal.m.c(zVar);
                    zVar.b();
                }
            }
            t(zVarC);
            this.f5298p = j6;
            kotlin.jvm.internal.m.c(zVarC);
            this.f5299q = zVarC.f5340a;
            int i9 = zVarC.f5341b + ((int) (j6 - j7));
            this.f5300r = i9;
            int i10 = zVarC.f5342c;
            this.f5301s = i10;
            return i10 - i9;
        }

        public final void t(z zVar) {
            this.f5297o = zVar;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: W5.h$c */
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return C0432h.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i6) {
            C0432h.this.writeByte(i6);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i6, int i7) {
            kotlin.jvm.internal.m.f(data, "data");
            C0432h.this.write(data, i6, i7);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    public static /* synthetic */ a x0(C0432h c0432h, a aVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            aVar = AbstractC0429e.d();
        }
        return c0432h.w0(aVar);
    }

    public String A0(long j6, Charset charset) throws EOFException {
        kotlin.jvm.internal.m.f(charset, "charset");
        if (j6 < 0 || j6 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j6).toString());
        }
        if (this.f5294n < j6) {
            throw new EOFException();
        }
        if (j6 == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        z zVar = this.f5293m;
        kotlin.jvm.internal.m.c(zVar);
        int i6 = zVar.f5341b;
        if (i6 + j6 > zVar.f5342c) {
            return new String(a0(j6), charset);
        }
        int i7 = (int) j6;
        String str = new String(zVar.f5340a, i6, i7, charset);
        int i8 = zVar.f5341b + i7;
        zVar.f5341b = i8;
        this.f5294n -= j6;
        if (i8 == zVar.f5342c) {
            this.f5293m = zVar.b();
            A.b(zVar);
        }
        return str;
    }

    public String B0(long j6) throws EOFException {
        return A0(j6, C1711d.f16504b);
    }

    @Override // W5.i
    public long C(E source) {
        kotlin.jvm.internal.m.f(source, "source");
        long j6 = 0;
        while (true) {
            long j7 = source.read(this, 8192L);
            if (j7 == -1) {
                return j6;
            }
            j6 += j7;
        }
    }

    public final void C0(long j6) {
        this.f5294n = j6;
    }

    public final k D0() {
        if (size() <= 2147483647L) {
            return E0((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    public final k E0(int i6) {
        if (i6 == 0) {
            return k.f5305q;
        }
        AbstractC0429e.b(size(), 0L, i6);
        z zVar = this.f5293m;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            kotlin.jvm.internal.m.c(zVar);
            int i10 = zVar.f5342c;
            int i11 = zVar.f5341b;
            if (i10 == i11) {
                throw new AssertionError("s.limit == s.pos");
            }
            i8 += i10 - i11;
            i9++;
            zVar = zVar.f5345f;
        }
        byte[][] bArr = new byte[i9][];
        int[] iArr = new int[i9 * 2];
        z zVar2 = this.f5293m;
        int i12 = 0;
        while (i7 < i6) {
            kotlin.jvm.internal.m.c(zVar2);
            bArr[i12] = zVar2.f5340a;
            i7 += zVar2.f5342c - zVar2.f5341b;
            iArr[i12] = Math.min(i7, i6);
            iArr[i12 + i9] = zVar2.f5341b;
            zVar2.f5343d = true;
            i12++;
            zVar2 = zVar2.f5345f;
        }
        return new B(bArr, iArr);
    }

    public final z F0(int i6) {
        if (i6 < 1 || i6 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        z zVar = this.f5293m;
        if (zVar != null) {
            kotlin.jvm.internal.m.c(zVar);
            z zVar2 = zVar.f5346g;
            kotlin.jvm.internal.m.c(zVar2);
            return (zVar2.f5342c + i6 > 8192 || !zVar2.f5344e) ? zVar2.c(A.c()) : zVar2;
        }
        z zVarC = A.c();
        this.f5293m = zVarC;
        zVarC.f5346g = zVarC;
        zVarC.f5345f = zVarC;
        return zVarC;
    }

    @Override // W5.i
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public C0432h E(k byteString) {
        kotlin.jvm.internal.m.f(byteString, "byteString");
        byteString.H(this, 0, byteString.C());
        return this;
    }

    @Override // W5.i
    /* renamed from: H0, reason: merged with bridge method [inline-methods] */
    public C0432h write(byte[] source) {
        kotlin.jvm.internal.m.f(source, "source");
        return write(source, 0, source.length);
    }

    @Override // W5.i
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public C0432h write(byte[] source, int i6, int i7) {
        kotlin.jvm.internal.m.f(source, "source");
        long j6 = i7;
        AbstractC0429e.b(source.length, i6, j6);
        int i8 = i7 + i6;
        while (i6 < i8) {
            z zVarF0 = F0(1);
            int iMin = Math.min(i8 - i6, 8192 - zVarF0.f5342c);
            int i9 = i6 + iMin;
            AbstractC0384i.e(source, zVarF0.f5340a, zVarF0.f5342c, i6, i9);
            zVarF0.f5342c += iMin;
            i6 = i9;
        }
        C0(size() + j6);
        return this;
    }

    @Override // W5.j
    public String J(Charset charset) {
        kotlin.jvm.internal.m.f(charset, "charset");
        return A0(this.f5294n, charset);
    }

    @Override // W5.i
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public C0432h writeByte(int i6) {
        z zVarF0 = F0(1);
        byte[] bArr = zVarF0.f5340a;
        int i7 = zVarF0.f5342c;
        zVarF0.f5342c = i7 + 1;
        bArr[i7] = (byte) i6;
        C0(size() + 1);
        return this;
    }

    @Override // W5.j
    public long K(C sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.r(this, size);
        }
        return size;
    }

    @Override // W5.i
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public C0432h q0(long j6) {
        boolean z6;
        if (j6 == 0) {
            return writeByte(48);
        }
        int i6 = 1;
        if (j6 < 0) {
            j6 = -j6;
            if (j6 < 0) {
                return H("-9223372036854775808");
            }
            z6 = true;
        } else {
            z6 = false;
        }
        if (j6 >= 100000000) {
            i6 = j6 < 1000000000000L ? j6 < 10000000000L ? j6 < 1000000000 ? 9 : 10 : j6 < 100000000000L ? 11 : 12 : j6 < 1000000000000000L ? j6 < 10000000000000L ? 13 : j6 < 100000000000000L ? 14 : 15 : j6 < 100000000000000000L ? j6 < 10000000000000000L ? 16 : 17 : j6 < 1000000000000000000L ? 18 : 19;
        } else if (j6 >= 10000) {
            i6 = j6 < 1000000 ? j6 < 100000 ? 5 : 6 : j6 < 10000000 ? 7 : 8;
        } else if (j6 >= 100) {
            i6 = j6 < 1000 ? 3 : 4;
        } else if (j6 >= 10) {
            i6 = 2;
        }
        if (z6) {
            i6++;
        }
        z zVarF0 = F0(i6);
        byte[] bArr = zVarF0.f5340a;
        int i7 = zVarF0.f5342c + i6;
        while (j6 != 0) {
            long j7 = 10;
            i7--;
            bArr[i7] = X5.a.b()[(int) (j6 % j7)];
            j6 /= j7;
        }
        if (z6) {
            bArr[i7 - 1] = 45;
        }
        zVarF0.f5342c += i6;
        C0(size() + i6);
        return this;
    }

    @Override // W5.i
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public C0432h O(long j6) {
        if (j6 == 0) {
            return writeByte(48);
        }
        long j7 = (j6 >>> 1) | j6;
        long j8 = j7 | (j7 >>> 2);
        long j9 = j8 | (j8 >>> 4);
        long j10 = j9 | (j9 >>> 8);
        long j11 = j10 | (j10 >>> 16);
        long j12 = j11 | (j11 >>> 32);
        long j13 = j12 - ((j12 >>> 1) & 6148914691236517205L);
        long j14 = ((j13 >>> 2) & 3689348814741910323L) + (j13 & 3689348814741910323L);
        long j15 = ((j14 >>> 4) + j14) & 1085102592571150095L;
        long j16 = j15 + (j15 >>> 8);
        long j17 = j16 + (j16 >>> 16);
        int i6 = (int) ((((j17 & 63) + ((j17 >>> 32) & 63)) + 3) / 4);
        z zVarF0 = F0(i6);
        byte[] bArr = zVarF0.f5340a;
        int i7 = zVarF0.f5342c;
        for (int i8 = (i7 + i6) - 1; i8 >= i7; i8--) {
            bArr[i8] = X5.a.b()[(int) (15 & j6)];
            j6 >>>= 4;
        }
        zVarF0.f5342c += i6;
        C0(size() + i6);
        return this;
    }

    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public C0432h clone() {
        return T();
    }

    @Override // W5.i
    /* renamed from: M0, reason: merged with bridge method [inline-methods] */
    public C0432h writeInt(int i6) {
        z zVarF0 = F0(4);
        byte[] bArr = zVarF0.f5340a;
        int i7 = zVarF0.f5342c;
        bArr[i7] = (byte) ((i6 >>> 24) & 255);
        bArr[i7 + 1] = (byte) ((i6 >>> 16) & 255);
        bArr[i7 + 2] = (byte) ((i6 >>> 8) & 255);
        bArr[i7 + 3] = (byte) (i6 & 255);
        zVarF0.f5342c = i7 + 4;
        C0(size() + 4);
        return this;
    }

    @Override // W5.j
    public int N(v options) throws EOFException {
        kotlin.jvm.internal.m.f(options, "options");
        int iF = X5.a.f(this, options, false, 2, null);
        if (iF == -1) {
            return -1;
        }
        skip(options.l()[iF].C());
        return iF;
    }

    public C0432h N0(long j6) {
        z zVarF0 = F0(8);
        byte[] bArr = zVarF0.f5340a;
        int i6 = zVarF0.f5342c;
        bArr[i6] = (byte) ((j6 >>> 56) & 255);
        bArr[i6 + 1] = (byte) ((j6 >>> 48) & 255);
        bArr[i6 + 2] = (byte) ((j6 >>> 40) & 255);
        bArr[i6 + 3] = (byte) ((j6 >>> 32) & 255);
        bArr[i6 + 4] = (byte) ((j6 >>> 24) & 255);
        bArr[i6 + 5] = (byte) ((j6 >>> 16) & 255);
        bArr[i6 + 6] = (byte) ((j6 >>> 8) & 255);
        bArr[i6 + 7] = (byte) (j6 & 255);
        zVarF0.f5342c = i6 + 8;
        C0(size() + 8);
        return this;
    }

    @Override // W5.i
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public C0432h writeShort(int i6) {
        z zVarF0 = F0(2);
        byte[] bArr = zVarF0.f5340a;
        int i7 = zVarF0.f5342c;
        bArr[i7] = (byte) ((i6 >>> 8) & 255);
        bArr[i7 + 1] = (byte) (i6 & 255);
        zVarF0.f5342c = i7 + 2;
        C0(size() + 2);
        return this;
    }

    @Override // W5.j
    public k P() {
        return m(size());
    }

    public C0432h P0(String string, int i6, int i7, Charset charset) {
        kotlin.jvm.internal.m.f(string, "string");
        kotlin.jvm.internal.m.f(charset, "charset");
        if (i6 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i6).toString());
        }
        if (i7 < i6) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i7 + " < " + i6).toString());
        }
        if (i7 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i7 + " > " + string.length()).toString());
        }
        if (kotlin.jvm.internal.m.b(charset, C1711d.f16504b)) {
            return S0(string, i6, i7);
        }
        String strSubstring = string.substring(i6, i7);
        kotlin.jvm.internal.m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = strSubstring.getBytes(charset);
        kotlin.jvm.internal.m.e(bytes, "this as java.lang.String).getBytes(charset)");
        return write(bytes, 0, bytes.length);
    }

    public C0432h Q0(String string, Charset charset) {
        kotlin.jvm.internal.m.f(string, "string");
        kotlin.jvm.internal.m.f(charset, "charset");
        return P0(string, 0, string.length(), charset);
    }

    public final long R() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        z zVar = this.f5293m;
        kotlin.jvm.internal.m.c(zVar);
        z zVar2 = zVar.f5346g;
        kotlin.jvm.internal.m.c(zVar2);
        return (zVar2.f5342c >= 8192 || !zVar2.f5344e) ? size : size - (r3 - zVar2.f5341b);
    }

    @Override // W5.i
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public C0432h H(String string) {
        kotlin.jvm.internal.m.f(string, "string");
        return S0(string, 0, string.length());
    }

    public C0432h S0(String string, int i6, int i7) {
        char cCharAt;
        kotlin.jvm.internal.m.f(string, "string");
        if (i6 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i6).toString());
        }
        if (i7 < i6) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i7 + " < " + i6).toString());
        }
        if (i7 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i7 + " > " + string.length()).toString());
        }
        while (i6 < i7) {
            char cCharAt2 = string.charAt(i6);
            if (cCharAt2 < 128) {
                z zVarF0 = F0(1);
                byte[] bArr = zVarF0.f5340a;
                int i8 = zVarF0.f5342c - i6;
                int iMin = Math.min(i7, 8192 - i8);
                int i9 = i6 + 1;
                bArr[i6 + i8] = (byte) cCharAt2;
                while (true) {
                    i6 = i9;
                    if (i6 >= iMin || (cCharAt = string.charAt(i6)) >= 128) {
                        break;
                    }
                    i9 = i6 + 1;
                    bArr[i6 + i8] = (byte) cCharAt;
                }
                int i10 = zVarF0.f5342c;
                int i11 = (i8 + i6) - i10;
                zVarF0.f5342c = i10 + i11;
                C0(size() + i11);
            } else {
                if (cCharAt2 < 2048) {
                    z zVarF02 = F0(2);
                    byte[] bArr2 = zVarF02.f5340a;
                    int i12 = zVarF02.f5342c;
                    bArr2[i12] = (byte) ((cCharAt2 >> 6) | JfifUtil.MARKER_SOFn);
                    bArr2[i12 + 1] = (byte) ((cCharAt2 & '?') | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    zVarF02.f5342c = i12 + 2;
                    C0(size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    z zVarF03 = F0(3);
                    byte[] bArr3 = zVarF03.f5340a;
                    int i13 = zVarF03.f5342c;
                    bArr3[i13] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i13 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    bArr3[i13 + 2] = (byte) ((cCharAt2 & '?') | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    zVarF03.f5342c = i13 + 3;
                    C0(size() + 3);
                } else {
                    int i14 = i6 + 1;
                    char cCharAt3 = i14 < i7 ? string.charAt(i14) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        i6 = i14;
                    } else {
                        int i15 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        z zVarF04 = F0(4);
                        byte[] bArr4 = zVarF04.f5340a;
                        int i16 = zVarF04.f5342c;
                        bArr4[i16] = (byte) ((i15 >> 18) | 240);
                        bArr4[i16 + 1] = (byte) (((i15 >> 12) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                        bArr4[i16 + 2] = (byte) (((i15 >> 6) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                        bArr4[i16 + 3] = (byte) ((i15 & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                        zVarF04.f5342c = i16 + 4;
                        C0(size() + 4);
                        i6 += 2;
                    }
                }
                i6++;
            }
        }
        return this;
    }

    public final C0432h T() {
        C0432h c0432h = new C0432h();
        if (size() == 0) {
            return c0432h;
        }
        z zVar = this.f5293m;
        kotlin.jvm.internal.m.c(zVar);
        z zVarD = zVar.d();
        c0432h.f5293m = zVarD;
        zVarD.f5346g = zVarD;
        zVarD.f5345f = zVarD;
        for (z zVar2 = zVar.f5345f; zVar2 != zVar; zVar2 = zVar2.f5345f) {
            z zVar3 = zVarD.f5346g;
            kotlin.jvm.internal.m.c(zVar3);
            kotlin.jvm.internal.m.c(zVar2);
            zVar3.c(zVar2.d());
        }
        c0432h.C0(size());
        return c0432h;
    }

    public C0432h T0(int i6) {
        if (i6 < 128) {
            writeByte(i6);
            return this;
        }
        if (i6 < 2048) {
            z zVarF0 = F0(2);
            byte[] bArr = zVarF0.f5340a;
            int i7 = zVarF0.f5342c;
            bArr[i7] = (byte) ((i6 >> 6) | JfifUtil.MARKER_SOFn);
            bArr[i7 + 1] = (byte) ((i6 & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            zVarF0.f5342c = i7 + 2;
            C0(size() + 2);
            return this;
        }
        if (55296 <= i6 && i6 < 57344) {
            writeByte(63);
            return this;
        }
        if (i6 < 65536) {
            z zVarF02 = F0(3);
            byte[] bArr2 = zVarF02.f5340a;
            int i8 = zVarF02.f5342c;
            bArr2[i8] = (byte) ((i6 >> 12) | 224);
            bArr2[i8 + 1] = (byte) (((i6 >> 6) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            bArr2[i8 + 2] = (byte) ((i6 & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            zVarF02.f5342c = i8 + 3;
            C0(size() + 3);
            return this;
        }
        if (i6 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + AbstractC0429e.k(i6));
        }
        z zVarF03 = F0(4);
        byte[] bArr3 = zVarF03.f5340a;
        int i9 = zVarF03.f5342c;
        bArr3[i9] = (byte) ((i6 >> 18) | 240);
        bArr3[i9 + 1] = (byte) (((i6 >> 12) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        bArr3[i9 + 2] = (byte) (((i6 >> 6) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        bArr3[i9 + 3] = (byte) ((i6 & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        zVarF03.f5342c = i9 + 4;
        C0(size() + 4);
        return this;
    }

    @Override // W5.j
    public String U() {
        return z(Long.MAX_VALUE);
    }

    public final C0432h V(C0432h out, long j6, long j7) {
        kotlin.jvm.internal.m.f(out, "out");
        long j8 = j6;
        AbstractC0429e.b(size(), j8, j7);
        if (j7 != 0) {
            out.C0(out.size() + j7);
            z zVar = this.f5293m;
            while (true) {
                kotlin.jvm.internal.m.c(zVar);
                int i6 = zVar.f5342c;
                int i7 = zVar.f5341b;
                if (j8 < i6 - i7) {
                    break;
                }
                j8 -= i6 - i7;
                zVar = zVar.f5345f;
            }
            z zVar2 = zVar;
            long j9 = j7;
            while (j9 > 0) {
                kotlin.jvm.internal.m.c(zVar2);
                z zVarD = zVar2.d();
                int i8 = zVarD.f5341b + ((int) j8);
                zVarD.f5341b = i8;
                zVarD.f5342c = Math.min(i8 + ((int) j9), zVarD.f5342c);
                z zVar3 = out.f5293m;
                if (zVar3 == null) {
                    zVarD.f5346g = zVarD;
                    zVarD.f5345f = zVarD;
                    out.f5293m = zVarD;
                } else {
                    kotlin.jvm.internal.m.c(zVar3);
                    z zVar4 = zVar3.f5346g;
                    kotlin.jvm.internal.m.c(zVar4);
                    zVar4.c(zVarD);
                }
                j9 -= zVarD.f5342c - zVarD.f5341b;
                zVar2 = zVar2.f5345f;
                j8 = 0;
            }
        }
        return this;
    }

    public final byte Z(long j6) {
        AbstractC0429e.b(size(), j6, 1L);
        z zVar = this.f5293m;
        if (zVar == null) {
            kotlin.jvm.internal.m.c(null);
            throw null;
        }
        if (size() - j6 < j6) {
            long size = size();
            while (size > j6) {
                zVar = zVar.f5346g;
                kotlin.jvm.internal.m.c(zVar);
                size -= zVar.f5342c - zVar.f5341b;
            }
            kotlin.jvm.internal.m.c(zVar);
            return zVar.f5340a[(int) ((zVar.f5341b + j6) - size)];
        }
        long j7 = 0;
        while (true) {
            long j8 = (zVar.f5342c - zVar.f5341b) + j7;
            if (j8 > j6) {
                kotlin.jvm.internal.m.c(zVar);
                return zVar.f5340a[(int) ((zVar.f5341b + j6) - j7)];
            }
            zVar = zVar.f5345f;
            kotlin.jvm.internal.m.c(zVar);
            j7 = j8;
        }
    }

    @Override // W5.j
    public byte[] a0(long j6) throws EOFException {
        if (j6 < 0 || j6 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j6).toString());
        }
        if (size() < j6) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j6];
        readFully(bArr);
        return bArr;
    }

    @Override // W5.j
    public String c0() {
        return A0(this.f5294n, C1711d.f16504b);
    }

    public long e0(byte b6, long j6, long j7) {
        z zVar;
        int i6;
        long size = 0;
        if (0 > j6 || j6 > j7) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j6 + " toIndex=" + j7).toString());
        }
        if (j7 > size()) {
            j7 = size();
        }
        if (j6 == j7 || (zVar = this.f5293m) == null) {
            return -1L;
        }
        if (size() - j6 < j6) {
            size = size();
            while (size > j6) {
                zVar = zVar.f5346g;
                kotlin.jvm.internal.m.c(zVar);
                size -= zVar.f5342c - zVar.f5341b;
            }
            while (size < j7) {
                byte[] bArr = zVar.f5340a;
                int iMin = (int) Math.min(zVar.f5342c, (zVar.f5341b + j7) - size);
                i6 = (int) ((zVar.f5341b + j6) - size);
                while (i6 < iMin) {
                    if (bArr[i6] != b6) {
                        i6++;
                    }
                }
                size += zVar.f5342c - zVar.f5341b;
                zVar = zVar.f5345f;
                kotlin.jvm.internal.m.c(zVar);
                j6 = size;
            }
            return -1L;
        }
        while (true) {
            long j8 = (zVar.f5342c - zVar.f5341b) + size;
            if (j8 > j6) {
                break;
            }
            zVar = zVar.f5345f;
            kotlin.jvm.internal.m.c(zVar);
            size = j8;
        }
        while (size < j7) {
            byte[] bArr2 = zVar.f5340a;
            int iMin2 = (int) Math.min(zVar.f5342c, (zVar.f5341b + j7) - size);
            i6 = (int) ((zVar.f5341b + j6) - size);
            while (i6 < iMin2) {
                if (bArr2[i6] != b6) {
                    i6++;
                }
            }
            size += zVar.f5342c - zVar.f5341b;
            zVar = zVar.f5345f;
            kotlin.jvm.internal.m.c(zVar);
            j6 = size;
        }
        return -1L;
        return (i6 - zVar.f5341b) + size;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0432h)) {
            return false;
        }
        C0432h c0432h = (C0432h) obj;
        if (size() != c0432h.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        z zVar = this.f5293m;
        kotlin.jvm.internal.m.c(zVar);
        z zVar2 = c0432h.f5293m;
        kotlin.jvm.internal.m.c(zVar2);
        int i6 = zVar.f5341b;
        int i7 = zVar2.f5341b;
        long j6 = 0;
        while (j6 < size()) {
            long jMin = Math.min(zVar.f5342c - i6, zVar2.f5342c - i7);
            long j7 = 0;
            while (j7 < jMin) {
                int i8 = i6 + 1;
                int i9 = i7 + 1;
                if (zVar.f5340a[i6] != zVar2.f5340a[i7]) {
                    return false;
                }
                j7++;
                i6 = i8;
                i7 = i9;
            }
            if (i6 == zVar.f5342c) {
                zVar = zVar.f5345f;
                kotlin.jvm.internal.m.c(zVar);
                i6 = zVar.f5341b;
            }
            if (i7 == zVar2.f5342c) {
                zVar2 = zVar2.f5345f;
                kotlin.jvm.internal.m.c(zVar2);
                i7 = zVar2.f5341b;
            }
            j6 += jMin;
        }
        return true;
    }

    public long g0(k bytes) {
        kotlin.jvm.internal.m.f(bytes, "bytes");
        return h0(bytes, 0L);
    }

    public final long h() {
        return this.f5294n;
    }

    public long h0(k bytes, long j6) {
        int i6;
        long j7 = j6;
        kotlin.jvm.internal.m.f(bytes, "bytes");
        if (bytes.C() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j7 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j7).toString());
        }
        z zVar = this.f5293m;
        if (zVar == null) {
            return -1L;
        }
        if (size() - j7 >= j7) {
            while (true) {
                long j8 = (zVar.f5342c - zVar.f5341b) + size;
                if (j8 > j7) {
                    break;
                }
                zVar = zVar.f5345f;
                kotlin.jvm.internal.m.c(zVar);
                size = j8;
            }
            byte[] bArrT = bytes.t();
            byte b6 = bArrT[0];
            int iC = bytes.C();
            long size2 = (size() - iC) + 1;
            while (size < size2) {
                byte[] bArr = zVar.f5340a;
                int iMin = (int) Math.min(zVar.f5342c, (zVar.f5341b + size2) - size);
                i6 = (int) ((zVar.f5341b + j7) - size);
                while (i6 < iMin) {
                    if (bArr[i6] == b6 && X5.a.c(zVar, i6 + 1, bArrT, 1, iC)) {
                    }
                    i6++;
                }
                size += zVar.f5342c - zVar.f5341b;
                zVar = zVar.f5345f;
                kotlin.jvm.internal.m.c(zVar);
                j7 = size;
            }
            return -1L;
        }
        size = size();
        while (size > j7) {
            zVar = zVar.f5346g;
            kotlin.jvm.internal.m.c(zVar);
            size -= zVar.f5342c - zVar.f5341b;
        }
        byte[] bArrT2 = bytes.t();
        byte b7 = bArrT2[0];
        int iC2 = bytes.C();
        long size3 = (size() - iC2) + 1;
        while (size < size3) {
            byte[] bArr2 = zVar.f5340a;
            long j9 = size3;
            int iMin2 = (int) Math.min(zVar.f5342c, (zVar.f5341b + size3) - size);
            i6 = (int) ((zVar.f5341b + j7) - size);
            while (i6 < iMin2) {
                if (bArr2[i6] != b7 || !X5.a.c(zVar, i6 + 1, bArrT2, 1, iC2)) {
                    i6++;
                }
            }
            size += zVar.f5342c - zVar.f5341b;
            zVar = zVar.f5345f;
            kotlin.jvm.internal.m.c(zVar);
            j7 = size;
            size3 = j9;
        }
        return -1L;
        return (i6 - zVar.f5341b) + size;
    }

    public int hashCode() {
        z zVar = this.f5293m;
        if (zVar == null) {
            return 0;
        }
        int i6 = 1;
        do {
            int i7 = zVar.f5342c;
            for (int i8 = zVar.f5341b; i8 < i7; i8++) {
                i6 = (i6 * 31) + zVar.f5340a[i8];
            }
            zVar = zVar.f5345f;
            kotlin.jvm.internal.m.c(zVar);
        } while (zVar != this.f5293m);
        return i6;
    }

    public long i0(k targetBytes) {
        kotlin.jvm.internal.m.f(targetBytes, "targetBytes");
        return j0(targetBytes, 0L);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public long j0(k targetBytes, long j6) {
        int i6;
        int i7;
        kotlin.jvm.internal.m.f(targetBytes, "targetBytes");
        long size = 0;
        if (j6 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j6).toString());
        }
        z zVar = this.f5293m;
        if (zVar == null) {
            return -1L;
        }
        if (size() - j6 < j6) {
            size = size();
            while (size > j6) {
                zVar = zVar.f5346g;
                kotlin.jvm.internal.m.c(zVar);
                size -= zVar.f5342c - zVar.f5341b;
            }
            if (targetBytes.C() == 2) {
                byte bN = targetBytes.n(0);
                byte bN2 = targetBytes.n(1);
                while (size < size()) {
                    byte[] bArr = zVar.f5340a;
                    i6 = (int) ((zVar.f5341b + j6) - size);
                    int i8 = zVar.f5342c;
                    while (i6 < i8) {
                        byte b6 = bArr[i6];
                        if (b6 == bN || b6 == bN2) {
                            i7 = zVar.f5341b;
                        } else {
                            i6++;
                        }
                    }
                    size += zVar.f5342c - zVar.f5341b;
                    zVar = zVar.f5345f;
                    kotlin.jvm.internal.m.c(zVar);
                    j6 = size;
                }
            } else {
                byte[] bArrT = targetBytes.t();
                while (size < size()) {
                    byte[] bArr2 = zVar.f5340a;
                    i6 = (int) ((zVar.f5341b + j6) - size);
                    int i9 = zVar.f5342c;
                    while (i6 < i9) {
                        byte b7 = bArr2[i6];
                        for (byte b8 : bArrT) {
                            if (b7 == b8) {
                                i7 = zVar.f5341b;
                            }
                        }
                        i6++;
                    }
                    size += zVar.f5342c - zVar.f5341b;
                    zVar = zVar.f5345f;
                    kotlin.jvm.internal.m.c(zVar);
                    j6 = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j7 = (zVar.f5342c - zVar.f5341b) + size;
            if (j7 > j6) {
                break;
            }
            zVar = zVar.f5345f;
            kotlin.jvm.internal.m.c(zVar);
            size = j7;
        }
        if (targetBytes.C() == 2) {
            byte bN3 = targetBytes.n(0);
            byte bN4 = targetBytes.n(1);
            while (size < size()) {
                byte[] bArr3 = zVar.f5340a;
                i6 = (int) ((zVar.f5341b + j6) - size);
                int i10 = zVar.f5342c;
                while (i6 < i10) {
                    byte b9 = bArr3[i6];
                    if (b9 == bN3 || b9 == bN4) {
                        i7 = zVar.f5341b;
                    } else {
                        i6++;
                    }
                }
                size += zVar.f5342c - zVar.f5341b;
                zVar = zVar.f5345f;
                kotlin.jvm.internal.m.c(zVar);
                j6 = size;
            }
        } else {
            byte[] bArrT2 = targetBytes.t();
            while (size < size()) {
                byte[] bArr4 = zVar.f5340a;
                i6 = (int) ((zVar.f5341b + j6) - size);
                int i11 = zVar.f5342c;
                while (i6 < i11) {
                    byte b10 = bArr4[i6];
                    for (byte b11 : bArrT2) {
                        if (b10 == b11) {
                            i7 = zVar.f5341b;
                        }
                    }
                    i6++;
                }
                size += zVar.f5342c - zVar.f5341b;
                zVar = zVar.f5345f;
                kotlin.jvm.internal.m.c(zVar);
                j6 = size;
            }
        }
        return -1L;
        return (i6 - i7) + size;
    }

    public final void k() throws EOFException {
        skip(size());
    }

    @Override // W5.j
    public void k0(C0432h sink, long j6) throws EOFException {
        kotlin.jvm.internal.m.f(sink, "sink");
        if (size() >= j6) {
            sink.r(this, j6);
        } else {
            sink.r(this, size());
            throw new EOFException();
        }
    }

    @Override // W5.j
    public k m(long j6) throws EOFException {
        if (j6 < 0 || j6 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j6).toString());
        }
        if (size() < j6) {
            throw new EOFException();
        }
        if (j6 < 4096) {
            return new k(a0(j6));
        }
        k kVarE0 = E0((int) j6);
        skip(j6);
        return kVarE0;
    }

    public boolean n0(long j6, k bytes) {
        kotlin.jvm.internal.m.f(bytes, "bytes");
        return p0(j6, bytes, 0, bytes.C());
    }

    @Override // W5.j
    public byte[] o() {
        return a0(size());
    }

    @Override // W5.j
    public void o0(long j6) throws EOFException {
        if (this.f5294n < j6) {
            throw new EOFException();
        }
    }

    @Override // W5.j
    public boolean p() {
        return this.f5294n == 0;
    }

    public boolean p0(long j6, k bytes, int i6, int i7) {
        kotlin.jvm.internal.m.f(bytes, "bytes");
        if (j6 < 0 || i6 < 0 || i7 < 0 || size() - j6 < i7 || bytes.C() - i6 < i7) {
            return false;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            if (Z(i8 + j6) != bytes.n(i6 + i8)) {
                return false;
            }
        }
        return true;
    }

    @Override // W5.C
    public void r(C0432h source, long j6) {
        z zVar;
        kotlin.jvm.internal.m.f(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC0429e.b(source.size(), 0L, j6);
        while (j6 > 0) {
            z zVar2 = source.f5293m;
            kotlin.jvm.internal.m.c(zVar2);
            int i6 = zVar2.f5342c;
            kotlin.jvm.internal.m.c(source.f5293m);
            if (j6 < i6 - r1.f5341b) {
                z zVar3 = this.f5293m;
                if (zVar3 != null) {
                    kotlin.jvm.internal.m.c(zVar3);
                    zVar = zVar3.f5346g;
                } else {
                    zVar = null;
                }
                if (zVar != null && zVar.f5344e) {
                    if ((zVar.f5342c + j6) - (zVar.f5343d ? 0 : zVar.f5341b) <= 8192) {
                        z zVar4 = source.f5293m;
                        kotlin.jvm.internal.m.c(zVar4);
                        zVar4.g(zVar, (int) j6);
                        source.C0(source.size() - j6);
                        C0(size() + j6);
                        return;
                    }
                }
                z zVar5 = source.f5293m;
                kotlin.jvm.internal.m.c(zVar5);
                source.f5293m = zVar5.e((int) j6);
            }
            z zVar6 = source.f5293m;
            kotlin.jvm.internal.m.c(zVar6);
            long j7 = zVar6.f5342c - zVar6.f5341b;
            source.f5293m = zVar6.b();
            z zVar7 = this.f5293m;
            if (zVar7 == null) {
                this.f5293m = zVar6;
                zVar6.f5346g = zVar6;
                zVar6.f5345f = zVar6;
            } else {
                kotlin.jvm.internal.m.c(zVar7);
                z zVar8 = zVar7.f5346g;
                kotlin.jvm.internal.m.c(zVar8);
                zVar8.c(zVar6).a();
            }
            source.C0(source.size() - j7);
            C0(size() + j7);
            j6 -= j7;
        }
    }

    @Override // W5.i
    public OutputStream r0() {
        return new c();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        z zVar = this.f5293m;
        if (zVar == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), zVar.f5342c - zVar.f5341b);
        sink.put(zVar.f5340a, zVar.f5341b, iMin);
        int i6 = zVar.f5341b + iMin;
        zVar.f5341b = i6;
        this.f5294n -= iMin;
        if (i6 == zVar.f5342c) {
            this.f5293m = zVar.b();
            A.b(zVar);
        }
        return iMin;
    }

    @Override // W5.j
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        z zVar = this.f5293m;
        kotlin.jvm.internal.m.c(zVar);
        int i6 = zVar.f5341b;
        int i7 = zVar.f5342c;
        int i8 = i6 + 1;
        byte b6 = zVar.f5340a[i6];
        C0(size() - 1);
        if (i8 != i7) {
            zVar.f5341b = i8;
            return b6;
        }
        this.f5293m = zVar.b();
        A.b(zVar);
        return b6;
    }

    @Override // W5.j
    public void readFully(byte[] sink) throws EOFException {
        kotlin.jvm.internal.m.f(sink, "sink");
        int i6 = 0;
        while (i6 < sink.length) {
            int i7 = read(sink, i6, sink.length - i6);
            if (i7 == -1) {
                throw new EOFException();
            }
            i6 += i7;
        }
    }

    @Override // W5.j
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        z zVar = this.f5293m;
        kotlin.jvm.internal.m.c(zVar);
        int i6 = zVar.f5341b;
        int i7 = zVar.f5342c;
        if (i7 - i6 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = zVar.f5340a;
        int i8 = i6 + 3;
        int i9 = ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6] & 255) << 24) | ((bArr[i6 + 2] & 255) << 8);
        int i10 = i6 + 4;
        int i11 = (bArr[i8] & 255) | i9;
        C0(size() - 4);
        if (i10 != i7) {
            zVar.f5341b = i10;
            return i11;
        }
        this.f5293m = zVar.b();
        A.b(zVar);
        return i11;
    }

    @Override // W5.j
    public long readLong() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        z zVar = this.f5293m;
        kotlin.jvm.internal.m.c(zVar);
        int i6 = zVar.f5341b;
        int i7 = zVar.f5342c;
        if (i7 - i6 < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = zVar.f5340a;
        int i8 = i6 + 7;
        long j6 = ((bArr[i6] & 255) << 56) | ((bArr[i6 + 1] & 255) << 48) | ((bArr[i6 + 2] & 255) << 40) | ((bArr[i6 + 3] & 255) << 32) | ((bArr[i6 + 4] & 255) << 24) | ((bArr[i6 + 5] & 255) << 16) | ((bArr[i6 + 6] & 255) << 8);
        int i9 = i6 + 8;
        long j7 = j6 | (bArr[i8] & 255);
        C0(size() - 8);
        if (i9 != i7) {
            zVar.f5341b = i9;
            return j7;
        }
        this.f5293m = zVar.b();
        A.b(zVar);
        return j7;
    }

    @Override // W5.j
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        z zVar = this.f5293m;
        kotlin.jvm.internal.m.c(zVar);
        int i6 = zVar.f5341b;
        int i7 = zVar.f5342c;
        if (i7 - i6 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = zVar.f5340a;
        int i8 = i6 + 1;
        int i9 = (bArr[i6] & 255) << 8;
        int i10 = i6 + 2;
        int i11 = (bArr[i8] & 255) | i9;
        C0(size() - 2);
        if (i10 == i7) {
            this.f5293m = zVar.b();
            A.b(zVar);
        } else {
            zVar.f5341b = i10;
        }
        return (short) i11;
    }

    public final long size() {
        return this.f5294n;
    }

    @Override // W5.j
    public void skip(long j6) throws EOFException {
        while (j6 > 0) {
            z zVar = this.f5293m;
            if (zVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j6, zVar.f5342c - zVar.f5341b);
            long j7 = iMin;
            C0(size() - j7);
            j6 -= j7;
            int i6 = zVar.f5341b + iMin;
            zVar.f5341b = i6;
            if (i6 == zVar.f5342c) {
                this.f5293m = zVar.b();
                A.b(zVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7 A[EDGE_INSN: B:43:0x00a7->B:37:0x00a7 BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // W5.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long t0() throws java.io.EOFException {
        /*
            r14 = this;
            long r0 = r14.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb1
            r0 = 0
            r1 = r0
            r4 = r2
        Ld:
            W5.z r6 = r14.f5293m
            kotlin.jvm.internal.m.c(r6)
            byte[] r7 = r6.f5340a
            int r8 = r6.f5341b
            int r9 = r6.f5342c
        L18:
            if (r8 >= r9) goto L93
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L27
            r11 = 57
            if (r10 > r11) goto L27
            int r11 = r10 + (-48)
            goto L3c
        L27:
            r11 = 97
            if (r10 < r11) goto L32
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L32
            int r11 = r10 + (-87)
            goto L3c
        L32:
            r11 = 65
            if (r10 < r11) goto L74
            r11 = 70
            if (r10 > r11) goto L74
            int r11 = r10 + (-55)
        L3c:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L4c
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L4c:
            W5.h r0 = new W5.h
            r0.<init>()
            W5.h r0 = r0.O(r4)
            W5.h r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.c0()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L74:
            if (r0 == 0) goto L78
            r1 = 1
            goto L93
        L78:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = W5.AbstractC0429e.j(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L93:
            if (r8 != r9) goto L9f
            W5.z r7 = r6.b()
            r14.f5293m = r7
            W5.A.b(r6)
            goto La1
        L9f:
            r6.f5341b = r8
        La1:
            if (r1 != 0) goto La7
            W5.z r6 = r14.f5293m
            if (r6 != 0) goto Ld
        La7:
            long r1 = r14.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.C0(r1)
            return r4
        Lb1:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: W5.C0432h.t0():long");
    }

    @Override // W5.E
    public F timeout() {
        return F.f5268e;
    }

    public String toString() {
        return D0().toString();
    }

    @Override // W5.j
    public InputStream u0() {
        return new b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        r1 = new W5.C0432h().K0(r8).J0(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        r1.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: " + r1.c0());
     */
    @Override // W5.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long w() throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W5.C0432h.w():long");
    }

    public final a w0(a unsafeCursor) {
        kotlin.jvm.internal.m.f(unsafeCursor, "unsafeCursor");
        return X5.a.a(this, unsafeCursor);
    }

    public int y0() {
        return AbstractC0429e.h(readInt());
    }

    @Override // W5.j
    public String z(long j6) throws EOFException {
        if (j6 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j6).toString());
        }
        long j7 = j6 != Long.MAX_VALUE ? j6 + 1 : Long.MAX_VALUE;
        long jE0 = e0((byte) 10, 0L, j7);
        if (jE0 != -1) {
            return X5.a.d(this, jE0);
        }
        if (j7 < size() && Z(j7 - 1) == 13 && Z(j7) == 10) {
            return X5.a.d(this, j7);
        }
        C0432h c0432h = new C0432h();
        V(c0432h, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j6) + " content=" + c0432h.P().s() + (char) 8230);
    }

    public short z0() {
        return AbstractC0429e.i(readShort());
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: W5.h$b */
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C0432h.this.size(), ViewDefaults.NUMBER_OF_LINES);
        }

        @Override // java.io.InputStream
        public int read() {
            if (C0432h.this.size() > 0) {
                return C0432h.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C0432h.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i6, int i7) {
            kotlin.jvm.internal.m.f(sink, "sink");
            return C0432h.this.read(sink, i6, i7);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.m.f(source, "source");
        int iRemaining = source.remaining();
        int i6 = iRemaining;
        while (i6 > 0) {
            z zVarF0 = F0(1);
            int iMin = Math.min(i6, 8192 - zVarF0.f5342c);
            source.get(zVarF0.f5340a, zVarF0.f5342c, iMin);
            i6 -= iMin;
            zVarF0.f5342c += iMin;
        }
        this.f5294n += iRemaining;
        return iRemaining;
    }

    public int read(byte[] sink, int i6, int i7) {
        kotlin.jvm.internal.m.f(sink, "sink");
        AbstractC0429e.b(sink.length, i6, i7);
        z zVar = this.f5293m;
        if (zVar == null) {
            return -1;
        }
        int iMin = Math.min(i7, zVar.f5342c - zVar.f5341b);
        byte[] bArr = zVar.f5340a;
        int i8 = zVar.f5341b;
        AbstractC0384i.e(bArr, sink, i6, i8, i8 + iMin);
        zVar.f5341b += iMin;
        C0(size() - iMin);
        if (zVar.f5341b == zVar.f5342c) {
            this.f5293m = zVar.b();
            A.b(zVar);
        }
        return iMin;
    }

    @Override // W5.i
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public C0432h n() {
        return this;
    }

    @Override // W5.i
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public C0432h u() {
        return this;
    }

    @Override // W5.j, W5.i
    public C0432h c() {
        return this;
    }

    @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // W5.i, W5.C, java.io.Flushable
    public void flush() {
    }

    @Override // W5.E
    public long read(C0432h sink, long j6) {
        kotlin.jvm.internal.m.f(sink, "sink");
        if (j6 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j6 > size()) {
            j6 = size();
        }
        sink.r(this, j6);
        return j6;
    }
}
