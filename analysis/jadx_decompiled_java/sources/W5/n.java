package W5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class n implements E {
    private final E delegate;

    public n(E delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.delegate = delegate;
    }

    /* renamed from: -deprecated_delegate, reason: not valid java name */
    public final E m0deprecated_delegate() {
        return this.delegate;
    }

    @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final E delegate() {
        return this.delegate;
    }

    @Override // W5.E
    public long read(C0432h sink, long j6) {
        kotlin.jvm.internal.m.f(sink, "sink");
        return this.delegate.read(sink, j6);
    }

    @Override // W5.E
    public F timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
