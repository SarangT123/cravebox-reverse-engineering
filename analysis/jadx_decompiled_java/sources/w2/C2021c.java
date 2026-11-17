package w2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2021c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        Intent intent = null;
        int iR = 0;
        int iR2 = 0;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                iR = SafeParcelReader.r(parcel, iP);
            } else if (iK == 2) {
                iR2 = SafeParcelReader.r(parcel, iP);
            } else if (iK != 3) {
                SafeParcelReader.w(parcel, iP);
            } else {
                intent = (Intent) SafeParcelReader.e(parcel, iP, Intent.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new C2020b(iR, iR2, intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new C2020b[i6];
    }
}
