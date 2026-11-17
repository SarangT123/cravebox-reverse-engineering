package y2;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class z implements InterfaceC2107G {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f18160a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f18161b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC2119e f18162c;

    public z(Executor executor, InterfaceC2119e interfaceC2119e) {
        this.f18160a = executor;
        this.f18162c = interfaceC2119e;
    }

    final /* synthetic */ Object a() {
        return this.f18161b;
    }

    final /* synthetic */ InterfaceC2119e b() {
        return this.f18162c;
    }

    @Override // y2.InterfaceC2107G
    public final void c(AbstractC2124j abstractC2124j) {
        synchronized (this.f18161b) {
            try {
                if (this.f18162c == null) {
                    return;
                }
                this.f18160a.execute(new y(this, abstractC2124j));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
