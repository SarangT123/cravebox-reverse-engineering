package B4;

import java.util.concurrent.atomic.AtomicReference;
import u4.u;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i implements u {

    /* renamed from: m, reason: collision with root package name */
    final AtomicReference f190m;

    /* renamed from: n, reason: collision with root package name */
    final u f191n;

    public i(AtomicReference atomicReference, u uVar) {
        this.f190m = atomicReference;
        this.f191n = uVar;
    }

    @Override // u4.u
    public void a(Object obj) {
        this.f191n.a(obj);
    }

    @Override // u4.u
    public void c(InterfaceC2005c interfaceC2005c) {
        EnumC2134c.m(this.f190m, interfaceC2005c);
    }

    @Override // u4.u
    public void onError(Throwable th) {
        this.f191n.onError(th);
    }
}
