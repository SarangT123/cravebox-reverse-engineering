package m4;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class o implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16467a;

    public o(Z.a aVar) {
        this.f16467a = aVar;
    }

    public static o a(Z.a aVar) {
        return new o(aVar);
    }

    public static n c(Context context) {
        return new n(context);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((Context) this.f16467a.get());
    }
}
