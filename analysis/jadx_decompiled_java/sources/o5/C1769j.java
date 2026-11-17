package o5;

import java.util.concurrent.Future;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1769j implements InterfaceC1771k {

    /* renamed from: a, reason: collision with root package name */
    private final Future f16800a;

    public C1769j(Future future) {
        this.f16800a = future;
    }

    @Override // o5.InterfaceC1771k
    public void a(Throwable th) {
        this.f16800a.cancel(false);
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f16800a + ']';
    }
}
