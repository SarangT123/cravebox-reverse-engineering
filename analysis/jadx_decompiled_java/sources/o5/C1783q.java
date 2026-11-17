package o5;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1783q extends C1749A {

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f16813c = AtomicIntegerFieldUpdater.newUpdater(C1783q.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C1783q(X4.e eVar, Throwable th, boolean z6) {
        if (th == null) {
            th = new CancellationException("Continuation " + eVar + " was cancelled normally");
        }
        super(th, z6);
        this._resumed$volatile = 0;
    }

    public final boolean e() {
        return f16813c.compareAndSet(this, 0, 1);
    }
}
