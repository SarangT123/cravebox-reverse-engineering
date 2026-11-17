package J4;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class c implements Future {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC2005c f2686m;

    c(InterfaceC2005c interfaceC2005c) {
        this.f2686m = interfaceC2005c;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z6) {
        this.f2686m.dispose();
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j6, TimeUnit timeUnit) {
        return null;
    }
}
