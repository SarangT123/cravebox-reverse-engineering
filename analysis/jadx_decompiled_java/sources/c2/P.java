package c2;

import Z1.C0460b;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class P implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        int iR = 0;
        boolean zL = false;
        boolean zL2 = false;
        IBinder iBinderQ = null;
        C0460b c0460b = null;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                iR = SafeParcelReader.r(parcel, iP);
            } else if (iK == 2) {
                iBinderQ = SafeParcelReader.q(parcel, iP);
            } else if (iK == 3) {
                c0460b = (C0460b) SafeParcelReader.e(parcel, iP, C0460b.CREATOR);
            } else if (iK == 4) {
                zL = SafeParcelReader.l(parcel, iP);
            } else if (iK != 5) {
                SafeParcelReader.w(parcel, iP);
            } else {
                zL2 = SafeParcelReader.l(parcel, iP);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new O(iR, iBinderQ, c0460b, zL, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new O[i6];
    }
}
