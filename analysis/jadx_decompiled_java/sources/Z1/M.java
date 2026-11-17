package Z1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class M implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        long jT = -1;
        boolean zL = false;
        int iR = 0;
        int iR2 = 0;
        String strF = null;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                zL = SafeParcelReader.l(parcel, iP);
            } else if (iK == 2) {
                strF = SafeParcelReader.f(parcel, iP);
            } else if (iK == 3) {
                iR = SafeParcelReader.r(parcel, iP);
            } else if (iK == 4) {
                iR2 = SafeParcelReader.r(parcel, iP);
            } else if (iK != 5) {
                SafeParcelReader.w(parcel, iP);
            } else {
                jT = SafeParcelReader.t(parcel, iP);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new L(zL, strF, iR, iR2, jT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new L[i6];
    }
}
