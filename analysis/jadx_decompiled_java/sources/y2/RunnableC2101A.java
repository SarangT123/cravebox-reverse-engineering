package y2;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC2101A implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AbstractC2124j f18100m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C2102B f18101n;

    RunnableC2101A(C2102B c2102b, AbstractC2124j abstractC2124j) {
        this.f18100m = abstractC2124j;
        Objects.requireNonNull(c2102b);
        this.f18101n = c2102b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2102B c2102b = this.f18101n;
        synchronized (c2102b.a()) {
            try {
                if (c2102b.b() != null) {
                    c2102b.b().onFailure((Exception) AbstractC0733p.l(this.f18100m.i()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
