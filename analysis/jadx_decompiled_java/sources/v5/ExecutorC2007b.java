package v5;

import java.util.concurrent.Executor;
import o5.AbstractC1772k0;
import o5.H;
import t5.D;
import t5.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: v5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC2007b extends AbstractC1772k0 implements Executor {

    /* renamed from: p, reason: collision with root package name */
    public static final ExecutorC2007b f17612p = new ExecutorC2007b();

    /* renamed from: q, reason: collision with root package name */
    private static final H f17613q = H.z0(k.f17630o, F.e("kotlinx.coroutines.io.parallelism", j5.d.c(64, D.a()), 0, 0, 12, null), null, 2, null);

    private ExecutorC2007b() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        w0(X4.j.f5475m, runnable);
    }

    @Override // o5.H
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // o5.H
    public void w0(X4.i iVar, Runnable runnable) {
        f17613q.w0(iVar, runnable);
    }

    @Override // o5.H
    public H y0(int i6, String str) {
        return k.f17630o.y0(i6, str);
    }
}
