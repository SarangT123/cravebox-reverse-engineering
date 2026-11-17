package W5;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p implements E {

    /* renamed from: m, reason: collision with root package name */
    private byte f5314m;

    /* renamed from: n, reason: collision with root package name */
    private final y f5315n;

    /* renamed from: o, reason: collision with root package name */
    private final Inflater f5316o;

    /* renamed from: p, reason: collision with root package name */
    private final q f5317p;

    /* renamed from: q, reason: collision with root package name */
    private final CRC32 f5318q;

    public p(E source) {
        kotlin.jvm.internal.m.f(source, "source");
        y yVar = new y(source);
        this.f5315n = yVar;
        Inflater inflater = new Inflater(true);
        this.f5316o = inflater;
        this.f5317p = new q((j) yVar, inflater);
        this.f5318q = new CRC32();
    }

    private final void f(String str, int i6, int i7) throws IOException {
        if (i7 == i6) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i7), Integer.valueOf(i6)}, 3));
        kotlin.jvm.internal.m.e(str2, "format(this, *args)");
        throw new IOException(str2);
    }

    private final void h() throws IOException {
        this.f5315n.o0(10L);
        byte bZ = this.f5315n.f5336n.Z(3L);
        boolean z6 = ((bZ >> 1) & 1) == 1;
        if (z6) {
            k(this.f5315n.f5336n, 0L, 10L);
        }
        f("ID1ID2", 8075, this.f5315n.readShort());
        this.f5315n.skip(8L);
        if (((bZ >> 2) & 1) == 1) {
            this.f5315n.o0(2L);
            if (z6) {
                k(this.f5315n.f5336n, 0L, 2L);
            }
            long jZ0 = this.f5315n.f5336n.z0() & 65535;
            this.f5315n.o0(jZ0);
            if (z6) {
                k(this.f5315n.f5336n, 0L, jZ0);
            }
            this.f5315n.skip(jZ0);
        }
        if (((bZ >> 3) & 1) == 1) {
            long jF = this.f5315n.f((byte) 0);
            if (jF == -1) {
                throw new EOFException();
            }
            if (z6) {
                k(this.f5315n.f5336n, 0L, jF + 1);
            }
            this.f5315n.skip(jF + 1);
        }
        if (((bZ >> 4) & 1) == 1) {
            long jF2 = this.f5315n.f((byte) 0);
            if (jF2 == -1) {
                throw new EOFException();
            }
            if (z6) {
                k(this.f5315n.f5336n, 0L, jF2 + 1);
            }
            this.f5315n.skip(jF2 + 1);
        }
        if (z6) {
            f("FHCRC", this.f5315n.k(), (short) this.f5318q.getValue());
            this.f5318q.reset();
        }
    }

    private final void i() throws IOException {
        f("CRC", this.f5315n.i(), (int) this.f5318q.getValue());
        f("ISIZE", this.f5315n.i(), (int) this.f5316o.getBytesWritten());
    }

    private final void k(C0432h c0432h, long j6, long j7) {
        z zVar = c0432h.f5293m;
        kotlin.jvm.internal.m.c(zVar);
        while (true) {
            int i6 = zVar.f5342c;
            int i7 = zVar.f5341b;
            if (j6 < i6 - i7) {
                break;
            }
            j6 -= i6 - i7;
            zVar = zVar.f5345f;
            kotlin.jvm.internal.m.c(zVar);
        }
        while (j7 > 0) {
            int iMin = (int) Math.min(zVar.f5342c - r6, j7);
            this.f5318q.update(zVar.f5340a, (int) (zVar.f5341b + j6), iMin);
            j7 -= iMin;
            zVar = zVar.f5345f;
            kotlin.jvm.internal.m.c(zVar);
            j6 = 0;
        }
    }

    @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5317p.close();
    }

    @Override // W5.E
    public long read(C0432h sink, long j6) throws DataFormatException, IOException {
        p pVar;
        kotlin.jvm.internal.m.f(sink, "sink");
        if (j6 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (j6 == 0) {
            return 0L;
        }
        if (this.f5314m == 0) {
            h();
            this.f5314m = (byte) 1;
        }
        if (this.f5314m == 1) {
            long size = sink.size();
            long j7 = this.f5317p.read(sink, j6);
            if (j7 != -1) {
                k(sink, size, j7);
                return j7;
            }
            pVar = this;
            pVar.f5314m = (byte) 2;
        } else {
            pVar = this;
        }
        if (pVar.f5314m == 2) {
            i();
            pVar.f5314m = (byte) 3;
            if (!pVar.f5315n.p()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // W5.E
    public F timeout() {
        return this.f5315n.timeout();
    }
}
