package o5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1785r0 extends x0 {

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f16816r = AtomicIntegerFieldUpdater.newUpdater(C1785r0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* renamed from: q, reason: collision with root package name */
    private final Function1 f16817q;

    public C1785r0(Function1 function1) {
        this.f16817q = function1;
    }

    @Override // o5.x0
    public boolean v() {
        return true;
    }

    @Override // o5.x0
    public void w(Throwable th) {
        if (f16816r.compareAndSet(this, 0, 1)) {
            this.f16817q.d(th);
        }
    }
}
