package G4;

import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Z implements u4.q {

    /* renamed from: m, reason: collision with root package name */
    final u4.q f1577m;

    /* renamed from: n, reason: collision with root package name */
    final AtomicReference f1578n;

    Z(u4.q qVar, AtomicReference atomicReference) {
        this.f1577m = qVar;
        this.f1578n = atomicReference;
    }

    @Override // u4.q
    public void b() {
        this.f1577m.b();
    }

    @Override // u4.q
    public void c(InterfaceC2005c interfaceC2005c) {
        EnumC2134c.m(this.f1578n, interfaceC2005c);
    }

    @Override // u4.q
    public void d(Object obj) {
        this.f1577m.d(obj);
    }

    @Override // u4.q
    public void onError(Throwable th) {
        this.f1577m.onError(th);
    }
}
