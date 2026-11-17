package c2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        r rVar = null;
        int[] iArrC = null;
        int[] iArrC2 = null;
        boolean zL = false;
        boolean zL2 = false;
        int iR = 0;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            switch (SafeParcelReader.k(iP)) {
                case 1:
                    rVar = (r) SafeParcelReader.e(parcel, iP, r.CREATOR);
                    break;
                case 2:
                    zL = SafeParcelReader.l(parcel, iP);
                    break;
                case 3:
                    zL2 = SafeParcelReader.l(parcel, iP);
                    break;
                case 4:
                    iArrC = SafeParcelReader.c(parcel, iP);
                    break;
                case 5:
                    iR = SafeParcelReader.r(parcel, iP);
                    break;
                case 6:
                    iArrC2 = SafeParcelReader.c(parcel, iP);
                    break;
                default:
                    SafeParcelReader.w(parcel, iP);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new C0722e(rVar, zL, zL2, iArrC, iR, iArrC2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new C0722e[i6];
    }
}
