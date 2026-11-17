package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Y5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        byte[] bArrB = null;
        String strF = null;
        Bundle bundleA = null;
        String strF2 = null;
        long jT = 0;
        long jT2 = 0;
        int iR = 0;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            switch (SafeParcelReader.k(iP)) {
                case 1:
                    jT = SafeParcelReader.t(parcel, iP);
                    break;
                case 2:
                    bArrB = SafeParcelReader.b(parcel, iP);
                    break;
                case 3:
                    strF = SafeParcelReader.f(parcel, iP);
                    break;
                case 4:
                    bundleA = SafeParcelReader.a(parcel, iP);
                    break;
                case 5:
                    iR = SafeParcelReader.r(parcel, iP);
                    break;
                case 6:
                    jT2 = SafeParcelReader.t(parcel, iP);
                    break;
                case 7:
                    strF2 = SafeParcelReader.f(parcel, iP);
                    break;
                default:
                    SafeParcelReader.w(parcel, iP);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new X5(jT, bArrB, strF, bundleA, iR, jT2, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new X5[i6];
    }
}
