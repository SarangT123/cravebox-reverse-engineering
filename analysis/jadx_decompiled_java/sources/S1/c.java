package S1;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class c extends Thread {

    /* renamed from: m, reason: collision with root package name */
    private final WeakReference f4388m;

    /* renamed from: n, reason: collision with root package name */
    private final long f4389n;

    /* renamed from: o, reason: collision with root package name */
    final CountDownLatch f4390o = new CountDownLatch(1);

    /* renamed from: p, reason: collision with root package name */
    boolean f4391p = false;

    public c(a aVar, long j6) {
        this.f4388m = new WeakReference(aVar);
        this.f4389n = j6;
        start();
    }

    private final void a() {
        a aVar = (a) this.f4388m.get();
        if (aVar != null) {
            aVar.c();
            this.f4391p = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f4390o.await(this.f4389n, TimeUnit.MILLISECONDS)) {
                return;
            }
            a();
        } catch (InterruptedException unused) {
            a();
        }
    }
}
