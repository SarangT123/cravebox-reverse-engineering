package W5;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class r implements E {

    /* renamed from: m, reason: collision with root package name */
    private final InputStream f5323m;

    /* renamed from: n, reason: collision with root package name */
    private final F f5324n;

    public r(InputStream input, F timeout) {
        kotlin.jvm.internal.m.f(input, "input");
        kotlin.jvm.internal.m.f(timeout, "timeout");
        this.f5323m = input;
        this.f5324n = timeout;
    }

    @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5323m.close();
    }

    @Override // W5.E
    public long read(C0432h sink, long j6) throws IOException {
        kotlin.jvm.internal.m.f(sink, "sink");
        if (j6 == 0) {
            return 0L;
        }
        if (j6 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        try {
            this.f5324n.f();
            z zVarF0 = sink.F0(1);
            int i6 = this.f5323m.read(zVarF0.f5340a, zVarF0.f5342c, (int) Math.min(j6, 8192 - zVarF0.f5342c));
            if (i6 != -1) {
                zVarF0.f5342c += i6;
                long j7 = i6;
                sink.C0(sink.size() + j7);
                return j7;
            }
            if (zVarF0.f5341b != zVarF0.f5342c) {
                return -1L;
            }
            sink.f5293m = zVarF0.b();
            A.b(zVarF0);
            return -1L;
        } catch (AssertionError e6) {
            if (s.e(e6)) {
                throw new IOException(e6);
            }
            throw e6;
        }
    }

    @Override // W5.E
    public F timeout() {
        return this.f5324n;
    }

    public String toString() {
        return "source(" + this.f5323m + ')';
    }
}
