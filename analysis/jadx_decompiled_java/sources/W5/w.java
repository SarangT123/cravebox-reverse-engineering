package W5;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class w implements C {

    /* renamed from: m, reason: collision with root package name */
    private final OutputStream f5329m;

    /* renamed from: n, reason: collision with root package name */
    private final F f5330n;

    public w(OutputStream out, F timeout) {
        kotlin.jvm.internal.m.f(out, "out");
        kotlin.jvm.internal.m.f(timeout, "timeout");
        this.f5329m = out;
        this.f5330n = timeout;
    }

    @Override // W5.C, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5329m.close();
    }

    @Override // W5.C, java.io.Flushable
    public void flush() throws IOException {
        this.f5329m.flush();
    }

    @Override // W5.C
    public void r(C0432h source, long j6) throws IOException {
        kotlin.jvm.internal.m.f(source, "source");
        AbstractC0429e.b(source.size(), 0L, j6);
        while (j6 > 0) {
            this.f5330n.f();
            z zVar = source.f5293m;
            kotlin.jvm.internal.m.c(zVar);
            int iMin = (int) Math.min(j6, zVar.f5342c - zVar.f5341b);
            this.f5329m.write(zVar.f5340a, zVar.f5341b, iMin);
            zVar.f5341b += iMin;
            long j7 = iMin;
            j6 -= j7;
            source.C0(source.size() - j7);
            if (zVar.f5341b == zVar.f5342c) {
                source.f5293m = zVar.b();
                A.b(zVar);
            }
        }
    }

    @Override // W5.C
    public F timeout() {
        return this.f5330n;
    }

    public String toString() {
        return "sink(" + this.f5329m + ')';
    }
}
