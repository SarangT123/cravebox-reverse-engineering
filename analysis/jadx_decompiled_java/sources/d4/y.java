package d4;

import android.content.Context;
import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class y implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15196a;

    public y(Z.a aVar) {
        this.f15196a = aVar;
    }

    public static y a(Z.a aVar) {
        return new y(aVar);
    }

    public static int c(Context context) {
        return InterfaceC1399a.c.x(context);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c((Context) this.f15196a.get()));
    }
}
