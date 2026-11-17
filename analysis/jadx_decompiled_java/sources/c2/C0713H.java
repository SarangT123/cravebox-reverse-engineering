package c2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0713H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        int iR = -1;
        int iR2 = 0;
        int iR3 = 0;
        int iR4 = 0;
        int iR5 = 0;
        String strF = null;
        String strF2 = null;
        long jT = 0;
        long jT2 = 0;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            switch (SafeParcelReader.k(iP)) {
                case 1:
                    iR2 = SafeParcelReader.r(parcel, iP);
                    break;
                case 2:
                    iR3 = SafeParcelReader.r(parcel, iP);
                    break;
                case 3:
                    iR4 = SafeParcelReader.r(parcel, iP);
                    break;
                case 4:
                    jT = SafeParcelReader.t(parcel, iP);
                    break;
                case 5:
                    jT2 = SafeParcelReader.t(parcel, iP);
                    break;
                case 6:
                    strF = SafeParcelReader.f(parcel, iP);
                    break;
                case 7:
                    strF2 = SafeParcelReader.f(parcel, iP);
                    break;
                case 8:
                    iR5 = SafeParcelReader.r(parcel, iP);
                    break;
                case 9:
                    iR = SafeParcelReader.r(parcel, iP);
                    break;
                default:
                    SafeParcelReader.w(parcel, iP);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new C0730m(iR2, iR3, iR4, jT, jT2, strF, strF2, iR5, iR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new C0730m[i6];
    }
}
