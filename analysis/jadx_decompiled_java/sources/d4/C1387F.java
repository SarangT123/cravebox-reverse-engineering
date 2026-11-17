package d4;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1387F implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15101a;

    public C1387F(Z.a aVar) {
        this.f15101a = aVar;
    }

    public static C1387F a(Z.a aVar) {
        return new C1387F(aVar);
    }

    public static C1386E c(Context context) {
        return new C1386E(context);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1386E get() {
        return c((Context) this.f15101a.get());
    }
}
