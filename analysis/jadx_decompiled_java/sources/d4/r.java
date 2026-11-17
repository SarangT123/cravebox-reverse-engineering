package d4;

import android.content.Context;
import android.location.LocationManager;
import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class r implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15177a;

    public r(Z.a aVar) {
        this.f15177a = aVar;
    }

    public static r a(Z.a aVar) {
        return new r(aVar);
    }

    public static LocationManager c(Context context) {
        return (LocationManager) Y.e.d(InterfaceC1399a.c.q(context));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationManager get() {
        return c((Context) this.f15177a.get());
    }
}
