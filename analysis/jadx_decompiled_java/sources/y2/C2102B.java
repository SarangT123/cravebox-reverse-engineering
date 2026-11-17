package y2;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C2102B implements InterfaceC2107G {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f18102a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f18103b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC2120f f18104c;

    public C2102B(Executor executor, InterfaceC2120f interfaceC2120f) {
        this.f18102a = executor;
        this.f18104c = interfaceC2120f;
    }

    final /* synthetic */ Object a() {
        return this.f18103b;
    }

    final /* synthetic */ InterfaceC2120f b() {
        return this.f18104c;
    }

    @Override // y2.InterfaceC2107G
    public final void c(AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n() || abstractC2124j.l()) {
            return;
        }
        synchronized (this.f18103b) {
            try {
                if (this.f18104c == null) {
                    return;
                }
                this.f18102a.execute(new RunnableC2101A(this, abstractC2124j));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
