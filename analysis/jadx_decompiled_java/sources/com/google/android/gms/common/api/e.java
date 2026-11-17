package com.google.android.gms.common.api;

import Z1.C0460b;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strF = null;
        C0460b c0460b = null;
        int iR = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                iR = SafeParcelReader.r(parcel, iP);
            } else if (iK == 2) {
                strF = SafeParcelReader.f(parcel, iP);
            } else if (iK == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.e(parcel, iP, PendingIntent.CREATOR);
            } else if (iK != 4) {
                SafeParcelReader.w(parcel, iP);
            } else {
                c0460b = (C0460b) SafeParcelReader.e(parcel, iP, C0460b.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new Status(iR, strF, pendingIntent, c0460b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new Status[i6];
    }
}
