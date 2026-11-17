package m4;

import android.content.ContentResolver;
import android.location.LocationManager;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16463a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f16464b;

    public m(Z.a aVar, Z.a aVar2) {
        this.f16463a = aVar;
        this.f16464b = aVar2;
    }

    public static m a(Z.a aVar, Z.a aVar2) {
        return new m(aVar, aVar2);
    }

    public static l c(ContentResolver contentResolver, LocationManager locationManager) {
        return new l(contentResolver, locationManager);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((ContentResolver) this.f16463a.get(), (LocationManager) this.f16464b.get());
    }
}
