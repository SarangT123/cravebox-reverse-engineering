package y2;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC2103C implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AbstractC2124j f18105m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C2104D f18106n;

    RunnableC2103C(C2104D c2104d, AbstractC2124j abstractC2124j) {
        this.f18105m = abstractC2124j;
        Objects.requireNonNull(c2104d);
        this.f18106n = c2104d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2104D c2104d = this.f18106n;
        synchronized (c2104d.a()) {
            try {
                if (c2104d.b() != null) {
                    c2104d.b().a(this.f18105m.j());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
