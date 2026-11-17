package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class H implements Parcelable.Creator {
    static void a(G g6, Parcel parcel, int i6) {
        String str = g6.f12396m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.q(parcel, 2, str, false);
        AbstractC1376b.p(parcel, 3, g6.f12397n, i6, false);
        AbstractC1376b.q(parcel, 4, g6.f12398o, false);
        AbstractC1376b.n(parcel, 5, g6.f12399p);
        AbstractC1376b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        long jT = 0;
        String strF = null;
        E e6 = null;
        String strF2 = null;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 2) {
                strF = SafeParcelReader.f(parcel, iP);
            } else if (iK == 3) {
                e6 = (E) SafeParcelReader.e(parcel, iP, E.CREATOR);
            } else if (iK == 4) {
                strF2 = SafeParcelReader.f(parcel, iP);
            } else if (iK != 5) {
                SafeParcelReader.w(parcel, iP);
            } else {
                jT = SafeParcelReader.t(parcel, iP);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new G(strF, e6, strF2, jT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new G[i6];
    }
}
