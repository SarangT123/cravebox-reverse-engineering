package W5;

import com.facebook.react.uimanager.ViewDefaults;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import m5.AbstractC1708a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class y implements j {

    /* renamed from: m, reason: collision with root package name */
    public final E f5335m;

    /* renamed from: n, reason: collision with root package name */
    public final C0432h f5336n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5337o;

    public y(E source) {
        kotlin.jvm.internal.m.f(source, "source");
        this.f5335m = source;
        this.f5336n = new C0432h();
    }

    @Override // W5.j
    public String J(Charset charset) {
        kotlin.jvm.internal.m.f(charset, "charset");
        this.f5336n.C(this.f5335m);
        return this.f5336n.J(charset);
    }

    @Override // W5.j
    public long K(C sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        long j6 = 0;
        while (this.f5335m.read(this.f5336n, 8192L) != -1) {
            long jR = this.f5336n.R();
            if (jR > 0) {
                j6 += jR;
                sink.r(this.f5336n, jR);
            }
        }
        if (this.f5336n.size() <= 0) {
            return j6;
        }
        long size = j6 + this.f5336n.size();
        C0432h c0432h = this.f5336n;
        sink.r(c0432h, c0432h.size());
        return size;
    }

    @Override // W5.j
    public int N(v options) throws EOFException {
        kotlin.jvm.internal.m.f(options, "options");
        if (this.f5337o) {
            throw new IllegalStateException("closed");
        }
        do {
            int iE = X5.a.e(this.f5336n, options, true);
            if (iE != -2) {
                if (iE == -1) {
                    return -1;
                }
                this.f5336n.skip(options.l()[iE].C());
                return iE;
            }
        } while (this.f5335m.read(this.f5336n, 8192L) != -1);
        return -1;
    }

    @Override // W5.j
    public k P() {
        this.f5336n.C(this.f5335m);
        return this.f5336n.P();
    }

    @Override // W5.j
    public String U() {
        return z(Long.MAX_VALUE);
    }

    @Override // W5.j
    public byte[] a0(long j6) throws EOFException {
        o0(j6);
        return this.f5336n.a0(j6);
    }

    @Override // W5.j, W5.i
    public C0432h c() {
        return this.f5336n;
    }

    @Override // W5.j
    public String c0() {
        this.f5336n.C(this.f5335m);
        return this.f5336n.c0();
    }

    @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.f5337o) {
            return;
        }
        this.f5337o = true;
        this.f5335m.close();
        this.f5336n.k();
    }

    public long f(byte b6) {
        return h(b6, 0L, Long.MAX_VALUE);
    }

    public long h(byte b6, long j6, long j7) {
        if (this.f5337o) {
            throw new IllegalStateException("closed");
        }
        if (0 > j6 || j6 > j7) {
            throw new IllegalArgumentException(("fromIndex=" + j6 + " toIndex=" + j7).toString());
        }
        long jMax = j6;
        while (jMax < j7) {
            byte b7 = b6;
            long j8 = j7;
            long jE0 = this.f5336n.e0(b7, jMax, j8);
            if (jE0 != -1) {
                return jE0;
            }
            long size = this.f5336n.size();
            if (size >= j8 || this.f5335m.read(this.f5336n, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b6 = b7;
            j7 = j8;
        }
        return -1L;
    }

    public int i() throws EOFException {
        o0(4L);
        return this.f5336n.y0();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f5337o;
    }

    public short k() throws EOFException {
        o0(2L);
        return this.f5336n.z0();
    }

    @Override // W5.j
    public void k0(C0432h sink, long j6) throws EOFException {
        kotlin.jvm.internal.m.f(sink, "sink");
        try {
            o0(j6);
            this.f5336n.k0(sink, j6);
        } catch (EOFException e6) {
            sink.C(this.f5336n);
            throw e6;
        }
    }

    @Override // W5.j
    public k m(long j6) throws EOFException {
        o0(j6);
        return this.f5336n.m(j6);
    }

    @Override // W5.j
    public byte[] o() {
        this.f5336n.C(this.f5335m);
        return this.f5336n.o();
    }

    @Override // W5.j
    public void o0(long j6) throws EOFException {
        if (!t(j6)) {
            throw new EOFException();
        }
    }

    @Override // W5.j
    public boolean p() {
        if (this.f5337o) {
            throw new IllegalStateException("closed");
        }
        return this.f5336n.p() && this.f5335m.read(this.f5336n, 8192L) == -1;
    }

    @Override // W5.E
    public long read(C0432h sink, long j6) {
        kotlin.jvm.internal.m.f(sink, "sink");
        if (j6 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (this.f5337o) {
            throw new IllegalStateException("closed");
        }
        if (this.f5336n.size() == 0 && this.f5335m.read(this.f5336n, 8192L) == -1) {
            return -1L;
        }
        return this.f5336n.read(sink, Math.min(j6, this.f5336n.size()));
    }

    @Override // W5.j
    public byte readByte() throws EOFException {
        o0(1L);
        return this.f5336n.readByte();
    }

    @Override // W5.j
    public void readFully(byte[] sink) throws EOFException {
        kotlin.jvm.internal.m.f(sink, "sink");
        try {
            o0(sink.length);
            this.f5336n.readFully(sink);
        } catch (EOFException e6) {
            int i6 = 0;
            while (this.f5336n.size() > 0) {
                C0432h c0432h = this.f5336n;
                int i7 = c0432h.read(sink, i6, (int) c0432h.size());
                if (i7 == -1) {
                    throw new AssertionError();
                }
                i6 += i7;
            }
            throw e6;
        }
    }

    @Override // W5.j
    public int readInt() throws EOFException {
        o0(4L);
        return this.f5336n.readInt();
    }

    @Override // W5.j
    public long readLong() throws EOFException {
        o0(8L);
        return this.f5336n.readLong();
    }

    @Override // W5.j
    public short readShort() throws EOFException {
        o0(2L);
        return this.f5336n.readShort();
    }

    @Override // W5.j
    public void skip(long j6) throws EOFException {
        if (this.f5337o) {
            throw new IllegalStateException("closed");
        }
        while (j6 > 0) {
            if (this.f5336n.size() == 0 && this.f5335m.read(this.f5336n, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j6, this.f5336n.size());
            this.f5336n.skip(jMin);
            j6 -= jMin;
        }
    }

    public boolean t(long j6) {
        if (j6 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (this.f5337o) {
            throw new IllegalStateException("closed");
        }
        while (this.f5336n.size() < j6) {
            if (this.f5335m.read(this.f5336n, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // W5.j
    public long t0() throws EOFException {
        byte bZ;
        o0(1L);
        int i6 = 0;
        while (true) {
            int i7 = i6 + 1;
            if (!t(i7)) {
                break;
            }
            bZ = this.f5336n.Z(i6);
            if ((bZ < 48 || bZ > 57) && ((bZ < 97 || bZ > 102) && (bZ < 65 || bZ > 70))) {
                break;
            }
            i6 = i7;
        }
        if (i6 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            String string = Integer.toString(bZ, AbstractC1708a.a(AbstractC1708a.a(16)));
            kotlin.jvm.internal.m.e(string, "toString(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return this.f5336n.t0();
    }

    @Override // W5.E
    public F timeout() {
        return this.f5335m.timeout();
    }

    public String toString() {
        return "buffer(" + this.f5335m + ')';
    }

    @Override // W5.j
    public InputStream u0() {
        return new a();
    }

    @Override // W5.j
    public long w() throws EOFException {
        byte bZ;
        o0(1L);
        long j6 = 0;
        while (true) {
            long j7 = j6 + 1;
            if (!t(j7)) {
                break;
            }
            bZ = this.f5336n.Z(j6);
            if ((bZ < 48 || bZ > 57) && !(j6 == 0 && bZ == 45)) {
                break;
            }
            j6 = j7;
        }
        if (j6 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected a digit or '-' but was 0x");
            String string = Integer.toString(bZ, AbstractC1708a.a(AbstractC1708a.a(16)));
            kotlin.jvm.internal.m.e(string, "toString(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return this.f5336n.w();
    }

    @Override // W5.j
    public String z(long j6) throws EOFException {
        if (j6 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j6).toString());
        }
        long j7 = j6 == Long.MAX_VALUE ? Long.MAX_VALUE : j6 + 1;
        long jH = h((byte) 10, 0L, j7);
        if (jH != -1) {
            return X5.a.d(this.f5336n, jH);
        }
        if (j7 < Long.MAX_VALUE && t(j7) && this.f5336n.Z(j7 - 1) == 13 && t(j7 + 1) && this.f5336n.Z(j7) == 10) {
            return X5.a.d(this.f5336n, j7);
        }
        C0432h c0432h = new C0432h();
        C0432h c0432h2 = this.f5336n;
        c0432h2.V(c0432h, 0L, Math.min(32, c0432h2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f5336n.size(), j6) + " content=" + c0432h.P().s() + (char) 8230);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            y yVar = y.this;
            if (yVar.f5337o) {
                throw new IOException("closed");
            }
            return (int) Math.min(yVar.f5336n.size(), ViewDefaults.NUMBER_OF_LINES);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            y.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            y yVar = y.this;
            if (yVar.f5337o) {
                throw new IOException("closed");
            }
            if (yVar.f5336n.size() == 0) {
                y yVar2 = y.this;
                if (yVar2.f5335m.read(yVar2.f5336n, 8192L) == -1) {
                    return -1;
                }
            }
            return y.this.f5336n.readByte() & 255;
        }

        public String toString() {
            return y.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int i6, int i7) throws IOException {
            kotlin.jvm.internal.m.f(data, "data");
            if (!y.this.f5337o) {
                AbstractC0429e.b(data.length, i6, i7);
                if (y.this.f5336n.size() == 0) {
                    y yVar = y.this;
                    if (yVar.f5335m.read(yVar.f5336n, 8192L) == -1) {
                        return -1;
                    }
                }
                return y.this.f5336n.read(data, i6, i7);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        if (this.f5336n.size() == 0 && this.f5335m.read(this.f5336n, 8192L) == -1) {
            return -1;
        }
        return this.f5336n.read(sink);
    }
}
