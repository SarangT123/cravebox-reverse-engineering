package c2;

import android.os.IBinder;
import android.os.Parcel;
import j2.InterfaceC1596a;
import q2.AbstractC1830a;
import q2.AbstractC1844o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class T extends AbstractC1830a implements V {
    T(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // c2.V
    public final boolean M(Z1.N n6, InterfaceC1596a interfaceC1596a) {
        Parcel parcelG = g();
        AbstractC1844o.c(parcelG, n6);
        AbstractC1844o.d(parcelG, interfaceC1596a);
        Parcel parcelA = a(5, parcelG);
        boolean zA = AbstractC1844o.a(parcelA);
        parcelA.recycle();
        return zA;
    }

    @Override // c2.V
    public final Z1.L Y(Z1.J j6) {
        Parcel parcelG = g();
        AbstractC1844o.c(parcelG, j6);
        Parcel parcelA = a(8, parcelG);
        Z1.L l6 = (Z1.L) AbstractC1844o.b(parcelA, Z1.L.CREATOR);
        parcelA.recycle();
        return l6;
    }

    @Override // c2.V
    public final boolean i() {
        Parcel parcelA = a(7, g());
        boolean zA = AbstractC1844o.a(parcelA);
        parcelA.recycle();
        return zA;
    }

    @Override // c2.V
    public final Z1.L m(Z1.J j6) {
        Parcel parcelG = g();
        AbstractC1844o.c(parcelG, j6);
        Parcel parcelA = a(6, parcelG);
        Z1.L l6 = (Z1.L) AbstractC1844o.b(parcelA, Z1.L.CREATOR);
        parcelA.recycle();
        return l6;
    }
}
