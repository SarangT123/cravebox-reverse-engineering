package c2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class X implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        int iR = 0;
        boolean zL = false;
        boolean zL2 = false;
        int iR2 = 0;
        int iR3 = 0;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                iR = SafeParcelReader.r(parcel, iP);
            } else if (iK == 2) {
                zL = SafeParcelReader.l(parcel, iP);
            } else if (iK == 3) {
                zL2 = SafeParcelReader.l(parcel, iP);
            } else if (iK == 4) {
                iR2 = SafeParcelReader.r(parcel, iP);
            } else if (iK != 5) {
                SafeParcelReader.w(parcel, iP);
            } else {
                iR3 = SafeParcelReader.r(parcel, iP);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new r(iR, zL, zL2, iR2, iR3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new r[i6];
    }
}
