package d4;

import d4.InterfaceC1399a;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1412n implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15168a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15169b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15170c;

    public C1412n(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        this.f15168a = aVar;
        this.f15169b = aVar2;
        this.f15170c = aVar3;
    }

    public static C1412n a(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return new C1412n(aVar, aVar2, aVar3);
    }

    public static InterfaceC1399a.b c(ExecutorService executorService, u4.r rVar, ExecutorService executorService2) {
        return (InterfaceC1399a.b) Y.e.d(InterfaceC1399a.c.m(executorService, rVar, executorService2));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1399a.b get() {
        return c((ExecutorService) this.f15168a.get(), (u4.r) this.f15169b.get(), (ExecutorService) this.f15170c.get());
    }
}
