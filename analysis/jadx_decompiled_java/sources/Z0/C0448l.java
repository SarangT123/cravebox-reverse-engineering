package Z0;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import l0.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0448l implements InterfaceC0453q {

    /* renamed from: a, reason: collision with root package name */
    private InterfaceC0449m f5776a;

    public C0448l(InterfaceC0449m interfaceC0449m) {
        this.f5776a = interfaceC0449m;
    }

    private static l0.g b(l0.d dVar, l0.f fVar) {
        return c(dVar, fVar, Executors.newSingleThreadExecutor());
    }

    private static l0.g c(l0.d dVar, l0.f fVar, Executor executor) {
        return new l0.g(fVar, dVar.h(), new g.c(dVar.k(), dVar.j(), dVar.f()), dVar.e(), dVar.d(), dVar.g(), executor, dVar.i());
    }

    @Override // Z0.InterfaceC0453q
    public l0.k a(l0.d dVar) {
        return b(dVar, this.f5776a.a(dVar));
    }
}
