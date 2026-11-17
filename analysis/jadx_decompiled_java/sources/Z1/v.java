package Z1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        int iR = 0;
        boolean zL = false;
        long jT = -1;
        String strF = null;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                strF = SafeParcelReader.f(parcel, iP);
            } else if (iK == 2) {
                iR = SafeParcelReader.r(parcel, iP);
            } else if (iK == 3) {
                jT = SafeParcelReader.t(parcel, iP);
            } else if (iK != 4) {
                SafeParcelReader.w(parcel, iP);
            } else {
                zL = SafeParcelReader.l(parcel, iP);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new C0462d(strF, iR, jT, zL);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new C0462d[i6];
    }
}
