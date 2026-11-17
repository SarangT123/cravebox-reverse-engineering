package d4;

import d4.InterfaceC1399a;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1402d implements Y.c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.d$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final C1402d f15158a = new C1402d();
    }

    public static C1402d a() {
        return a.f15158a;
    }

    public static ExecutorService c() {
        return (ExecutorService) Y.e.d(InterfaceC1399a.c.c());
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExecutorService get() {
        return c();
    }
}
