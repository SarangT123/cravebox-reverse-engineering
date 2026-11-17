package m4;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class v implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16495a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16496b;

    public v(Z.a aVar, Z.a aVar2) {
        this.f16495a = aVar;
        this.f16496b = aVar2;
    }

    public static v a(Z.a aVar, Z.a aVar2) {
        return new v(aVar, aVar2);
    }

    public static u c(Context context, w wVar) {
        return new u(context, wVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((Context) this.f16495a.get(), (w) this.f16496b.get());
    }
}
