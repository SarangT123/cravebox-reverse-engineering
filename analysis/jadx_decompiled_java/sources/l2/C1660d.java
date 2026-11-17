package l2;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1660d extends AbstractC1657a implements InterfaceC1662f {
    C1660d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // l2.InterfaceC1662f
    public final String c() {
        Parcel parcelG = g(1, a());
        String string = parcelG.readString();
        parcelG.recycle();
        return string;
    }

    @Override // l2.InterfaceC1662f
    public final boolean q(boolean z6) {
        Parcel parcelA = a();
        AbstractC1659c.a(parcelA, true);
        Parcel parcelG = g(2, parcelA);
        boolean zB = AbstractC1659c.b(parcelG);
        parcelG.recycle();
        return zB;
    }
}
