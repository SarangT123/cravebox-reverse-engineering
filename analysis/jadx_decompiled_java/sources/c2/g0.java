package c2;

import Z1.C0462d;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        Bundle bundleA = null;
        C0722e c0722e = null;
        int iR = 0;
        C0462d[] c0462dArr = null;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                bundleA = SafeParcelReader.a(parcel, iP);
            } else if (iK == 2) {
                c0462dArr = (C0462d[]) SafeParcelReader.h(parcel, iP, C0462d.CREATOR);
            } else if (iK == 3) {
                iR = SafeParcelReader.r(parcel, iP);
            } else if (iK != 4) {
                SafeParcelReader.w(parcel, iP);
            } else {
                c0722e = (C0722e) SafeParcelReader.e(parcel, iP, C0722e.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new f0(bundleA, c0462dArr, iR, c0722e);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new f0[i6];
    }
}
