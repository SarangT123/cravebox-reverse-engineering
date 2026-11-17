package l4;

import h4.InterfaceC1568z;
import java.util.concurrent.ExecutorService;
import u4.r;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1673f implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16319a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16320b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f16321c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f16322d;

    public C1673f(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        this.f16319a = aVar;
        this.f16320b = aVar2;
        this.f16321c = aVar3;
        this.f16322d = aVar4;
    }

    public static C1673f a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        return new C1673f(aVar, aVar2, aVar3, aVar4);
    }

    public static C1672e c(String str, InterfaceC1568z interfaceC1568z, ExecutorService executorService, r rVar) {
        return new C1672e(str, interfaceC1568z, executorService, rVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1672e get() {
        return c((String) this.f16319a.get(), (InterfaceC1568z) this.f16320b.get(), (ExecutorService) this.f16321c.get(), (r) this.f16322d.get());
    }
}
