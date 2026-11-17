package y2;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class x implements InterfaceC2107G {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f18155a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f18156b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC2118d f18157c;

    public x(Executor executor, InterfaceC2118d interfaceC2118d) {
        this.f18155a = executor;
        this.f18157c = interfaceC2118d;
    }

    final /* synthetic */ Object a() {
        return this.f18156b;
    }

    final /* synthetic */ InterfaceC2118d b() {
        return this.f18157c;
    }

    @Override // y2.InterfaceC2107G
    public final void c(AbstractC2124j abstractC2124j) {
        if (abstractC2124j.l()) {
            synchronized (this.f18156b) {
                try {
                    if (this.f18157c == null) {
                        return;
                    }
                    this.f18155a.execute(new w(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
