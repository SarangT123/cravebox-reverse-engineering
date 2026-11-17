package W5;

import java.io.EOFException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0431g implements C {
    @Override // W5.C
    public void r(C0432h source, long j6) throws EOFException {
        kotlin.jvm.internal.m.f(source, "source");
        source.skip(j6);
    }

    @Override // W5.C
    public F timeout() {
        return F.f5268e;
    }

    @Override // W5.C, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // W5.C, java.io.Flushable
    public void flush() {
    }
}
