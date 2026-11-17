package y2;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class w implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ x f18154m;

    w(x xVar) {
        Objects.requireNonNull(xVar);
        this.f18154m = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.f18154m;
        synchronized (xVar.a()) {
            try {
                if (xVar.b() != null) {
                    xVar.b().b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
