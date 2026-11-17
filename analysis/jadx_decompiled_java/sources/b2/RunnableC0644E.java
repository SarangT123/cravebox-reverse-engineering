package b2;

import Z1.C0460b;
import android.util.Log;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC0644E implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0460b f9396m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0645F f9397n;

    RunnableC0644E(C0645F c0645f, C0460b c0460b) {
        this.f9397n = c0645f;
        this.f9396m = c0460b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0645F c0645f = this.f9397n;
        C0641B c0641b = (C0641B) c0645f.f9403f.f9470j.get(c0645f.f9399b);
        if (c0641b == null) {
            return;
        }
        if (!this.f9396m.m()) {
            c0641b.H(this.f9396m, null);
            return;
        }
        this.f9397n.f9402e = true;
        if (this.f9397n.f9398a.o()) {
            this.f9397n.i();
            return;
        }
        try {
            C0645F c0645f2 = this.f9397n;
            c0645f2.f9398a.b(null, c0645f2.f9398a.c());
        } catch (SecurityException e6) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e6);
            this.f9397n.f9398a.d("Failed to get service from broker.");
            c0641b.H(new C0460b(10), null);
        }
    }
}
