package d4;

import d4.InterfaceC1399a;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1406h implements Y.c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.h$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final C1406h f15162a = new C1406h();
    }

    public static C1406h a() {
        return a.f15162a;
    }

    public static ExecutorService c() {
        return (ExecutorService) Y.e.d(InterfaceC1399a.c.g());
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExecutorService get() {
        return c();
    }
}
