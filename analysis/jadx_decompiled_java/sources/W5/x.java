package W5;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class x implements i {

    /* renamed from: m, reason: collision with root package name */
    public final C f5331m;

    /* renamed from: n, reason: collision with root package name */
    public final C0432h f5332n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5333o;

    public x(C sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        this.f5331m = sink;
        this.f5332n = new C0432h();
    }

    @Override // W5.i
    public long C(E source) {
        kotlin.jvm.internal.m.f(source, "source");
        long j6 = 0;
        while (true) {
            long j7 = source.read(this.f5332n, 8192L);
            if (j7 == -1) {
                return j6;
            }
            j6 += j7;
            u();
        }
    }

    @Override // W5.i
    public i E(k byteString) {
        kotlin.jvm.internal.m.f(byteString, "byteString");
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        this.f5332n.E(byteString);
        return u();
    }

    @Override // W5.i
    public i H(String string) {
        kotlin.jvm.internal.m.f(string, "string");
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        this.f5332n.H(string);
        return u();
    }

    @Override // W5.i
    public i O(long j6) {
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        this.f5332n.O(j6);
        return u();
    }

    @Override // W5.i
    public C0432h c() {
        return this.f5332n;
    }

    @Override // W5.C, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f5333o) {
            return;
        }
        try {
            if (this.f5332n.size() > 0) {
                C c6 = this.f5331m;
                C0432h c0432h = this.f5332n;
                c6.r(c0432h, c0432h.size());
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f5331m.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f5333o = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // W5.i, W5.C, java.io.Flushable
    public void flush() {
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        if (this.f5332n.size() > 0) {
            C c6 = this.f5331m;
            C0432h c0432h = this.f5332n;
            c6.r(c0432h, c0432h.size());
        }
        this.f5331m.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f5333o;
    }

    @Override // W5.i
    public i n() {
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        long size = this.f5332n.size();
        if (size > 0) {
            this.f5331m.r(this.f5332n, size);
        }
        return this;
    }

    @Override // W5.i
    public i q0(long j6) {
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        this.f5332n.q0(j6);
        return u();
    }

    @Override // W5.C
    public void r(C0432h source, long j6) {
        kotlin.jvm.internal.m.f(source, "source");
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        this.f5332n.r(source, j6);
        u();
    }

    @Override // W5.i
    public OutputStream r0() {
        return new a();
    }

    @Override // W5.C
    public F timeout() {
        return this.f5331m.timeout();
    }

    public String toString() {
        return "buffer(" + this.f5331m + ')';
    }

    @Override // W5.i
    public i u() {
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        long jR = this.f5332n.R();
        if (jR > 0) {
            this.f5331m.r(this.f5332n, jR);
        }
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.m.f(source, "source");
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f5332n.write(source);
        u();
        return iWrite;
    }

    @Override // W5.i
    public i writeByte(int i6) {
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        this.f5332n.writeByte(i6);
        return u();
    }

    @Override // W5.i
    public i writeInt(int i6) {
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        this.f5332n.writeInt(i6);
        return u();
    }

    @Override // W5.i
    public i writeShort(int i6) {
        if (this.f5333o) {
            throw new IllegalStateException("closed");
        }
        this.f5332n.writeShort(i6);
        return u();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            x.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            x xVar = x.this;
            if (xVar.f5333o) {
                return;
            }
            xVar.flush();
        }

        public String toString() {
            return x.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i6) throws IOException {
            x xVar = x.this;
            if (xVar.f5333o) {
                throw new IOException("closed");
            }
            xVar.f5332n.writeByte((byte) i6);
            x.this.u();
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i6, int i7) throws IOException {
            kotlin.jvm.internal.m.f(data, "data");
            x xVar = x.this;
            if (!xVar.f5333o) {
                xVar.f5332n.write(data, i6, i7);
                x.this.u();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // W5.i
    public i write(byte[] source) {
        kotlin.jvm.internal.m.f(source, "source");
        if (!this.f5333o) {
            this.f5332n.write(source);
            return u();
        }
        throw new IllegalStateException("closed");
    }

    @Override // W5.i
    public i write(byte[] source, int i6, int i7) {
        kotlin.jvm.internal.m.f(source, "source");
        if (!this.f5333o) {
            this.f5332n.write(source, i6, i7);
            return u();
        }
        throw new IllegalStateException("closed");
    }
}
