package y2;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC2113M implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C2112L f18126m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ Callable f18127n;

    RunnableC2113M(C2112L c2112l, Callable callable) {
        this.f18126m = c2112l;
        this.f18127n = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f18126m.q(this.f18127n.call());
        } catch (Exception e6) {
            this.f18126m.s(e6);
        } catch (Throwable th) {
            this.f18126m.s(new RuntimeException(th));
        }
    }
}
