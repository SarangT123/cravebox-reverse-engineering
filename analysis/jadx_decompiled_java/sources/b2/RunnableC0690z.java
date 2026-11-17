package b2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC0690z implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0640A f9509m;

    RunnableC0690z(C0640A c0640a) {
        this.f9509m = c0640a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0641B c0641b = this.f9509m.f9380a;
        c0641b.f9382b.d(c0641b.f9382b.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
