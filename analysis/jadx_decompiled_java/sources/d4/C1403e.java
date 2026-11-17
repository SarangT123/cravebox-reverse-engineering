package d4;

import d4.InterfaceC1399a;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1403e implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15159a;

    public C1403e(Z.a aVar) {
        this.f15159a = aVar;
    }

    public static C1403e a(Z.a aVar) {
        return new C1403e(aVar);
    }

    public static u4.r c(ExecutorService executorService) {
        return (u4.r) Y.e.d(InterfaceC1399a.c.d(executorService));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u4.r get() {
        return c((ExecutorService) this.f15159a.get());
    }
}
