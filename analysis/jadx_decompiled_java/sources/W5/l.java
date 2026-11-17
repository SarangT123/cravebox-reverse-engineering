package W5;

import java.util.zip.Deflater;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l implements C {

    /* renamed from: m, reason: collision with root package name */
    private final i f5309m;

    /* renamed from: n, reason: collision with root package name */
    private final Deflater f5310n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f5311o;

    public l(i sink, Deflater deflater) {
        kotlin.jvm.internal.m.f(sink, "sink");
        kotlin.jvm.internal.m.f(deflater, "deflater");
        this.f5309m = sink;
        this.f5310n = deflater;
    }

    private final void f(boolean z6) {
        z zVarF0;
        int iDeflate;
        C0432h c0432hC = this.f5309m.c();
        while (true) {
            zVarF0 = c0432hC.F0(1);
            if (z6) {
                Deflater deflater = this.f5310n;
                byte[] bArr = zVarF0.f5340a;
                int i6 = zVarF0.f5342c;
                iDeflate = deflater.deflate(bArr, i6, 8192 - i6, 2);
            } else {
                Deflater deflater2 = this.f5310n;
                byte[] bArr2 = zVarF0.f5340a;
                int i7 = zVarF0.f5342c;
                iDeflate = deflater2.deflate(bArr2, i7, 8192 - i7);
            }
            if (iDeflate > 0) {
                zVarF0.f5342c += iDeflate;
                c0432hC.C0(c0432hC.size() + iDeflate);
                this.f5309m.u();
            } else if (this.f5310n.needsInput()) {
                break;
            }
        }
        if (zVarF0.f5341b == zVarF0.f5342c) {
            c0432hC.f5293m = zVarF0.b();
            A.b(zVarF0);
        }
    }

    @Override // W5.C, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f5311o) {
            return;
        }
        try {
            h();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f5310n.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f5309m.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f5311o = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // W5.C, java.io.Flushable
    public void flush() {
        f(true);
        this.f5309m.flush();
    }

    public final void h() {
        this.f5310n.finish();
        f(false);
    }

    @Override // W5.C
    public void r(C0432h source, long j6) {
        kotlin.jvm.internal.m.f(source, "source");
        AbstractC0429e.b(source.size(), 0L, j6);
        while (j6 > 0) {
            z zVar = source.f5293m;
            kotlin.jvm.internal.m.c(zVar);
            int iMin = (int) Math.min(j6, zVar.f5342c - zVar.f5341b);
            this.f5310n.setInput(zVar.f5340a, zVar.f5341b, iMin);
            f(false);
            long j7 = iMin;
            source.C0(source.size() - j7);
            int i6 = zVar.f5341b + iMin;
            zVar.f5341b = i6;
            if (i6 == zVar.f5342c) {
                source.f5293m = zVar.b();
                A.b(zVar);
            }
            j6 -= j7;
        }
    }

    @Override // W5.C
    public F timeout() {
        return this.f5309m.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.f5309m + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(C sink, Deflater deflater) {
        this(s.c(sink), deflater);
        kotlin.jvm.internal.m.f(sink, "sink");
        kotlin.jvm.internal.m.f(deflater, "deflater");
    }
}
