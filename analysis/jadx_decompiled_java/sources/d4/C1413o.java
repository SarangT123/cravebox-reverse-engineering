package d4;

import android.content.Context;
import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1413o implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15171a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15172b;

    public C1413o(Z.a aVar, Z.a aVar2) {
        this.f15171a = aVar;
        this.f15172b = aVar2;
    }

    public static C1413o a(Z.a aVar, Z.a aVar2) {
        return new C1413o(aVar, aVar2);
    }

    public static boolean c(Context context, int i6) {
        return InterfaceC1399a.c.n(context, i6);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean get() {
        return Boolean.valueOf(c((Context) this.f15171a.get(), ((Integer) this.f15172b.get()).intValue()));
    }
}
