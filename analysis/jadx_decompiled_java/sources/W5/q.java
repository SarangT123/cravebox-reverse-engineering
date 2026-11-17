package W5;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class q implements E {

    /* renamed from: m, reason: collision with root package name */
    private final j f5319m;

    /* renamed from: n, reason: collision with root package name */
    private final Inflater f5320n;

    /* renamed from: o, reason: collision with root package name */
    private int f5321o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f5322p;

    public q(j source, Inflater inflater) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(inflater, "inflater");
        this.f5319m = source;
        this.f5320n = inflater;
    }

    private final void i() {
        int i6 = this.f5321o;
        if (i6 == 0) {
            return;
        }
        int remaining = i6 - this.f5320n.getRemaining();
        this.f5321o -= remaining;
        this.f5319m.skip(remaining);
    }

    @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f5322p) {
            return;
        }
        this.f5320n.end();
        this.f5322p = true;
        this.f5319m.close();
    }

    public final long f(C0432h sink, long j6) throws DataFormatException, IOException {
        kotlin.jvm.internal.m.f(sink, "sink");
        if (j6 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (this.f5322p) {
            throw new IllegalStateException("closed");
        }
        if (j6 == 0) {
            return 0L;
        }
        try {
            z zVarF0 = sink.F0(1);
            int iMin = (int) Math.min(j6, 8192 - zVarF0.f5342c);
            h();
            int iInflate = this.f5320n.inflate(zVarF0.f5340a, zVarF0.f5342c, iMin);
            i();
            if (iInflate > 0) {
                zVarF0.f5342c += iInflate;
                long j7 = iInflate;
                sink.C0(sink.size() + j7);
                return j7;
            }
            if (zVarF0.f5341b == zVarF0.f5342c) {
                sink.f5293m = zVarF0.b();
                A.b(zVarF0);
            }
            return 0L;
        } catch (DataFormatException e6) {
            throw new IOException(e6);
        }
    }

    public final boolean h() {
        if (!this.f5320n.needsInput()) {
            return false;
        }
        if (this.f5319m.p()) {
            return true;
        }
        z zVar = this.f5319m.c().f5293m;
        kotlin.jvm.internal.m.c(zVar);
        int i6 = zVar.f5342c;
        int i7 = zVar.f5341b;
        int i8 = i6 - i7;
        this.f5321o = i8;
        this.f5320n.setInput(zVar.f5340a, i7, i8);
        return false;
    }

    @Override // W5.E
    public long read(C0432h sink, long j6) throws DataFormatException, IOException {
        kotlin.jvm.internal.m.f(sink, "sink");
        do {
            long jF = f(sink, j6);
            if (jF > 0) {
                return jF;
            }
            if (this.f5320n.finished() || this.f5320n.needsDictionary()) {
                return -1L;
            }
        } while (!this.f5319m.p());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // W5.E
    public F timeout() {
        return this.f5319m.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q(E source, Inflater inflater) {
        this(s.d(source), inflater);
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(inflater, "inflater");
    }
}
