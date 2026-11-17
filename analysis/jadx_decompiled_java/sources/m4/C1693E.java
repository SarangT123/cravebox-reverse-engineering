package m4;

import java.util.concurrent.atomic.AtomicBoolean;
import v4.InterfaceC2005c;
import x4.InterfaceC2051c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1693E implements u4.q, InterfaceC2051c {

    /* renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f16431m = new AtomicBoolean(false);

    /* renamed from: n, reason: collision with root package name */
    private final u4.m f16432n;

    /* renamed from: o, reason: collision with root package name */
    private final l4.i f16433o;

    public C1693E(u4.m mVar, l4.i iVar) {
        this.f16432n = mVar;
        this.f16433o = iVar;
        mVar.g(this);
    }

    @Override // u4.q
    public void b() {
        this.f16433o.a();
        this.f16432n.b();
    }

    @Override // x4.InterfaceC2051c
    public synchronized void cancel() {
        this.f16431m.set(true);
    }

    @Override // u4.q
    public void d(Object obj) {
        this.f16432n.d(obj);
    }

    @Override // u4.q
    public void onError(Throwable th) {
        this.f16433o.a();
        this.f16432n.c(th);
    }

    @Override // u4.q
    public void c(InterfaceC2005c interfaceC2005c) {
    }
}
