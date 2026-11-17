package w2;

import Z1.C0460b;
import android.os.Parcel;
import android.os.Parcelable;
import c2.O;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2031m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        C0460b c0460b = null;
        int iR = 0;
        O o6 = null;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                iR = SafeParcelReader.r(parcel, iP);
            } else if (iK == 2) {
                c0460b = (C0460b) SafeParcelReader.e(parcel, iP, C0460b.CREATOR);
            } else if (iK != 3) {
                SafeParcelReader.w(parcel, iP);
            } else {
                o6 = (O) SafeParcelReader.e(parcel, iP, O.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new C2030l(iR, c0460b, o6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new C2030l[i6];
    }
}
