package y2;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C2104D implements InterfaceC2107G {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f18107a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f18108b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC2121g f18109c;

    public C2104D(Executor executor, InterfaceC2121g interfaceC2121g) {
        this.f18107a = executor;
        this.f18109c = interfaceC2121g;
    }

    final /* synthetic */ Object a() {
        return this.f18108b;
    }

    final /* synthetic */ InterfaceC2121g b() {
        return this.f18109c;
    }

    @Override // y2.InterfaceC2107G
    public final void c(AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            synchronized (this.f18108b) {
                try {
                    if (this.f18109c == null) {
                        return;
                    }
                    this.f18107a.execute(new RunnableC2103C(this, abstractC2124j));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
