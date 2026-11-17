package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class I0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        Bundle bundleA = null;
        String strF = null;
        boolean zL = false;
        long jT = 0;
        long jT2 = 0;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                jT = SafeParcelReader.t(parcel, iP);
            } else if (iK == 2) {
                jT2 = SafeParcelReader.t(parcel, iP);
            } else if (iK == 3) {
                zL = SafeParcelReader.l(parcel, iP);
            } else if (iK == 7) {
                bundleA = SafeParcelReader.a(parcel, iP);
            } else if (iK != 8) {
                SafeParcelReader.w(parcel, iP);
            } else {
                strF = SafeParcelReader.f(parcel, iP);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new H0(jT, jT2, zL, bundleA, strF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new H0[i6];
    }
}
