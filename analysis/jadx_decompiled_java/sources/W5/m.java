package W5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class m implements C {

    /* renamed from: m, reason: collision with root package name */
    private final C f5312m;

    public m(C delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f5312m = delegate;
    }

    @Override // W5.C, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5312m.close();
    }

    @Override // W5.C, java.io.Flushable
    public void flush() {
        this.f5312m.flush();
    }

    @Override // W5.C
    public void r(C0432h source, long j6) {
        kotlin.jvm.internal.m.f(source, "source");
        this.f5312m.r(source, j6);
    }

    @Override // W5.C
    public F timeout() {
        return this.f5312m.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f5312m + ')';
    }
}
