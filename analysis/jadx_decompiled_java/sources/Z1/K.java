package Z1;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class K implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        boolean zL4 = false;
        boolean zL5 = false;
        String strF = null;
        IBinder iBinderQ = null;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            switch (SafeParcelReader.k(iP)) {
                case 1:
                    strF = SafeParcelReader.f(parcel, iP);
                    break;
                case 2:
                    zL = SafeParcelReader.l(parcel, iP);
                    break;
                case 3:
                    zL2 = SafeParcelReader.l(parcel, iP);
                    break;
                case 4:
                    iBinderQ = SafeParcelReader.q(parcel, iP);
                    break;
                case 5:
                    zL3 = SafeParcelReader.l(parcel, iP);
                    break;
                case 6:
                    zL4 = SafeParcelReader.l(parcel, iP);
                    break;
                case 7:
                default:
                    SafeParcelReader.w(parcel, iP);
                    break;
                case 8:
                    zL5 = SafeParcelReader.l(parcel, iP);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new J(strF, zL, zL2, iBinderQ, zL3, zL4, zL5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new J[i6];
    }
}
