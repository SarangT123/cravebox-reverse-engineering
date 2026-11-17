package G4;

import java.util.concurrent.atomic.AtomicInteger;
import x4.InterfaceC2052d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0319c extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final N4.a f1593m;

    /* renamed from: n, reason: collision with root package name */
    final int f1594n;

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2052d f1595o;

    /* renamed from: p, reason: collision with root package name */
    final AtomicInteger f1596p = new AtomicInteger();

    public C0319c(N4.a aVar, int i6, InterfaceC2052d interfaceC2052d) {
        this.f1593m = aVar;
        this.f1594n = i6;
        this.f1595o = interfaceC2052d;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1593m.a(qVar);
        if (this.f1596p.incrementAndGet() == this.f1594n) {
            this.f1593m.I0(this.f1595o);
        }
    }
}
