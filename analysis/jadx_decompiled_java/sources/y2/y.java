package y2;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class y implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AbstractC2124j f18158m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ z f18159n;

    y(z zVar, AbstractC2124j abstractC2124j) {
        this.f18158m = abstractC2124j;
        Objects.requireNonNull(zVar);
        this.f18159n = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f18159n;
        synchronized (zVar.a()) {
            try {
                if (zVar.b() != null) {
                    zVar.b().a(this.f18158m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
