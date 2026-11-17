package y2;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C2129o implements InterfaceC2130p {

    /* renamed from: a, reason: collision with root package name */
    private final CountDownLatch f18134a = new CountDownLatch(1);

    /* synthetic */ C2129o(byte[] bArr) {
    }

    @Override // y2.InterfaceC2121g
    public final void a(Object obj) {
        this.f18134a.countDown();
    }

    @Override // y2.InterfaceC2118d
    public final void b() {
        this.f18134a.countDown();
    }

    public final void c() throws InterruptedException {
        this.f18134a.await();
    }

    public final boolean d(long j6, TimeUnit timeUnit) {
        return this.f18134a.await(j6, timeUnit);
    }

    @Override // y2.InterfaceC2120f
    public final void onFailure(Exception exc) {
        this.f18134a.countDown();
    }
}
